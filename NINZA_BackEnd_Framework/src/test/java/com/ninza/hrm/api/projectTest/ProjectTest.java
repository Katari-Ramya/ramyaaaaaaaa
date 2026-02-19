package com.ninza.hrm.api.projectTest;

import static io.restassured.RestAssured.given;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Random;

import org.hamcrest.Matchers;
import org.junit.After;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;
import com.mysql.cj.jdbc.Driver;
import com.ninza.hrm.api.baseClass.BaseAPIClass;
import com.ninza.hrm.api.genericutility.DataBaseUtility;
import com.ninza.hrm.api.genericutility.FileUtility;
import com.ninza.hrm.api.genericutility.JavaUtility;
import com.ninza.hrm.api.pojoclass.ProjectPojo;
import com.ninza.hrm.contants.endpoints.IEndPoint;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ProjectTest extends BaseAPIClass {

	ProjectPojo pobj;

	@Test
	public void addSingleProjectwithCreatedTest() throws Throwable {
		String expected_sucess_Msg = "Successfully Added";
		String projectName = "Orange" + jLib.getRandomNumber();

		pobj = new ProjectPojo(projectName, "Shinnu", "created", 0);

		// Verification in API Layer
		Response resp = given().spec(specReqObj).body(pobj).when().post(IEndPoint.ADD_PROJ);
		resp.then().assertThat().statusCode(201).assertThat().time(Matchers.lessThan(3000L)).spec(specRespObj).log()
				.all();

		String actual_sucess_Msg = resp.jsonPath().get("msg");
		Assert.assertEquals(expected_sucess_Msg, actual_sucess_Msg);

		// Verification in DB Layer---->DB Program

		// booolean flag = dlib.executeQueryVerifyAndGetData("select * from project" , 4
		// , projectName);
		// Assert.assertTrue(flag , "Project in DB not verified");
	}

	@Test(dependsOnMethods = "addSingleProjectwithCreatedTest")
	public void createDuplicateProjectTest() throws Throwable {
		given().spec(specReqObj).body(pobj).when().post(IEndPoint.ADD_PROJ).then().assertThat().statusCode(409)
				.spec(specRespObj).log().all();
	}

}
