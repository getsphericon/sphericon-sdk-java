package com.getsphericon.generated.connections.item.warehousefeed.turnon;

import com.getsphericon.generated.models.ProblemDetails;
import com.getsphericon.generated.models.TurnOnWarehouseFeedInput;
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
 * Builds and executes requests for operations under /connections/{connectionId}/warehouse-feed/turn-on
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TurnOnRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link TurnOnRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TurnOnRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/connections/{connectionId}/warehouse-feed/turn-on", pathParameters);
    }
    /**
     * Instantiates a new {@link TurnOnRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TurnOnRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/connections/{connectionId}/warehouse-feed/turn-on", rawUrl);
    }
    /**
     * Turn the Warehouse feed on and answer at once; poll the feed for its progress. The whole history goes first. The database is checked before: one that holds a table of the same name the feed did not make is refused with `409` and left as it is. A feed that was turned off loads everything once more into its own tables, without what was deleted here meanwhile. After about a month that is no longer known, and it starts over in new ones, which needs room for a second copy.
     * @param body The request body
     * @return a {@link WarehouseFeed}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public WarehouseFeed post(@jakarta.annotation.Nonnull final TurnOnWarehouseFeedInput body) {
        return post(body, null);
    }
    /**
     * Turn the Warehouse feed on and answer at once; poll the feed for its progress. The whole history goes first. The database is checked before: one that holds a table of the same name the feed did not make is refused with `409` and left as it is. A feed that was turned off loads everything once more into its own tables, without what was deleted here meanwhile. After about a month that is no longer known, and it starts over in new ones, which needs room for a second copy.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link WarehouseFeed}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public WarehouseFeed post(@jakarta.annotation.Nonnull final TurnOnWarehouseFeedInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, WarehouseFeed::createFromDiscriminatorValue);
    }
    /**
     * Turn the Warehouse feed on and answer at once; poll the feed for its progress. The whole history goes first. The database is checked before: one that holds a table of the same name the feed did not make is refused with `409` and left as it is. A feed that was turned off loads everything once more into its own tables, without what was deleted here meanwhile. After about a month that is no longer known, and it starts over in new ones, which needs room for a second copy.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TurnOnWarehouseFeedInput body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Turn the Warehouse feed on and answer at once; poll the feed for its progress. The whole history goes first. The database is checked before: one that holds a table of the same name the feed did not make is refused with `409` and left as it is. A feed that was turned off loads everything once more into its own tables, without what was deleted here meanwhile. After about a month that is no longer known, and it starts over in new ones, which needs room for a second copy.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TurnOnWarehouseFeedInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link TurnOnRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TurnOnRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new TurnOnRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
