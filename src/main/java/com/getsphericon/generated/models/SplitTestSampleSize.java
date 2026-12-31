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
 * A Split test&apos;s group size against the size needed
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SplitTestSampleSize implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link SplitTestSampleSize} and sets the default values.
     */
    public SplitTestSampleSize() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SplitTestSampleSize}
     */
    @jakarta.annotation.Nonnull
    public static SplitTestSampleSize createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SplitTestSampleSize();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("lift", (n) -> { this.setLift(n.getDoubleValue()); });
        deserializerMap.put("needed", (n) -> { this.setNeeded(n.getIntegerValue()); });
        deserializerMap.put("perVariant", (n) -> { this.setPerVariant(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lift property value. The relative lift `needed` is for (01)
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLift() {
        return this.backingStore.get("lift");
    }
    /**
     * Gets the needed property value. Messages per Variant needed to see `lift` on the recent click rate (two-sided alpha 0.05, power 0.8); absent without recent clicks
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getNeeded() {
        return this.backingStore.get("needed");
    }
    /**
     * Gets the perVariant property value. Test recipients per Variant
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPerVariant() {
        return this.backingStore.get("perVariant");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("lift", this.getLift());
        writer.writeIntegerValue("needed", this.getNeeded());
        writer.writeIntegerValue("perVariant", this.getPerVariant());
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
     * Sets the lift property value. The relative lift `needed` is for (01)
     * @param value Value to set for the lift property.
     */
    public void setLift(@jakarta.annotation.Nullable final Double value) {
        this.backingStore.set("lift", value);
    }
    /**
     * Sets the needed property value. Messages per Variant needed to see `lift` on the recent click rate (two-sided alpha 0.05, power 0.8); absent without recent clicks
     * @param value Value to set for the needed property.
     */
    public void setNeeded(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("needed", value);
    }
    /**
     * Sets the perVariant property value. Test recipients per Variant
     * @param value Value to set for the perVariant property.
     */
    public void setPerVariant(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("perVariant", value);
    }
}
