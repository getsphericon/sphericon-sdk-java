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
 * A test of the kind of the Contact&apos;s first or last source (ADR 0425)
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SourceLeafInput implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link SourceLeafInput} and sets the default values.
     */
    public SourceLeafInput() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SourceLeafInput}
     */
    @jakarta.annotation.Nonnull
    public static SourceLeafInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SourceLeafInput();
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
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(SourceLeafInputKind::forValue)); });
        deserializerMap.put("position", (n) -> { this.setPosition(n.getEnumValue(SourcePosition::forValue)); });
        deserializerMap.put("test", (n) -> { this.setTest(n.getObjectValue(SourceKindTestInput::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link SourceLeafInputKind}
     */
    @jakarta.annotation.Nullable
    public SourceLeafInputKind getKind() {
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
     * @return a {@link SourceKindTestInput}
     */
    @jakarta.annotation.Nullable
    public SourceKindTestInput getTest() {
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
    public void setKind(@jakarta.annotation.Nullable final SourceLeafInputKind value) {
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
    public void setTest(@jakarta.annotation.Nullable final SourceKindTestInput value) {
        this.backingStore.set("test", value);
    }
}
