package com.getsphericon.generated.contacts.item.whatsappstartlinks;

import com.getsphericon.generated.models.IssueWhatsAppStartLinkInput;
import com.getsphericon.generated.models.ProblemDetails;
import com.getsphericon.generated.models.WhatsAppStartLinkResource;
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
 * Builds and executes requests for operations under /contacts/{contactId}/whatsapp-start-links
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhatsappStartLinksRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link WhatsappStartLinksRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WhatsappStartLinksRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/contacts/{contactId}/whatsapp-start-links", pathParameters);
    }
    /**
     * Instantiates a new {@link WhatsappStartLinksRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WhatsappStartLinksRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/contacts/{contactId}/whatsapp-start-links", rawUrl);
    }
    /**
     * Issue a `wa.me` link for a contact. The number that sends its prefilled START is confirmed and, when free, given to the contact.
     * @param body Request body for issuing a WhatsApp start link
     * @return a {@link WhatsAppStartLinkResource}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public WhatsAppStartLinkResource post(@jakarta.annotation.Nonnull final IssueWhatsAppStartLinkInput body) {
        return post(body, null);
    }
    /**
     * Issue a `wa.me` link for a contact. The number that sends its prefilled START is confirmed and, when free, given to the contact.
     * @param body Request body for issuing a WhatsApp start link
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link WhatsAppStartLinkResource}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public WhatsAppStartLinkResource post(@jakarta.annotation.Nonnull final IssueWhatsAppStartLinkInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, WhatsAppStartLinkResource::createFromDiscriminatorValue);
    }
    /**
     * Issue a `wa.me` link for a contact. The number that sends its prefilled START is confirmed and, when free, given to the contact.
     * @param body Request body for issuing a WhatsApp start link
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final IssueWhatsAppStartLinkInput body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Issue a `wa.me` link for a contact. The number that sends its prefilled START is confirmed and, when free, given to the contact.
     * @param body Request body for issuing a WhatsApp start link
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final IssueWhatsAppStartLinkInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link WhatsappStartLinksRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WhatsappStartLinksRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new WhatsappStartLinksRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
