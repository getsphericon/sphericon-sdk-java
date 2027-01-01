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
 * A row of the report of campaigns
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CampaignRow implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link CampaignRow} and sets the default values.
     */
    public CampaignRow() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CampaignRow}
     */
    @jakarta.annotation.Nonnull
    public static CampaignRow createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CampaignRow();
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
     * Gets the campaignId property value. The campaign&apos;s id at its platform; null when only its name is known, or the row is of no campaign
     * @return a {@link CampaignRowCampaignId}
     */
    @jakarta.annotation.Nullable
    public CampaignRowCampaignId getCampaignId() {
        return this.backingStore.get("campaignId");
    }
    /**
     * Gets the campaignName property value. The campaign&apos;s name; null when only its id is known, or the row is of no campaign
     * @return a {@link CampaignRowCampaignName}
     */
    @jakarta.annotation.Nullable
    public CampaignRowCampaignName getCampaignName() {
        return this.backingStore.get("campaignName");
    }
    /**
     * Gets the clicks property value. How often the ads were clicked, as far as known; null when unknown
     * @return a {@link CampaignRowClicks}
     */
    @jakarta.annotation.Nullable
    public CampaignRowClicks getClicks() {
        return this.backingStore.get("clicks");
    }
    /**
     * Gets the costOfNewBuyer property value. Spend  new buyers, in the Reporting currency; null with no new buyer, or unless all the spend is in it
     * @return a {@link MoneyAmount}
     */
    @jakarta.annotation.Nullable
    public MoneyAmount getCostOfNewBuyer() {
        return this.backingStore.get("costOfNewBuyer");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(14);
        deserializerMap.put("campaignId", (n) -> { this.setCampaignId(n.getObjectValue(CampaignRowCampaignId::createFromDiscriminatorValue)); });
        deserializerMap.put("campaignName", (n) -> { this.setCampaignName(n.getObjectValue(CampaignRowCampaignName::createFromDiscriminatorValue)); });
        deserializerMap.put("clicks", (n) -> { this.setClicks(n.getObjectValue(CampaignRowClicks::createFromDiscriminatorValue)); });
        deserializerMap.put("costOfNewBuyer", (n) -> { this.setCostOfNewBuyer(n.getObjectValue(MoneyAmount::createFromDiscriminatorValue)); });
        deserializerMap.put("impressions", (n) -> { this.setImpressions(n.getObjectValue(CampaignRowImpressions::createFromDiscriminatorValue)); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(CampaignRowKind::forValue)); });
        deserializerMap.put("nameShared", (n) -> { this.setNameShared(n.getBooleanValue()); });
        deserializerMap.put("newBuyers", (n) -> { this.setNewBuyers(n.getIntegerValue()); });
        deserializerMap.put("newContacts", (n) -> { this.setNewContacts(n.getIntegerValue()); });
        deserializerMap.put("orders", (n) -> { this.setOrders(n.getIntegerValue()); });
        deserializerMap.put("overlap", (n) -> { this.setOverlap(n.getObjectValue(CampaignOverlap::createFromDiscriminatorValue)); });
        deserializerMap.put("returnOnAdSpend", (n) -> { this.setReturnOnAdSpend(n.getObjectValue(CampaignRowReturnOnAdSpend::createFromDiscriminatorValue)); });
        deserializerMap.put("revenue", (n) -> { this.setRevenue(n.getStringValue()); });
        deserializerMap.put("spend", (n) -> { this.setSpend(n.getCollectionOfObjectValues(CampaignAmount::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the impressions property value. How often the ads were shown, as far as known; null when unknown
     * @return a {@link CampaignRowImpressions}
     */
    @jakarta.annotation.Nullable
    public CampaignRowImpressions getImpressions() {
        return this.backingStore.get("impressions");
    }
    /**
     * Gets the kind property value. What a row of the report of campaigns is of
     * @return a {@link CampaignRowKind}
     */
    @jakarta.annotation.Nullable
    public CampaignRowKind getKind() {
        return this.backingStore.get("kind");
    }
    /**
     * Gets the nameShared property value. Several campaigns have this name, and visits gave it without `utm_id`. What came by it is in the row of thename; with an Order there, `costOfNewBuyer` and `returnOnAdSpend` of all of them are null. Add `utm_id` to the links
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNameShared() {
        return this.backingStore.get("nameShared");
    }
    /**
     * Gets the newBuyers property value. Contacts whose first Order ever was placed in the period
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getNewBuyers() {
        return this.backingStore.get("newBuyers");
    }
    /**
     * Gets the newContacts property value. Contacts whose first source came in the period
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getNewContacts() {
        return this.backingStore.get("newContacts");
    }
    /**
     * Gets the orders property value. Orders placed in the period, in the Reporting currency
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getOrders() {
        return this.backingStore.get("orders");
    }
    /**
     * Gets the overlap property value. The spend may be counted twice on these days; null with none
     * @return a {@link CampaignOverlap}
     */
    @jakarta.annotation.Nullable
    public CampaignOverlap getOverlap() {
        return this.backingStore.get("overlap");
    }
    /**
     * Gets the returnOnAdSpend property value. Revenue  spend; null unless all the spend is in the Reporting currency and above zero
     * @return a {@link CampaignRowReturnOnAdSpend}
     */
    @jakarta.annotation.Nullable
    public CampaignRowReturnOnAdSpend getReturnOnAdSpend() {
        return this.backingStore.get("returnOnAdSpend");
    }
    /**
     * Gets the revenue property value. What those Orders came to, less their refunds and cancellations to date, in the Reporting currency
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRevenue() {
        return this.backingStore.get("revenue");
    }
    /**
     * Gets the spend property value. What was spent, by currency. Empty when unknown, which is not zero.
     * @return a {@link java.util.List<CampaignAmount>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CampaignAmount> getSpend() {
        return this.backingStore.get("spend");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("campaignId", this.getCampaignId());
        writer.writeObjectValue("campaignName", this.getCampaignName());
        writer.writeObjectValue("clicks", this.getClicks());
        writer.writeObjectValue("costOfNewBuyer", this.getCostOfNewBuyer());
        writer.writeObjectValue("impressions", this.getImpressions());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeBooleanValue("nameShared", this.getNameShared());
        writer.writeIntegerValue("newBuyers", this.getNewBuyers());
        writer.writeIntegerValue("newContacts", this.getNewContacts());
        writer.writeIntegerValue("orders", this.getOrders());
        writer.writeObjectValue("overlap", this.getOverlap());
        writer.writeObjectValue("returnOnAdSpend", this.getReturnOnAdSpend());
        writer.writeStringValue("revenue", this.getRevenue());
        writer.writeCollectionOfObjectValues("spend", this.getSpend());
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
     * Sets the campaignId property value. The campaign&apos;s id at its platform; null when only its name is known, or the row is of no campaign
     * @param value Value to set for the campaignId property.
     */
    public void setCampaignId(@jakarta.annotation.Nullable final CampaignRowCampaignId value) {
        this.backingStore.set("campaignId", value);
    }
    /**
     * Sets the campaignName property value. The campaign&apos;s name; null when only its id is known, or the row is of no campaign
     * @param value Value to set for the campaignName property.
     */
    public void setCampaignName(@jakarta.annotation.Nullable final CampaignRowCampaignName value) {
        this.backingStore.set("campaignName", value);
    }
    /**
     * Sets the clicks property value. How often the ads were clicked, as far as known; null when unknown
     * @param value Value to set for the clicks property.
     */
    public void setClicks(@jakarta.annotation.Nullable final CampaignRowClicks value) {
        this.backingStore.set("clicks", value);
    }
    /**
     * Sets the costOfNewBuyer property value. Spend  new buyers, in the Reporting currency; null with no new buyer, or unless all the spend is in it
     * @param value Value to set for the costOfNewBuyer property.
     */
    public void setCostOfNewBuyer(@jakarta.annotation.Nullable final MoneyAmount value) {
        this.backingStore.set("costOfNewBuyer", value);
    }
    /**
     * Sets the impressions property value. How often the ads were shown, as far as known; null when unknown
     * @param value Value to set for the impressions property.
     */
    public void setImpressions(@jakarta.annotation.Nullable final CampaignRowImpressions value) {
        this.backingStore.set("impressions", value);
    }
    /**
     * Sets the kind property value. What a row of the report of campaigns is of
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final CampaignRowKind value) {
        this.backingStore.set("kind", value);
    }
    /**
     * Sets the nameShared property value. Several campaigns have this name, and visits gave it without `utm_id`. What came by it is in the row of thename; with an Order there, `costOfNewBuyer` and `returnOnAdSpend` of all of them are null. Add `utm_id` to the links
     * @param value Value to set for the nameShared property.
     */
    public void setNameShared(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("nameShared", value);
    }
    /**
     * Sets the newBuyers property value. Contacts whose first Order ever was placed in the period
     * @param value Value to set for the newBuyers property.
     */
    public void setNewBuyers(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("newBuyers", value);
    }
    /**
     * Sets the newContacts property value. Contacts whose first source came in the period
     * @param value Value to set for the newContacts property.
     */
    public void setNewContacts(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("newContacts", value);
    }
    /**
     * Sets the orders property value. Orders placed in the period, in the Reporting currency
     * @param value Value to set for the orders property.
     */
    public void setOrders(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("orders", value);
    }
    /**
     * Sets the overlap property value. The spend may be counted twice on these days; null with none
     * @param value Value to set for the overlap property.
     */
    public void setOverlap(@jakarta.annotation.Nullable final CampaignOverlap value) {
        this.backingStore.set("overlap", value);
    }
    /**
     * Sets the returnOnAdSpend property value. Revenue  spend; null unless all the spend is in the Reporting currency and above zero
     * @param value Value to set for the returnOnAdSpend property.
     */
    public void setReturnOnAdSpend(@jakarta.annotation.Nullable final CampaignRowReturnOnAdSpend value) {
        this.backingStore.set("returnOnAdSpend", value);
    }
    /**
     * Sets the revenue property value. What those Orders came to, less their refunds and cancellations to date, in the Reporting currency
     * @param value Value to set for the revenue property.
     */
    public void setRevenue(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("revenue", value);
    }
    /**
     * Sets the spend property value. What was spent, by currency. Empty when unknown, which is not zero.
     * @param value Value to set for the spend property.
     */
    public void setSpend(@jakarta.annotation.Nullable final java.util.List<CampaignAmount> value) {
        this.backingStore.set("spend", value);
    }
    /**
     * Composed type wrapper for classes {@link CampaignRowCampaignIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CampaignRowCampaignId implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link CampaignRowCampaignId} and sets the default values.
         */
        public CampaignRowCampaignId() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CampaignRowCampaignId}
         */
        @jakarta.annotation.Nonnull
        public static CampaignRowCampaignId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CampaignRowCampaignId result = new CampaignRowCampaignId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCampaignRowCampaignIdMember1(new CampaignRowCampaignIdMember1());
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
         * Gets the CampaignRow_campaignIdMember1 property value. Composed type representation for type {@link CampaignRowCampaignIdMember1}
         * @return a {@link CampaignRowCampaignIdMember1}
         */
        @jakarta.annotation.Nullable
        public CampaignRowCampaignIdMember1 getCampaignRowCampaignIdMember1() {
            return this.backingStore.get("campaignRowCampaignIdMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCampaignRowCampaignIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCampaignRowCampaignIdMember1());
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
                writer.writeObjectValue(null, this.getCampaignRowCampaignIdMember1());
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
         * Sets the CampaignRow_campaignIdMember1 property value. Composed type representation for type {@link CampaignRowCampaignIdMember1}
         * @param value Value to set for the CampaignRow_campaignIdMember1 property.
         */
        public void setCampaignRowCampaignIdMember1(@jakarta.annotation.Nullable final CampaignRowCampaignIdMember1 value) {
            this.backingStore.set("campaignRowCampaignIdMember1", value);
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
     * Composed type wrapper for classes {@link CampaignRowCampaignNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CampaignRowCampaignName implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link CampaignRowCampaignName} and sets the default values.
         */
        public CampaignRowCampaignName() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CampaignRowCampaignName}
         */
        @jakarta.annotation.Nonnull
        public static CampaignRowCampaignName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CampaignRowCampaignName result = new CampaignRowCampaignName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCampaignRowCampaignNameMember1(new CampaignRowCampaignNameMember1());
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
         * Gets the CampaignRow_campaignNameMember1 property value. Composed type representation for type {@link CampaignRowCampaignNameMember1}
         * @return a {@link CampaignRowCampaignNameMember1}
         */
        @jakarta.annotation.Nullable
        public CampaignRowCampaignNameMember1 getCampaignRowCampaignNameMember1() {
            return this.backingStore.get("campaignRowCampaignNameMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCampaignRowCampaignNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCampaignRowCampaignNameMember1());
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
                writer.writeObjectValue(null, this.getCampaignRowCampaignNameMember1());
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
         * Sets the CampaignRow_campaignNameMember1 property value. Composed type representation for type {@link CampaignRowCampaignNameMember1}
         * @param value Value to set for the CampaignRow_campaignNameMember1 property.
         */
        public void setCampaignRowCampaignNameMember1(@jakarta.annotation.Nullable final CampaignRowCampaignNameMember1 value) {
            this.backingStore.set("campaignRowCampaignNameMember1", value);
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
     * Composed type wrapper for classes {@link CampaignRowClicksMember1}, {@link Long}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CampaignRowClicks implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link CampaignRowClicks} and sets the default values.
         */
        public CampaignRowClicks() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CampaignRowClicks}
         */
        @jakarta.annotation.Nonnull
        public static CampaignRowClicks createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CampaignRowClicks result = new CampaignRowClicks();
            if (parseNode.getLongValue() != null) {
                result.setInt64(parseNode.getLongValue());
            } else {
                result.setCampaignRowClicksMember1(new CampaignRowClicksMember1());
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
         * Gets the CampaignRow_clicksMember1 property value. Composed type representation for type {@link CampaignRowClicksMember1}
         * @return a {@link CampaignRowClicksMember1}
         */
        @jakarta.annotation.Nullable
        public CampaignRowClicksMember1 getCampaignRowClicksMember1() {
            return this.backingStore.get("campaignRowClicksMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCampaignRowClicksMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCampaignRowClicksMember1());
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
                writer.writeObjectValue(null, this.getCampaignRowClicksMember1());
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
         * Sets the CampaignRow_clicksMember1 property value. Composed type representation for type {@link CampaignRowClicksMember1}
         * @param value Value to set for the CampaignRow_clicksMember1 property.
         */
        public void setCampaignRowClicksMember1(@jakarta.annotation.Nullable final CampaignRowClicksMember1 value) {
            this.backingStore.set("campaignRowClicksMember1", value);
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
     * Composed type wrapper for classes {@link CampaignRowImpressionsMember1}, {@link Long}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CampaignRowImpressions implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link CampaignRowImpressions} and sets the default values.
         */
        public CampaignRowImpressions() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CampaignRowImpressions}
         */
        @jakarta.annotation.Nonnull
        public static CampaignRowImpressions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CampaignRowImpressions result = new CampaignRowImpressions();
            if (parseNode.getLongValue() != null) {
                result.setInt64(parseNode.getLongValue());
            } else {
                result.setCampaignRowImpressionsMember1(new CampaignRowImpressionsMember1());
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
         * Gets the CampaignRow_impressionsMember1 property value. Composed type representation for type {@link CampaignRowImpressionsMember1}
         * @return a {@link CampaignRowImpressionsMember1}
         */
        @jakarta.annotation.Nullable
        public CampaignRowImpressionsMember1 getCampaignRowImpressionsMember1() {
            return this.backingStore.get("campaignRowImpressionsMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCampaignRowImpressionsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCampaignRowImpressionsMember1());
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
                writer.writeObjectValue(null, this.getCampaignRowImpressionsMember1());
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
         * Sets the CampaignRow_impressionsMember1 property value. Composed type representation for type {@link CampaignRowImpressionsMember1}
         * @param value Value to set for the CampaignRow_impressionsMember1 property.
         */
        public void setCampaignRowImpressionsMember1(@jakarta.annotation.Nullable final CampaignRowImpressionsMember1 value) {
            this.backingStore.set("campaignRowImpressionsMember1", value);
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
     * Composed type wrapper for classes {@link CampaignRowReturnOnAdSpendMember1}, {@link Double}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CampaignRowReturnOnAdSpend implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link CampaignRowReturnOnAdSpend} and sets the default values.
         */
        public CampaignRowReturnOnAdSpend() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CampaignRowReturnOnAdSpend}
         */
        @jakarta.annotation.Nonnull
        public static CampaignRowReturnOnAdSpend createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CampaignRowReturnOnAdSpend result = new CampaignRowReturnOnAdSpend();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setCampaignRowReturnOnAdSpendMember1(new CampaignRowReturnOnAdSpendMember1());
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
         * Gets the CampaignRow_returnOnAdSpendMember1 property value. Composed type representation for type {@link CampaignRowReturnOnAdSpendMember1}
         * @return a {@link CampaignRowReturnOnAdSpendMember1}
         */
        @jakarta.annotation.Nullable
        public CampaignRowReturnOnAdSpendMember1 getCampaignRowReturnOnAdSpendMember1() {
            return this.backingStore.get("campaignRowReturnOnAdSpendMember1");
        }
        /**
         * Gets the double property value. Composed type representation for type {@link Double}
         * @return a {@link Double}
         */
        @jakarta.annotation.Nullable
        public Double getDouble() {
            return this.backingStore.get("double");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCampaignRowReturnOnAdSpendMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCampaignRowReturnOnAdSpendMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDouble() != null) {
                writer.writeDoubleValue(null, this.getDouble());
            } else {
                writer.writeObjectValue(null, this.getCampaignRowReturnOnAdSpendMember1());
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
         * Sets the CampaignRow_returnOnAdSpendMember1 property value. Composed type representation for type {@link CampaignRowReturnOnAdSpendMember1}
         * @param value Value to set for the CampaignRow_returnOnAdSpendMember1 property.
         */
        public void setCampaignRowReturnOnAdSpendMember1(@jakarta.annotation.Nullable final CampaignRowReturnOnAdSpendMember1 value) {
            this.backingStore.set("campaignRowReturnOnAdSpendMember1", value);
        }
        /**
         * Sets the double property value. Composed type representation for type {@link Double}
         * @param value Value to set for the double property.
         */
        public void setDouble(@jakarta.annotation.Nullable final Double value) {
            this.backingStore.set("double", value);
        }
    }
}
