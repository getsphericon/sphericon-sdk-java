package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Paid visits of one tagging that came without a `utm_id`
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UntaggedPaidVisits implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link UntaggedPaidVisits} and sets the default values.
     */
    public UntaggedPaidVisits() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UntaggedPaidVisits}
     */
    @jakarta.annotation.Nonnull
    public static UntaggedPaidVisits createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UntaggedPaidVisits();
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
     * Gets the campaign property value. `utm_campaign`, empty when the address had none
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCampaign() {
        return this.backingStore.get("campaign");
    }
    /**
     * Gets the clickId property value. `gclid`, `msclkid` or `ttclid` when the ad&apos;s platform added that click ID, else empty
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getClickId() {
        return this.backingStore.get("clickId");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("campaign", (n) -> { this.setCampaign(n.getStringValue()); });
        deserializerMap.put("clickId", (n) -> { this.setClickId(n.getStringValue()); });
        deserializerMap.put("lastAt", (n) -> { this.setLastAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("medium", (n) -> { this.setMedium(n.getStringValue()); });
        deserializerMap.put("source", (n) -> { this.setSource(n.getStringValue()); });
        deserializerMap.put("visits", (n) -> { this.setVisits(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lastAt property value. The lastAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastAt() {
        return this.backingStore.get("lastAt");
    }
    /**
     * Gets the medium property value. `utm_medium`, empty when the address had none
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMedium() {
        return this.backingStore.get("medium");
    }
    /**
     * Gets the source property value. `utm_source`, empty when the address had none
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSource() {
        return this.backingStore.get("source");
    }
    /**
     * Gets the visits property value. The visits property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getVisits() {
        return this.backingStore.get("visits");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("campaign", this.getCampaign());
        writer.writeStringValue("clickId", this.getClickId());
        writer.writeOffsetDateTimeValue("lastAt", this.getLastAt());
        writer.writeStringValue("medium", this.getMedium());
        writer.writeStringValue("source", this.getSource());
        writer.writeIntegerValue("visits", this.getVisits());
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
     * Sets the campaign property value. `utm_campaign`, empty when the address had none
     * @param value Value to set for the campaign property.
     */
    public void setCampaign(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("campaign", value);
    }
    /**
     * Sets the clickId property value. `gclid`, `msclkid` or `ttclid` when the ad&apos;s platform added that click ID, else empty
     * @param value Value to set for the clickId property.
     */
    public void setClickId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("clickId", value);
    }
    /**
     * Sets the lastAt property value. The lastAt property
     * @param value Value to set for the lastAt property.
     */
    public void setLastAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("lastAt", value);
    }
    /**
     * Sets the medium property value. `utm_medium`, empty when the address had none
     * @param value Value to set for the medium property.
     */
    public void setMedium(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("medium", value);
    }
    /**
     * Sets the source property value. `utm_source`, empty when the address had none
     * @param value Value to set for the source property.
     */
    public void setSource(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("source", value);
    }
    /**
     * Sets the visits property value. The visits property
     * @param value Value to set for the visits property.
     */
    public void setVisits(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("visits", value);
    }
}
