package com.getsphericon.generated.analytics;

import com.getsphericon.generated.analytics.adlinks.AdLinksRequestBuilder;
import com.getsphericon.generated.analytics.campaigns.CampaignsRequestBuilder;
import com.getsphericon.generated.analytics.overview.OverviewRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /analytics
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AnalyticsRequestBuilder extends BaseRequestBuilder {
    /**
     * The adLinks property
     * @return a {@link AdLinksRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AdLinksRequestBuilder adLinks() {
        return new AdLinksRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The campaigns property
     * @return a {@link CampaignsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CampaignsRequestBuilder campaigns() {
        return new CampaignsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The overview property
     * @return a {@link OverviewRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OverviewRequestBuilder overview() {
        return new OverviewRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link AnalyticsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AnalyticsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/analytics", pathParameters);
    }
    /**
     * Instantiates a new {@link AnalyticsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AnalyticsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/analytics", rawUrl);
    }
}
