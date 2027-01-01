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
 * A test of the kind of a Contact&apos;s source. eq holds where the source is of the kind `value`,neq where it is of another one. An unknown source (the Contact has none) fails both, so only thenegation of a group holds for it; a `direct` source is a kind like any other.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SourceKindStateTest implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link SourceKindStateTest} and sets the default values.
     */
    public SourceKindStateTest() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SourceKindStateTest}
     */
    @jakarta.annotation.Nonnull
    public static SourceKindStateTest createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SourceKindStateTest();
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
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(SourceKindStateTestKind::forValue)); });
        deserializerMap.put("operator", (n) -> { this.setOperator(n.getEnumValue(StateOperator::forValue)); });
        deserializerMap.put("value", (n) -> { this.setValue(n.getEnumValue(ContactSourceKind::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link SourceKindStateTestKind}
     */
    @jakarta.annotation.Nullable
    public SourceKindStateTestKind getKind() {
        return this.backingStore.get("kind");
    }
    /**
     * Gets the operator property value. Whether the kind is the value, or another
     * @return a {@link StateOperator}
     */
    @jakarta.annotation.Nullable
    public StateOperator getOperator() {
        return this.backingStore.get("operator");
    }
    /**
     * Gets the value property value. The kind compared with
     * @return a {@link ContactSourceKind}
     */
    @jakarta.annotation.Nullable
    public ContactSourceKind getValue() {
        return this.backingStore.get("value");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("kind", this.getKind());
        writer.writeEnumValue("operator", this.getOperator());
        writer.writeEnumValue("value", this.getValue());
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
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final SourceKindStateTestKind value) {
        this.backingStore.set("kind", value);
    }
    /**
     * Sets the operator property value. Whether the kind is the value, or another
     * @param value Value to set for the operator property.
     */
    public void setOperator(@jakarta.annotation.Nullable final StateOperator value) {
        this.backingStore.set("operator", value);
    }
    /**
     * Sets the value property value. The kind compared with
     * @param value Value to set for the value property.
     */
    public void setValue(@jakarta.annotation.Nullable final ContactSourceKind value) {
        this.backingStore.set("value", value);
    }
}
