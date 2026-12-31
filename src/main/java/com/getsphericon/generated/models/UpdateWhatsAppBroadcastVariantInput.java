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
 * The Variant of a WhatsApp Broadcast as an update writes it
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UpdateWhatsAppBroadcastVariantInput implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link UpdateWhatsAppBroadcastVariantInput} and sets the default values.
     */
    public UpdateWhatsAppBroadcastVariantInput() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UpdateWhatsAppBroadcastVariantInput}
     */
    @jakarta.annotation.Nonnull
    public static UpdateWhatsAppBroadcastVariantInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UpdateWhatsAppBroadcastVariantInput();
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
     * Gets the channel property value. The Channel the content is for: the Broadcast&apos;s own
     * @return a {@link UpdateWhatsAppBroadcastVariantInputChannel}
     */
    @jakarta.annotation.Nullable
    public UpdateWhatsAppBroadcastVariantInputChannel getChannel() {
        return this.backingStore.get("channel");
    }
    /**
     * Gets the content property value. The template and the values it takes, written whole
     * @return a {@link WhatsAppContent}
     */
    @jakarta.annotation.Nullable
    public WhatsAppContent getContent() {
        return this.backingStore.get("content");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getEnumValue(UpdateWhatsAppBroadcastVariantInputChannel::forValue)); });
        deserializerMap.put("content", (n) -> { this.setContent(n.getObjectValue(WhatsAppContent::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id of the Variant to write; omitted is the Variant at its place in the list when no Variant names an id, else a new one
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.backingStore.get("id");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("channel", this.getChannel());
        writer.writeObjectValue("content", this.getContent());
        writer.writeStringValue("id", this.getId());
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
     * Sets the channel property value. The Channel the content is for: the Broadcast&apos;s own
     * @param value Value to set for the channel property.
     */
    public void setChannel(@jakarta.annotation.Nullable final UpdateWhatsAppBroadcastVariantInputChannel value) {
        this.backingStore.set("channel", value);
    }
    /**
     * Sets the content property value. The template and the values it takes, written whole
     * @param value Value to set for the content property.
     */
    public void setContent(@jakarta.annotation.Nullable final WhatsAppContent value) {
        this.backingStore.set("content", value);
    }
    /**
     * Sets the id property value. The id of the Variant to write; omitted is the Variant at its place in the list when no Variant names an id, else a new one
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("id", value);
    }
}
