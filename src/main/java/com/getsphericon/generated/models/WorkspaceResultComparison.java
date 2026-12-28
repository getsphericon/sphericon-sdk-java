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
 * A path of a Split against the first on one Result. It has no status and no direction: no Resultis called significant, since among many comparisons some differ by chance (ADR 0404)
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WorkspaceResultComparison implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link WorkspaceResultComparison} and sets the default values.
     */
    public WorkspaceResultComparison() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WorkspaceResultComparison}
     */
    @jakarta.annotation.Nonnull
    public static WorkspaceResultComparison createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WorkspaceResultComparison();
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
     * Gets the control property value. The first path of the Split
     * @return a {@link ComparedPath}
     */
    @jakarta.annotation.Nullable
    public ComparedPath getControl() {
        return this.backingStore.get("control");
    }
    /**
     * Gets the difference property value. The path&apos;s share minus the control&apos;s
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDifference() {
        return this.backingStore.get("difference");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("control", (n) -> { this.setControl(n.getObjectValue(ComparedPath::createFromDiscriminatorValue)); });
        deserializerMap.put("difference", (n) -> { this.setDifference(n.getDoubleValue()); });
        deserializerMap.put("lower", (n) -> { this.setLower(n.getDoubleValue()); });
        deserializerMap.put("path", (n) -> { this.setPath(n.getObjectValue(ComparedPath::createFromDiscriminatorValue)); });
        deserializerMap.put("upper", (n) -> { this.setUpper(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lower property value. The lower bound of the true difference, at the level the Split&apos;s other figures share (a Resultis not one of the comparisons that level is divided over; with no other figure it is dividedover the paths compared with the first); absent while the interval has no width to give
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLower() {
        return this.backingStore.get("lower");
    }
    /**
     * Gets the path property value. The path compared with it
     * @return a {@link ComparedPath}
     */
    @jakarta.annotation.Nullable
    public ComparedPath getPath() {
        return this.backingStore.get("path");
    }
    /**
     * Gets the upper property value. The upper bound of the true difference, absent as `lower` is
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getUpper() {
        return this.backingStore.get("upper");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("control", this.getControl());
        writer.writeDoubleValue("difference", this.getDifference());
        writer.writeDoubleValue("lower", this.getLower());
        writer.writeObjectValue("path", this.getPath());
        writer.writeDoubleValue("upper", this.getUpper());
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
     * Sets the control property value. The first path of the Split
     * @param value Value to set for the control property.
     */
    public void setControl(@jakarta.annotation.Nullable final ComparedPath value) {
        this.backingStore.set("control", value);
    }
    /**
     * Sets the difference property value. The path&apos;s share minus the control&apos;s
     * @param value Value to set for the difference property.
     */
    public void setDifference(@jakarta.annotation.Nullable final Double value) {
        this.backingStore.set("difference", value);
    }
    /**
     * Sets the lower property value. The lower bound of the true difference, at the level the Split&apos;s other figures share (a Resultis not one of the comparisons that level is divided over; with no other figure it is dividedover the paths compared with the first); absent while the interval has no width to give
     * @param value Value to set for the lower property.
     */
    public void setLower(@jakarta.annotation.Nullable final Double value) {
        this.backingStore.set("lower", value);
    }
    /**
     * Sets the path property value. The path compared with it
     * @param value Value to set for the path property.
     */
    public void setPath(@jakarta.annotation.Nullable final ComparedPath value) {
        this.backingStore.set("path", value);
    }
    /**
     * Sets the upper property value. The upper bound of the true difference, absent as `lower` is
     * @param value Value to set for the upper property.
     */
    public void setUpper(@jakarta.annotation.Nullable final Double value) {
        this.backingStore.set("upper", value);
    }
}
