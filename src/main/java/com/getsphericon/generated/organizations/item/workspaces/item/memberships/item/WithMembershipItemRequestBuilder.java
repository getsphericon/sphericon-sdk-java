package com.getsphericon.generated.organizations.item.workspaces.item.memberships.item;

import com.getsphericon.generated.models.OrganizationMembershipResource;
import com.getsphericon.generated.models.ProblemDetails;
import com.getsphericon.generated.models.UpdateOrganizationMembershipInput;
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
 * Builds and executes requests for operations under /organizations/{organizationId}/workspaces/{workspaceId}/memberships/{membershipId}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithMembershipItemRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link WithMembershipItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithMembershipItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/{organizationId}/workspaces/{workspaceId}/memberships/{membershipId}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithMembershipItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithMembershipItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/{organizationId}/workspaces/{workspaceId}/memberships/{membershipId}", rawUrl);
    }
    /**
     * Change a person&apos;s Role in one Workspace between `member` and `admin`. An Owner&apos;s Role is notchanged here (409), nor a Deactivated member&apos;s. Recorded in the Workspace&apos;s Audit log
     * @param body The body of a Role change
     * @return a {@link OrganizationMembershipResource}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public OrganizationMembershipResource patch(@jakarta.annotation.Nonnull final UpdateOrganizationMembershipInput body) {
        return patch(body, null);
    }
    /**
     * Change a person&apos;s Role in one Workspace between `member` and `admin`. An Owner&apos;s Role is notchanged here (409), nor a Deactivated member&apos;s. Recorded in the Workspace&apos;s Audit log
     * @param body The body of a Role change
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link OrganizationMembershipResource}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public OrganizationMembershipResource patch(@jakarta.annotation.Nonnull final UpdateOrganizationMembershipInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PatchRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPatchRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, OrganizationMembershipResource::createFromDiscriminatorValue);
    }
    /**
     * Change a person&apos;s Role in one Workspace between `member` and `admin`. An Owner&apos;s Role is notchanged here (409), nor a Deactivated member&apos;s. Recorded in the Workspace&apos;s Audit log
     * @param body The body of a Role change
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPatchRequestInformation(@jakarta.annotation.Nonnull final UpdateOrganizationMembershipInput body) {
        return toPatchRequestInformation(body, null);
    }
    /**
     * Change a person&apos;s Role in one Workspace between `member` and `admin`. An Owner&apos;s Role is notchanged here (409), nor a Deactivated member&apos;s. Recorded in the Workspace&apos;s Audit log
     * @param body The body of a Role change
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPatchRequestInformation(@jakarta.annotation.Nonnull final UpdateOrganizationMembershipInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PatchRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.PATCH, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PatchRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/merge-patch+json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link WithMembershipItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithMembershipItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new WithMembershipItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PatchRequestConfiguration extends BaseRequestConfiguration {
    }
}
