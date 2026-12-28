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
 * One Result of the Workspace&apos;s Results list in a Control group period (ADR 0404)
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ControlGroupResultComparison implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link ControlGroupResultComparison} and sets the default values.
     */
    public ControlGroupResultComparison() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ControlGroupResultComparison}
     */
    @jakarta.annotation.Nonnull
    public static ControlGroupResultComparison createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ControlGroupResultComparison();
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
     * Gets the contactShare property value. The share of the Contacts of each side, 0 to 1, with at least one Event of the Result from thestart of the period to its end, by the Event&apos;s own time: a Contact counts once, however many ithad. The Events counted are those of the Summary that have a Contact: loaded history and Eventsa later Identify linked are in, an order Event sent by the tracker is not. Read from the Eventswhen the report is, so a new Result has its figures for every period at once.
     * @return a {@link ControlGroupComparison}
     */
    @jakarta.annotation.Nullable
    public ControlGroupComparison getContactShare() {
        return this.backingStore.get("contactShare");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("contactShare", (n) -> { this.setContactShare(n.getObjectValue(ControlGroupComparison::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("resultId", (n) -> { this.setResultId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the name property value. Surrounding spaces are trimmed; a name empty then is refused (400)
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.backingStore.get("name");
    }
    /**
     * Gets the resultId property value. An id: a decimal string
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getResultId() {
        return this.backingStore.get("resultId");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("contactShare", this.getContactShare());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("resultId", this.getResultId());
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
     * Sets the contactShare property value. The share of the Contacts of each side, 0 to 1, with at least one Event of the Result from thestart of the period to its end, by the Event&apos;s own time: a Contact counts once, however many ithad. The Events counted are those of the Summary that have a Contact: loaded history and Eventsa later Identify linked are in, an order Event sent by the tracker is not. Read from the Eventswhen the report is, so a new Result has its figures for every period at once.
     * @param value Value to set for the contactShare property.
     */
    public void setContactShare(@jakarta.annotation.Nullable final ControlGroupComparison value) {
        this.backingStore.set("contactShare", value);
    }
    /**
     * Sets the name property value. Surrounding spaces are trimmed; a name empty then is refused (400)
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("name", value);
    }
    /**
     * Sets the resultId property value. An id: a decimal string
     * @param value Value to set for the resultId property.
     */
    public void setResultId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("resultId", value);
    }
}
