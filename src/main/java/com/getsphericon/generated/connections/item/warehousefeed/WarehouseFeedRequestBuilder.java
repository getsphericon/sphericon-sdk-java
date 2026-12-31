package com.getsphericon.generated.connections.item.warehousefeed;

import com.getsphericon.generated.connections.item.warehousefeed.load.LoadRequestBuilder;
import com.getsphericon.generated.connections.item.warehousefeed.pause.PauseRequestBuilder;
import com.getsphericon.generated.connections.item.warehousefeed.resume.ResumeRequestBuilder;
import com.getsphericon.generated.connections.item.warehousefeed.startover.StartOverRequestBuilder;
import com.getsphericon.generated.connections.item.warehousefeed.syncruns.SyncRunsRequestBuilder;
import com.getsphericon.generated.connections.item.warehousefeed.turnoff.TurnOffRequestBuilder;
import com.getsphericon.generated.connections.item.warehousefeed.turnon.TurnOnRequestBuilder;
import com.getsphericon.generated.models.ProblemDetails;
import com.getsphericon.generated.models.UpdateWarehouseFeedInput;
import com.getsphericon.generated.models.WarehouseFeed;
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
 * Builds and executes requests for operations under /connections/{connectionId}/warehouse-feed
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WarehouseFeedRequestBuilder extends BaseRequestBuilder {
    /**
     * The load property
     * @return a {@link LoadRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LoadRequestBuilder load() {
        return new LoadRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The pause property
     * @return a {@link PauseRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PauseRequestBuilder pause() {
        return new PauseRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The resume property
     * @return a {@link ResumeRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ResumeRequestBuilder resume() {
        return new ResumeRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The startOver property
     * @return a {@link StartOverRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public StartOverRequestBuilder startOver() {
        return new StartOverRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The syncRuns property
     * @return a {@link SyncRunsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SyncRunsRequestBuilder syncRuns() {
        return new SyncRunsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The turnOff property
     * @return a {@link TurnOffRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TurnOffRequestBuilder turnOff() {
        return new TurnOffRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The turnOn property
     * @return a {@link TurnOnRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TurnOnRequestBuilder turnOn() {
        return new TurnOnRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WarehouseFeedRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WarehouseFeedRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/connections/{connectionId}/warehouse-feed", pathParameters);
    }
    /**
     * Instantiates a new {@link WarehouseFeedRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WarehouseFeedRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/connections/{connectionId}/warehouse-feed", rawUrl);
    }
    /**
     * Read the state of the Connection&apos;s Warehouse feed.
     * @return a {@link WarehouseFeed}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public WarehouseFeed get() {
        return get(null);
    }
    /**
     * Read the state of the Connection&apos;s Warehouse feed.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link WarehouseFeed}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public WarehouseFeed get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, WarehouseFeed::createFromDiscriminatorValue);
    }
    /**
     * Change how often the tables are loaded.
     * @param body The request body
     * @return a {@link WarehouseFeed}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public WarehouseFeed patch(@jakarta.annotation.Nonnull final UpdateWarehouseFeedInput body) {
        return patch(body, null);
    }
    /**
     * Change how often the tables are loaded.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link WarehouseFeed}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public WarehouseFeed patch(@jakarta.annotation.Nonnull final UpdateWarehouseFeedInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PatchRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPatchRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, WarehouseFeed::createFromDiscriminatorValue);
    }
    /**
     * Read the state of the Connection&apos;s Warehouse feed.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Read the state of the Connection&apos;s Warehouse feed.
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
     * Change how often the tables are loaded.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPatchRequestInformation(@jakarta.annotation.Nonnull final UpdateWarehouseFeedInput body) {
        return toPatchRequestInformation(body, null);
    }
    /**
     * Change how often the tables are loaded.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPatchRequestInformation(@jakarta.annotation.Nonnull final UpdateWarehouseFeedInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PatchRequestConfiguration> requestConfiguration) {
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
     * @return a {@link WarehouseFeedRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WarehouseFeedRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new WarehouseFeedRequestBuilder(rawUrl, requestAdapter);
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
    public class PatchRequestConfiguration extends BaseRequestConfiguration {
    }
}
