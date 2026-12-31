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
 * The Variant of an email Broadcast as an update writes it: an omitted field keeps its value
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UpdateEmailBroadcastVariantInput implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link UpdateEmailBroadcastVariantInput} and sets the default values.
     */
    public UpdateEmailBroadcastVariantInput() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UpdateEmailBroadcastVariantInput}
     */
    @jakarta.annotation.Nonnull
    public static UpdateEmailBroadcastVariantInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UpdateEmailBroadcastVariantInput();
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
     * @return a {@link UpdateEmailBroadcastVariantInputChannel}
     */
    @jakarta.annotation.Nullable
    public UpdateEmailBroadcastVariantInputChannel getChannel() {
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getEnumValue(UpdateEmailBroadcastVariantInputChannel::forValue)); });
        deserializerMap.put("doc", (n) -> { this.setDoc(n.getCollectionOfObjectValues(EmailBlock::createFromDiscriminatorValue)); });
        deserializerMap.put("fromName", (n) -> { this.setFromName(n.getObjectValue(UpdateEmailBroadcastVariantInputFromName::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("previewText", (n) -> { this.setPreviewText(n.getStringValue()); });
        deserializerMap.put("style", (n) -> { this.setStyle(n.getObjectValue(MessageStyleInput::createFromDiscriminatorValue)); });
        deserializerMap.put("subject", (n) -> { this.setSubject(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fromName property value. Sender display name; null or omitted on create means the integration&apos;s default, null on update goes back to it
     * @return a {@link UpdateEmailBroadcastVariantInputFromName}
     */
    @jakarta.annotation.Nullable
    public UpdateEmailBroadcastVariantInputFromName getFromName() {
        return this.backingStore.get("fromName");
    }
    /**
     * Gets the id property value. The id of the Variant to write; omitted is the Variant at its place in the list when no Variant names an id, else a new one. An id the Broadcast has no Variant of is refused with 400.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.backingStore.get("id");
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
        writer.writeStringValue("id", this.getId());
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
    public void setChannel(@jakarta.annotation.Nullable final UpdateEmailBroadcastVariantInputChannel value) {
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
    public void setFromName(@jakarta.annotation.Nullable final UpdateEmailBroadcastVariantInputFromName value) {
        this.backingStore.set("fromName", value);
    }
    /**
     * Sets the id property value. The id of the Variant to write; omitted is the Variant at its place in the list when no Variant names an id, else a new one. An id the Broadcast has no Variant of is refused with 400.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("id", value);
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
     * Composed type wrapper for classes {@link String}, {@link UpdateEmailBroadcastVariantInputFromNameMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class UpdateEmailBroadcastVariantInputFromName implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link UpdateEmailBroadcastVariantInputFromName} and sets the default values.
         */
        public UpdateEmailBroadcastVariantInputFromName() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link UpdateEmailBroadcastVariantInputFromName}
         */
        @jakarta.annotation.Nonnull
        public static UpdateEmailBroadcastVariantInputFromName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final UpdateEmailBroadcastVariantInputFromName result = new UpdateEmailBroadcastVariantInputFromName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setUpdateEmailBroadcastVariantInputFromNameMember1(new UpdateEmailBroadcastVariantInputFromNameMember1());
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
            if (this.getUpdateEmailBroadcastVariantInputFromNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getUpdateEmailBroadcastVariantInputFromNameMember1());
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
         * Gets the UpdateEmailBroadcastVariantInput_fromNameMember1 property value. Composed type representation for type {@link UpdateEmailBroadcastVariantInputFromNameMember1}
         * @return a {@link UpdateEmailBroadcastVariantInputFromNameMember1}
         */
        @jakarta.annotation.Nullable
        public UpdateEmailBroadcastVariantInputFromNameMember1 getUpdateEmailBroadcastVariantInputFromNameMember1() {
            return this.backingStore.get("updateEmailBroadcastVariantInputFromNameMember1");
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
                writer.writeObjectValue(null, this.getUpdateEmailBroadcastVariantInputFromNameMember1());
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
         * Sets the UpdateEmailBroadcastVariantInput_fromNameMember1 property value. Composed type representation for type {@link UpdateEmailBroadcastVariantInputFromNameMember1}
         * @param value Value to set for the UpdateEmailBroadcastVariantInput_fromNameMember1 property.
         */
        public void setUpdateEmailBroadcastVariantInputFromNameMember1(@jakarta.annotation.Nullable final UpdateEmailBroadcastVariantInputFromNameMember1 value) {
            this.backingStore.set("updateEmailBroadcastVariantInputFromNameMember1", value);
        }
    }
}
