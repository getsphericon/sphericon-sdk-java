package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ComposedTypeWrapper;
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
 * Composed type wrapper for classes {@link PresenceTest}, {@link SourceKindStateTest}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SourceKindTest implements BackedModel, ComposedTypeWrapper, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link SourceKindTest} and sets the default values.
     */
    public SourceKindTest() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SourceKindTest}
     */
    @jakarta.annotation.Nonnull
    public static SourceKindTest createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        final SourceKindTest result = new SourceKindTest();
        final ParseNode mappingValueNode = parseNode.getChildNode("kind");
        if (mappingValueNode != null) {
            final String mappingValue = mappingValueNode.getStringValue();
            if ("presence".equalsIgnoreCase(mappingValue)) {
                result.setPresenceTest(new PresenceTest());
            } else if ("text".equalsIgnoreCase(mappingValue)) {
                result.setSourceKindStateTest(new SourceKindStateTest());
            }
        }
        return result;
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
        if (this.getPresenceTest() != null) {
            return this.getPresenceTest().getFieldDeserializers();
        } else if (this.getSourceKindStateTest() != null) {
            return this.getSourceKindStateTest().getFieldDeserializers();
        }
        return new HashMap<String, java.util.function.Consumer<ParseNode>>();
    }
    /**
     * Gets the PresenceTest property value. Composed type representation for type {@link PresenceTest}
     * @return a {@link PresenceTest}
     */
    @jakarta.annotation.Nullable
    public PresenceTest getPresenceTest() {
        return this.backingStore.get("presenceTest");
    }
    /**
     * Gets the SourceKindStateTest property value. Composed type representation for type {@link SourceKindStateTest}
     * @return a {@link SourceKindStateTest}
     */
    @jakarta.annotation.Nullable
    public SourceKindStateTest getSourceKindStateTest() {
        return this.backingStore.get("sourceKindStateTest");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        if (this.getPresenceTest() != null) {
            writer.writeObjectValue(null, this.getPresenceTest());
        } else if (this.getSourceKindStateTest() != null) {
            writer.writeObjectValue(null, this.getSourceKindStateTest());
        }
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
     * Sets the PresenceTest property value. Composed type representation for type {@link PresenceTest}
     * @param value Value to set for the PresenceTest property.
     */
    public void setPresenceTest(@jakarta.annotation.Nullable final PresenceTest value) {
        this.backingStore.set("presenceTest", value);
    }
    /**
     * Sets the SourceKindStateTest property value. Composed type representation for type {@link SourceKindStateTest}
     * @param value Value to set for the SourceKindStateTest property.
     */
    public void setSourceKindStateTest(@jakarta.annotation.Nullable final SourceKindStateTest value) {
        this.backingStore.set("sourceKindStateTest", value);
    }
}
