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
 * The content of a WhatsApp Broadcast&apos;s Variant: a template and its values. Omitted on create is none yet, which Schedule refuses; omitted on update keeps it
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhatsAppBroadcastVariantInput implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link WhatsAppBroadcastVariantInput} and sets the default values.
     */
    public WhatsAppBroadcastVariantInput() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WhatsAppBroadcastVariantInput}
     */
    @jakarta.annotation.Nonnull
    public static WhatsAppBroadcastVariantInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WhatsAppBroadcastVariantInput();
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
     * @return a {@link WhatsAppBroadcastVariantInputChannel}
     */
    @jakarta.annotation.Nullable
    public WhatsAppBroadcastVariantInputChannel getChannel() {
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getEnumValue(WhatsAppBroadcastVariantInputChannel::forValue)); });
        deserializerMap.put("content", (n) -> { this.setContent(n.getObjectValue(WhatsAppContent::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("channel", this.getChannel());
        writer.writeObjectValue("content", this.getContent());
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
    public void setChannel(@jakarta.annotation.Nullable final WhatsAppBroadcastVariantInputChannel value) {
        this.backingStore.set("channel", value);
    }
    /**
     * Sets the content property value. The template and the values it takes, written whole
     * @param value Value to set for the content property.
     */
    public void setContent(@jakarta.annotation.Nullable final WhatsAppContent value) {
        this.backingStore.set("content", value);
    }
}
