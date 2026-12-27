package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * A Variant of a Telegram Broadcast as stored: Telegram&apos;s content (ADR 0152)
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TelegramBroadcastVariant implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link TelegramBroadcastVariant} and sets the default values.
     */
    public TelegramBroadcastVariant() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TelegramBroadcastVariant}
     */
    @jakarta.annotation.Nonnull
    public static TelegramBroadcastVariant createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TelegramBroadcastVariant();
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
     * Gets the backingStore property value. Stores model information.
     * @return a {@link BackingStore}
     */
    @jakarta.annotation.Nonnull
    public BackingStore getBackingStore() {
        return this.backingStore;
    }
    /**
     * Gets the buttons property value. The link buttons under the message, one per row, in order
     * @return a {@link java.util.List<TelegramButton>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TelegramButton> getButtons() {
        return this.backingStore.get("buttons");
    }
    /**
     * Gets the channel property value. The Channel the content is for
     * @return a {@link TelegramBroadcastVariantChannel}
     */
    @jakarta.annotation.Nullable
    public TelegramBroadcastVariantChannel getChannel() {
        return this.backingStore.get("channel");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("buttons", (n) -> { this.setButtons(n.getCollectionOfObjectValues(TelegramButton::createFromDiscriminatorValue)); });
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getEnumValue(TelegramBroadcastVariantChannel::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("imageUrl", (n) -> { this.setImageUrl(n.getObjectValue(TelegramBroadcastVariantImageUrl::createFromDiscriminatorValue)); });
        deserializerMap.put("linkPreview", (n) -> { this.setLinkPreview(n.getBooleanValue()); });
        deserializerMap.put("text", (n) -> { this.setText(n.getStringValue()); });
        deserializerMap.put("unsubscribeButton", (n) -> { this.setUnsubscribeButton(n.getObjectValue(TelegramBroadcastVariantUnsubscribeButton::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The Variant&apos;s id, which an update may send back
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.backingStore.get("id");
    }
    /**
     * Gets the imageUrl property value. The https image sent with the message, its caption being the text; null for a text message
     * @return a {@link TelegramBroadcastVariantImageUrl}
     */
    @jakarta.annotation.Nullable
    public TelegramBroadcastVariantImageUrl getImageUrl() {
        return this.backingStore.get("imageUrl");
    }
    /**
     * Gets the linkPreview property value. Whether a link in the text unfolds a preview
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLinkPreview() {
        return this.backingStore.get("linkPreview");
    }
    /**
     * Gets the text property value. The message text in Telegram&apos;s HTML subset, with Liquid merge tags
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getText() {
        return this.backingStore.get("text");
    }
    /**
     * Gets the unsubscribeButton property value. The label of the unsubscribe button under the message; null for none
     * @return a {@link TelegramBroadcastVariantUnsubscribeButton}
     */
    @jakarta.annotation.Nullable
    public TelegramBroadcastVariantUnsubscribeButton getUnsubscribeButton() {
        return this.backingStore.get("unsubscribeButton");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("buttons", this.getButtons());
        writer.writeEnumValue("channel", this.getChannel());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("imageUrl", this.getImageUrl());
        writer.writeBooleanValue("linkPreview", this.getLinkPreview());
        writer.writeStringValue("text", this.getText());
        writer.writeObjectValue("unsubscribeButton", this.getUnsubscribeButton());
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
     * Sets the backingStore property value. Stores model information.
     * @param value Value to set for the backingStore property.
     */
    public void setBackingStore(@jakarta.annotation.Nonnull final BackingStore value) {
        Objects.requireNonNull(value);
        this.backingStore = value;
    }
    /**
     * Sets the buttons property value. The link buttons under the message, one per row, in order
     * @param value Value to set for the buttons property.
     */
    public void setButtons(@jakarta.annotation.Nullable final java.util.List<TelegramButton> value) {
        this.backingStore.set("buttons", value);
    }
    /**
     * Sets the channel property value. The Channel the content is for
     * @param value Value to set for the channel property.
     */
    public void setChannel(@jakarta.annotation.Nullable final TelegramBroadcastVariantChannel value) {
        this.backingStore.set("channel", value);
    }
    /**
     * Sets the id property value. The Variant&apos;s id, which an update may send back
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("id", value);
    }
    /**
     * Sets the imageUrl property value. The https image sent with the message, its caption being the text; null for a text message
     * @param value Value to set for the imageUrl property.
     */
    public void setImageUrl(@jakarta.annotation.Nullable final TelegramBroadcastVariantImageUrl value) {
        this.backingStore.set("imageUrl", value);
    }
    /**
     * Sets the linkPreview property value. Whether a link in the text unfolds a preview
     * @param value Value to set for the linkPreview property.
     */
    public void setLinkPreview(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("linkPreview", value);
    }
    /**
     * Sets the text property value. The message text in Telegram&apos;s HTML subset, with Liquid merge tags
     * @param value Value to set for the text property.
     */
    public void setText(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("text", value);
    }
    /**
     * Sets the unsubscribeButton property value. The label of the unsubscribe button under the message; null for none
     * @param value Value to set for the unsubscribeButton property.
     */
    public void setUnsubscribeButton(@jakarta.annotation.Nullable final TelegramBroadcastVariantUnsubscribeButton value) {
        this.backingStore.set("unsubscribeButton", value);
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TelegramBroadcastVariantImageUrlMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TelegramBroadcastVariantImageUrl implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link TelegramBroadcastVariantImageUrl} and sets the default values.
         */
        public TelegramBroadcastVariantImageUrl() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TelegramBroadcastVariantImageUrl}
         */
        @jakarta.annotation.Nonnull
        public static TelegramBroadcastVariantImageUrl createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TelegramBroadcastVariantImageUrl result = new TelegramBroadcastVariantImageUrl();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTelegramBroadcastVariantImageUrlMember1(new TelegramBroadcastVariantImageUrlMember1());
            }
            return result;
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
            if (this.getTelegramBroadcastVariantImageUrlMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTelegramBroadcastVariantImageUrlMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.backingStore.get("string");
        }
        /**
         * Gets the TelegramBroadcastVariant_imageUrlMember1 property value. Composed type representation for type {@link TelegramBroadcastVariantImageUrlMember1}
         * @return a {@link TelegramBroadcastVariantImageUrlMember1}
         */
        @jakarta.annotation.Nullable
        public TelegramBroadcastVariantImageUrlMember1 getTelegramBroadcastVariantImageUrlMember1() {
            return this.backingStore.get("telegramBroadcastVariantImageUrlMember1");
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getTelegramBroadcastVariantImageUrlMember1());
            }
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
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.backingStore.set("string", value);
        }
        /**
         * Sets the TelegramBroadcastVariant_imageUrlMember1 property value. Composed type representation for type {@link TelegramBroadcastVariantImageUrlMember1}
         * @param value Value to set for the TelegramBroadcastVariant_imageUrlMember1 property.
         */
        public void setTelegramBroadcastVariantImageUrlMember1(@jakarta.annotation.Nullable final TelegramBroadcastVariantImageUrlMember1 value) {
            this.backingStore.set("telegramBroadcastVariantImageUrlMember1", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TelegramBroadcastVariantUnsubscribeButtonMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TelegramBroadcastVariantUnsubscribeButton implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link TelegramBroadcastVariantUnsubscribeButton} and sets the default values.
         */
        public TelegramBroadcastVariantUnsubscribeButton() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TelegramBroadcastVariantUnsubscribeButton}
         */
        @jakarta.annotation.Nonnull
        public static TelegramBroadcastVariantUnsubscribeButton createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TelegramBroadcastVariantUnsubscribeButton result = new TelegramBroadcastVariantUnsubscribeButton();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTelegramBroadcastVariantUnsubscribeButtonMember1(new TelegramBroadcastVariantUnsubscribeButtonMember1());
            }
            return result;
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
            if (this.getTelegramBroadcastVariantUnsubscribeButtonMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTelegramBroadcastVariantUnsubscribeButtonMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.backingStore.get("string");
        }
        /**
         * Gets the TelegramBroadcastVariant_unsubscribeButtonMember1 property value. Composed type representation for type {@link TelegramBroadcastVariantUnsubscribeButtonMember1}
         * @return a {@link TelegramBroadcastVariantUnsubscribeButtonMember1}
         */
        @jakarta.annotation.Nullable
        public TelegramBroadcastVariantUnsubscribeButtonMember1 getTelegramBroadcastVariantUnsubscribeButtonMember1() {
            return this.backingStore.get("telegramBroadcastVariantUnsubscribeButtonMember1");
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getTelegramBroadcastVariantUnsubscribeButtonMember1());
            }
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
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.backingStore.set("string", value);
        }
        /**
         * Sets the TelegramBroadcastVariant_unsubscribeButtonMember1 property value. Composed type representation for type {@link TelegramBroadcastVariantUnsubscribeButtonMember1}
         * @param value Value to set for the TelegramBroadcastVariant_unsubscribeButtonMember1 property.
         */
        public void setTelegramBroadcastVariantUnsubscribeButtonMember1(@jakarta.annotation.Nullable final TelegramBroadcastVariantUnsubscribeButtonMember1 value) {
            this.backingStore.set("telegramBroadcastVariantUnsubscribeButtonMember1", value);
        }
    }
}
