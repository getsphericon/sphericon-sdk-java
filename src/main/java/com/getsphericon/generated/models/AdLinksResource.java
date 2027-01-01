package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * The link suffixes of the ad platforms, and whether visits tagged by them arrive
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AdLinksResource implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link AdLinksResource} and sets the default values.
     */
    public AdLinksResource() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AdLinksResource}
     */
    @jakarta.annotation.Nonnull
    public static AdLinksResource createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AdLinksResource();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("lastTaggedAt", (n) -> { this.setLastTaggedAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        deserializerMap.put("links", (n) -> { this.setLinks(n.getCollectionOfObjectValues(AdLink::createFromDiscriminatorValue)); });
        deserializerMap.put("period", (n) -> { this.setPeriod(n.getObjectValue(AnalyticsDays::createFromDiscriminatorValue)); });
        deserializerMap.put("untagged", (n) -> { this.setUntagged(n.getCollectionOfObjectValues(UntaggedPaidVisits::createFromDiscriminatorValue)); });
        deserializerMap.put("untaggedVisits", (n) -> { this.setUntaggedVisits(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lastTaggedAt property value. When the last visit of the period with a `utm_id` came; null when none did
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getLastTaggedAt() {
        return this.backingStore.get("lastTaggedAt");
    }
    /**
     * Gets the links property value. The links property
     * @return a {@link java.util.List<AdLink>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AdLink> getLinks() {
        return this.backingStore.get("links");
    }
    /**
     * Gets the period property value. The Report days the arrivals are read over: the last 30
     * @return a {@link AnalyticsDays}
     */
    @jakarta.annotation.Nullable
    public AnalyticsDays getPeriod() {
        return this.backingStore.get("period");
    }
    /**
     * Gets the untagged property value. The largest groups of them, 20 at most
     * @return a {@link java.util.List<UntaggedPaidVisits>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<UntaggedPaidVisits> getUntagged() {
        return this.backingStore.get("untagged");
    }
    /**
     * Gets the untaggedVisits property value. The paid visits of the period that came without a `utm_id`
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getUntaggedVisits() {
        return this.backingStore.get("untaggedVisits");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("lastTaggedAt", this.getLastTaggedAt());
        writer.writeCollectionOfObjectValues("links", this.getLinks());
        writer.writeObjectValue("period", this.getPeriod());
        writer.writeCollectionOfObjectValues("untagged", this.getUntagged());
        writer.writeIntegerValue("untaggedVisits", this.getUntaggedVisits());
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
     * Sets the lastTaggedAt property value. When the last visit of the period with a `utm_id` came; null when none did
     * @param value Value to set for the lastTaggedAt property.
     */
    public void setLastTaggedAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("lastTaggedAt", value);
    }
    /**
     * Sets the links property value. The links property
     * @param value Value to set for the links property.
     */
    public void setLinks(@jakarta.annotation.Nullable final java.util.List<AdLink> value) {
        this.backingStore.set("links", value);
    }
    /**
     * Sets the period property value. The Report days the arrivals are read over: the last 30
     * @param value Value to set for the period property.
     */
    public void setPeriod(@jakarta.annotation.Nullable final AnalyticsDays value) {
        this.backingStore.set("period", value);
    }
    /**
     * Sets the untagged property value. The largest groups of them, 20 at most
     * @param value Value to set for the untagged property.
     */
    public void setUntagged(@jakarta.annotation.Nullable final java.util.List<UntaggedPaidVisits> value) {
        this.backingStore.set("untagged", value);
    }
    /**
     * Sets the untaggedVisits property value. The paid visits of the period that came without a `utm_id`
     * @param value Value to set for the untaggedVisits property.
     */
    public void setUntaggedVisits(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("untaggedVisits", value);
    }
}
