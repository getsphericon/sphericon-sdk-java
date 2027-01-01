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
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * What one advertising campaign spent on one day, as one origin gave it
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AdSpendResource implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link AdSpendResource} and sets the default values.
     */
    public AdSpendResource() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AdSpendResource}
     */
    @jakarta.annotation.Nonnull
    public static AdSpendResource createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AdSpendResource();
    }
    /**
     * Gets the accountId property value. The ad account; null when the origin named none
     * @return a {@link AdSpendResourceAccountId}
     */
    @jakarta.annotation.Nullable
    public AdSpendResourceAccountId getAccountId() {
        return this.backingStore.get("accountId");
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
     * Gets the campaignId property value. The campaign&apos;s id at its platform; null when the origin gave only the name
     * @return a {@link AdSpendResourceCampaignId}
     */
    @jakarta.annotation.Nullable
    public AdSpendResourceCampaignId getCampaignId() {
        return this.backingStore.get("campaignId");
    }
    /**
     * Gets the campaignName property value. The campaign&apos;s name; null when the origin gave only the id
     * @return a {@link AdSpendResourceCampaignName}
     */
    @jakarta.annotation.Nullable
    public AdSpendResourceCampaignName getCampaignName() {
        return this.backingStore.get("campaignName");
    }
    /**
     * Gets the clicks property value. How often the ads were clicked; null when unknown
     * @return a {@link AdSpendResourceClicks}
     */
    @jakarta.annotation.Nullable
    public AdSpendResourceClicks getClicks() {
        return this.backingStore.get("clicks");
    }
    /**
     * Gets the createdAt property value. Creation timestamp
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.backingStore.get("createdAt");
    }
    /**
     * Gets the currency property value. The currency of `spend`
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.backingStore.get("currency");
    }
    /**
     * Gets the day property value. The day, in the ad account&apos;s own time zone
     * @return a {@link LocalDate}
     */
    @jakarta.annotation.Nullable
    public LocalDate getDay() {
        return this.backingStore.get("day");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("accountId", (n) -> { this.setAccountId(n.getObjectValue(AdSpendResourceAccountId::createFromDiscriminatorValue)); });
        deserializerMap.put("campaignId", (n) -> { this.setCampaignId(n.getObjectValue(AdSpendResourceCampaignId::createFromDiscriminatorValue)); });
        deserializerMap.put("campaignName", (n) -> { this.setCampaignName(n.getObjectValue(AdSpendResourceCampaignName::createFromDiscriminatorValue)); });
        deserializerMap.put("clicks", (n) -> { this.setClicks(n.getObjectValue(AdSpendResourceClicks::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("day", (n) -> { this.setDay(n.getLocalDateValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("impressions", (n) -> { this.setImpressions(n.getObjectValue(AdSpendResourceImpressions::createFromDiscriminatorValue)); });
        deserializerMap.put("origin", (n) -> { this.setOrigin(n.getEnumValue(AdSpendOrigin::forValue)); });
        deserializerMap.put("spend", (n) -> { this.setSpend(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. Unique identifier: it stays when the row is sent again
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.backingStore.get("id");
    }
    /**
     * Gets the impressions property value. How often the ads were shown; null when unknown
     * @return a {@link AdSpendResourceImpressions}
     */
    @jakarta.annotation.Nullable
    public AdSpendResourceImpressions getImpressions() {
        return this.backingStore.get("impressions");
    }
    /**
     * Gets the origin property value. Where the row came from. Rows of two origins stand side by side, unless a Connection replaces the others
     * @return a {@link AdSpendOrigin}
     */
    @jakarta.annotation.Nullable
    public AdSpendOrigin getOrigin() {
        return this.backingStore.get("origin");
    }
    /**
     * Gets the spend property value. What the campaign spent that day
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSpend() {
        return this.backingStore.get("spend");
    }
    /**
     * Gets the updatedAt property value. Last update timestamp
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.backingStore.get("updatedAt");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("accountId", this.getAccountId());
        writer.writeObjectValue("campaignId", this.getCampaignId());
        writer.writeObjectValue("campaignName", this.getCampaignName());
        writer.writeObjectValue("clicks", this.getClicks());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeLocalDateValue("day", this.getDay());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("impressions", this.getImpressions());
        writer.writeEnumValue("origin", this.getOrigin());
        writer.writeStringValue("spend", this.getSpend());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the accountId property value. The ad account; null when the origin named none
     * @param value Value to set for the accountId property.
     */
    public void setAccountId(@jakarta.annotation.Nullable final AdSpendResourceAccountId value) {
        this.backingStore.set("accountId", value);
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
     * Sets the campaignId property value. The campaign&apos;s id at its platform; null when the origin gave only the name
     * @param value Value to set for the campaignId property.
     */
    public void setCampaignId(@jakarta.annotation.Nullable final AdSpendResourceCampaignId value) {
        this.backingStore.set("campaignId", value);
    }
    /**
     * Sets the campaignName property value. The campaign&apos;s name; null when the origin gave only the id
     * @param value Value to set for the campaignName property.
     */
    public void setCampaignName(@jakarta.annotation.Nullable final AdSpendResourceCampaignName value) {
        this.backingStore.set("campaignName", value);
    }
    /**
     * Sets the clicks property value. How often the ads were clicked; null when unknown
     * @param value Value to set for the clicks property.
     */
    public void setClicks(@jakarta.annotation.Nullable final AdSpendResourceClicks value) {
        this.backingStore.set("clicks", value);
    }
    /**
     * Sets the createdAt property value. Creation timestamp
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("createdAt", value);
    }
    /**
     * Sets the currency property value. The currency of `spend`
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("currency", value);
    }
    /**
     * Sets the day property value. The day, in the ad account&apos;s own time zone
     * @param value Value to set for the day property.
     */
    public void setDay(@jakarta.annotation.Nullable final LocalDate value) {
        this.backingStore.set("day", value);
    }
    /**
     * Sets the id property value. Unique identifier: it stays when the row is sent again
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("id", value);
    }
    /**
     * Sets the impressions property value. How often the ads were shown; null when unknown
     * @param value Value to set for the impressions property.
     */
    public void setImpressions(@jakarta.annotation.Nullable final AdSpendResourceImpressions value) {
        this.backingStore.set("impressions", value);
    }
    /**
     * Sets the origin property value. Where the row came from. Rows of two origins stand side by side, unless a Connection replaces the others
     * @param value Value to set for the origin property.
     */
    public void setOrigin(@jakarta.annotation.Nullable final AdSpendOrigin value) {
        this.backingStore.set("origin", value);
    }
    /**
     * Sets the spend property value. What the campaign spent that day
     * @param value Value to set for the spend property.
     */
    public void setSpend(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("spend", value);
    }
    /**
     * Sets the updatedAt property value. Last update timestamp
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("updatedAt", value);
    }
    /**
     * Composed type wrapper for classes {@link AdSpendResourceAccountIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AdSpendResourceAccountId implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link AdSpendResourceAccountId} and sets the default values.
         */
        public AdSpendResourceAccountId() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AdSpendResourceAccountId}
         */
        @jakarta.annotation.Nonnull
        public static AdSpendResourceAccountId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AdSpendResourceAccountId result = new AdSpendResourceAccountId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setAdSpendResourceAccountIdMember1(new AdSpendResourceAccountIdMember1());
            }
            return result;
        }
        /**
         * Gets the AdSpendResource_accountIdMember1 property value. Composed type representation for type {@link AdSpendResourceAccountIdMember1}
         * @return a {@link AdSpendResourceAccountIdMember1}
         */
        @jakarta.annotation.Nullable
        public AdSpendResourceAccountIdMember1 getAdSpendResourceAccountIdMember1() {
            return this.backingStore.get("adSpendResourceAccountIdMember1");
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
            if (this.getAdSpendResourceAccountIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAdSpendResourceAccountIdMember1());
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
                writer.writeObjectValue(null, this.getAdSpendResourceAccountIdMember1());
            }
        }
        /**
         * Sets the AdSpendResource_accountIdMember1 property value. Composed type representation for type {@link AdSpendResourceAccountIdMember1}
         * @param value Value to set for the AdSpendResource_accountIdMember1 property.
         */
        public void setAdSpendResourceAccountIdMember1(@jakarta.annotation.Nullable final AdSpendResourceAccountIdMember1 value) {
            this.backingStore.set("adSpendResourceAccountIdMember1", value);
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
    }
    /**
     * Composed type wrapper for classes {@link AdSpendResourceCampaignIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AdSpendResourceCampaignId implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link AdSpendResourceCampaignId} and sets the default values.
         */
        public AdSpendResourceCampaignId() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AdSpendResourceCampaignId}
         */
        @jakarta.annotation.Nonnull
        public static AdSpendResourceCampaignId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AdSpendResourceCampaignId result = new AdSpendResourceCampaignId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setAdSpendResourceCampaignIdMember1(new AdSpendResourceCampaignIdMember1());
            }
            return result;
        }
        /**
         * Gets the AdSpendResource_campaignIdMember1 property value. Composed type representation for type {@link AdSpendResourceCampaignIdMember1}
         * @return a {@link AdSpendResourceCampaignIdMember1}
         */
        @jakarta.annotation.Nullable
        public AdSpendResourceCampaignIdMember1 getAdSpendResourceCampaignIdMember1() {
            return this.backingStore.get("adSpendResourceCampaignIdMember1");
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
            if (this.getAdSpendResourceCampaignIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAdSpendResourceCampaignIdMember1());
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
                writer.writeObjectValue(null, this.getAdSpendResourceCampaignIdMember1());
            }
        }
        /**
         * Sets the AdSpendResource_campaignIdMember1 property value. Composed type representation for type {@link AdSpendResourceCampaignIdMember1}
         * @param value Value to set for the AdSpendResource_campaignIdMember1 property.
         */
        public void setAdSpendResourceCampaignIdMember1(@jakarta.annotation.Nullable final AdSpendResourceCampaignIdMember1 value) {
            this.backingStore.set("adSpendResourceCampaignIdMember1", value);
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
    }
    /**
     * Composed type wrapper for classes {@link AdSpendResourceCampaignNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AdSpendResourceCampaignName implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link AdSpendResourceCampaignName} and sets the default values.
         */
        public AdSpendResourceCampaignName() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AdSpendResourceCampaignName}
         */
        @jakarta.annotation.Nonnull
        public static AdSpendResourceCampaignName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AdSpendResourceCampaignName result = new AdSpendResourceCampaignName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setAdSpendResourceCampaignNameMember1(new AdSpendResourceCampaignNameMember1());
            }
            return result;
        }
        /**
         * Gets the AdSpendResource_campaignNameMember1 property value. Composed type representation for type {@link AdSpendResourceCampaignNameMember1}
         * @return a {@link AdSpendResourceCampaignNameMember1}
         */
        @jakarta.annotation.Nullable
        public AdSpendResourceCampaignNameMember1 getAdSpendResourceCampaignNameMember1() {
            return this.backingStore.get("adSpendResourceCampaignNameMember1");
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
            if (this.getAdSpendResourceCampaignNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAdSpendResourceCampaignNameMember1());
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
                writer.writeObjectValue(null, this.getAdSpendResourceCampaignNameMember1());
            }
        }
        /**
         * Sets the AdSpendResource_campaignNameMember1 property value. Composed type representation for type {@link AdSpendResourceCampaignNameMember1}
         * @param value Value to set for the AdSpendResource_campaignNameMember1 property.
         */
        public void setAdSpendResourceCampaignNameMember1(@jakarta.annotation.Nullable final AdSpendResourceCampaignNameMember1 value) {
            this.backingStore.set("adSpendResourceCampaignNameMember1", value);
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
    }
    /**
     * Composed type wrapper for classes {@link AdSpendResourceClicksMember1}, {@link Long}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AdSpendResourceClicks implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link AdSpendResourceClicks} and sets the default values.
         */
        public AdSpendResourceClicks() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AdSpendResourceClicks}
         */
        @jakarta.annotation.Nonnull
        public static AdSpendResourceClicks createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AdSpendResourceClicks result = new AdSpendResourceClicks();
            if (parseNode.getLongValue() != null) {
                result.setInt64(parseNode.getLongValue());
            } else {
                result.setAdSpendResourceClicksMember1(new AdSpendResourceClicksMember1());
            }
            return result;
        }
        /**
         * Gets the AdSpendResource_clicksMember1 property value. Composed type representation for type {@link AdSpendResourceClicksMember1}
         * @return a {@link AdSpendResourceClicksMember1}
         */
        @jakarta.annotation.Nullable
        public AdSpendResourceClicksMember1 getAdSpendResourceClicksMember1() {
            return this.backingStore.get("adSpendResourceClicksMember1");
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
            if (this.getAdSpendResourceClicksMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAdSpendResourceClicksMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the int64 property value. Composed type representation for type {@link Long}
         * @return a {@link Long}
         */
        @jakarta.annotation.Nullable
        public Long getInt64() {
            return this.backingStore.get("int64");
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInt64() != null) {
                writer.writeLongValue(null, this.getInt64());
            } else {
                writer.writeObjectValue(null, this.getAdSpendResourceClicksMember1());
            }
        }
        /**
         * Sets the AdSpendResource_clicksMember1 property value. Composed type representation for type {@link AdSpendResourceClicksMember1}
         * @param value Value to set for the AdSpendResource_clicksMember1 property.
         */
        public void setAdSpendResourceClicksMember1(@jakarta.annotation.Nullable final AdSpendResourceClicksMember1 value) {
            this.backingStore.set("adSpendResourceClicksMember1", value);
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
         * Sets the int64 property value. Composed type representation for type {@link Long}
         * @param value Value to set for the int64 property.
         */
        public void setInt64(@jakarta.annotation.Nullable final Long value) {
            this.backingStore.set("int64", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link AdSpendResourceImpressionsMember1}, {@link Long}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AdSpendResourceImpressions implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link AdSpendResourceImpressions} and sets the default values.
         */
        public AdSpendResourceImpressions() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AdSpendResourceImpressions}
         */
        @jakarta.annotation.Nonnull
        public static AdSpendResourceImpressions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AdSpendResourceImpressions result = new AdSpendResourceImpressions();
            if (parseNode.getLongValue() != null) {
                result.setInt64(parseNode.getLongValue());
            } else {
                result.setAdSpendResourceImpressionsMember1(new AdSpendResourceImpressionsMember1());
            }
            return result;
        }
        /**
         * Gets the AdSpendResource_impressionsMember1 property value. Composed type representation for type {@link AdSpendResourceImpressionsMember1}
         * @return a {@link AdSpendResourceImpressionsMember1}
         */
        @jakarta.annotation.Nullable
        public AdSpendResourceImpressionsMember1 getAdSpendResourceImpressionsMember1() {
            return this.backingStore.get("adSpendResourceImpressionsMember1");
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
            if (this.getAdSpendResourceImpressionsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAdSpendResourceImpressionsMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the int64 property value. Composed type representation for type {@link Long}
         * @return a {@link Long}
         */
        @jakarta.annotation.Nullable
        public Long getInt64() {
            return this.backingStore.get("int64");
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInt64() != null) {
                writer.writeLongValue(null, this.getInt64());
            } else {
                writer.writeObjectValue(null, this.getAdSpendResourceImpressionsMember1());
            }
        }
        /**
         * Sets the AdSpendResource_impressionsMember1 property value. Composed type representation for type {@link AdSpendResourceImpressionsMember1}
         * @param value Value to set for the AdSpendResource_impressionsMember1 property.
         */
        public void setAdSpendResourceImpressionsMember1(@jakarta.annotation.Nullable final AdSpendResourceImpressionsMember1 value) {
            this.backingStore.set("adSpendResourceImpressionsMember1", value);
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
         * Sets the int64 property value. Composed type representation for type {@link Long}
         * @param value Value to set for the int64 property.
         */
        public void setInt64(@jakarta.annotation.Nullable final Long value) {
            this.backingStore.set("int64", value);
        }
    }
}
