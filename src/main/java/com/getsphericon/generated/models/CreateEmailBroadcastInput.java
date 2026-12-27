package com.getsphericon.generated.models;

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
 * Request body for creating an email broadcast: an omitted field takes its default
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CreateEmailBroadcastInput implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link CreateEmailBroadcastInput} and sets the default values.
     */
    public CreateEmailBroadcastInput() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreateEmailBroadcastInput}
     */
    @jakarta.annotation.Nonnull
    public static CreateEmailBroadcastInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreateEmailBroadcastInput();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("fromEmail", (n) -> { this.setFromEmail(n.getObjectValue(EmailAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("integrationId", (n) -> { this.setIntegrationId(n.getObjectValue(EntityId::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("segmentId", (n) -> { this.setSegmentId(n.getStringValue()); });
        deserializerMap.put("topicId", (n) -> { this.setTopicId(n.getObjectValue(EntityId::createFromDiscriminatorValue)); });
        deserializerMap.put("variants", (n) -> { this.setVariants(n.getCollectionOfObjectValues(EmailBroadcastVariantInput::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the fromEmail property value. Sender email address: it must be on a verified Sending domain of the workspace, or the create is a 400. Null or omitted means the integration&apos;s default.
     * @return a {@link EmailAddress}
     */
    @jakarta.annotation.Nullable
    public EmailAddress getFromEmail() {
        return this.backingStore.get("fromEmail");
    }
    /**
     * Gets the integrationId property value. Sending integration, of the broadcast&apos;s Channel; null or omitted means the Channel&apos;s default. An archived integration, or one of another Channel, is refused with 400.
     * @return a {@link EntityId}
     */
    @jakarta.annotation.Nullable
    public EntityId getIntegrationId() {
        return this.backingStore.get("integrationId");
    }
    /**
     * Gets the name property value. Internal broadcast name
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.backingStore.get("name");
    }
    /**
     * Gets the segmentId property value. The segment the broadcast goes to; all contacts is a segment whose condition is empty. Omitted leaves the audience to be chosen later (ADR 0202): Send and Schedule refuse the draft with 400 until an update or a change of its segment names one. An archived segment is refused with 400.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSegmentId() {
        return this.backingStore.get("segmentId");
    }
    /**
     * Gets the topicId property value. The topic the broadcast belongs to (ADR 0276): an opt-out of it stops the broadcast&apos;s email, and its unsubscribe link leaves the topic. Null or omitted is none. An unknown or archived topic is refused with 400.
     * @return a {@link EntityId}
     */
    @jakarta.annotation.Nullable
    public EntityId getTopicId() {
        return this.backingStore.get("topicId");
    }
    /**
     * Gets the variants property value. What the broadcast says, one Variant for now; omitted is an empty subject and body from the integration&apos;s default sender
     * @return a {@link java.util.List<EmailBroadcastVariantInput>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EmailBroadcastVariantInput> getVariants() {
        return this.backingStore.get("variants");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("fromEmail", this.getFromEmail());
        writer.writeObjectValue("integrationId", this.getIntegrationId());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("segmentId", this.getSegmentId());
        writer.writeObjectValue("topicId", this.getTopicId());
        writer.writeCollectionOfObjectValues("variants", this.getVariants());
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
     * Sets the fromEmail property value. Sender email address: it must be on a verified Sending domain of the workspace, or the create is a 400. Null or omitted means the integration&apos;s default.
     * @param value Value to set for the fromEmail property.
     */
    public void setFromEmail(@jakarta.annotation.Nullable final EmailAddress value) {
        this.backingStore.set("fromEmail", value);
    }
    /**
     * Sets the integrationId property value. Sending integration, of the broadcast&apos;s Channel; null or omitted means the Channel&apos;s default. An archived integration, or one of another Channel, is refused with 400.
     * @param value Value to set for the integrationId property.
     */
    public void setIntegrationId(@jakarta.annotation.Nullable final EntityId value) {
        this.backingStore.set("integrationId", value);
    }
    /**
     * Sets the name property value. Internal broadcast name
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("name", value);
    }
    /**
     * Sets the segmentId property value. The segment the broadcast goes to; all contacts is a segment whose condition is empty. Omitted leaves the audience to be chosen later (ADR 0202): Send and Schedule refuse the draft with 400 until an update or a change of its segment names one. An archived segment is refused with 400.
     * @param value Value to set for the segmentId property.
     */
    public void setSegmentId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("segmentId", value);
    }
    /**
     * Sets the topicId property value. The topic the broadcast belongs to (ADR 0276): an opt-out of it stops the broadcast&apos;s email, and its unsubscribe link leaves the topic. Null or omitted is none. An unknown or archived topic is refused with 400.
     * @param value Value to set for the topicId property.
     */
    public void setTopicId(@jakarta.annotation.Nullable final EntityId value) {
        this.backingStore.set("topicId", value);
    }
    /**
     * Sets the variants property value. What the broadcast says, one Variant for now; omitted is an empty subject and body from the integration&apos;s default sender
     * @param value Value to set for the variants property.
     */
    public void setVariants(@jakarta.annotation.Nullable final java.util.List<EmailBroadcastVariantInput> value) {
        this.backingStore.set("variants", value);
    }
}
