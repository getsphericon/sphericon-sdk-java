package com.getsphericon.generated.organizations.item;

import com.getsphericon.generated.organizations.item.invitations.InvitationsRequestBuilder;
import com.getsphericon.generated.organizations.item.people.PeopleRequestBuilder;
import com.getsphericon.generated.organizations.item.workspaces.WorkspacesRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /organizations/{organizationId}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithOrganizationItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The invitations property
     * @return a {@link InvitationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InvitationsRequestBuilder invitations() {
        return new InvitationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The people property
     * @return a {@link PeopleRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PeopleRequestBuilder people() {
        return new PeopleRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The workspaces property
     * @return a {@link WorkspacesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WorkspacesRequestBuilder workspaces() {
        return new WorkspacesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithOrganizationItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithOrganizationItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/{organizationId}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithOrganizationItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithOrganizationItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/{organizationId}", rawUrl);
    }
}
