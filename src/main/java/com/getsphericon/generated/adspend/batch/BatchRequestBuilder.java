package com.getsphericon.generated.adspend.batch;

import com.getsphericon.generated.models.ProblemDetails;
import com.getsphericon.generated.models.UpsertAdSpendInput;
import com.getsphericon.generated.models.UpsertAdSpendResult;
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
 * Builds and executes requests for operations under /ad-spend/batch
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BatchRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link BatchRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BatchRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/ad-spend/batch", pathParameters);
    }
    /**
     * Instantiates a new {@link BatchRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BatchRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/ad-spend/batch", rawUrl);
    }
    /**
     * Keep what advertising campaigns spent, up to 1000 rows of a campaign and a day. A row you sendagain replaces the one before, so send the last days again whenever the platform corrects them. Aday the platform no longer reports is sent as a row that spent `0`. A Connection that reads the samecampaigns and days deletes your rows when a member chose so, and else both are added up.A row that breaks this schema, such as negative `clicks` or a too long `campaignId`, refuses thewhole request. A row refused for another reason does not stop the others. Two rows of one request for the same account,campaign and day are both refused: add up what they spent first.
     * @param body Request body for keeping ad spend in batch
     * @return a {@link UpsertAdSpendResult}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public UpsertAdSpendResult post(@jakarta.annotation.Nonnull final UpsertAdSpendInput body) {
        return post(body, null);
    }
    /**
     * Keep what advertising campaigns spent, up to 1000 rows of a campaign and a day. A row you sendagain replaces the one before, so send the last days again whenever the platform corrects them. Aday the platform no longer reports is sent as a row that spent `0`. A Connection that reads the samecampaigns and days deletes your rows when a member chose so, and else both are added up.A row that breaks this schema, such as negative `clicks` or a too long `campaignId`, refuses thewhole request. A row refused for another reason does not stop the others. Two rows of one request for the same account,campaign and day are both refused: add up what they spent first.
     * @param body Request body for keeping ad spend in batch
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link UpsertAdSpendResult}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public UpsertAdSpendResult post(@jakarta.annotation.Nonnull final UpsertAdSpendInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, UpsertAdSpendResult::createFromDiscriminatorValue);
    }
    /**
     * Keep what advertising campaigns spent, up to 1000 rows of a campaign and a day. A row you sendagain replaces the one before, so send the last days again whenever the platform corrects them. Aday the platform no longer reports is sent as a row that spent `0`. A Connection that reads the samecampaigns and days deletes your rows when a member chose so, and else both are added up.A row that breaks this schema, such as negative `clicks` or a too long `campaignId`, refuses thewhole request. A row refused for another reason does not stop the others. Two rows of one request for the same account,campaign and day are both refused: add up what they spent first.
     * @param body Request body for keeping ad spend in batch
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final UpsertAdSpendInput body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Keep what advertising campaigns spent, up to 1000 rows of a campaign and a day. A row you sendagain replaces the one before, so send the last days again whenever the platform corrects them. Aday the platform no longer reports is sent as a row that spent `0`. A Connection that reads the samecampaigns and days deletes your rows when a member chose so, and else both are added up.A row that breaks this schema, such as negative `clicks` or a too long `campaignId`, refuses thewhole request. A row refused for another reason does not stop the others. Two rows of one request for the same account,campaign and day are both refused: add up what they spent first.
     * @param body Request body for keeping ad spend in batch
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final UpsertAdSpendInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link BatchRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BatchRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new BatchRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
