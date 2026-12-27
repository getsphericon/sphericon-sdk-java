package com.getsphericon.generated.workspaceresults;

import com.getsphericon.generated.models.CreateWorkspaceResultInput;
import com.getsphericon.generated.models.ProblemDetails;
import com.getsphericon.generated.models.WorkspaceResultList;
import com.getsphericon.generated.models.WorkspaceResultResource;
import com.getsphericon.generated.workspaceresults.item.WithResultItemRequestBuilder;
import com.getsphericon.generated.workspaceresults.reorder.ReorderRequestBuilder;
import com.getsphericon.generated.workspaceresults.suggestions.SuggestionsRequestBuilder;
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
 * Builds and executes requests for operations under /workspace-results
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WorkspaceResultsRequestBuilder extends BaseRequestBuilder {
    /**
     * The reorder property
     * @return a {@link ReorderRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReorderRequestBuilder reorder() {
        return new ReorderRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The suggestions property
     * @return a {@link SuggestionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SuggestionsRequestBuilder suggestions() {
        return new SuggestionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the com.getsphericon.generated.workspaceResults.item collection
     * @param resultId Unique identifier
     * @return a {@link WithResultItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithResultItemRequestBuilder byResultId(@jakarta.annotation.Nonnull final String resultId) {
        Objects.requireNonNull(resultId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("resultId", resultId);
        return new WithResultItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link WorkspaceResultsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WorkspaceResultsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/workspace-results", pathParameters);
    }
    /**
     * Instantiates a new {@link WorkspaceResultsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WorkspaceResultsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/workspace-results", rawUrl);
    }
    /**
     * List the Workspace&apos;s Results list: every Result, in its order, in one answer
     * @return a {@link WorkspaceResultList}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public WorkspaceResultList get() {
        return get(null);
    }
    /**
     * List the Workspace&apos;s Results list: every Result, in its order, in one answer
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link WorkspaceResultList}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public WorkspaceResultList get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, WorkspaceResultList::createFromDiscriminatorValue);
    }
    /**
     * Add a Result to the end of the Results list. Past Events are counted in the background: figures are partial while `counting` is not null. Refused with 409 when the list already holds 20 Results (`invalid_state`) or one of the name, and with 400 when the matcher cannot be a Result&apos;s
     * @param body Request body for adding a Result, which goes after the others
     * @return a {@link WorkspaceResultResource}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public WorkspaceResultResource post(@jakarta.annotation.Nonnull final CreateWorkspaceResultInput body) {
        return post(body, null);
    }
    /**
     * Add a Result to the end of the Results list. Past Events are counted in the background: figures are partial while `counting` is not null. Refused with 409 when the list already holds 20 Results (`invalid_state`) or one of the name, and with 400 when the matcher cannot be a Result&apos;s
     * @param body Request body for adding a Result, which goes after the others
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link WorkspaceResultResource}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public WorkspaceResultResource post(@jakarta.annotation.Nonnull final CreateWorkspaceResultInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, WorkspaceResultResource::createFromDiscriminatorValue);
    }
    /**
     * List the Workspace&apos;s Results list: every Result, in its order, in one answer
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * List the Workspace&apos;s Results list: every Result, in its order, in one answer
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
     * Add a Result to the end of the Results list. Past Events are counted in the background: figures are partial while `counting` is not null. Refused with 409 when the list already holds 20 Results (`invalid_state`) or one of the name, and with 400 when the matcher cannot be a Result&apos;s
     * @param body Request body for adding a Result, which goes after the others
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateWorkspaceResultInput body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Add a Result to the end of the Results list. Past Events are counted in the background: figures are partial while `counting` is not null. Refused with 409 when the list already holds 20 Results (`invalid_state`) or one of the name, and with 400 when the matcher cannot be a Result&apos;s
     * @param body Request body for adding a Result, which goes after the others
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateWorkspaceResultInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link WorkspaceResultsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WorkspaceResultsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new WorkspaceResultsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
