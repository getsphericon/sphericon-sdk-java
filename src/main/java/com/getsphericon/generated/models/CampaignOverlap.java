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
 * The days more than one origin holds spend of a campaign for, which is added up
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CampaignOverlap implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link CampaignOverlap} and sets the default values.
     */
    public CampaignOverlap() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CampaignOverlap}
     */
    @jakarta.annotation.Nonnull
    public static CampaignOverlap createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CampaignOverlap();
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
     * Gets the days property value. Runs of days without a gap
     * @return a {@link java.util.List<AnalyticsDays>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AnalyticsDays> getDays() {
        return this.backingStore.get("days");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("days", (n) -> { this.setDays(n.getCollectionOfObjectValues(AnalyticsDays::createFromDiscriminatorValue)); });
        deserializerMap.put("origins", (n) -> { this.setOrigins(n.getCollectionOfEnumValues(AdSpendOrigin::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the origins property value. The origins property
     * @return a {@link java.util.List<AdSpendOrigin>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AdSpendOrigin> getOrigins() {
        return this.backingStore.get("origins");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("days", this.getDays());
        writer.writeCollectionOfEnumValues("origins", this.getOrigins());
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
     * Sets the days property value. Runs of days without a gap
     * @param value Value to set for the days property.
     */
    public void setDays(@jakarta.annotation.Nullable final java.util.List<AnalyticsDays> value) {
        this.backingStore.set("days", value);
    }
    /**
     * Sets the origins property value. The origins property
     * @param value Value to set for the origins property.
     */
    public void setOrigins(@jakarta.annotation.Nullable final java.util.List<AdSpendOrigin> value) {
        this.backingStore.set("origins", value);
    }
}
