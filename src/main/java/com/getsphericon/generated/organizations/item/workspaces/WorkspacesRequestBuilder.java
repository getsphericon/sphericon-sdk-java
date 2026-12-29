package com.getsphericon.generated.organizations.item.workspaces;

import com.getsphericon.generated.models.CreatedOrganizationWorkspace;
import com.getsphericon.generated.models.CreateOrganizationWorkspaceInput;
import com.getsphericon.generated.models.OrganizationWorkspacePage;
import com.getsphericon.generated.models.ProblemDetails;
import com.getsphericon.generated.organizations.item.workspaces.item.WithWorkspaceItemRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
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
 * Builds and executes requests for operations under /organizations/{organizationId}/workspaces
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WorkspacesRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the com.getsphericon.generated.organizations.item.workspaces.item collection
     * @param workspaceId The id of the Workspace
     * @return a {@link WithWorkspaceItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithWorkspaceItemRequestBuilder byWorkspaceId(@jakarta.annotation.Nonnull final String workspaceId) {
        Objects.requireNonNull(workspaceId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("workspaceId", workspaceId);
        return new WithWorkspaceItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link WorkspacesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WorkspacesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/{organizationId}/workspaces{?page,pageSize}", pathParameters);
    }
    /**
     * Instantiates a new {@link WorkspacesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WorkspacesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/{organizationId}/workspaces{?page,pageSize}", rawUrl);
    }
    /**
     * List the Organization&apos;s Workspaces that are not yet erased, ascending by id, a page at a time
     * @return a {@link OrganizationWorkspacePage}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public OrganizationWorkspacePage get() {
        return get(null);
    }
    /**
     * List the Organization&apos;s Workspaces that are not yet erased, ascending by id, a page at a time
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link OrganizationWorkspacePage}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public OrganizationWorkspacePage get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, OrganizationWorkspacePage::createFromDiscriminatorValue);
    }
    /**
     * Create a Workspace in the Organization, by the rules of the console. It needs an Owner, who isan Organization Owner. It may answer with one API token of the new Workspace. A token&apos;s secret isanswered once: when the answer of a request with an `Idempotency-Key` was lost on the server, arepeat answers the Workspace that request made, with a null`apiToken`
     * @param body A Workspace to create in the Organization
     * @return a {@link CreatedOrganizationWorkspace}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public CreatedOrganizationWorkspace post(@jakarta.annotation.Nonnull final CreateOrganizationWorkspaceInput body) {
        return post(body, null);
    }
    /**
     * Create a Workspace in the Organization, by the rules of the console. It needs an Owner, who isan Organization Owner. It may answer with one API token of the new Workspace. A token&apos;s secret isanswered once: when the answer of a request with an `Idempotency-Key` was lost on the server, arepeat answers the Workspace that request made, with a null`apiToken`
     * @param body A Workspace to create in the Organization
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CreatedOrganizationWorkspace}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public CreatedOrganizationWorkspace post(@jakarta.annotation.Nonnull final CreateOrganizationWorkspaceInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, CreatedOrganizationWorkspace::createFromDiscriminatorValue);
    }
    /**
     * List the Organization&apos;s Workspaces that are not yet erased, ascending by id, a page at a time
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * List the Organization&apos;s Workspaces that are not yet erased, ascending by id, a page at a time
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.GET, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, GetRequestConfiguration::new, x -> x.queryParameters);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Create a Workspace in the Organization, by the rules of the console. It needs an Owner, who isan Organization Owner. It may answer with one API token of the new Workspace. A token&apos;s secret isanswered once: when the answer of a request with an `Idempotency-Key` was lost on the server, arepeat answers the Workspace that request made, with a null`apiToken`
     * @param body A Workspace to create in the Organization
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateOrganizationWorkspaceInput body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Create a Workspace in the Organization, by the rules of the console. It needs an Owner, who isan Organization Owner. It may answer with one API token of the new Workspace. A token&apos;s secret isanswered once: when the answer of a request with an `Idempotency-Key` was lost on the server, arepeat answers the Workspace that request made, with a null`apiToken`
     * @param body A Workspace to create in the Organization
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateOrganizationWorkspaceInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link WorkspacesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WorkspacesRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new WorkspacesRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * List the Organization&apos;s Workspaces that are not yet erased, ascending by id, a page at a time
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * From 1; a page past the last one is empty
         */
        @jakarta.annotation.Nullable
        public Integer page;
        /**
         * Most items on the page
         */
        @jakarta.annotation.Nullable
        public Integer pageSize;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("page", page);
            allQueryParams.put("pageSize", pageSize);
            return allQueryParams;
        }
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
        /**
         * Request query parameters
         */
        @jakarta.annotation.Nullable
        public GetQueryParameters queryParameters = new GetQueryParameters();
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
