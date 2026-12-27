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
 * A Variant of an Email Broadcast as stored: Email&apos;s content (ADR 0152)
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EmailBroadcastVariant implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link EmailBroadcastVariant} and sets the default values.
     */
    public EmailBroadcastVariant() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EmailBroadcastVariant}
     */
    @jakarta.annotation.Nonnull
    public static EmailBroadcastVariant createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EmailBroadcastVariant();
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
     * Gets the body property value. HTML body with Liquid merge tags: the server&apos;s render of `doc` in `style` with `previewText` as its preheader, empty while `doc` is null
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBody() {
        return this.backingStore.get("body");
    }
    /**
     * Gets the channel property value. The Channel the content is for
     * @return a {@link EmailBroadcastVariantChannel}
     */
    @jakarta.annotation.Nullable
    public EmailBroadcastVariantChannel getChannel() {
        return this.backingStore.get("channel");
    }
    /**
     * Gets the doc property value. The message&apos;s document of Email blocks the body is rendered from (ADR 0218); null while nothing is written
     * @return a {@link java.util.List<EmailBlock>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EmailBlock> getDoc() {
        return this.backingStore.get("doc");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("body", (n) -> { this.setBody(n.getStringValue()); });
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getEnumValue(EmailBroadcastVariantChannel::forValue)); });
        deserializerMap.put("doc", (n) -> { this.setDoc(n.getCollectionOfObjectValues(EmailBlock::createFromDiscriminatorValue)); });
        deserializerMap.put("fromName", (n) -> { this.setFromName(n.getObjectValue(EmailBroadcastVariantFromName::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("previewText", (n) -> { this.setPreviewText(n.getStringValue()); });
        deserializerMap.put("style", (n) -> { this.setStyle(n.getObjectValue(MessageStyle::createFromDiscriminatorValue)); });
        deserializerMap.put("subject", (n) -> { this.setSubject(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fromName property value. Sender display name (defaults to the integration&apos;s)
     * @return a {@link EmailBroadcastVariantFromName}
     */
    @jakarta.annotation.Nullable
    public EmailBroadcastVariantFromName getFromName() {
        return this.backingStore.get("fromName");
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
     * Gets the previewText property value. The line an inbox shows after the subject; empty for none
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPreviewText() {
        return this.backingStore.get("previewText");
    }
    /**
     * Gets the style property value. The message&apos;s style, copied from the Brand kit when the broadcast was made
     * @return a {@link MessageStyle}
     */
    @jakarta.annotation.Nullable
    public MessageStyle getStyle() {
        return this.backingStore.get("style");
    }
    /**
     * Gets the subject property value. Email subject line
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSubject() {
        return this.backingStore.get("subject");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("body", this.getBody());
        writer.writeEnumValue("channel", this.getChannel());
        writer.writeCollectionOfObjectValues("doc", this.getDoc());
        writer.writeObjectValue("fromName", this.getFromName());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("previewText", this.getPreviewText());
        writer.writeObjectValue("style", this.getStyle());
        writer.writeStringValue("subject", this.getSubject());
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
     * Sets the body property value. HTML body with Liquid merge tags: the server&apos;s render of `doc` in `style` with `previewText` as its preheader, empty while `doc` is null
     * @param value Value to set for the body property.
     */
    public void setBody(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("body", value);
    }
    /**
     * Sets the channel property value. The Channel the content is for
     * @param value Value to set for the channel property.
     */
    public void setChannel(@jakarta.annotation.Nullable final EmailBroadcastVariantChannel value) {
        this.backingStore.set("channel", value);
    }
    /**
     * Sets the doc property value. The message&apos;s document of Email blocks the body is rendered from (ADR 0218); null while nothing is written
     * @param value Value to set for the doc property.
     */
    public void setDoc(@jakarta.annotation.Nullable final java.util.List<EmailBlock> value) {
        this.backingStore.set("doc", value);
    }
    /**
     * Sets the fromName property value. Sender display name (defaults to the integration&apos;s)
     * @param value Value to set for the fromName property.
     */
    public void setFromName(@jakarta.annotation.Nullable final EmailBroadcastVariantFromName value) {
        this.backingStore.set("fromName", value);
    }
    /**
     * Sets the id property value. The Variant&apos;s id, which an update may send back
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("id", value);
    }
    /**
     * Sets the previewText property value. The line an inbox shows after the subject; empty for none
     * @param value Value to set for the previewText property.
     */
    public void setPreviewText(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("previewText", value);
    }
    /**
     * Sets the style property value. The message&apos;s style, copied from the Brand kit when the broadcast was made
     * @param value Value to set for the style property.
     */
    public void setStyle(@jakarta.annotation.Nullable final MessageStyle value) {
        this.backingStore.set("style", value);
    }
    /**
     * Sets the subject property value. Email subject line
     * @param value Value to set for the subject property.
     */
    public void setSubject(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("subject", value);
    }
    /**
     * Composed type wrapper for classes {@link EmailBroadcastVariantFromNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class EmailBroadcastVariantFromName implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link EmailBroadcastVariantFromName} and sets the default values.
         */
        public EmailBroadcastVariantFromName() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link EmailBroadcastVariantFromName}
         */
        @jakarta.annotation.Nonnull
        public static EmailBroadcastVariantFromName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final EmailBroadcastVariantFromName result = new EmailBroadcastVariantFromName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setEmailBroadcastVariantFromNameMember1(new EmailBroadcastVariantFromNameMember1());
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
         * Gets the EmailBroadcastVariant_fromNameMember1 property value. Composed type representation for type {@link EmailBroadcastVariantFromNameMember1}
         * @return a {@link EmailBroadcastVariantFromNameMember1}
         */
        @jakarta.annotation.Nullable
        public EmailBroadcastVariantFromNameMember1 getEmailBroadcastVariantFromNameMember1() {
            return this.backingStore.get("emailBroadcastVariantFromNameMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getEmailBroadcastVariantFromNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getEmailBroadcastVariantFromNameMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getEmailBroadcastVariantFromNameMember1());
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
         * Sets the EmailBroadcastVariant_fromNameMember1 property value. Composed type representation for type {@link EmailBroadcastVariantFromNameMember1}
         * @param value Value to set for the EmailBroadcastVariant_fromNameMember1 property.
         */
        public void setEmailBroadcastVariantFromNameMember1(@jakarta.annotation.Nullable final EmailBroadcastVariantFromNameMember1 value) {
            this.backingStore.set("emailBroadcastVariantFromNameMember1", value);
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.backingStore.set("string", value);
        }
    }
}
