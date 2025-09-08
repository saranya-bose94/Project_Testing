package com.runnerclass;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		        features= "E:\\New_Project\\OpenMRSProject\\src\\test\\resources\\MRSfile.feature",
				glue="com.stepdefinition",
				plugin = {"pretty",
						  "html:MRS_Report/mrsReport.html",
						  "json:MRS_Report/mrsReport.json",
						  "junit:MRS_Report/mrsReport.xml",
						  "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
						  }
		        
		)
public class RunnerClass {

}

