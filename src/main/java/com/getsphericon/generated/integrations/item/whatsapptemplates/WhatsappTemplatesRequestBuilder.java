package com.getsphericon.generated.integrations.item.whatsapptemplates;

import com.getsphericon.generated.models.ProblemDetails;
import com.getsphericon.generated.models.WhatsAppTemplateList;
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
 * Builds and executes requests for operations under /integrations/{integrationId}/whatsapp-templates
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhatsappTemplatesRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link WhatsappTemplatesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WhatsappTemplatesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/integrations/{integrationId}/whatsapp-templates", pathParameters);
    }
    /**
     * Instantiates a new {@link WhatsappTemplatesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WhatsappTemplatesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/integrations/{integrationId}/whatsapp-templates", rawUrl);
    }
    /**
     * The approved marketing templates of a WhatsApp Integration&apos;s Messaging account, read from Meta now: sphericon keeps no copy. An Integration of another Channel is a 404, and Meta&apos;s refusal a 400.
     * @return a {@link WhatsAppTemplateList}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public WhatsAppTemplateList get() {
        return get(null);
    }
    /**
     * The approved marketing templates of a WhatsApp Integration&apos;s Messaging account, read from Meta now: sphericon keeps no copy. An Integration of another Channel is a 404, and Meta&apos;s refusal a 400.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link WhatsAppTemplateList}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public WhatsAppTemplateList get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, WhatsAppTemplateList::createFromDiscriminatorValue);
    }
    /**
     * The approved marketing templates of a WhatsApp Integration&apos;s Messaging account, read from Meta now: sphericon keeps no copy. An Integration of another Channel is a 404, and Meta&apos;s refusal a 400.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * The approved marketing templates of a WhatsApp Integration&apos;s Messaging account, read from Meta now: sphericon keeps no copy. An Integration of another Channel is a 404, and Meta&apos;s refusal a 400.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.GET, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, GetRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link WhatsappTemplatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WhatsappTemplatesRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new WhatsappTemplatesRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
    }
}
