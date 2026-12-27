package com.getsphericon.generated.messages;

import com.getsphericon.generated.messages.item.WithMessageItemRequestBuilder;
import com.getsphericon.generated.models.MessageDeliveryState;
import com.getsphericon.generated.models.MessageKind;
import com.getsphericon.generated.models.MessagePage;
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
import java.time.OffsetDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /messages
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MessagesRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the com.getsphericon.generated.messages.item collection
     * @param messageId Unique identifier
     * @return a {@link WithMessageItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithMessageItemRequestBuilder byMessageId(@jakarta.annotation.Nonnull final String messageId) {
        Objects.requireNonNull(messageId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("messageId", messageId);
        return new WithMessageItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link MessagesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MessagesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/messages{?automationId,broadcastId,createdAfter,createdBefore,deliveryState,kind,page,pageSize}", pathParameters);
    }
    /**
     * Instantiates a new {@link MessagesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MessagesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/messages{?automationId,broadcastId,createdAfter,createdBefore,deliveryState,kind,page,pageSize}", rawUrl);
    }
    /**
     * List the Workspace&apos;s messages of every kind and Channel, newest first: what was sent, and what wasskipped or failed and why. No filter takes an address: find the Contact with`POST /contacts/lookups`, then list its messages.
     * @return a {@link MessagePage}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public MessagePage get() {
        return get(null);
    }
    /**
     * List the Workspace&apos;s messages of every kind and Channel, newest first: what was sent, and what wasskipped or failed and why. No filter takes an address: find the Contact with`POST /contacts/lookups`, then list its messages.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link MessagePage}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public MessagePage get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, MessagePage::createFromDiscriminatorValue);
    }
    /**
     * List the Workspace&apos;s messages of every kind and Channel, newest first: what was sent, and what wasskipped or failed and why. No filter takes an address: find the Contact with`POST /contacts/lookups`, then list its messages.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * List the Workspace&apos;s messages of every kind and Channel, newest first: what was sent, and what wasskipped or failed and why. No filter takes an address: find the Contact with`POST /contacts/lookups`, then list its messages.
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
     * @return a {@link MessagesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MessagesRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new MessagesRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * List the Workspace&apos;s messages of every kind and Channel, newest first: what was sent, and what wasskipped or failed and why. No filter takes an address: find the Contact with`POST /contacts/lookups`, then list its messages.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * Only the messages of this Automation
         */
        @jakarta.annotation.Nullable
        public String automationId;
        /**
         * Only the messages of this Broadcast
         */
        @jakarta.annotation.Nullable
        public String broadcastId;
        /**
         * Only the messages whose send was decided at or after this time (`createdAt`)
         */
        @jakarta.annotation.Nullable
        public OffsetDateTime createdAfter;
        /**
         * Only the messages whose send was decided strictly before this time (`createdAt`)
         */
        @jakarta.annotation.Nullable
        public OffsetDateTime createdBefore;
        /**
         * Only the messages in this delivery state now
         */
        @jakarta.annotation.Nullable
        public MessageDeliveryState deliveryState;
        /**
         * Only the messages this asked for
         */
        @jakarta.annotation.Nullable
        public MessageKind kind;
        /**
         * The number of the page, from 1: 1 when absent. A page past the last one is empty
         */
        @jakarta.annotation.Nullable
        public Integer page;
        /**
         * Most items on the page: 25 when absent, at most 100; a larger size is refused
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
            allQueryParams.put("deliveryState", deliveryState);
            allQueryParams.put("kind", kind);
            allQueryParams.put("automationId", automationId);
            allQueryParams.put("broadcastId", broadcastId);
            allQueryParams.put("createdAfter", createdAfter);
            allQueryParams.put("createdBefore", createdBefore);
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
}
