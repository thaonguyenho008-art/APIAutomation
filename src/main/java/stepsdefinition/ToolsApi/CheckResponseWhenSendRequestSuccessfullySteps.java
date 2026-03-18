package stepsdefinition.ToolsApi;

import java.net.http.HttpResponse;

import common.ApiUtils;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class CheckResponseWhenSendRequestSuccessfullySteps {
	String url,method;
	HttpResponse<String> httpResponse;
	
	@When("I send tool API with valid data")
	public void i_send_tool_api_with_valid_data() {
		url ="https://simple-tool-rental-api.glitch.me/tools";
		method ="GET";
		ApiUtils apiUtils = new ApiUtils();
		httpResponse = apiUtils.sendRequest(url, "", method);
		
	}

	@Then("API response returns {int} and tool")
	public void api_response_returns_and_tool(int expectedStatusCode) {
		Assert.assertEquals(httpResponse.statusCode(),expectedStatusCode );
		
	}

}
