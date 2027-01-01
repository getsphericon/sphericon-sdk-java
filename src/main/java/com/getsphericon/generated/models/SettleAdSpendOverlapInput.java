package com.getsphericon.generated.models;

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
 * Request body for settling an overlap of ad spend.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SettleAdSpendOverlapInput implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link SettleAdSpendOverlapInput} and sets the default values.
     */
    public SettleAdSpendOverlapInput() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SettleAdSpendOverlapInput}
     */
    @jakarta.annotation.Nonnull
    public static SettleAdSpendOverlapInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SettleAdSpendOverlapInput();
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
     * Gets the choice property value. What becomes of the given spend.
     * @return a {@link AdSpendOverlapChoice}
     */
    @jakarta.annotation.Nullable
    public AdSpendOverlapChoice getChoice() {
        return this.backingStore.get("choice");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("choice", (n) -> { this.setChoice(n.getEnumValue(AdSpendOverlapChoice::forValue)); });
        deserializerMap.put("places", (n) -> { this.setPlaces(n.getCollectionOfObjectValues(AdSpendPlace::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the places property value. Every place of `overlap` as you read it, in any order.
     * @return a {@link java.util.List<AdSpendPlace>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AdSpendPlace> getPlaces() {
        return this.backingStore.get("places");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("choice", this.getChoice());
        writer.writeCollectionOfObjectValues("places", this.getPlaces());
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
     * Sets the choice property value. What becomes of the given spend.
     * @param value Value to set for the choice property.
     */
    public void setChoice(@jakarta.annotation.Nullable final AdSpendOverlapChoice value) {
        this.backingStore.set("choice", value);
    }
    /**
     * Sets the places property value. Every place of `overlap` as you read it, in any order.
     * @param value Value to set for the places property.
     */
    public void setPlaces(@jakarta.annotation.Nullable final java.util.List<AdSpendPlace> value) {
        this.backingStore.set("places", value);
    }
}
