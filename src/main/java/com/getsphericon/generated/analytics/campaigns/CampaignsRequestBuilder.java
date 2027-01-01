package com.getsphericon.generated.analytics.campaigns;

import com.getsphericon.generated.models.CampaignReport;
import com.getsphericon.generated.models.ProblemDetails;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import java.time.LocalDate;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /analytics/campaigns
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CampaignsRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link CampaignsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CampaignsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/analytics/campaigns{?from,page,pageSize,to}", pathParameters);
    }
    /**
     * Instantiates a new {@link CampaignsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CampaignsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/analytics/campaigns{?from,page,pageSize,to}", rawUrl);
    }
    /**
     * Read what each campaign cost and brought over a period, the last 30 days without dates. An Orderbelongs to the last source before it that is not direct, within the Ad window. This is another rulethan that of `attributedRevenue`, the credit of messages: an Order may stand in both, so never addthe two up. Never add up amounts of two currencies.
     * @return a {@link CampaignReport}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public CampaignReport get() {
        return get(null);
    }
    /**
     * Read what each campaign cost and brought over a period, the last 30 days without dates. An Orderbelongs to the last source before it that is not direct, within the Ad window. This is another rulethan that of `attributedRevenue`, the credit of messages: an Order may stand in both, so never addthe two up. Never add up amounts of two currencies.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CampaignReport}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public CampaignReport get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, CampaignReport::createFromDiscriminatorValue);
    }
    /**
     * Read what each campaign cost and brought over a period, the last 30 days without dates. An Orderbelongs to the last source before it that is not direct, within the Ad window. This is another rulethan that of `attributedRevenue`, the credit of messages: an Order may stand in both, so never addthe two up. Never add up amounts of two currencies.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Read what each campaign cost and brought over a period, the last 30 days without dates. An Orderbelongs to the last source before it that is not direct, within the Ad window. This is another rulethan that of `attributedRevenue`, the credit of messages: an Order may stand in both, so never addthe two up. Never add up amounts of two currencies.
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
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link CampaignsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CampaignsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new CampaignsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Read what each campaign cost and brought over a period, the last 30 days without dates. An Orderbelongs to the last source before it that is not direct, within the Ad window. This is another rulethan that of `attributedRevenue`, the credit of messages: an Order may stand in both, so never addthe two up. Never add up amounts of two currencies.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * The first Report day, a date in the Workspace time zone. Without it, the 30 days that end on `to`.
         */
        @jakarta.annotation.Nullable
        public LocalDate from;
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
         * The last Report day, included, at most 366 days from `from`. Not after today, and today without it.
         */
        @jakarta.annotation.Nullable
        public LocalDate to;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("from", from);
            allQueryParams.put("page", page);
            allQueryParams.put("pageSize", pageSize);
            allQueryParams.put("to", to);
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
}
