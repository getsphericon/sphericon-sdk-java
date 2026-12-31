package com.getsphericon.generated.telegrambroadcasts.item.pickwinner;

import com.getsphericon.generated.models.BroadcastSummary;
import com.getsphericon.generated.models.PickBroadcastWinnerInput;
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
 * Builds and executes requests for operations under /telegram-broadcasts/{broadcastId}/pick-winner
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PickWinnerRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link PickWinnerRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PickWinnerRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/telegram-broadcasts/{broadcastId}/pick-winner", pathParameters);
    }
    /**
     * Instantiates a new {@link PickWinnerRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PickWinnerRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/telegram-broadcasts/{broadcastId}/pick-winner", rawUrl);
    }
    /**
     * Pick a Split test&apos;s Winner once it is sending; the rest gets its content. Final.
     * @param body The Variant picked as the Winner of a Split test
     * @return a {@link BroadcastSummary}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public BroadcastSummary post(@jakarta.annotation.Nonnull final PickBroadcastWinnerInput body) {
        return post(body, null);
    }
    /**
     * Pick a Split test&apos;s Winner once it is sending; the rest gets its content. Final.
     * @param body The Variant picked as the Winner of a Split test
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link BroadcastSummary}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public BroadcastSummary post(@jakarta.annotation.Nonnull final PickBroadcastWinnerInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, BroadcastSummary::createFromDiscriminatorValue);
    }
    /**
     * Pick a Split test&apos;s Winner once it is sending; the rest gets its content. Final.
     * @param body The Variant picked as the Winner of a Split test
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final PickBroadcastWinnerInput body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Pick a Split test&apos;s Winner once it is sending; the rest gets its content. Final.
     * @param body The Variant picked as the Winner of a Split test
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final PickBroadcastWinnerInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link PickWinnerRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PickWinnerRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new PickWinnerRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
