package com.ninza.hrm.api.EmployeeTest;

import static io.restassured.RestAssured.given;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;
import com.ninza.hrm.api.baseClass.BaseAPIClass;
import com.ninza.hrm.api.genericutility.DataBaseUtility;
import com.ninza.hrm.api.genericutility.FileUtility;
import com.ninza.hrm.api.genericutility.JavaUtility;
import com.ninza.hrm.api.pojoclass.EmployeePOJO;
import com.ninza.hrm.api.pojoclass.ProjectPojo;
import com.ninza.hrm.contants.endpoints.IEndPoint;

import io.restassured.http.ContentType;

public class EmployeeTest extends BaseAPIClass {
	
	FileUtility fLib = new FileUtility();
	JavaUtility jLib = new JavaUtility();
	DataBaseUtility dbLib = new DataBaseUtility();
	
	@BeforeSuite
	 public void configBS() throws Throwable {
		dbLib.connectToDB(); 
	 }
	
	@Test
	public void addEmployeeTest() throws Throwable
	{
		
		String projectname = "Airtel"+jLib.getRandomNumber();
		String userName = "user_"+jLib.getRandomNumber();
		
		//API Request 1 : Add Project
		ProjectPojo pobj = new ProjectPojo(projectname,"MK","created",0);
		
		given()
		.spec(specReqObj)
		.body(pobj)
		.when()
		.post(IEndPoint.ADD_PROJ)
		.then()
		.spec(specRespObj)
		.log().all();
		
		//API Request 2 : Add Employee
		
		EmployeePOJO empobj = new EmployeePOJO("Architect", "21/02/1992", "abcd@gmail.com", userName, 18, "9123456780", projectname, "ROLE_EMPLOYEE", userName);
		given()
		.spec(specReqObj)
		.body(empobj)
		.when()
		.post(IEndPoint.ADD_EMP)
		.then().assertThat().statusCode(201)
		.assertThat().time(Matchers.lessThan(3000L))
		.spec(specRespObj)
		.log().all();
		
		//Verify Employee Name in DB

		// booolean flag = dlib.executeQueryVerifyAndGetData("select * from employee" , 5 , userName);
				// Assert.assertTrue(flag , "Employee in DB not verified");	
	}
	
	@Test
	public void addEmployeeWithoutEmail() throws Throwable
	{
		
		String projectname = "Airtel"+jLib.getRandomNumber();
		String userName = "user_"+jLib.getRandomNumber();
		
		//API Request 1 : Add Project
		ProjectPojo pobj = new ProjectPojo(projectname,"MK","created",0);
		
		given()
		.spec(specReqObj)
		.body(pobj)
		.when()
		.post(IEndPoint.ADD_PROJ)
		.then()
		.spec(specRespObj)
		.log().all();
		
		//API Request 2 : Add Employee
		
		EmployeePOJO empobj = new EmployeePOJO("Architect", "21/02/1992", "", userName, 18, "9123456780", projectname, "ROLE_EMPLOYEE", userName);
		given()
		.spec(specReqObj)
		.body(empobj)
		.when()
		.post(IEndPoint.ADD_EMP)
		.then().assertThat().statusCode(500)
		.spec(specRespObj)
		.log().all();
	}
	
	@AfterSuite
	public void configAS()
	{
		dbLib.closeDBConnection();
	}
}
