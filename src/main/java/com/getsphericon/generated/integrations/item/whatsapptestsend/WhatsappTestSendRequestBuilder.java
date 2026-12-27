package com.getsphericon.generated.integrations.item.whatsapptestsend;

import com.getsphericon.generated.models.ProblemDetails;
import com.getsphericon.generated.models.TestSendWhatsAppInput;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /integrations/{integrationId}/whatsapp-test-send
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhatsappTestSendRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link WhatsappTestSendRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WhatsappTestSendRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/integrations/{integrationId}/whatsapp-test-send", pathParameters);
    }
    /**
     * Instantiates a new {@link WhatsappTestSendRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WhatsappTestSendRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/integrations/{integrationId}/whatsapp-test-send", rawUrl);
    }
    /**
     * Send a WhatsApp template message to the phone number given through this Integration, with sample merge data. It skips Send-eligibility and leaves no message and no figure. Answers 204. Through an Agent connection without mcp:send, any phone number is refused with 400 (ADR 0132).
     * @param body Request body for the Test send of a WhatsApp message
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    public void post(@jakarta.annotation.Nonnull final TestSendWhatsAppInput body) {
        post(body, null);
    }
    /**
     * Send a WhatsApp template message to the phone number given through this Integration, with sample merge data. It skips Send-eligibility and leaves no message and no figure. Answers 204. Through an Agent connection without mcp:send, any phone number is refused with 400 (ADR 0132).
     * @param body Request body for the Test send of a WhatsApp message
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    public void post(@jakarta.annotation.Nonnull final TestSendWhatsAppInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        this.requestAdapter.sendPrimitive(requestInfo, errorMapping, Void.class);
    }
    /**
     * Send a WhatsApp template message to the phone number given through this Integration, with sample merge data. It skips Send-eligibility and leaves no message and no figure. Answers 204. Through an Agent connection without mcp:send, any phone number is refused with 400 (ADR 0132).
     * @param body Request body for the Test send of a WhatsApp message
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TestSendWhatsAppInput body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Send a WhatsApp template message to the phone number given through this Integration, with sample merge data. It skips Send-eligibility and leaves no message and no figure. Answers 204. Through an Agent connection without mcp:send, any phone number is refused with 400 (ADR 0132).
     * @param body Request body for the Test send of a WhatsApp message
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TestSendWhatsAppInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/problem+json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link WhatsappTestSendRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WhatsappTestSendRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new WhatsappTestSendRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
