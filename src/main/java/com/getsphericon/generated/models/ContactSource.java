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
 * What brought a contact to the site, or the lead it left in an ad platform&apos;s form. The campaign and the UTM parameters are as the address or the platform gave them, null when not given
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ContactSource implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link ContactSource} and sets the default values.
     */
    public ContactSource() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ContactSource}
     */
    @jakarta.annotation.Nonnull
    public static ContactSource createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ContactSource();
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
     * Gets the automationId property value. The automation, for the kind `message`
     * @return a {@link EntityId}
     */
    @jakarta.annotation.Nullable
    public EntityId getAutomationId() {
        return this.backingStore.get("automationId");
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
     * Gets the broadcastId property value. The broadcast, for the kind `message`
     * @return a {@link EntityId}
     */
    @jakarta.annotation.Nullable
    public EntityId getBroadcastId() {
        return this.backingStore.get("broadcastId");
    }
    /**
     * Gets the campaignId property value. The campaign&apos;s id: `utm_id` or the lead&apos;s
     * @return a {@link ContactSourceCampaignId}
     */
    @jakarta.annotation.Nullable
    public ContactSourceCampaignId getCampaignId() {
        return this.backingStore.get("campaignId");
    }
    /**
     * Gets the campaignName property value. The campaign&apos;s name: `utm_campaign` or the lead&apos;s
     * @return a {@link ContactSourceCampaignName}
     */
    @jakarta.annotation.Nullable
    public ContactSourceCampaignName getCampaignName() {
        return this.backingStore.get("campaignName");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("automationId", (n) -> { this.setAutomationId(n.getObjectValue(EntityId::createFromDiscriminatorValue)); });
        deserializerMap.put("broadcastId", (n) -> { this.setBroadcastId(n.getObjectValue(EntityId::createFromDiscriminatorValue)); });
        deserializerMap.put("campaignId", (n) -> { this.setCampaignId(n.getObjectValue(ContactSourceCampaignId::createFromDiscriminatorValue)); });
        deserializerMap.put("campaignName", (n) -> { this.setCampaignName(n.getObjectValue(ContactSourceCampaignName::createFromDiscriminatorValue)); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(ContactSourceKind::forValue)); });
        deserializerMap.put("occurredAt", (n) -> { this.setOccurredAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("referrer", (n) -> { this.setReferrer(n.getObjectValue(ContactSourceReferrer::createFromDiscriminatorValue)); });
        deserializerMap.put("utmContent", (n) -> { this.setUtmContent(n.getObjectValue(ContactSourceUtmContent::createFromDiscriminatorValue)); });
        deserializerMap.put("utmMedium", (n) -> { this.setUtmMedium(n.getObjectValue(ContactSourceUtmMedium::createFromDiscriminatorValue)); });
        deserializerMap.put("utmSource", (n) -> { this.setUtmSource(n.getObjectValue(ContactSourceUtmSource::createFromDiscriminatorValue)); });
        deserializerMap.put("utmTerm", (n) -> { this.setUtmTerm(n.getObjectValue(ContactSourceUtmTerm::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the kind property value. What it is
     * @return a {@link ContactSourceKind}
     */
    @jakarta.annotation.Nullable
    public ContactSourceKind getKind() {
        return this.backingStore.get("kind");
    }
    /**
     * Gets the occurredAt property value. When the visit started or the lead was left
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getOccurredAt() {
        return this.backingStore.get("occurredAt");
    }
    /**
     * Gets the referrer property value. The page before the visit, without its query
     * @return a {@link ContactSourceReferrer}
     */
    @jakarta.annotation.Nullable
    public ContactSourceReferrer getReferrer() {
        return this.backingStore.get("referrer");
    }
    /**
     * Gets the utmContent property value. `utm_content`
     * @return a {@link ContactSourceUtmContent}
     */
    @jakarta.annotation.Nullable
    public ContactSourceUtmContent getUtmContent() {
        return this.backingStore.get("utmContent");
    }
    /**
     * Gets the utmMedium property value. `utm_medium`
     * @return a {@link ContactSourceUtmMedium}
     */
    @jakarta.annotation.Nullable
    public ContactSourceUtmMedium getUtmMedium() {
        return this.backingStore.get("utmMedium");
    }
    /**
     * Gets the utmSource property value. `utm_source`
     * @return a {@link ContactSourceUtmSource}
     */
    @jakarta.annotation.Nullable
    public ContactSourceUtmSource getUtmSource() {
        return this.backingStore.get("utmSource");
    }
    /**
     * Gets the utmTerm property value. `utm_term`
     * @return a {@link ContactSourceUtmTerm}
     */
    @jakarta.annotation.Nullable
    public ContactSourceUtmTerm getUtmTerm() {
        return this.backingStore.get("utmTerm");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("automationId", this.getAutomationId());
        writer.writeObjectValue("broadcastId", this.getBroadcastId());
        writer.writeObjectValue("campaignId", this.getCampaignId());
        writer.writeObjectValue("campaignName", this.getCampaignName());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeOffsetDateTimeValue("occurredAt", this.getOccurredAt());
        writer.writeObjectValue("referrer", this.getReferrer());
        writer.writeObjectValue("utmContent", this.getUtmContent());
        writer.writeObjectValue("utmMedium", this.getUtmMedium());
        writer.writeObjectValue("utmSource", this.getUtmSource());
        writer.writeObjectValue("utmTerm", this.getUtmTerm());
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
     * Sets the automationId property value. The automation, for the kind `message`
     * @param value Value to set for the automationId property.
     */
    public void setAutomationId(@jakarta.annotation.Nullable final EntityId value) {
        this.backingStore.set("automationId", value);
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
     * Sets the broadcastId property value. The broadcast, for the kind `message`
     * @param value Value to set for the broadcastId property.
     */
    public void setBroadcastId(@jakarta.annotation.Nullable final EntityId value) {
        this.backingStore.set("broadcastId", value);
    }
    /**
     * Sets the campaignId property value. The campaign&apos;s id: `utm_id` or the lead&apos;s
     * @param value Value to set for the campaignId property.
     */
    public void setCampaignId(@jakarta.annotation.Nullable final ContactSourceCampaignId value) {
        this.backingStore.set("campaignId", value);
    }
    /**
     * Sets the campaignName property value. The campaign&apos;s name: `utm_campaign` or the lead&apos;s
     * @param value Value to set for the campaignName property.
     */
    public void setCampaignName(@jakarta.annotation.Nullable final ContactSourceCampaignName value) {
        this.backingStore.set("campaignName", value);
    }
    /**
     * Sets the kind property value. What it is
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final ContactSourceKind value) {
        this.backingStore.set("kind", value);
    }
    /**
     * Sets the occurredAt property value. When the visit started or the lead was left
     * @param value Value to set for the occurredAt property.
     */
    public void setOccurredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("occurredAt", value);
    }
    /**
     * Sets the referrer property value. The page before the visit, without its query
     * @param value Value to set for the referrer property.
     */
    public void setReferrer(@jakarta.annotation.Nullable final ContactSourceReferrer value) {
        this.backingStore.set("referrer", value);
    }
    /**
     * Sets the utmContent property value. `utm_content`
     * @param value Value to set for the utmContent property.
     */
    public void setUtmContent(@jakarta.annotation.Nullable final ContactSourceUtmContent value) {
        this.backingStore.set("utmContent", value);
    }
    /**
     * Sets the utmMedium property value. `utm_medium`
     * @param value Value to set for the utmMedium property.
     */
    public void setUtmMedium(@jakarta.annotation.Nullable final ContactSourceUtmMedium value) {
        this.backingStore.set("utmMedium", value);
    }
    /**
     * Sets the utmSource property value. `utm_source`
     * @param value Value to set for the utmSource property.
     */
    public void setUtmSource(@jakarta.annotation.Nullable final ContactSourceUtmSource value) {
        this.backingStore.set("utmSource", value);
    }
    /**
     * Sets the utmTerm property value. `utm_term`
     * @param value Value to set for the utmTerm property.
     */
    public void setUtmTerm(@jakarta.annotation.Nullable final ContactSourceUtmTerm value) {
        this.backingStore.set("utmTerm", value);
    }
    /**
     * Composed type wrapper for classes {@link ContactSourceCampaignIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactSourceCampaignId implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link ContactSourceCampaignId} and sets the default values.
         */
        public ContactSourceCampaignId() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactSourceCampaignId}
         */
        @jakarta.annotation.Nonnull
        public static ContactSourceCampaignId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactSourceCampaignId result = new ContactSourceCampaignId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactSourceCampaignIdMember1(new ContactSourceCampaignIdMember1());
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
         * Gets the ContactSource_campaignIdMember1 property value. Composed type representation for type {@link ContactSourceCampaignIdMember1}
         * @return a {@link ContactSourceCampaignIdMember1}
         */
        @jakarta.annotation.Nullable
        public ContactSourceCampaignIdMember1 getContactSourceCampaignIdMember1() {
            return this.backingStore.get("contactSourceCampaignIdMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactSourceCampaignIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactSourceCampaignIdMember1());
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
                writer.writeObjectValue(null, this.getContactSourceCampaignIdMember1());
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
         * Sets the ContactSource_campaignIdMember1 property value. Composed type representation for type {@link ContactSourceCampaignIdMember1}
         * @param value Value to set for the ContactSource_campaignIdMember1 property.
         */
        public void setContactSourceCampaignIdMember1(@jakarta.annotation.Nullable final ContactSourceCampaignIdMember1 value) {
            this.backingStore.set("contactSourceCampaignIdMember1", value);
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.backingStore.set("string", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link ContactSourceCampaignNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactSourceCampaignName implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link ContactSourceCampaignName} and sets the default values.
         */
        public ContactSourceCampaignName() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactSourceCampaignName}
         */
        @jakarta.annotation.Nonnull
        public static ContactSourceCampaignName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactSourceCampaignName result = new ContactSourceCampaignName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactSourceCampaignNameMember1(new ContactSourceCampaignNameMember1());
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
         * Gets the ContactSource_campaignNameMember1 property value. Composed type representation for type {@link ContactSourceCampaignNameMember1}
         * @return a {@link ContactSourceCampaignNameMember1}
         */
        @jakarta.annotation.Nullable
        public ContactSourceCampaignNameMember1 getContactSourceCampaignNameMember1() {
            return this.backingStore.get("contactSourceCampaignNameMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactSourceCampaignNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactSourceCampaignNameMember1());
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
                writer.writeObjectValue(null, this.getContactSourceCampaignNameMember1());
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
         * Sets the ContactSource_campaignNameMember1 property value. Composed type representation for type {@link ContactSourceCampaignNameMember1}
         * @param value Value to set for the ContactSource_campaignNameMember1 property.
         */
        public void setContactSourceCampaignNameMember1(@jakarta.annotation.Nullable final ContactSourceCampaignNameMember1 value) {
            this.backingStore.set("contactSourceCampaignNameMember1", value);
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.backingStore.set("string", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link ContactSourceReferrerMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactSourceReferrer implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link ContactSourceReferrer} and sets the default values.
         */
        public ContactSourceReferrer() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactSourceReferrer}
         */
        @jakarta.annotation.Nonnull
        public static ContactSourceReferrer createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactSourceReferrer result = new ContactSourceReferrer();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactSourceReferrerMember1(new ContactSourceReferrerMember1());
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
         * Gets the ContactSource_referrerMember1 property value. Composed type representation for type {@link ContactSourceReferrerMember1}
         * @return a {@link ContactSourceReferrerMember1}
         */
        @jakarta.annotation.Nullable
        public ContactSourceReferrerMember1 getContactSourceReferrerMember1() {
            return this.backingStore.get("contactSourceReferrerMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactSourceReferrerMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactSourceReferrerMember1());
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
                writer.writeObjectValue(null, this.getContactSourceReferrerMember1());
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
         * Sets the ContactSource_referrerMember1 property value. Composed type representation for type {@link ContactSourceReferrerMember1}
         * @param value Value to set for the ContactSource_referrerMember1 property.
         */
        public void setContactSourceReferrerMember1(@jakarta.annotation.Nullable final ContactSourceReferrerMember1 value) {
            this.backingStore.set("contactSourceReferrerMember1", value);
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.backingStore.set("string", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link ContactSourceUtmContentMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactSourceUtmContent implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link ContactSourceUtmContent} and sets the default values.
         */
        public ContactSourceUtmContent() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactSourceUtmContent}
         */
        @jakarta.annotation.Nonnull
        public static ContactSourceUtmContent createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactSourceUtmContent result = new ContactSourceUtmContent();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactSourceUtmContentMember1(new ContactSourceUtmContentMember1());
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
         * Gets the ContactSource_utmContentMember1 property value. Composed type representation for type {@link ContactSourceUtmContentMember1}
         * @return a {@link ContactSourceUtmContentMember1}
         */
        @jakarta.annotation.Nullable
        public ContactSourceUtmContentMember1 getContactSourceUtmContentMember1() {
            return this.backingStore.get("contactSourceUtmContentMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactSourceUtmContentMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactSourceUtmContentMember1());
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
                writer.writeObjectValue(null, this.getContactSourceUtmContentMember1());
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
         * Sets the ContactSource_utmContentMember1 property value. Composed type representation for type {@link ContactSourceUtmContentMember1}
         * @param value Value to set for the ContactSource_utmContentMember1 property.
         */
        public void setContactSourceUtmContentMember1(@jakarta.annotation.Nullable final ContactSourceUtmContentMember1 value) {
            this.backingStore.set("contactSourceUtmContentMember1", value);
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.backingStore.set("string", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link ContactSourceUtmMediumMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactSourceUtmMedium implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link ContactSourceUtmMedium} and sets the default values.
         */
        public ContactSourceUtmMedium() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactSourceUtmMedium}
         */
        @jakarta.annotation.Nonnull
        public static ContactSourceUtmMedium createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactSourceUtmMedium result = new ContactSourceUtmMedium();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactSourceUtmMediumMember1(new ContactSourceUtmMediumMember1());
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
         * Gets the ContactSource_utmMediumMember1 property value. Composed type representation for type {@link ContactSourceUtmMediumMember1}
         * @return a {@link ContactSourceUtmMediumMember1}
         */
        @jakarta.annotation.Nullable
        public ContactSourceUtmMediumMember1 getContactSourceUtmMediumMember1() {
            return this.backingStore.get("contactSourceUtmMediumMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactSourceUtmMediumMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactSourceUtmMediumMember1());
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
                writer.writeObjectValue(null, this.getContactSourceUtmMediumMember1());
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
         * Sets the ContactSource_utmMediumMember1 property value. Composed type representation for type {@link ContactSourceUtmMediumMember1}
         * @param value Value to set for the ContactSource_utmMediumMember1 property.
         */
        public void setContactSourceUtmMediumMember1(@jakarta.annotation.Nullable final ContactSourceUtmMediumMember1 value) {
            this.backingStore.set("contactSourceUtmMediumMember1", value);
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.backingStore.set("string", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link ContactSourceUtmSourceMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactSourceUtmSource implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link ContactSourceUtmSource} and sets the default values.
         */
        public ContactSourceUtmSource() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactSourceUtmSource}
         */
        @jakarta.annotation.Nonnull
        public static ContactSourceUtmSource createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactSourceUtmSource result = new ContactSourceUtmSource();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactSourceUtmSourceMember1(new ContactSourceUtmSourceMember1());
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
         * Gets the ContactSource_utmSourceMember1 property value. Composed type representation for type {@link ContactSourceUtmSourceMember1}
         * @return a {@link ContactSourceUtmSourceMember1}
         */
        @jakarta.annotation.Nullable
        public ContactSourceUtmSourceMember1 getContactSourceUtmSourceMember1() {
            return this.backingStore.get("contactSourceUtmSourceMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactSourceUtmSourceMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactSourceUtmSourceMember1());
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
                writer.writeObjectValue(null, this.getContactSourceUtmSourceMember1());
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
         * Sets the ContactSource_utmSourceMember1 property value. Composed type representation for type {@link ContactSourceUtmSourceMember1}
         * @param value Value to set for the ContactSource_utmSourceMember1 property.
         */
        public void setContactSourceUtmSourceMember1(@jakarta.annotation.Nullable final ContactSourceUtmSourceMember1 value) {
            this.backingStore.set("contactSourceUtmSourceMember1", value);
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.backingStore.set("string", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link ContactSourceUtmTermMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactSourceUtmTerm implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link ContactSourceUtmTerm} and sets the default values.
         */
        public ContactSourceUtmTerm() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactSourceUtmTerm}
         */
        @jakarta.annotation.Nonnull
        public static ContactSourceUtmTerm createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactSourceUtmTerm result = new ContactSourceUtmTerm();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactSourceUtmTermMember1(new ContactSourceUtmTermMember1());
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
         * Gets the ContactSource_utmTermMember1 property value. Composed type representation for type {@link ContactSourceUtmTermMember1}
         * @return a {@link ContactSourceUtmTermMember1}
         */
        @jakarta.annotation.Nullable
        public ContactSourceUtmTermMember1 getContactSourceUtmTermMember1() {
            return this.backingStore.get("contactSourceUtmTermMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactSourceUtmTermMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactSourceUtmTermMember1());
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
                writer.writeObjectValue(null, this.getContactSourceUtmTermMember1());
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
         * Sets the ContactSource_utmTermMember1 property value. Composed type representation for type {@link ContactSourceUtmTermMember1}
         * @param value Value to set for the ContactSource_utmTermMember1 property.
         */
        public void setContactSourceUtmTermMember1(@jakarta.annotation.Nullable final ContactSourceUtmTermMember1 value) {
            this.backingStore.set("contactSourceUtmTermMember1", value);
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
