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
 * One table of a Warehouse feed. Each is loaded on its own, so one that fails does not stop the others.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WarehouseFeedTable implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link WarehouseFeedTable} and sets the default values.
     */
    public WarehouseFeedTable() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WarehouseFeedTable}
     */
    @jakarta.annotation.Nonnull
    public static WarehouseFeedTable createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WarehouseFeedTable();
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
     * Gets the error property value. Why the last load failed; null once one succeeds. It is tried again after a pause that grows with the failures in a row, up to the interval of the feed.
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("error", (n) -> { this.setError(n.getEnumValue(SyncRunErrorCode::forValue)); });
        deserializerMap.put("lastLoadedAt", (n) -> { this.setLastLoadedAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getEnumValue(WarehouseFeedTableName::forValue)); });
        deserializerMap.put("nextLoadAt", (n) -> { this.setNextLoadAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        deserializerMap.put("startOverReason", (n) -> { this.setStartOverReason(n.getEnumValue(WarehouseFeedStartOverReason::forValue)); });
        deserializerMap.put("state", (n) -> { this.setState(n.getEnumValue(WarehouseFeedLoadState::forValue)); });
        deserializerMap.put("stoppedAt", (n) -> { this.setStoppedAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the lastLoadedAt property value. The table has everything written up to this time; null until the first load ends.
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getLastLoadedAt() {
        return this.backingStore.get("lastLoadedAt");
    }
    /**
     * Gets the name property value. A table of a Warehouse feed, by the name it has in the customer&apos;s database.
     * @return a {@link WarehouseFeedTableName}
     */
    @jakarta.annotation.Nullable
    public WarehouseFeedTableName getName() {
        return this.backingStore.get("name");
    }
    /**
     * Gets the nextLoadAt property value. When the load of the interval goes on or the next one starts, or a failed one is tried again; null for a table that stopped. A load asked for does not move it.
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getNextLoadAt() {
        return this.backingStore.get("nextLoadAt");
    }
    /**
     * Gets the startOverReason property value. Why everything is loaded again; null unless the state is `again`.
     * @return a {@link WarehouseFeedStartOverReason}
     */
    @jakarta.annotation.Nullable
    public WarehouseFeedStartOverReason getStartOverReason() {
        return this.backingStore.get("startOverReason");
    }
    /**
     * Gets the state property value. How far a table has come: `first` until the whole history is in it, then `following`. `again` while everything is loaded into a new table that then takes the place of this one: until then this one stays as it was, or is absent if it was dropped.
     * @return a {@link WarehouseFeedLoadState}
     */
    @jakarta.annotation.Nullable
    public WarehouseFeedLoadState getState() {
        return this.backingStore.get("state");
    }
    /**
     * Gets the stoppedAt property value. When the loads stopped at a failure no other try mends, such as a refused password or a missing right; null while they go on. They go on once the Connection is authorized again.
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getStoppedAt() {
        return this.backingStore.get("stoppedAt");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("error", this.getError());
        writer.writeObjectValue("lastLoadedAt", this.getLastLoadedAt());
        writer.writeEnumValue("name", this.getName());
        writer.writeObjectValue("nextLoadAt", this.getNextLoadAt());
        writer.writeEnumValue("startOverReason", this.getStartOverReason());
        writer.writeEnumValue("state", this.getState());
        writer.writeObjectValue("stoppedAt", this.getStoppedAt());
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
     * Sets the error property value. Why the last load failed; null once one succeeds. It is tried again after a pause that grows with the failures in a row, up to the interval of the feed.
     * @param value Value to set for the error property.
     */
    public void setError(@jakarta.annotation.Nullable final SyncRunErrorCode value) {
        this.backingStore.set("error", value);
    }
    /**
     * Sets the lastLoadedAt property value. The table has everything written up to this time; null until the first load ends.
     * @param value Value to set for the lastLoadedAt property.
     */
    public void setLastLoadedAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("lastLoadedAt", value);
    }
    /**
     * Sets the name property value. A table of a Warehouse feed, by the name it has in the customer&apos;s database.
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final WarehouseFeedTableName value) {
        this.backingStore.set("name", value);
    }
    /**
     * Sets the nextLoadAt property value. When the load of the interval goes on or the next one starts, or a failed one is tried again; null for a table that stopped. A load asked for does not move it.
     * @param value Value to set for the nextLoadAt property.
     */
    public void setNextLoadAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("nextLoadAt", value);
    }
    /**
     * Sets the startOverReason property value. Why everything is loaded again; null unless the state is `again`.
     * @param value Value to set for the startOverReason property.
     */
    public void setStartOverReason(@jakarta.annotation.Nullable final WarehouseFeedStartOverReason value) {
        this.backingStore.set("startOverReason", value);
    }
    /**
     * Sets the state property value. How far a table has come: `first` until the whole history is in it, then `following`. `again` while everything is loaded into a new table that then takes the place of this one: until then this one stays as it was, or is absent if it was dropped.
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final WarehouseFeedLoadState value) {
        this.backingStore.set("state", value);
    }
    /**
     * Sets the stoppedAt property value. When the loads stopped at a failure no other try mends, such as a refused password or a missing right; null while they go on. They go on once the Connection is authorized again.
     * @param value Value to set for the stoppedAt property.
     */
    public void setStoppedAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("stoppedAt", value);
    }
}
