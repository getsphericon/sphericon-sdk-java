package com.getsphericon.generated.contacts.batch;

import com.getsphericon.generated.models.ProblemDetails;
import com.getsphericon.generated.models.UpsertContactsInput;
import com.getsphericon.generated.models.UpsertContactsResult;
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
 * Builds and executes requests for operations under /contacts/batch
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BatchRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link BatchRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BatchRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/contacts/batch", pathParameters);
    }
    /**
     * Instantiates a new {@link BatchRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BatchRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/contacts/batch", rawUrl);
    }
    /**
     * Upsert up to 1000 contacts by alias keys; a failing item does not affect the others. An itemthat brings an email address new to the workspace fails when the address&apos;s domain cannotreceive mail: it does not exist, has no mail exchanger or publishes a null MX. A domain DNSdoes not answer for is accepted. With `backfill: true` the contacts are brought as history andstart nothing.By default a Workspace runs one batch with `backfill: true` at a time, of this operation and of`POST /events` together. A second one is answered `429` with the code `backfill_in_progress` and`Retry-After`, and nothing of it is written: send batches of history one after another.The time of a request is limited, so a batch may answer before every item is done: an item leftis `failed` with the code `not_processed`, and the response has `Retry-After`. Send those itemsagain. A batch you gave up on may still have been written, so send it again in full: an upsertfinds what it wrote by its alias keys.The Contacts are written as the HTTP API Data source. Creating a Contact is not a confirmationof a subscription. Send the consent you collected with the item, in `emailConsent` and`smsConsent`, or record it through `POST /confirmations`.
     * @param body Request body for upserting contacts in batch
     * @return a {@link UpsertContactsResult}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public UpsertContactsResult post(@jakarta.annotation.Nonnull final UpsertContactsInput body) {
        return post(body, null);
    }
    /**
     * Upsert up to 1000 contacts by alias keys; a failing item does not affect the others. An itemthat brings an email address new to the workspace fails when the address&apos;s domain cannotreceive mail: it does not exist, has no mail exchanger or publishes a null MX. A domain DNSdoes not answer for is accepted. With `backfill: true` the contacts are brought as history andstart nothing.By default a Workspace runs one batch with `backfill: true` at a time, of this operation and of`POST /events` together. A second one is answered `429` with the code `backfill_in_progress` and`Retry-After`, and nothing of it is written: send batches of history one after another.The time of a request is limited, so a batch may answer before every item is done: an item leftis `failed` with the code `not_processed`, and the response has `Retry-After`. Send those itemsagain. A batch you gave up on may still have been written, so send it again in full: an upsertfinds what it wrote by its alias keys.The Contacts are written as the HTTP API Data source. Creating a Contact is not a confirmationof a subscription. Send the consent you collected with the item, in `emailConsent` and`smsConsent`, or record it through `POST /confirmations`.
     * @param body Request body for upserting contacts in batch
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link UpsertContactsResult}
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public UpsertContactsResult post(@jakarta.annotation.Nonnull final UpsertContactsInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("XXX", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, UpsertContactsResult::createFromDiscriminatorValue);
    }
    /**
     * Upsert up to 1000 contacts by alias keys; a failing item does not affect the others. An itemthat brings an email address new to the workspace fails when the address&apos;s domain cannotreceive mail: it does not exist, has no mail exchanger or publishes a null MX. A domain DNSdoes not answer for is accepted. With `backfill: true` the contacts are brought as history andstart nothing.By default a Workspace runs one batch with `backfill: true` at a time, of this operation and of`POST /events` together. A second one is answered `429` with the code `backfill_in_progress` and`Retry-After`, and nothing of it is written: send batches of history one after another.The time of a request is limited, so a batch may answer before every item is done: an item leftis `failed` with the code `not_processed`, and the response has `Retry-After`. Send those itemsagain. A batch you gave up on may still have been written, so send it again in full: an upsertfinds what it wrote by its alias keys.The Contacts are written as the HTTP API Data source. Creating a Contact is not a confirmationof a subscription. Send the consent you collected with the item, in `emailConsent` and`smsConsent`, or record it through `POST /confirmations`.
     * @param body Request body for upserting contacts in batch
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final UpsertContactsInput body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Upsert up to 1000 contacts by alias keys; a failing item does not affect the others. An itemthat brings an email address new to the workspace fails when the address&apos;s domain cannotreceive mail: it does not exist, has no mail exchanger or publishes a null MX. A domain DNSdoes not answer for is accepted. With `backfill: true` the contacts are brought as history andstart nothing.By default a Workspace runs one batch with `backfill: true` at a time, of this operation and of`POST /events` together. A second one is answered `429` with the code `backfill_in_progress` and`Retry-After`, and nothing of it is written: send batches of history one after another.The time of a request is limited, so a batch may answer before every item is done: an item leftis `failed` with the code `not_processed`, and the response has `Retry-After`. Send those itemsagain. A batch you gave up on may still have been written, so send it again in full: an upsertfinds what it wrote by its alias keys.The Contacts are written as the HTTP API Data source. Creating a Contact is not a confirmationof a subscription. Send the consent you collected with the item, in `emailConsent` and`smsConsent`, or record it through `POST /confirmations`.
     * @param body Request body for upserting contacts in batch
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final UpsertContactsInput body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
