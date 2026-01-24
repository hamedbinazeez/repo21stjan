package myRunner;

import org.junit.runner.RunWith;
import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;


@RunWith(Cucumber.class)
@CucumberOptions(
	features = "D:\\Eclipse\\FreeCRMBDDFramework\\src\\main\\java\\Features\\tagging.feature", //the path of the feature files
	glue={"stepDefinitions"}, //the path of the step definition files
	format= {"pretty","html:test-outout", "json:json_output/cucumber.json", "junit:junit_xml/cucumber.xml"}, //to generate different types of reporting
	monochrome = true, //display the console output in a proper readable format
	strict = true, //it will check if any step is not defined in step definition file, and execute the code
	dryRun = false ,//to check the mapping is proper between feature file and step def file And won't execute test cases,
	//if dryRun=false, then only test cases will run
	tags = {"@regressiontest", "@endtoend"}
	//tags = {"@endtoend" , "@regressiontest"}
	
			)
	 
	public class TestRunner {
	 
	}
	
	//ORed : tags = {"@SmokeTest , @RegressionTest"} -- execute all tests tagged as @SmokeTest OR @RegressionTest
	//ANDed : tags = tags = {"@SmokeTest" , "@RegressionTest"} -- execute all tests tagged as @SmokeTest AND @RegressionTest