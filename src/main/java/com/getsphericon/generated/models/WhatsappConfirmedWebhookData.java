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
 * The data of `whatsapp.confirmed` (ADR 0077)
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhatsappConfirmedWebhookData implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link WhatsappConfirmedWebhookData} and sets the default values.
     */
    public WhatsappConfirmedWebhookData() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WhatsappConfirmedWebhookData}
     */
    @jakarta.annotation.Nonnull
    public static WhatsappConfirmedWebhookData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WhatsappConfirmedWebhookData();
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
     * Gets the brand property value. The brand the person agreed to hear from, on an imported Confirmation
     * @return a {@link WhatsappConfirmedWebhookDataBrand}
     */
    @jakarta.annotation.Nullable
    public WhatsappConfirmedWebhookDataBrand getBrand() {
        return this.backingStore.get("brand");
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("brand", (n) -> { this.setBrand(n.getObjectValue(WhatsappConfirmedWebhookDataBrand::createFromDiscriminatorValue)); });
        deserializerMap.put("contactId", (n) -> { this.setContactId(n.getObjectValue(EntityId::createFromDiscriminatorValue)); });
        deserializerMap.put("liftedRefusal", (n) -> { this.setLiftedRefusal(n.getObjectValue(WhatsappConfirmedWebhookDataLiftedRefusal::createFromDiscriminatorValue)); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getStringValue()); });
        deserializerMap.put("provenance", (n) -> { this.setProvenance(n.getEnumValue(ConfirmationProvenance::forValue)); });
        deserializerMap.put("source", (n) -> { this.setSource(n.getObjectValue(WhatsappConfirmedWebhookDataSource::createFromDiscriminatorValue)); });
        deserializerMap.put("wording", (n) -> { this.setWording(n.getObjectValue(WhatsappConfirmedWebhookDataWording::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the liftedRefusal property value. Whether a keyword Confirmation also lifted a WhatsApp opt-out. Null for imported and earlier proof.
     * @return a {@link WhatsappConfirmedWebhookDataLiftedRefusal}
     */
    @jakarta.annotation.Nullable
    public WhatsappConfirmedWebhookDataLiftedRefusal getLiftedRefusal() {
        return this.backingStore.get("liftedRefusal");
    }
    /**
     * Gets the phone property value. The confirmed number in E.164
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPhone() {
        return this.backingStore.get("phone");
    }
    /**
     * Gets the provenance property value. How a Confirmation was obtained, strongest first: a double opt-in (the person clicked the link), a keyword (the person texted START), imported (consent an API client or an import collected itself, with its evidence), grandfathered (a prior basis asserted when confirmed opt-in was turned on), carried (the email Confirmation of the Contact&apos;s previous address, which followed it to a new one; the weakest). A Confirmation is replaced only by a stronger one.
     * @return a {@link ConfirmationProvenance}
     */
    @jakarta.annotation.Nullable
    public ConfirmationProvenance getProvenance() {
        return this.backingStore.get("provenance");
    }
    /**
     * Gets the source property value. Where the consent was collected, on an imported Confirmation
     * @return a {@link WhatsappConfirmedWebhookDataSource}
     */
    @jakarta.annotation.Nullable
    public WhatsappConfirmedWebhookDataSource getSource() {
        return this.backingStore.get("source");
    }
    /**
     * Gets the wording property value. The wording the person was shown, on an imported Confirmation
     * @return a {@link WhatsappConfirmedWebhookDataWording}
     */
    @jakarta.annotation.Nullable
    public WhatsappConfirmedWebhookDataWording getWording() {
        return this.backingStore.get("wording");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("brand", this.getBrand());
        writer.writeObjectValue("contactId", this.getContactId());
        writer.writeObjectValue("liftedRefusal", this.getLiftedRefusal());
        writer.writeStringValue("phone", this.getPhone());
        writer.writeEnumValue("provenance", this.getProvenance());
        writer.writeObjectValue("source", this.getSource());
        writer.writeObjectValue("wording", this.getWording());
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
     * Sets the brand property value. The brand the person agreed to hear from, on an imported Confirmation
     * @param value Value to set for the brand property.
     */
    public void setBrand(@jakarta.annotation.Nullable final WhatsappConfirmedWebhookDataBrand value) {
        this.backingStore.set("brand", value);
    }
    /**
     * Sets the contactId property value. The contactId property
     * @param value Value to set for the contactId property.
     */
    public void setContactId(@jakarta.annotation.Nullable final EntityId value) {
        this.backingStore.set("contactId", value);
    }
    /**
     * Sets the liftedRefusal property value. Whether a keyword Confirmation also lifted a WhatsApp opt-out. Null for imported and earlier proof.
     * @param value Value to set for the liftedRefusal property.
     */
    public void setLiftedRefusal(@jakarta.annotation.Nullable final WhatsappConfirmedWebhookDataLiftedRefusal value) {
        this.backingStore.set("liftedRefusal", value);
    }
    /**
     * Sets the phone property value. The confirmed number in E.164
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("phone", value);
    }
    /**
     * Sets the provenance property value. How a Confirmation was obtained, strongest first: a double opt-in (the person clicked the link), a keyword (the person texted START), imported (consent an API client or an import collected itself, with its evidence), grandfathered (a prior basis asserted when confirmed opt-in was turned on), carried (the email Confirmation of the Contact&apos;s previous address, which followed it to a new one; the weakest). A Confirmation is replaced only by a stronger one.
     * @param value Value to set for the provenance property.
     */
    public void setProvenance(@jakarta.annotation.Nullable final ConfirmationProvenance value) {
        this.backingStore.set("provenance", value);
    }
    /**
     * Sets the source property value. Where the consent was collected, on an imported Confirmation
     * @param value Value to set for the source property.
     */
    public void setSource(@jakarta.annotation.Nullable final WhatsappConfirmedWebhookDataSource value) {
        this.backingStore.set("source", value);
    }
    /**
     * Sets the wording property value. The wording the person was shown, on an imported Confirmation
     * @param value Value to set for the wording property.
     */
    public void setWording(@jakarta.annotation.Nullable final WhatsappConfirmedWebhookDataWording value) {
        this.backingStore.set("wording", value);
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WhatsappConfirmedWebhookDataBrandMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WhatsappConfirmedWebhookDataBrand implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link WhatsappConfirmedWebhookDataBrand} and sets the default values.
         */
        public WhatsappConfirmedWebhookDataBrand() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WhatsappConfirmedWebhookDataBrand}
         */
        @jakarta.annotation.Nonnull
        public static WhatsappConfirmedWebhookDataBrand createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WhatsappConfirmedWebhookDataBrand result = new WhatsappConfirmedWebhookDataBrand();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWhatsappConfirmedWebhookDataBrandMember1(new WhatsappConfirmedWebhookDataBrandMember1());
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
            if (this.getWhatsappConfirmedWebhookDataBrandMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWhatsappConfirmedWebhookDataBrandMember1());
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
         * Gets the WhatsappConfirmedWebhookData_brandMember1 property value. Composed type representation for type {@link WhatsappConfirmedWebhookDataBrandMember1}
         * @return a {@link WhatsappConfirmedWebhookDataBrandMember1}
         */
        @jakarta.annotation.Nullable
        public WhatsappConfirmedWebhookDataBrandMember1 getWhatsappConfirmedWebhookDataBrandMember1() {
            return this.backingStore.get("whatsappConfirmedWebhookDataBrandMember1");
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
                writer.writeObjectValue(null, this.getWhatsappConfirmedWebhookDataBrandMember1());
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
         * Sets the WhatsappConfirmedWebhookData_brandMember1 property value. Composed type representation for type {@link WhatsappConfirmedWebhookDataBrandMember1}
         * @param value Value to set for the WhatsappConfirmedWebhookData_brandMember1 property.
         */
        public void setWhatsappConfirmedWebhookDataBrandMember1(@jakarta.annotation.Nullable final WhatsappConfirmedWebhookDataBrandMember1 value) {
            this.backingStore.set("whatsappConfirmedWebhookDataBrandMember1", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link Boolean}, {@link WhatsappConfirmedWebhookDataLiftedRefusalMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WhatsappConfirmedWebhookDataLiftedRefusal implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link WhatsappConfirmedWebhookDataLiftedRefusal} and sets the default values.
         */
        public WhatsappConfirmedWebhookDataLiftedRefusal() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WhatsappConfirmedWebhookDataLiftedRefusal}
         */
        @jakarta.annotation.Nonnull
        public static WhatsappConfirmedWebhookDataLiftedRefusal createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WhatsappConfirmedWebhookDataLiftedRefusal result = new WhatsappConfirmedWebhookDataLiftedRefusal();
            if (parseNode.getBooleanValue() != null) {
                result.setBoolean(parseNode.getBooleanValue());
            } else {
                result.setWhatsappConfirmedWebhookDataLiftedRefusalMember1(new WhatsappConfirmedWebhookDataLiftedRefusalMember1());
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
         * Gets the boolean property value. Composed type representation for type {@link Boolean}
         * @return a {@link Boolean}
         */
        @jakarta.annotation.Nullable
        public Boolean getBoolean() {
            return this.backingStore.get("boolean");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWhatsappConfirmedWebhookDataLiftedRefusalMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWhatsappConfirmedWebhookDataLiftedRefusalMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the WhatsappConfirmedWebhookData_liftedRefusalMember1 property value. Composed type representation for type {@link WhatsappConfirmedWebhookDataLiftedRefusalMember1}
         * @return a {@link WhatsappConfirmedWebhookDataLiftedRefusalMember1}
         */
        @jakarta.annotation.Nullable
        public WhatsappConfirmedWebhookDataLiftedRefusalMember1 getWhatsappConfirmedWebhookDataLiftedRefusalMember1() {
            return this.backingStore.get("whatsappConfirmedWebhookDataLiftedRefusalMember1");
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getBoolean() != null) {
                writer.writeBooleanValue(null, this.getBoolean());
            } else {
                writer.writeObjectValue(null, this.getWhatsappConfirmedWebhookDataLiftedRefusalMember1());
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
         * Sets the boolean property value. Composed type representation for type {@link Boolean}
         * @param value Value to set for the boolean property.
         */
        public void setBoolean(@jakarta.annotation.Nullable final Boolean value) {
            this.backingStore.set("boolean", value);
        }
        /**
         * Sets the WhatsappConfirmedWebhookData_liftedRefusalMember1 property value. Composed type representation for type {@link WhatsappConfirmedWebhookDataLiftedRefusalMember1}
         * @param value Value to set for the WhatsappConfirmedWebhookData_liftedRefusalMember1 property.
         */
        public void setWhatsappConfirmedWebhookDataLiftedRefusalMember1(@jakarta.annotation.Nullable final WhatsappConfirmedWebhookDataLiftedRefusalMember1 value) {
            this.backingStore.set("whatsappConfirmedWebhookDataLiftedRefusalMember1", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WhatsappConfirmedWebhookDataSourceMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WhatsappConfirmedWebhookDataSource implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link WhatsappConfirmedWebhookDataSource} and sets the default values.
         */
        public WhatsappConfirmedWebhookDataSource() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WhatsappConfirmedWebhookDataSource}
         */
        @jakarta.annotation.Nonnull
        public static WhatsappConfirmedWebhookDataSource createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WhatsappConfirmedWebhookDataSource result = new WhatsappConfirmedWebhookDataSource();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWhatsappConfirmedWebhookDataSourceMember1(new WhatsappConfirmedWebhookDataSourceMember1());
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
            if (this.getWhatsappConfirmedWebhookDataSourceMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWhatsappConfirmedWebhookDataSourceMember1());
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
         * Gets the WhatsappConfirmedWebhookData_sourceMember1 property value. Composed type representation for type {@link WhatsappConfirmedWebhookDataSourceMember1}
         * @return a {@link WhatsappConfirmedWebhookDataSourceMember1}
         */
        @jakarta.annotation.Nullable
        public WhatsappConfirmedWebhookDataSourceMember1 getWhatsappConfirmedWebhookDataSourceMember1() {
            return this.backingStore.get("whatsappConfirmedWebhookDataSourceMember1");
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
                writer.writeObjectValue(null, this.getWhatsappConfirmedWebhookDataSourceMember1());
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
         * Sets the WhatsappConfirmedWebhookData_sourceMember1 property value. Composed type representation for type {@link WhatsappConfirmedWebhookDataSourceMember1}
         * @param value Value to set for the WhatsappConfirmedWebhookData_sourceMember1 property.
         */
        public void setWhatsappConfirmedWebhookDataSourceMember1(@jakarta.annotation.Nullable final WhatsappConfirmedWebhookDataSourceMember1 value) {
            this.backingStore.set("whatsappConfirmedWebhookDataSourceMember1", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WhatsappConfirmedWebhookDataWordingMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WhatsappConfirmedWebhookDataWording implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link WhatsappConfirmedWebhookDataWording} and sets the default values.
         */
        public WhatsappConfirmedWebhookDataWording() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WhatsappConfirmedWebhookDataWording}
         */
        @jakarta.annotation.Nonnull
        public static WhatsappConfirmedWebhookDataWording createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WhatsappConfirmedWebhookDataWording result = new WhatsappConfirmedWebhookDataWording();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWhatsappConfirmedWebhookDataWordingMember1(new WhatsappConfirmedWebhookDataWordingMember1());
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
            if (this.getWhatsappConfirmedWebhookDataWordingMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWhatsappConfirmedWebhookDataWordingMember1());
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
         * Gets the WhatsappConfirmedWebhookData_wordingMember1 property value. Composed type representation for type {@link WhatsappConfirmedWebhookDataWordingMember1}
         * @return a {@link WhatsappConfirmedWebhookDataWordingMember1}
         */
        @jakarta.annotation.Nullable
        public WhatsappConfirmedWebhookDataWordingMember1 getWhatsappConfirmedWebhookDataWordingMember1() {
            return this.backingStore.get("whatsappConfirmedWebhookDataWordingMember1");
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
                writer.writeObjectValue(null, this.getWhatsappConfirmedWebhookDataWordingMember1());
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
         * Sets the WhatsappConfirmedWebhookData_wordingMember1 property value. Composed type representation for type {@link WhatsappConfirmedWebhookDataWordingMember1}
         * @param value Value to set for the WhatsappConfirmedWebhookData_wordingMember1 property.
         */
        public void setWhatsappConfirmedWebhookDataWordingMember1(@jakarta.annotation.Nullable final WhatsappConfirmedWebhookDataWordingMember1 value) {
            this.backingStore.set("whatsappConfirmedWebhookDataWordingMember1", value);
        }
    }
}
