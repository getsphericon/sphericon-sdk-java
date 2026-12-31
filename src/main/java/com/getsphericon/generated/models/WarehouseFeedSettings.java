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
 * A Warehouse feed that is turned on (ADR 0417).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WarehouseFeedSettings implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link WarehouseFeedSettings} and sets the default values.
     */
    public WarehouseFeedSettings() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WarehouseFeedSettings}
     */
    @jakarta.annotation.Nonnull
    public static WarehouseFeedSettings createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WarehouseFeedSettings();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("interval", (n) -> { this.setInterval(n.getEnumValue(WarehouseFeedInterval::forValue)); });
        deserializerMap.put("loading", (n) -> { this.setLoading(n.getBooleanValue()); });
        deserializerMap.put("state", (n) -> { this.setState(n.getEnumValue(WarehouseFeedState::forValue)); });
        deserializerMap.put("tables", (n) -> { this.setTables(n.getCollectionOfObjectValues(WarehouseFeedTable::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the interval property value. How often a Warehouse feed loads its tables.
     * @return a {@link WarehouseFeedInterval}
     */
    @jakarta.annotation.Nullable
    public WarehouseFeedInterval getInterval() {
        return this.backingStore.get("interval");
    }
    /**
     * Gets the loading property value. Whether a load is under way, about to start or put off for a while.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLoading() {
        return this.backingStore.get("loading");
    }
    /**
     * Gets the state property value. Whether a Warehouse feed loads: `paused` when a Member paused it, and while its Connection is paused.
     * @return a {@link WarehouseFeedState}
     */
    @jakarta.annotation.Nullable
    public WarehouseFeedState getState() {
        return this.backingStore.get("state");
    }
    /**
     * Gets the tables property value. The tables property
     * @return a {@link java.util.List<WarehouseFeedTable>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WarehouseFeedTable> getTables() {
        return this.backingStore.get("tables");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("interval", this.getInterval());
        writer.writeBooleanValue("loading", this.getLoading());
        writer.writeEnumValue("state", this.getState());
        writer.writeCollectionOfObjectValues("tables", this.getTables());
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
     * Sets the interval property value. How often a Warehouse feed loads its tables.
     * @param value Value to set for the interval property.
     */
    public void setInterval(@jakarta.annotation.Nullable final WarehouseFeedInterval value) {
        this.backingStore.set("interval", value);
    }
    /**
     * Sets the loading property value. Whether a load is under way, about to start or put off for a while.
     * @param value Value to set for the loading property.
     */
    public void setLoading(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("loading", value);
    }
    /**
     * Sets the state property value. Whether a Warehouse feed loads: `paused` when a Member paused it, and while its Connection is paused.
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final WarehouseFeedState value) {
        this.backingStore.set("state", value);
    }
    /**
     * Sets the tables property value. The tables property
     * @param value Value to set for the tables property.
     */
    public void setTables(@jakarta.annotation.Nullable final java.util.List<WarehouseFeedTable> value) {
        this.backingStore.set("tables", value);
    }
}
