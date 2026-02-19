package com.ninza.hrm.api.EmployeeTest;

import static io.restassured.RestAssured.given;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;
import com.ninza.hrm.api.pojoclass.EmployeePOJO;
import com.ninza.hrm.api.pojoclass.ProjectPojo;

import io.restassured.http.ContentType;

public class EmployeeTest2 {

	@Test
	public void EmployeeTest() throws SQLException {

		// Create an Object to POJO Class

		Random random = new Random();
		int randNum = random.nextInt(5000);

		String projectName = "Jio_" + randNum;

		String userName = "user" + randNum;

		// API-1 ===>Add a Project Inside the Server

		ProjectPojo pObj = new ProjectPojo(projectName, "created", "Ramya", 0);

		given().contentType(ContentType.JSON).body(pObj).when().post("http://49.249.28.218:8091/addProject").then()
				.log().all();

		// API -2 Add employee to same project

		EmployeePOJO empObj = new EmployeePOJO("Architect", "24/04/1993", "katarikatari@gmail.com",
				userName, 18, "7788994455", projectName, "ROLE_EMPLOYEE", "Balayya_" + randNum);

		given().contentType(ContentType.JSON).body(empObj).when().post("http://49.249.28.218:8091/employees").then().assertThat().contentType(ContentType.JSON)
				.assertThat().statusCode(201).and().time(Matchers.lessThan(3000L)).log().all();

		// Verify the Employee Name in DB

		boolean flag = false;
		Driver driverref = new Driver();
		DriverManager.registerDriver(driverref);

		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "tigerroot",
				"tigerroot");
		System.out.println("=========Execution Done========");

		ResultSet result = conn.createStatement().executeQuery("select * from employee");
		while (result.next()) {
			if (result.getString(5).equals(userName)) {
				flag = true;
				break;
			}
		}
		result.next();
		conn.close();

		Assert.assertTrue(flag, "Employee in DB is not Verified");

	}
	
	@Test
	public void AddAnEmployeeWithoutEmailTest() throws SQLException {

		// Create an Object to POJO Class

		Random random = new Random();
		int randNum = random.nextInt(5000);

		String projectName = "Jio_" + randNum;

		String userName = "user" + randNum;

		// API-1 ===>Add a Project Inside the Server

		ProjectPojo pObj = new ProjectPojo(projectName, "created", "Ramya", 0);

		given().contentType(ContentType.JSON).body(pObj).when().post("http://49.249.28.218:8091/addProject").then()
				.log().all();

		// API -2 Add employee to same project

		EmployeePOJO empObj = new EmployeePOJO("Architect", "24/04/1993", "",
				userName, 18, "7788994455", projectName, "ROLE_EMPLOYEE", "Balayya_" + randNum);

		given().contentType(ContentType.JSON).body(empObj).when().post("http://49.249.28.218:8091/employees").then().assertThat().contentType(ContentType.JSON)
				.assertThat().statusCode(500).log().all();

	}

}
