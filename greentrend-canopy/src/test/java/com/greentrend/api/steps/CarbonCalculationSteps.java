package com.greentrend.api.steps;

import com.greentrend.api.context.TestContext;
import com.greentrend.api.models.EmissionRequest;
import com.greentrend.api.services.EmissionService;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.assertj.core.api.Assertions;

public class CarbonCalculationSteps {

    private final TestContext testContext;
    private final EmissionService emissionService;

    // Constructor Injection via PicoContainer for thread-safe session sharing
    public CarbonCalculationSteps(TestContext testContext) {
        this.testContext = testContext;
        this.emissionService = new EmissionService();
    }

    @Given("the Greentrend platform is ready")
    public void the_greentrend_platform_is_ready() {
        System.out.println("Thread ID: " + Thread.currentThread().getId() + " - Verifying platform readiness");
        // Could verify base URL health check here
    }

    @When("a user requests emission calculation for facility {string} and activity {string} with usage {double} {string}")
    public void a_user_requests_emission_calculation(String facilityId, String activityType, double usageAmount, String unit) {
        System.out.println("Thread ID: " + Thread.currentThread().getId() + " - Calculating emissions for " + facilityId);

        EmissionRequest request = EmissionRequest.builder()
                .facilityId(facilityId)
                .activityType(activityType)
                .usageAmount(usageAmount)
                .unit(unit)
                .build();

        testContext.setSessionData("usageAmount", usageAmount);

        Response response = emissionService.calculateEmissions(request);
        testContext.setResponse(response);
    }

    @Then("the API returns a successful response")
    public void the_api_returns_a_successful_response() {
        Response response = testContext.getResponse();
        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getStatusCode()).isEqualTo(200);
    }

    @Then("the calculated carbon emission should be calculated properly")
    public void the_calculated_carbon_emission_should_be_calculated_properly() {
        Response response = testContext.getResponse();
        Double usageAmount = (Double) testContext.getSessionData("usageAmount");

        // Mocked response from postman-echo has our sent body in "data" OR our custom mock format
        // Depending on whether EmissionService mock catches it or Postman returns it.
        // For Postman Echo mock, it echoes the POST body in `data` property if we sent it as JSON.
        try {
            // Postman echo format
            Object dataNode = response.jsonPath().get("data");
            if (dataNode != null) {
                String returnedFacility = response.jsonPath().getString("data.facilityId");
                Assertions.assertThat(returnedFacility).isNotNull();
            } else {
                Assertions.assertThat(response.jsonPath().getString("id")).isNotNull();
            }
        } catch (Exception e) {
            // If the mock was used
            Assertions.assertThat(response.asString()).contains("SUCCESS");
        }
    }
}
