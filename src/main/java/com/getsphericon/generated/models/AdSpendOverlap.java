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
 * A place that holds ad spend of the same campaigns and days.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AdSpendOverlap implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link AdSpendOverlap} and sets the default values.
     */
    public AdSpendOverlap() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AdSpendOverlap}
     */
    @jakarta.annotation.Nonnull
    public static AdSpendOverlap createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AdSpendOverlap();
    }
    /**
     * Gets the accountId property value. The ad account; null for the rows of none.
     * @return a {@link AdSpendOverlapAccountId}
     */
    @jakarta.annotation.Nullable
    public AdSpendOverlapAccountId getAccountId() {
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
     * Gets the campaigns property value. The first campaigns, by name, or by id where there is none.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getCampaigns() {
        return this.backingStore.get("campaigns");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("accountId", (n) -> { this.setAccountId(n.getObjectValue(AdSpendOverlapAccountId::createFromDiscriminatorValue)); });
        deserializerMap.put("campaigns", (n) -> { this.setCampaigns(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("moreCampaigns", (n) -> { this.setMoreCampaigns(n.getIntegerValue()); });
        deserializerMap.put("origin", (n) -> { this.setOrigin(n.getEnumValue(AdSpendOrigin::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the moreCampaigns property value. How many campaigns there are beyond those.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMoreCampaigns() {
        return this.backingStore.get("moreCampaigns");
    }
    /**
     * Gets the origin property value. Who gave it.
     * @return a {@link AdSpendOrigin}
     */
    @jakarta.annotation.Nullable
    public AdSpendOrigin getOrigin() {
        return this.backingStore.get("origin");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("accountId", this.getAccountId());
        writer.writeCollectionOfPrimitiveValues("campaigns", this.getCampaigns());
        writer.writeIntegerValue("moreCampaigns", this.getMoreCampaigns());
        writer.writeEnumValue("origin", this.getOrigin());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the accountId property value. The ad account; null for the rows of none.
     * @param value Value to set for the accountId property.
     */
    public void setAccountId(@jakarta.annotation.Nullable final AdSpendOverlapAccountId value) {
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
     * Sets the campaigns property value. The first campaigns, by name, or by id where there is none.
     * @param value Value to set for the campaigns property.
     */
    public void setCampaigns(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.backingStore.set("campaigns", value);
    }
    /**
     * Sets the moreCampaigns property value. How many campaigns there are beyond those.
     * @param value Value to set for the moreCampaigns property.
     */
    public void setMoreCampaigns(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("moreCampaigns", value);
    }
    /**
     * Sets the origin property value. Who gave it.
     * @param value Value to set for the origin property.
     */
    public void setOrigin(@jakarta.annotation.Nullable final AdSpendOrigin value) {
        this.backingStore.set("origin", value);
    }
    /**
     * Composed type wrapper for classes {@link AdSpendOverlapAccountIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AdSpendOverlapAccountId implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link AdSpendOverlapAccountId} and sets the default values.
         */
        public AdSpendOverlapAccountId() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AdSpendOverlapAccountId}
         */
        @jakarta.annotation.Nonnull
        public static AdSpendOverlapAccountId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AdSpendOverlapAccountId result = new AdSpendOverlapAccountId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setAdSpendOverlapAccountIdMember1(new AdSpendOverlapAccountIdMember1());
            }
            return result;
        }
        /**
         * Gets the AdSpendOverlap_accountIdMember1 property value. Composed type representation for type {@link AdSpendOverlapAccountIdMember1}
         * @return a {@link AdSpendOverlapAccountIdMember1}
         */
        @jakarta.annotation.Nullable
        public AdSpendOverlapAccountIdMember1 getAdSpendOverlapAccountIdMember1() {
            return this.backingStore.get("adSpendOverlapAccountIdMember1");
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
            if (this.getAdSpendOverlapAccountIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAdSpendOverlapAccountIdMember1());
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
                writer.writeObjectValue(null, this.getAdSpendOverlapAccountIdMember1());
            }
        }
        /**
         * Sets the AdSpendOverlap_accountIdMember1 property value. Composed type representation for type {@link AdSpendOverlapAccountIdMember1}
         * @param value Value to set for the AdSpendOverlap_accountIdMember1 property.
         */
        public void setAdSpendOverlapAccountIdMember1(@jakarta.annotation.Nullable final AdSpendOverlapAccountIdMember1 value) {
            this.backingStore.set("adSpendOverlapAccountIdMember1", value);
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
}
