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
 * A test of the kind of the Contact&apos;s first or last source (ADR 0425)
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SourceLeaf implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link SourceLeaf} and sets the default values.
     */
    public SourceLeaf() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SourceLeaf}
     */
    @jakarta.annotation.Nonnull
    public static SourceLeaf createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SourceLeaf();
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
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(SourceLeafKind::forValue)); });
        deserializerMap.put("position", (n) -> { this.setPosition(n.getEnumValue(SourcePosition::forValue)); });
        deserializerMap.put("test", (n) -> { this.setTest(n.getObjectValue(SourceKindTest::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link SourceLeafKind}
     */
    @jakarta.annotation.Nullable
    public SourceLeafKind getKind() {
        return this.backingStore.get("kind");
    }
    /**
     * Gets the position property value. The first source or the last
     * @return a {@link SourcePosition}
     */
    @jakarta.annotation.Nullable
    public SourcePosition getPosition() {
        return this.backingStore.get("position");
    }
    /**
     * Gets the test property value. What it asks of the source&apos;s kind
     * @return a {@link SourceKindTest}
     */
    @jakarta.annotation.Nullable
    public SourceKindTest getTest() {
        return this.backingStore.get("test");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("kind", this.getKind());
        writer.writeEnumValue("position", this.getPosition());
        writer.writeObjectValue("test", this.getTest());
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
    public void setKind(@jakarta.annotation.Nullable final SourceLeafKind value) {
        this.backingStore.set("kind", value);
    }
    /**
     * Sets the position property value. The first source or the last
     * @param value Value to set for the position property.
     */
    public void setPosition(@jakarta.annotation.Nullable final SourcePosition value) {
        this.backingStore.set("position", value);
    }
    /**
     * Sets the test property value. What it asks of the source&apos;s kind
     * @param value Value to set for the test property.
     */
    public void setTest(@jakarta.annotation.Nullable final SourceKindTest value) {
        this.backingStore.set("test", value);
    }
}
