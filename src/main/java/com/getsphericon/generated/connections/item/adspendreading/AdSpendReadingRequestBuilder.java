package com.getsphericon.generated.connections.item.adspendreading;

import com.getsphericon.generated.connections.item.adspendreading.read.ReadRequestBuilder;
import com.getsphericon.generated.connections.item.adspendreading.settleoverlap.SettleOverlapRequestBuilder;
import com.getsphericon.generated.connections.item.adspendreading.syncruns.SyncRunsRequestBuilder;
import com.getsphericon.generated.connections.item.adspendreading.turnoff.TurnOffRequestBuilder;
import com.getsphericon.generated.connections.item.adspendreading.turnon.TurnOnRequestBuilder;
import com.getsphericon.generated.models.AdSpendReading;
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
 * Builds and executes requests for operations under /connections/{connectionId}/ad-spend-reading
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AdSpendReadingRequestBuilder extends BaseRequestBuilder {
    /**
     * The read property
     * @return a {@link ReadRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReadRequestBuilder read() {
        return new ReadRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The settleOverlap property
     * @return a {@link SettleOverlapRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SettleOverlapRequestBuilder settleOverlap() {
        return new SettleOverlapRequestBuilder(pathParameters, requestAdapter);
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
     * Instantiates a new {@link AdSpendReadingRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AdSpendReadingRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/connections/{connectionId}/ad-spend-reading", pathParameters);
    }
    /**
     * Instantiates a new {@link AdSpendReadingRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AdSpendReadingRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/connections/{connectionId}/ad-spend-reading", rawUrl);
    }
    /**
     * Read whether and how the Connection&apos;s ad spend is read.
     * @return a {@link AdSpendReading}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public AdSpendReading get() {
        return get(null);
    }
    /**
     * Read whether and how the Connection&apos;s ad spend is read.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link AdSpendReading}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public AdSpendReading get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, AdSpendReading::createFromDiscriminatorValue);
    }
    /**
     * Read whether and how the Connection&apos;s ad spend is read.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Read whether and how the Connection&apos;s ad spend is read.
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
     * @return a {@link AdSpendReadingRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AdSpendReadingRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new AdSpendReadingRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
    }
}
