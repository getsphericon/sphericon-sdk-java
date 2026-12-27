package com.getsphericon.generated.models;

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
 * The content of an Email Broadcast&apos;s Variant (ADR 0078, ADR 0152). On create an omitted field takes its default; onupdate an omitted field keeps its value and null clears it.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EmailBroadcastVariantInput implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link EmailBroadcastVariantInput} and sets the default values.
     */
    public EmailBroadcastVariantInput() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EmailBroadcastVariantInput}
     */
    @jakarta.annotation.Nonnull
    public static EmailBroadcastVariantInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EmailBroadcastVariantInput();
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
     * Gets the channel property value. The Channel the content is for: the Broadcast&apos;s own, which an update cannot change
     * @return a {@link EmailBroadcastVariantInputChannel}
     */
    @jakarta.annotation.Nullable
    public EmailBroadcastVariantInputChannel getChannel() {
        return this.backingStore.get("channel");
    }
    /**
     * Gets the doc property value. The message&apos;s document of Email blocks (ADR 0218). The server checks it and the style and renders the body from them, the subject and the preview text in the same save; an invalid document or style is a 400 with every reason and nothing is stored. Omitted on update keeps the stored one.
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getEnumValue(EmailBroadcastVariantInputChannel::forValue)); });
        deserializerMap.put("doc", (n) -> { this.setDoc(n.getCollectionOfObjectValues(EmailBlock::createFromDiscriminatorValue)); });
        deserializerMap.put("fromName", (n) -> { this.setFromName(n.getObjectValue(EmailBroadcastVariantInputFromName::createFromDiscriminatorValue)); });
        deserializerMap.put("previewText", (n) -> { this.setPreviewText(n.getStringValue()); });
        deserializerMap.put("style", (n) -> { this.setStyle(n.getObjectValue(MessageStyleInput::createFromDiscriminatorValue)); });
        deserializerMap.put("subject", (n) -> { this.setSubject(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fromName property value. Sender display name; null or omitted on create means the integration&apos;s default, null on update goes back to it
     * @return a {@link EmailBroadcastVariantInputFromName}
     */
    @jakarta.annotation.Nullable
    public EmailBroadcastVariantInputFromName getFromName() {
        return this.backingStore.get("fromName");
    }
    /**
     * Gets the previewText property value. The line an inbox shows after the subject; empty for none. Omitted on create is none, on update keeps the stored one.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPreviewText() {
        return this.backingStore.get("previewText");
    }
    /**
     * Gets the style property value. The message&apos;s style; omitted on create takes the Workspace&apos;s Brand kit, on update keeps the stored one
     * @return a {@link MessageStyleInput}
     */
    @jakarta.annotation.Nullable
    public MessageStyleInput getStyle() {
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
        writer.writeEnumValue("channel", this.getChannel());
        writer.writeCollectionOfObjectValues("doc", this.getDoc());
        writer.writeObjectValue("fromName", this.getFromName());
        writer.writeStringValue("previewText", this.getPreviewText());
        writer.writeObjectValue("style", this.getStyle());
        writer.writeStringValue("subject", this.getSubject());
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
     * Sets the channel property value. The Channel the content is for: the Broadcast&apos;s own, which an update cannot change
     * @param value Value to set for the channel property.
     */
    public void setChannel(@jakarta.annotation.Nullable final EmailBroadcastVariantInputChannel value) {
        this.backingStore.set("channel", value);
    }
    /**
     * Sets the doc property value. The message&apos;s document of Email blocks (ADR 0218). The server checks it and the style and renders the body from them, the subject and the preview text in the same save; an invalid document or style is a 400 with every reason and nothing is stored. Omitted on update keeps the stored one.
     * @param value Value to set for the doc property.
     */
    public void setDoc(@jakarta.annotation.Nullable final java.util.List<EmailBlock> value) {
        this.backingStore.set("doc", value);
    }
    /**
     * Sets the fromName property value. Sender display name; null or omitted on create means the integration&apos;s default, null on update goes back to it
     * @param value Value to set for the fromName property.
     */
    public void setFromName(@jakarta.annotation.Nullable final EmailBroadcastVariantInputFromName value) {
        this.backingStore.set("fromName", value);
    }
    /**
     * Sets the previewText property value. The line an inbox shows after the subject; empty for none. Omitted on create is none, on update keeps the stored one.
     * @param value Value to set for the previewText property.
     */
    public void setPreviewText(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("previewText", value);
    }
    /**
     * Sets the style property value. The message&apos;s style; omitted on create takes the Workspace&apos;s Brand kit, on update keeps the stored one
     * @param value Value to set for the style property.
     */
    public void setStyle(@jakarta.annotation.Nullable final MessageStyleInput value) {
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
     * Composed type wrapper for classes {@link EmailBroadcastVariantInputFromNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class EmailBroadcastVariantInputFromName implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link EmailBroadcastVariantInputFromName} and sets the default values.
         */
        public EmailBroadcastVariantInputFromName() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link EmailBroadcastVariantInputFromName}
         */
        @jakarta.annotation.Nonnull
        public static EmailBroadcastVariantInputFromName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final EmailBroadcastVariantInputFromName result = new EmailBroadcastVariantInputFromName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setEmailBroadcastVariantInputFromNameMember1(new EmailBroadcastVariantInputFromNameMember1());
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
         * Gets the EmailBroadcastVariantInput_fromNameMember1 property value. Composed type representation for type {@link EmailBroadcastVariantInputFromNameMember1}
         * @return a {@link EmailBroadcastVariantInputFromNameMember1}
         */
        @jakarta.annotation.Nullable
        public EmailBroadcastVariantInputFromNameMember1 getEmailBroadcastVariantInputFromNameMember1() {
            return this.backingStore.get("emailBroadcastVariantInputFromNameMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getEmailBroadcastVariantInputFromNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getEmailBroadcastVariantInputFromNameMember1());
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
                writer.writeObjectValue(null, this.getEmailBroadcastVariantInputFromNameMember1());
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
         * Sets the EmailBroadcastVariantInput_fromNameMember1 property value. Composed type representation for type {@link EmailBroadcastVariantInputFromNameMember1}
         * @param value Value to set for the EmailBroadcastVariantInput_fromNameMember1 property.
         */
        public void setEmailBroadcastVariantInputFromNameMember1(@jakarta.annotation.Nullable final EmailBroadcastVariantInputFromNameMember1 value) {
            this.backingStore.set("emailBroadcastVariantInputFromNameMember1", value);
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
