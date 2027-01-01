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
 * What campaigns cost and brought in the period
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CampaignFigures implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link CampaignFigures} and sets the default values.
     */
    public CampaignFigures() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CampaignFigures}
     */
    @jakarta.annotation.Nonnull
    public static CampaignFigures createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CampaignFigures();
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
     * Gets the clicks property value. How often the ads were clicked, as far as known; null when unknown
     * @return a {@link CampaignFiguresClicks}
     */
    @jakarta.annotation.Nullable
    public CampaignFiguresClicks getClicks() {
        return this.backingStore.get("clicks");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("clicks", (n) -> { this.setClicks(n.getObjectValue(CampaignFiguresClicks::createFromDiscriminatorValue)); });
        deserializerMap.put("impressions", (n) -> { this.setImpressions(n.getObjectValue(CampaignFiguresImpressions::createFromDiscriminatorValue)); });
        deserializerMap.put("newBuyers", (n) -> { this.setNewBuyers(n.getIntegerValue()); });
        deserializerMap.put("newContacts", (n) -> { this.setNewContacts(n.getIntegerValue()); });
        deserializerMap.put("orders", (n) -> { this.setOrders(n.getIntegerValue()); });
        deserializerMap.put("revenue", (n) -> { this.setRevenue(n.getStringValue()); });
        deserializerMap.put("spend", (n) -> { this.setSpend(n.getCollectionOfObjectValues(CampaignAmount::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the impressions property value. How often the ads were shown, as far as known; null when unknown
     * @return a {@link CampaignFiguresImpressions}
     */
    @jakarta.annotation.Nullable
    public CampaignFiguresImpressions getImpressions() {
        return this.backingStore.get("impressions");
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
        writer.writeObjectValue("clicks", this.getClicks());
        writer.writeObjectValue("impressions", this.getImpressions());
        writer.writeIntegerValue("newBuyers", this.getNewBuyers());
        writer.writeIntegerValue("newContacts", this.getNewContacts());
        writer.writeIntegerValue("orders", this.getOrders());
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
     * Sets the clicks property value. How often the ads were clicked, as far as known; null when unknown
     * @param value Value to set for the clicks property.
     */
    public void setClicks(@jakarta.annotation.Nullable final CampaignFiguresClicks value) {
        this.backingStore.set("clicks", value);
    }
    /**
     * Sets the impressions property value. How often the ads were shown, as far as known; null when unknown
     * @param value Value to set for the impressions property.
     */
    public void setImpressions(@jakarta.annotation.Nullable final CampaignFiguresImpressions value) {
        this.backingStore.set("impressions", value);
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
     * Composed type wrapper for classes {@link CampaignFiguresClicksMember1}, {@link Long}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CampaignFiguresClicks implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link CampaignFiguresClicks} and sets the default values.
         */
        public CampaignFiguresClicks() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CampaignFiguresClicks}
         */
        @jakarta.annotation.Nonnull
        public static CampaignFiguresClicks createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CampaignFiguresClicks result = new CampaignFiguresClicks();
            if (parseNode.getLongValue() != null) {
                result.setInt64(parseNode.getLongValue());
            } else {
                result.setCampaignFiguresClicksMember1(new CampaignFiguresClicksMember1());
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
         * Gets the CampaignFigures_clicksMember1 property value. Composed type representation for type {@link CampaignFiguresClicksMember1}
         * @return a {@link CampaignFiguresClicksMember1}
         */
        @jakarta.annotation.Nullable
        public CampaignFiguresClicksMember1 getCampaignFiguresClicksMember1() {
            return this.backingStore.get("campaignFiguresClicksMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCampaignFiguresClicksMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCampaignFiguresClicksMember1());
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
                writer.writeObjectValue(null, this.getCampaignFiguresClicksMember1());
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
         * Sets the CampaignFigures_clicksMember1 property value. Composed type representation for type {@link CampaignFiguresClicksMember1}
         * @param value Value to set for the CampaignFigures_clicksMember1 property.
         */
        public void setCampaignFiguresClicksMember1(@jakarta.annotation.Nullable final CampaignFiguresClicksMember1 value) {
            this.backingStore.set("campaignFiguresClicksMember1", value);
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
     * Composed type wrapper for classes {@link CampaignFiguresImpressionsMember1}, {@link Long}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CampaignFiguresImpressions implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link CampaignFiguresImpressions} and sets the default values.
         */
        public CampaignFiguresImpressions() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CampaignFiguresImpressions}
         */
        @jakarta.annotation.Nonnull
        public static CampaignFiguresImpressions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CampaignFiguresImpressions result = new CampaignFiguresImpressions();
            if (parseNode.getLongValue() != null) {
                result.setInt64(parseNode.getLongValue());
            } else {
                result.setCampaignFiguresImpressionsMember1(new CampaignFiguresImpressionsMember1());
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
         * Gets the CampaignFigures_impressionsMember1 property value. Composed type representation for type {@link CampaignFiguresImpressionsMember1}
         * @return a {@link CampaignFiguresImpressionsMember1}
         */
        @jakarta.annotation.Nullable
        public CampaignFiguresImpressionsMember1 getCampaignFiguresImpressionsMember1() {
            return this.backingStore.get("campaignFiguresImpressionsMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCampaignFiguresImpressionsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCampaignFiguresImpressionsMember1());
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
                writer.writeObjectValue(null, this.getCampaignFiguresImpressionsMember1());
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
         * Sets the CampaignFigures_impressionsMember1 property value. Composed type representation for type {@link CampaignFiguresImpressionsMember1}
         * @param value Value to set for the CampaignFigures_impressionsMember1 property.
         */
        public void setCampaignFiguresImpressionsMember1(@jakarta.annotation.Nullable final CampaignFiguresImpressionsMember1 value) {
            this.backingStore.set("campaignFiguresImpressionsMember1", value);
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
