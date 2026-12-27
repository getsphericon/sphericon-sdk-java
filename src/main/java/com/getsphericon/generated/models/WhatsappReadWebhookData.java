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
 * The data of `whatsapp.read`
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhatsappReadWebhookData implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link WhatsappReadWebhookData} and sets the default values.
     */
    public WhatsappReadWebhookData() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WhatsappReadWebhookData}
     */
    @jakarta.annotation.Nonnull
    public static WhatsappReadWebhookData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WhatsappReadWebhookData();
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
     * Gets the automationId property value. The automationId property
     * @return a {@link EntityId}
     */
    @jakarta.annotation.Nullable
    public EntityId getAutomationId() {
        return this.backingStore.get("automationId");
    }
    /**
     * Gets the automationStep property value. The automationStep property
     * @return a {@link WebhookAutomationStep}
     */
    @jakarta.annotation.Nullable
    public WebhookAutomationStep getAutomationStep() {
        return this.backingStore.get("automationStep");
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
     * Gets the broadcastId property value. The broadcastId property
     * @return a {@link EntityId}
     */
    @jakarta.annotation.Nullable
    public EntityId getBroadcastId() {
        return this.backingStore.get("broadcastId");
    }
    /**
     * Gets the contactId property value. The contactId property
     * @return a {@link EntityId}
     */
    @jakarta.annotation.Nullable
    public EntityId getContactId() {
        return this.backingStore.get("contactId");
    }
    /**
     * Gets the destination property value. The destination property
     * @return a {@link WhatsappReadWebhookDataDestination}
     */
    @jakarta.annotation.Nullable
    public WhatsappReadWebhookDataDestination getDestination() {
        return this.backingStore.get("destination");
    }
    /**
     * Gets the email property value. The email property
     * @return a {@link WhatsappReadWebhookDataEmail}
     */
    @jakarta.annotation.Nullable
    public WhatsappReadWebhookDataEmail getEmail() {
        return this.backingStore.get("email");
    }
    /**
     * Gets the enrollmentId property value. The enrollmentId property
     * @return a {@link EntityId}
     */
    @jakarta.annotation.Nullable
    public EntityId getEnrollmentId() {
        return this.backingStore.get("enrollmentId");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("automationId", (n) -> { this.setAutomationId(n.getObjectValue(EntityId::createFromDiscriminatorValue)); });
        deserializerMap.put("automationStep", (n) -> { this.setAutomationStep(n.getObjectValue(WebhookAutomationStep::createFromDiscriminatorValue)); });
        deserializerMap.put("broadcastId", (n) -> { this.setBroadcastId(n.getObjectValue(EntityId::createFromDiscriminatorValue)); });
        deserializerMap.put("contactId", (n) -> { this.setContactId(n.getObjectValue(EntityId::createFromDiscriminatorValue)); });
        deserializerMap.put("destination", (n) -> { this.setDestination(n.getObjectValue(WhatsappReadWebhookDataDestination::createFromDiscriminatorValue)); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(WhatsappReadWebhookDataEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("enrollmentId", (n) -> { this.setEnrollmentId(n.getObjectValue(EntityId::createFromDiscriminatorValue)); });
        deserializerMap.put("integrationId", (n) -> { this.setIntegrationId(n.getStringValue()); });
        deserializerMap.put("observedAt", (n) -> { this.setObservedAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        deserializerMap.put("outboundMessageId", (n) -> { this.setOutboundMessageId(n.getStringValue()); });
        deserializerMap.put("providerMessageId", (n) -> { this.setProviderMessageId(n.getObjectValue(WhatsappReadWebhookDataProviderMessageId::createFromDiscriminatorValue)); });
        deserializerMap.put("sendingSource", (n) -> { this.setSendingSource(n.getEnumValue(SendingSourceKind::forValue)); });
        deserializerMap.put("surface", (n) -> { this.setSurface(n.getEnumValue(MessageSurface::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the integrationId property value. An id: a decimal string
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIntegrationId() {
        return this.backingStore.get("integrationId");
    }
    /**
     * Gets the observedAt property value. The observedAt property
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getObservedAt() {
        return this.backingStore.get("observedAt");
    }
    /**
     * Gets the outboundMessageId property value. An id: a decimal string
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOutboundMessageId() {
        return this.backingStore.get("outboundMessageId");
    }
    /**
     * Gets the providerMessageId property value. The providerMessageId property
     * @return a {@link WhatsappReadWebhookDataProviderMessageId}
     */
    @jakarta.annotation.Nullable
    public WhatsappReadWebhookDataProviderMessageId getProviderMessageId() {
        return this.backingStore.get("providerMessageId");
    }
    /**
     * Gets the sendingSource property value. The sendingSource property
     * @return a {@link SendingSourceKind}
     */
    @jakarta.annotation.Nullable
    public SendingSourceKind getSendingSource() {
        return this.backingStore.get("sendingSource");
    }
    /**
     * Gets the surface property value. The surface property
     * @return a {@link MessageSurface}
     */
    @jakarta.annotation.Nullable
    public MessageSurface getSurface() {
        return this.backingStore.get("surface");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("automationId", this.getAutomationId());
        writer.writeObjectValue("automationStep", this.getAutomationStep());
        writer.writeObjectValue("broadcastId", this.getBroadcastId());
        writer.writeObjectValue("contactId", this.getContactId());
        writer.writeObjectValue("destination", this.getDestination());
        writer.writeObjectValue("email", this.getEmail());
        writer.writeObjectValue("enrollmentId", this.getEnrollmentId());
        writer.writeStringValue("integrationId", this.getIntegrationId());
        writer.writeObjectValue("observedAt", this.getObservedAt());
        writer.writeStringValue("outboundMessageId", this.getOutboundMessageId());
        writer.writeObjectValue("providerMessageId", this.getProviderMessageId());
        writer.writeEnumValue("sendingSource", this.getSendingSource());
        writer.writeEnumValue("surface", this.getSurface());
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
     * Sets the automationId property value. The automationId property
     * @param value Value to set for the automationId property.
     */
    public void setAutomationId(@jakarta.annotation.Nullable final EntityId value) {
        this.backingStore.set("automationId", value);
    }
    /**
     * Sets the automationStep property value. The automationStep property
     * @param value Value to set for the automationStep property.
     */
    public void setAutomationStep(@jakarta.annotation.Nullable final WebhookAutomationStep value) {
        this.backingStore.set("automationStep", value);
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
     * Sets the broadcastId property value. The broadcastId property
     * @param value Value to set for the broadcastId property.
     */
    public void setBroadcastId(@jakarta.annotation.Nullable final EntityId value) {
        this.backingStore.set("broadcastId", value);
    }
    /**
     * Sets the contactId property value. The contactId property
     * @param value Value to set for the contactId property.
     */
    public void setContactId(@jakarta.annotation.Nullable final EntityId value) {
        this.backingStore.set("contactId", value);
    }
    /**
     * Sets the destination property value. The destination property
     * @param value Value to set for the destination property.
     */
    public void setDestination(@jakarta.annotation.Nullable final WhatsappReadWebhookDataDestination value) {
        this.backingStore.set("destination", value);
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final WhatsappReadWebhookDataEmail value) {
        this.backingStore.set("email", value);
    }
    /**
     * Sets the enrollmentId property value. The enrollmentId property
     * @param value Value to set for the enrollmentId property.
     */
    public void setEnrollmentId(@jakarta.annotation.Nullable final EntityId value) {
        this.backingStore.set("enrollmentId", value);
    }
    /**
     * Sets the integrationId property value. An id: a decimal string
     * @param value Value to set for the integrationId property.
     */
    public void setIntegrationId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("integrationId", value);
    }
    /**
     * Sets the observedAt property value. The observedAt property
     * @param value Value to set for the observedAt property.
     */
    public void setObservedAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("observedAt", value);
    }
    /**
     * Sets the outboundMessageId property value. An id: a decimal string
     * @param value Value to set for the outboundMessageId property.
     */
    public void setOutboundMessageId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("outboundMessageId", value);
    }
    /**
     * Sets the providerMessageId property value. The providerMessageId property
     * @param value Value to set for the providerMessageId property.
     */
    public void setProviderMessageId(@jakarta.annotation.Nullable final WhatsappReadWebhookDataProviderMessageId value) {
        this.backingStore.set("providerMessageId", value);
    }
    /**
     * Sets the sendingSource property value. The sendingSource property
     * @param value Value to set for the sendingSource property.
     */
    public void setSendingSource(@jakarta.annotation.Nullable final SendingSourceKind value) {
        this.backingStore.set("sendingSource", value);
    }
    /**
     * Sets the surface property value. The surface property
     * @param value Value to set for the surface property.
     */
    public void setSurface(@jakarta.annotation.Nullable final MessageSurface value) {
        this.backingStore.set("surface", value);
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WhatsappReadWebhookDataDestinationMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WhatsappReadWebhookDataDestination implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link WhatsappReadWebhookDataDestination} and sets the default values.
         */
        public WhatsappReadWebhookDataDestination() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WhatsappReadWebhookDataDestination}
         */
        @jakarta.annotation.Nonnull
        public static WhatsappReadWebhookDataDestination createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WhatsappReadWebhookDataDestination result = new WhatsappReadWebhookDataDestination();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWhatsappReadWebhookDataDestinationMember1(new WhatsappReadWebhookDataDestinationMember1());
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
            if (this.getWhatsappReadWebhookDataDestinationMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWhatsappReadWebhookDataDestinationMember1());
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
         * Gets the WhatsappReadWebhookData_destinationMember1 property value. Composed type representation for type {@link WhatsappReadWebhookDataDestinationMember1}
         * @return a {@link WhatsappReadWebhookDataDestinationMember1}
         */
        @jakarta.annotation.Nullable
        public WhatsappReadWebhookDataDestinationMember1 getWhatsappReadWebhookDataDestinationMember1() {
            return this.backingStore.get("whatsappReadWebhookDataDestinationMember1");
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
                writer.writeObjectValue(null, this.getWhatsappReadWebhookDataDestinationMember1());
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
         * Sets the WhatsappReadWebhookData_destinationMember1 property value. Composed type representation for type {@link WhatsappReadWebhookDataDestinationMember1}
         * @param value Value to set for the WhatsappReadWebhookData_destinationMember1 property.
         */
        public void setWhatsappReadWebhookDataDestinationMember1(@jakarta.annotation.Nullable final WhatsappReadWebhookDataDestinationMember1 value) {
            this.backingStore.set("whatsappReadWebhookDataDestinationMember1", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WhatsappReadWebhookDataEmailMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WhatsappReadWebhookDataEmail implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link WhatsappReadWebhookDataEmail} and sets the default values.
         */
        public WhatsappReadWebhookDataEmail() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WhatsappReadWebhookDataEmail}
         */
        @jakarta.annotation.Nonnull
        public static WhatsappReadWebhookDataEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WhatsappReadWebhookDataEmail result = new WhatsappReadWebhookDataEmail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWhatsappReadWebhookDataEmailMember1(new WhatsappReadWebhookDataEmailMember1());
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
            if (this.getWhatsappReadWebhookDataEmailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWhatsappReadWebhookDataEmailMember1());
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
         * Gets the WhatsappReadWebhookData_emailMember1 property value. Composed type representation for type {@link WhatsappReadWebhookDataEmailMember1}
         * @return a {@link WhatsappReadWebhookDataEmailMember1}
         */
        @jakarta.annotation.Nullable
        public WhatsappReadWebhookDataEmailMember1 getWhatsappReadWebhookDataEmailMember1() {
            return this.backingStore.get("whatsappReadWebhookDataEmailMember1");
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
                writer.writeObjectValue(null, this.getWhatsappReadWebhookDataEmailMember1());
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
         * Sets the WhatsappReadWebhookData_emailMember1 property value. Composed type representation for type {@link WhatsappReadWebhookDataEmailMember1}
         * @param value Value to set for the WhatsappReadWebhookData_emailMember1 property.
         */
        public void setWhatsappReadWebhookDataEmailMember1(@jakarta.annotation.Nullable final WhatsappReadWebhookDataEmailMember1 value) {
            this.backingStore.set("whatsappReadWebhookDataEmailMember1", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WhatsappReadWebhookDataProviderMessageIdMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WhatsappReadWebhookDataProviderMessageId implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link WhatsappReadWebhookDataProviderMessageId} and sets the default values.
         */
        public WhatsappReadWebhookDataProviderMessageId() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WhatsappReadWebhookDataProviderMessageId}
         */
        @jakarta.annotation.Nonnull
        public static WhatsappReadWebhookDataProviderMessageId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WhatsappReadWebhookDataProviderMessageId result = new WhatsappReadWebhookDataProviderMessageId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWhatsappReadWebhookDataProviderMessageIdMember1(new WhatsappReadWebhookDataProviderMessageIdMember1());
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
            if (this.getWhatsappReadWebhookDataProviderMessageIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWhatsappReadWebhookDataProviderMessageIdMember1());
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
         * Gets the WhatsappReadWebhookData_providerMessageIdMember1 property value. Composed type representation for type {@link WhatsappReadWebhookDataProviderMessageIdMember1}
         * @return a {@link WhatsappReadWebhookDataProviderMessageIdMember1}
         */
        @jakarta.annotation.Nullable
        public WhatsappReadWebhookDataProviderMessageIdMember1 getWhatsappReadWebhookDataProviderMessageIdMember1() {
            return this.backingStore.get("whatsappReadWebhookDataProviderMessageIdMember1");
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
                writer.writeObjectValue(null, this.getWhatsappReadWebhookDataProviderMessageIdMember1());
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
         * Sets the WhatsappReadWebhookData_providerMessageIdMember1 property value. Composed type representation for type {@link WhatsappReadWebhookDataProviderMessageIdMember1}
         * @param value Value to set for the WhatsappReadWebhookData_providerMessageIdMember1 property.
         */
        public void setWhatsappReadWebhookDataProviderMessageIdMember1(@jakarta.annotation.Nullable final WhatsappReadWebhookDataProviderMessageIdMember1 value) {
            this.backingStore.set("whatsappReadWebhookDataProviderMessageIdMember1", value);
        }
    }
}
