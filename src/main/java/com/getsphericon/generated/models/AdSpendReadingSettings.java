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
 * The reading of a Connection&apos;s ad spend that is turned on.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AdSpendReadingSettings implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link AdSpendReadingSettings} and sets the default values.
     */
    public AdSpendReadingSettings() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AdSpendReadingSettings}
     */
    @jakarta.annotation.Nonnull
    public static AdSpendReadingSettings createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AdSpendReadingSettings();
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
     * Gets the error property value. Why the last read failed; null once one succeeds.
     * @return a {@link SyncRunErrorCode}
     */
    @jakarta.annotation.Nullable
    public SyncRunErrorCode getError() {
        return this.backingStore.get("error");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("error", (n) -> { this.setError(n.getEnumValue(SyncRunErrorCode::forValue)); });
        deserializerMap.put("lastReadAt", (n) -> { this.setLastReadAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        deserializerMap.put("nextReadAt", (n) -> { this.setNextReadAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        deserializerMap.put("overlap", (n) -> { this.setOverlap(n.getCollectionOfObjectValues(AdSpendOverlap::createFromDiscriminatorValue)); });
        deserializerMap.put("state", (n) -> { this.setState(n.getEnumValue(AdSpendReadingState::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the lastReadAt property value. When a period was last read whole; null before the first.
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getLastReadAt() {
        return this.backingStore.get("lastReadAt");
    }
    /**
     * Gets the nextReadAt property value. When the next read or try is due; null while the reading waits or is paused.
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getNextReadAt() {
        return this.backingStore.get("nextReadAt");
    }
    /**
     * Gets the overlap property value. While the reading waits for a choice, the first places without one that it met.
     * @return a {@link java.util.List<AdSpendOverlap>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AdSpendOverlap> getOverlap() {
        return this.backingStore.get("overlap");
    }
    /**
     * Gets the state property value. Where it stands.
     * @return a {@link AdSpendReadingState}
     */
    @jakarta.annotation.Nullable
    public AdSpendReadingState getState() {
        return this.backingStore.get("state");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("error", this.getError());
        writer.writeObjectValue("lastReadAt", this.getLastReadAt());
        writer.writeObjectValue("nextReadAt", this.getNextReadAt());
        writer.writeCollectionOfObjectValues("overlap", this.getOverlap());
        writer.writeEnumValue("state", this.getState());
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
     * Sets the error property value. Why the last read failed; null once one succeeds.
     * @param value Value to set for the error property.
     */
    public void setError(@jakarta.annotation.Nullable final SyncRunErrorCode value) {
        this.backingStore.set("error", value);
    }
    /**
     * Sets the lastReadAt property value. When a period was last read whole; null before the first.
     * @param value Value to set for the lastReadAt property.
     */
    public void setLastReadAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("lastReadAt", value);
    }
    /**
     * Sets the nextReadAt property value. When the next read or try is due; null while the reading waits or is paused.
     * @param value Value to set for the nextReadAt property.
     */
    public void setNextReadAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("nextReadAt", value);
    }
    /**
     * Sets the overlap property value. While the reading waits for a choice, the first places without one that it met.
     * @param value Value to set for the overlap property.
     */
    public void setOverlap(@jakarta.annotation.Nullable final java.util.List<AdSpendOverlap> value) {
        this.backingStore.set("overlap", value);
    }
    /**
     * Sets the state property value. Where it stands.
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final AdSpendReadingState value) {
        this.backingStore.set("state", value);
    }
}
