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
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * The data of `whatsapp.number_changed` (ADR 0155)
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhatsappNumberChangedWebhookData implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link WhatsappNumberChangedWebhookData} and sets the default values.
     */
    public WhatsappNumberChangedWebhookData() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WhatsappNumberChangedWebhookData}
     */
    @jakarta.annotation.Nonnull
    public static WhatsappNumberChangedWebhookData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WhatsappNumberChangedWebhookData();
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
     * Gets the contactId property value. An id: a decimal string
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContactId() {
        return this.backingStore.get("contactId");
    }
    /**
     * Gets the email property value. The email property
     * @return a {@link WhatsappNumberChangedWebhookDataEmail}
     */
    @jakarta.annotation.Nullable
    public WhatsappNumberChangedWebhookDataEmail getEmail() {
        return this.backingStore.get("email");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("contactId", (n) -> { this.setContactId(n.getStringValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(WhatsappNumberChangedWebhookDataEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("newPhone", (n) -> { this.setNewPhone(n.getObjectValue(WhatsappNumberChangedWebhookDataNewPhone::createFromDiscriminatorValue)); });
        deserializerMap.put("observedAt", (n) -> { this.setObservedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("oldPhone", (n) -> { this.setOldPhone(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the newPhone property value. The number the person has now, in E.164; null when WhatsApp did not tell it
     * @return a {@link WhatsappNumberChangedWebhookDataNewPhone}
     */
    @jakarta.annotation.Nullable
    public WhatsappNumberChangedWebhookDataNewPhone getNewPhone() {
        return this.backingStore.get("newPhone");
    }
    /**
     * Gets the observedAt property value. The observedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getObservedAt() {
        return this.backingStore.get("observedAt");
    }
    /**
     * Gets the oldPhone property value. The number the person had before, in E.164: the Contact&apos;s, which keeps its consent
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOldPhone() {
        return this.backingStore.get("oldPhone");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("contactId", this.getContactId());
        writer.writeObjectValue("email", this.getEmail());
        writer.writeObjectValue("newPhone", this.getNewPhone());
        writer.writeOffsetDateTimeValue("observedAt", this.getObservedAt());
        writer.writeStringValue("oldPhone", this.getOldPhone());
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
     * Sets the contactId property value. An id: a decimal string
     * @param value Value to set for the contactId property.
     */
    public void setContactId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("contactId", value);
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final WhatsappNumberChangedWebhookDataEmail value) {
        this.backingStore.set("email", value);
    }
    /**
     * Sets the newPhone property value. The number the person has now, in E.164; null when WhatsApp did not tell it
     * @param value Value to set for the newPhone property.
     */
    public void setNewPhone(@jakarta.annotation.Nullable final WhatsappNumberChangedWebhookDataNewPhone value) {
        this.backingStore.set("newPhone", value);
    }
    /**
     * Sets the observedAt property value. The observedAt property
     * @param value Value to set for the observedAt property.
     */
    public void setObservedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("observedAt", value);
    }
    /**
     * Sets the oldPhone property value. The number the person had before, in E.164: the Contact&apos;s, which keeps its consent
     * @param value Value to set for the oldPhone property.
     */
    public void setOldPhone(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("oldPhone", value);
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WhatsappNumberChangedWebhookDataEmailMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WhatsappNumberChangedWebhookDataEmail implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link WhatsappNumberChangedWebhookDataEmail} and sets the default values.
         */
        public WhatsappNumberChangedWebhookDataEmail() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WhatsappNumberChangedWebhookDataEmail}
         */
        @jakarta.annotation.Nonnull
        public static WhatsappNumberChangedWebhookDataEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WhatsappNumberChangedWebhookDataEmail result = new WhatsappNumberChangedWebhookDataEmail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWhatsappNumberChangedWebhookDataEmailMember1(new WhatsappNumberChangedWebhookDataEmailMember1());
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
            if (this.getWhatsappNumberChangedWebhookDataEmailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWhatsappNumberChangedWebhookDataEmailMember1());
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
         * Gets the WhatsappNumberChangedWebhookData_emailMember1 property value. Composed type representation for type {@link WhatsappNumberChangedWebhookDataEmailMember1}
         * @return a {@link WhatsappNumberChangedWebhookDataEmailMember1}
         */
        @jakarta.annotation.Nullable
        public WhatsappNumberChangedWebhookDataEmailMember1 getWhatsappNumberChangedWebhookDataEmailMember1() {
            return this.backingStore.get("whatsappNumberChangedWebhookDataEmailMember1");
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
                writer.writeObjectValue(null, this.getWhatsappNumberChangedWebhookDataEmailMember1());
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
         * Sets the WhatsappNumberChangedWebhookData_emailMember1 property value. Composed type representation for type {@link WhatsappNumberChangedWebhookDataEmailMember1}
         * @param value Value to set for the WhatsappNumberChangedWebhookData_emailMember1 property.
         */
        public void setWhatsappNumberChangedWebhookDataEmailMember1(@jakarta.annotation.Nullable final WhatsappNumberChangedWebhookDataEmailMember1 value) {
            this.backingStore.set("whatsappNumberChangedWebhookDataEmailMember1", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WhatsappNumberChangedWebhookDataNewPhoneMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WhatsappNumberChangedWebhookDataNewPhone implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link WhatsappNumberChangedWebhookDataNewPhone} and sets the default values.
         */
        public WhatsappNumberChangedWebhookDataNewPhone() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WhatsappNumberChangedWebhookDataNewPhone}
         */
        @jakarta.annotation.Nonnull
        public static WhatsappNumberChangedWebhookDataNewPhone createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WhatsappNumberChangedWebhookDataNewPhone result = new WhatsappNumberChangedWebhookDataNewPhone();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWhatsappNumberChangedWebhookDataNewPhoneMember1(new WhatsappNumberChangedWebhookDataNewPhoneMember1());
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
            if (this.getWhatsappNumberChangedWebhookDataNewPhoneMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWhatsappNumberChangedWebhookDataNewPhoneMember1());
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
         * Gets the WhatsappNumberChangedWebhookData_newPhoneMember1 property value. Composed type representation for type {@link WhatsappNumberChangedWebhookDataNewPhoneMember1}
         * @return a {@link WhatsappNumberChangedWebhookDataNewPhoneMember1}
         */
        @jakarta.annotation.Nullable
        public WhatsappNumberChangedWebhookDataNewPhoneMember1 getWhatsappNumberChangedWebhookDataNewPhoneMember1() {
            return this.backingStore.get("whatsappNumberChangedWebhookDataNewPhoneMember1");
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
                writer.writeObjectValue(null, this.getWhatsappNumberChangedWebhookDataNewPhoneMember1());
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
         * Sets the WhatsappNumberChangedWebhookData_newPhoneMember1 property value. Composed type representation for type {@link WhatsappNumberChangedWebhookDataNewPhoneMember1}
         * @param value Value to set for the WhatsappNumberChangedWebhookData_newPhoneMember1 property.
         */
        public void setWhatsappNumberChangedWebhookDataNewPhoneMember1(@jakarta.annotation.Nullable final WhatsappNumberChangedWebhookDataNewPhoneMember1 value) {
            this.backingStore.set("whatsappNumberChangedWebhookDataNewPhoneMember1", value);
        }
    }
}
