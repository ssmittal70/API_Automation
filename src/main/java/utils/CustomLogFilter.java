package utils;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Custom logging filter to log HTTP requests and responses in Rest Assured tests.
 */
public class CustomLogFilter implements Filter {

    private static final Logger requestLogger = LogManager.getLogger("RequestLogger");
    private static final Logger responseLogger = LogManager.getLogger("ResponseLogger");

    @Override
    public Response filter(FilterableRequestSpecification request,
                           FilterableResponseSpecification responseSpec,
                           FilterContext context) {

        logRequestDetails(request);

        Response response = context.next(request, responseSpec);

        logResponseDetails(response);

        return response;
    }

    private void logRequestDetails(FilterableRequestSpecification request) {
        requestLogger.info("----- Request -----");
        requestLogger.info("Method: {}", request.getMethod());
        requestLogger.info("URL: {}", request.getURI());
        requestLogger.info("Headers: {}", request.getHeaders());
        
        String body = request.getBody() != null ? request.getBody().toString() : "<no body>";
        requestLogger.info("Body: {}", body);
    }

    private void logResponseDetails(Response response) {
        responseLogger.info("----- Response -----");
        responseLogger.info("Status Code: {}", response.getStatusCode());
        responseLogger.info("Headers: {}", response.getHeaders());

        String responseBody = response.getBody() != null ? response.getBody().asString() : "<no body>";
        responseLogger.info("Body: {}", responseBody);
    }
}
