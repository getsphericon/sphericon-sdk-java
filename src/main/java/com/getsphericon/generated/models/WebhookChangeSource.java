package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * What made the change a delivery tells of: whose request, page or message published the event. An event published later in answer to a change, by a Rule, an Automation or a background job, says `system` and not the source of the change it answers. A User or a staff member is never identified here.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WebhookChangeSource implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link WebhookChangeSource} and sets the default values.
     */
    public WebhookChangeSource() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WebhookChangeSource}
     */
    @jakarta.annotation.Nonnull
    public static WebhookChangeSource createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WebhookChangeSource();
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        Map<String, Object> value = this.backingStore.get("additionalData");
        if(value == null) {
            value = new HashMap<>();
            this.setAdditionalData(value);
        }
        return value;
    }
    /**
     * Gets the apiTokenId property value. The API token of an `api_token` change, by its id: a receiver that writes with the token knows its own changes by it. Null for every other kind
     * @return a {@link EntityId}
     */
    @jakarta.annotation.Nullable
    public EntityId getApiTokenId() {
        return this.backingStore.get("apiTokenId");
    }
    /**
     * Gets the backingStore property value. Stores model information.
     * @return a {@link BackingStore}
     */
    @jakarta.annotation.Nonnull
    public BackingStore getBackingStore() {
        return this.backingStore;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("apiTokenId", (n) -> { this.setApiTokenId(n.getObjectValue(EntityId::createFromDiscriminatorValue)); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the kind property value. The kind, an open enum (ADR 0345): `WebhookChangeSourceKind` lists the kinds known today, and a later release may add one, so a receiver accepts a string it does not know. `contact`: the person themselves, known or not, by a page, a link, a form or a message to a bot. `user`: a User signed in to the app. `api_token`: a request with an API token of the Workspace. `organization_token`: a request with an Organization token. `personal_token`: a request with a Personal token. `agent_connection`: a request through an Agent connection. `staff`: the platform&apos;s own staff. `system`: the app (a Rule, an Automation, a background job), or a provider or another connected service that reported it.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKind() {
        return this.backingStore.get("kind");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("apiTokenId", this.getApiTokenId());
        writer.writeStringValue("kind", this.getKind());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.backingStore.set("additionalData", value);
    }
    /**
     * Sets the apiTokenId property value. The API token of an `api_token` change, by its id: a receiver that writes with the token knows its own changes by it. Null for every other kind
     * @param value Value to set for the apiTokenId property.
     */
    public void setApiTokenId(@jakarta.annotation.Nullable final EntityId value) {
        this.backingStore.set("apiTokenId", value);
    }
    /**
     * Sets the backingStore property value. Stores model information.
     * @param value Value to set for the backingStore property.
     */
    public void setBackingStore(@jakarta.annotation.Nonnull final BackingStore value) {
        Objects.requireNonNull(value);
        this.backingStore = value;
    }
    /**
     * Sets the kind property value. The kind, an open enum (ADR 0345): `WebhookChangeSourceKind` lists the kinds known today, and a later release may add one, so a receiver accepts a string it does not know. `contact`: the person themselves, known or not, by a page, a link, a form or a message to a bot. `user`: a User signed in to the app. `api_token`: a request with an API token of the Workspace. `organization_token`: a request with an Organization token. `personal_token`: a request with a Personal token. `agent_connection`: a request through an Agent connection. `staff`: the platform&apos;s own staff. `system`: the app (a Rule, an Automation, a background job), or a provider or another connected service that reported it.
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("kind", value);
    }
}
