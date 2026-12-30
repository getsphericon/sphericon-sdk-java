package com.getsphericon.generated.events;

import com.getsphericon.generated.events.actions.ActionsRequestBuilder;
import com.getsphericon.generated.events.item.WithEventItemRequestBuilder;
import com.getsphericon.generated.events.properties.PropertiesRequestBuilder;
import com.getsphericon.generated.models.EventPage;
import com.getsphericon.generated.models.ProblemDetails;
import com.getsphericon.generated.models.RecordEventsInput;
import com.getsphericon.generated.models.RecordEventsResult;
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
 * Builds and executes requests for operations under /events
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EventsRequestBuilder extends BaseRequestBuilder {
    /**
     * The actions property
     * @return a {@link ActionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ActionsRequestBuilder actions() {
        return new ActionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The properties property
     * @return a {@link PropertiesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PropertiesRequestBuilder properties() {
        return new PropertiesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the com.getsphericon.generated.events.item collection
     * @param eventId Unique identifier
     * @return a {@link WithEventItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithEventItemRequestBuilder byEventId(@jakarta.annotation.Nonnull final String eventId) {
        Objects.requireNonNull(eventId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("eventId", eventId);
        return new WithEventItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link EventsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public EventsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/events{?action,automationId,broadcastId,contactId,includeMachine,occurredAfter,occurredBefore,page,pageSize}", pathParameters);
    }
    /**
     * Instantiates a new {@link EventsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public EventsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/events{?action,automationId,broadcastId,contactId,includeMachine,occurredAfter,occurredBefore,page,pageSize}", rawUrl);
    }
    /**
     * List the Workspace&apos;s Events, the newest first by `occurredAt` (and by id among those of one moment): a customer&apos;s own and the System events,such as a message opened or a Contact created. A row says what happened, to which Contact andwhen; read the Event for its properties.
     * @return a {@link EventPage}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public EventPage get() {
        return get(null);
    }
    /**
     * List the Workspace&apos;s Events, the newest first by `occurredAt` (and by id among those of one moment): a customer&apos;s own and the System events,such as a message opened or a Contact created. A row says what happened, to which Contact andwhen; read the Event for its properties.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link EventPage}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public EventPage get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, EventPage::createFromDiscriminatorValue);
    }
    /**
     * Record one Event or many, at most 1000. The answer is `200` with a result per Event, inrequest order: a failing Event does not affect the others, and each failed one carries itserror shaped like a problem. A request that is refused as a whole (a body that is not valid,more than 1000 Events) is a `400` problem. With `backfill: true` the Events are history.An Event names its person by `subjectId`, `email` or `phone`. It attaches to the Contact thatholds one of them and changes nothing on it. A live Event of a person the Workspace does notknow creates the Contact with the keys the Event carries; it fails when its only key is an emailaddress at a domain that cannot receive mail or a phone that is no international number. Events with `backfill: true` create noContact: those of an unknown person are recorded without one and are not linked later, so loadthe Contacts first, through `POST /contacts/batch`. Such an Event is `accepted` with the warning`contact_not_found`.A repeat of an accepted order fact (see `clientEventId`) that agrees with it records nothing. Onethat differs is refused, and the `detail` names what differs: a repeated `Order Completed` withanother `occurredAt` is a conflict, not a duplicate. A new `Order Updated` corrects the purchaseamount and the lines of an Order. It does not change its currency, the time of an accepted fact,an accepted refund or a cancellation.By default a Workspace runs one batch with `backfill: true` at a time, of this operation and of`POST /contacts/batch` together. A second one is answered `429` with the code`backfill_in_progress` and `Retry-After`, and nothing of it is recorded: send batches of historyone after another.The time of a request is limited, so the answer may come before every Event is done: an Event leftis `failed` with the code `not_processed`, and the response has `Retry-After`. Send those Eventsagain. A request you gave up on may still have been recorded, so send it again in full, with thesame `clientEventId`s.The Events are written as the HTTP API Data source. A Contact an Event creates is a claimwithout consent: it is not a confirmation of a subscription, and it gets no marketing emailuntil a consent is recorded. Record the consent you collected through `POST /confirmations`, orwith the Contact in `POST /contacts/batch`.
     * @param body Request body for recording events
     * @return a {@link RecordEventsResult}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public RecordEventsResult post(@jakarta.annotation.Nonnull final RecordEventsInput body) {
        return post(body, null);
    }
    /**
     * Record one Event or many, at most 1000. The answer is `200` with a result per Event, inrequest order: a failing Event does not affect the others, and each failed one carries itserror shaped like a problem. A request that is refused as a whole (a body that is not valid,more than 1000 Events) is a `400` problem. With `backfill: true` the Events are history.An Event names its person by `subjectId`, `email` or `phone`. It attaches to the Contact thatholds one of them and changes nothing on it. A live Event of a person the Workspace does notknow creates the Contact with the keys the Event carries; it fails when its only key is an emailaddress at a domain that cannot receive mail or a phone that is no international number. Events with `backfill: true` create noContact: those of an unknown person are recorded without one and are not linked later, so loadthe Contacts first, through `POST /contacts/batch`. Such an Event is `accepted` with the warning`contact_not_found`.A repeat of an accepted order fact (see `clientEventId`) that agrees with it records nothing. Onethat differs is refused, and the `detail` names what differs: a repeated `Order Completed` withanother `occurredAt` is a conflict, not a duplicate. A new `Order Updated` corrects the purchaseamount and the lines of an Order. It does not change its currency, the time of an accepted fact,an accepted refund or a cancellation.By default a Workspace runs one batch with `backfill: true` at a time, of this operation and of`POST /contacts/batch` together. A second one is answered `429` with the code`backfill_in_progress` and `Retry-After`, and nothing of it is recorded: send batches of historyone after another.The time of a request is limited, so the answer may come before every Event is done: an Event leftis `failed` with the code `not_processed`, and the response has `Retry-After`. Send those Eventsagain. A request you gave up on may still have been recorded, so send it again in full, with thesame `clientEventId`s.The Events are written as the HTTP API Data source. A Contact an Event creates is a claimwithout consent: it is not a confirmation of a subscription, and it gets no marketing emailuntil a consent is recorded. Record the consent you collected through `POST /confirmations`, orwith the Contact in `POST /contacts/batch`.
     * @param body Request body for recording events
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RecordEventsResult}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public RecordEventsResult post(@jakarta.annotation.Nonnull final RecordEventsInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, RecordEventsResult::createFromDiscriminatorValue);
    }
    /**
     * List the Workspace&apos;s Events, the newest first by `occurredAt` (and by id among those of one moment): a customer&apos;s own and the System events,such as a message opened or a Contact created. A row says what happened, to which Contact andwhen; read the Event for its properties.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * List the Workspace&apos;s Events, the newest first by `occurredAt` (and by id among those of one moment): a customer&apos;s own and the System events,such as a message opened or a Contact created. A row says what happened, to which Contact andwhen; read the Event for its properties.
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
     * Record one Event or many, at most 1000. The answer is `200` with a result per Event, inrequest order: a failing Event does not affect the others, and each failed one carries itserror shaped like a problem. A request that is refused as a whole (a body that is not valid,more than 1000 Events) is a `400` problem. With `backfill: true` the Events are history.An Event names its person by `subjectId`, `email` or `phone`. It attaches to the Contact thatholds one of them and changes nothing on it. A live Event of a person the Workspace does notknow creates the Contact with the keys the Event carries; it fails when its only key is an emailaddress at a domain that cannot receive mail or a phone that is no international number. Events with `backfill: true` create noContact: those of an unknown person are recorded without one and are not linked later, so loadthe Contacts first, through `POST /contacts/batch`. Such an Event is `accepted` with the warning`contact_not_found`.A repeat of an accepted order fact (see `clientEventId`) that agrees with it records nothing. Onethat differs is refused, and the `detail` names what differs: a repeated `Order Completed` withanother `occurredAt` is a conflict, not a duplicate. A new `Order Updated` corrects the purchaseamount and the lines of an Order. It does not change its currency, the time of an accepted fact,an accepted refund or a cancellation.By default a Workspace runs one batch with `backfill: true` at a time, of this operation and of`POST /contacts/batch` together. A second one is answered `429` with the code`backfill_in_progress` and `Retry-After`, and nothing of it is recorded: send batches of historyone after another.The time of a request is limited, so the answer may come before every Event is done: an Event leftis `failed` with the code `not_processed`, and the response has `Retry-After`. Send those Eventsagain. A request you gave up on may still have been recorded, so send it again in full, with thesame `clientEventId`s.The Events are written as the HTTP API Data source. A Contact an Event creates is a claimwithout consent: it is not a confirmation of a subscription, and it gets no marketing emailuntil a consent is recorded. Record the consent you collected through `POST /confirmations`, orwith the Contact in `POST /contacts/batch`.
     * @param body Request body for recording events
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final RecordEventsInput body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Record one Event or many, at most 1000. The answer is `200` with a result per Event, inrequest order: a failing Event does not affect the others, and each failed one carries itserror shaped like a problem. A request that is refused as a whole (a body that is not valid,more than 1000 Events) is a `400` problem. With `backfill: true` the Events are history.An Event names its person by `subjectId`, `email` or `phone`. It attaches to the Contact thatholds one of them and changes nothing on it. A live Event of a person the Workspace does notknow creates the Contact with the keys the Event carries; it fails when its only key is an emailaddress at a domain that cannot receive mail or a phone that is no international number. Events with `backfill: true` create noContact: those of an unknown person are recorded without one and are not linked later, so loadthe Contacts first, through `POST /contacts/batch`. Such an Event is `accepted` with the warning`contact_not_found`.A repeat of an accepted order fact (see `clientEventId`) that agrees with it records nothing. Onethat differs is refused, and the `detail` names what differs: a repeated `Order Completed` withanother `occurredAt` is a conflict, not a duplicate. A new `Order Updated` corrects the purchaseamount and the lines of an Order. It does not change its currency, the time of an accepted fact,an accepted refund or a cancellation.By default a Workspace runs one batch with `backfill: true` at a time, of this operation and of`POST /contacts/batch` together. A second one is answered `429` with the code`backfill_in_progress` and `Retry-After`, and nothing of it is recorded: send batches of historyone after another.The time of a request is limited, so the answer may come before every Event is done: an Event leftis `failed` with the code `not_processed`, and the response has `Retry-After`. Send those Eventsagain. A request you gave up on may still have been recorded, so send it again in full, with thesame `clientEventId`s.The Events are written as the HTTP API Data source. A Contact an Event creates is a claimwithout consent: it is not a confirmation of a subscription, and it gets no marketing emailuntil a consent is recorded. Record the consent you collected through `POST /confirmations`, orwith the Contact in `POST /contacts/batch`.
     * @param body Request body for recording events
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final RecordEventsInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link EventsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EventsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new EventsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * List the Workspace&apos;s Events, the newest first by `occurredAt` (and by id among those of one moment): a customer&apos;s own and the System events,such as a message opened or a Contact created. A row says what happened, to which Contact andwhen; read the Event for its properties.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * Only the Events of this action
         */
        @jakarta.annotation.Nullable
        public String action;
        /**
         * Only the Events about this Automation: its Enrollments and its messages
         */
        @jakarta.annotation.Nullable
        public String automationId;
        /**
         * Only the Events about a message of this Broadcast
         */
        @jakarta.annotation.Nullable
        public String broadcastId;
        /**
         * Only the Events linked to this Contact
         */
        @jakarta.annotation.Nullable
        public String contactId;
        /**
         * true lists the opens and clicks made by software too; the default leaves them out
         */
        @jakarta.annotation.Nullable
        public Boolean includeMachine;
        /**
         * Only the Events that happened at or after this time (`occurredAt`, not when they were recorded):an Event loaded as history is found at the time it happened. To follow new Events, use Webhookendpoints rather than this filter; history is not delivered to them.
         */
        @jakarta.annotation.Nullable
        public OffsetDateTime occurredAfter;
        /**
         * Only the Events that happened strictly before this time (`occurredAt`, not when they wererecorded): an Event loaded as history is found at the time it happened. To follow new Events, useWebhook endpoints rather than this filter; history is not delivered to them.
         */
        @jakarta.annotation.Nullable
        public OffsetDateTime occurredBefore;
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
            allQueryParams.put("action", action);
            allQueryParams.put("automationId", automationId);
            allQueryParams.put("broadcastId", broadcastId);
            allQueryParams.put("contactId", contactId);
            allQueryParams.put("includeMachine", includeMachine);
            allQueryParams.put("occurredAfter", occurredAfter);
            allQueryParams.put("occurredBefore", occurredBefore);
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
