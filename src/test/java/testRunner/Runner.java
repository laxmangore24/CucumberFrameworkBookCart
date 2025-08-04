package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;

@CucumberOptions(
		features= {"src/test/java/features/"},
		dryRun = !true,								//to specify all the feature files are glued to step definitions or not.
		snippets = SnippetType.CAMELCASE,			//by default snippets will be underscore ..we can change it ito camelcase
		monochrome = true,							//just to remove the junk characters
		glue = "steps",								//telling where our steps definitions/methods are
		plugin = {"pretty", "html:CucumberReports.html"},			// reporting 
		tags =  "@smoke"											//to execute related tag scenarios in feature file
		)
public class Runner extends AbstractTestNGCucumberTests {

}
