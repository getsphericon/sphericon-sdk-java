package com.getsphericon.generated.organizations.item.people.item.deactivate;

import com.getsphericon.generated.models.ProblemDetails;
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
 * Builds and executes requests for operations under /organizations/{organizationId}/people/{userId}/deactivate
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DeactivateRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link DeactivateRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DeactivateRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/{organizationId}/people/{userId}/deactivate", pathParameters);
    }
    /**
     * Instantiates a new {@link DeactivateRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DeactivateRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/{organizationId}/people/{userId}/deactivate", rawUrl);
    }
    /**
     * Deactivate the person everywhere (ADR 0411): in every Workspace of the Organization that is noterased, all or nothing, and end their pending Invitations. 404 for a User who is not among theOrganization&apos;s people; 409 for an Organization Owner and for the only Owner of a Workspace,with the Workspaces named. Their Billing member role ends too, and a pending Invitation to it
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    public void post() {
        post(null);
    }
    /**
     * Deactivate the person everywhere (ADR 0411): in every Workspace of the Organization that is noterased, all or nothing, and end their pending Invitations. 404 for a User who is not among theOrganization&apos;s people; 409 for an Organization Owner and for the only Owner of a Workspace,with the Workspaces named. Their Billing member role ends too, and a pending Invitation to it
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    public void post(@jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toPostRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        this.requestAdapter.sendPrimitive(requestInfo, errorMapping, Void.class);
    }
    /**
     * Deactivate the person everywhere (ADR 0411): in every Workspace of the Organization that is noterased, all or nothing, and end their pending Invitations. 404 for a User who is not among theOrganization&apos;s people; 409 for an Organization Owner and for the only Owner of a Workspace,with the Workspaces named. Their Billing member role ends too, and a pending Invitation to it
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation() {
        return toPostRequestInformation(null);
    }
    /**
     * Deactivate the person everywhere (ADR 0411): in every Workspace of the Organization that is noterased, all or nothing, and end their pending Invitations. 404 for a User who is not among theOrganization&apos;s people; 409 for an Organization Owner and for the only Owner of a Workspace,with the Workspaces named. Their Billing member role ends too, and a pending Invitation to it
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/problem+json");
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link DeactivateRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeactivateRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new DeactivateRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
