package com.getsphericon.generated.organizations.item.workspaces.item.memberships;

import com.getsphericon.generated.organizations.item.workspaces.item.memberships.item.WithMembershipItemRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /organizations/{organizationId}/workspaces/{workspaceId}/memberships
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MembershipsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the com.getsphericon.generated.organizations.item.workspaces.item.memberships.item collection
     * @param membershipId The id of the Membership
     * @return a {@link WithMembershipItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithMembershipItemRequestBuilder byMembershipId(@jakarta.annotation.Nonnull final String membershipId) {
        Objects.requireNonNull(membershipId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("membershipId", membershipId);
        return new WithMembershipItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link MembershipsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MembershipsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/{organizationId}/workspaces/{workspaceId}/memberships", pathParameters);
    }
    /**
     * Instantiates a new {@link MembershipsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MembershipsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/{organizationId}/workspaces/{workspaceId}/memberships", rawUrl);
    }
}
