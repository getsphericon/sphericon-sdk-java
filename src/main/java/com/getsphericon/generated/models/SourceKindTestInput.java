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
 * Composed type wrapper for classes {@link PresenceTestInput}, {@link SourceKindStateTestInput}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SourceKindTestInput implements BackedModel, ComposedTypeWrapper, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link SourceKindTestInput} and sets the default values.
     */
    public SourceKindTestInput() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SourceKindTestInput}
     */
    @jakarta.annotation.Nonnull
    public static SourceKindTestInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        final SourceKindTestInput result = new SourceKindTestInput();
        final ParseNode mappingValueNode = parseNode.getChildNode("kind");
        if (mappingValueNode != null) {
            final String mappingValue = mappingValueNode.getStringValue();
            if ("presence".equalsIgnoreCase(mappingValue)) {
                result.setPresenceTestInput(new PresenceTestInput());
            } else if ("text".equalsIgnoreCase(mappingValue)) {
                result.setSourceKindStateTestInput(new SourceKindStateTestInput());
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
        if (this.getPresenceTestInput() != null) {
            return this.getPresenceTestInput().getFieldDeserializers();
        } else if (this.getSourceKindStateTestInput() != null) {
            return this.getSourceKindStateTestInput().getFieldDeserializers();
        }
        return new HashMap<String, java.util.function.Consumer<ParseNode>>();
    }
    /**
     * Gets the PresenceTestInput property value. Composed type representation for type {@link PresenceTestInput}
     * @return a {@link PresenceTestInput}
     */
    @jakarta.annotation.Nullable
    public PresenceTestInput getPresenceTestInput() {
        return this.backingStore.get("presenceTestInput");
    }
    /**
     * Gets the SourceKindStateTestInput property value. Composed type representation for type {@link SourceKindStateTestInput}
     * @return a {@link SourceKindStateTestInput}
     */
    @jakarta.annotation.Nullable
    public SourceKindStateTestInput getSourceKindStateTestInput() {
        return this.backingStore.get("sourceKindStateTestInput");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        if (this.getPresenceTestInput() != null) {
            writer.writeObjectValue(null, this.getPresenceTestInput());
        } else if (this.getSourceKindStateTestInput() != null) {
            writer.writeObjectValue(null, this.getSourceKindStateTestInput());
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
     * Sets the PresenceTestInput property value. Composed type representation for type {@link PresenceTestInput}
     * @param value Value to set for the PresenceTestInput property.
     */
    public void setPresenceTestInput(@jakarta.annotation.Nullable final PresenceTestInput value) {
        this.backingStore.set("presenceTestInput", value);
    }
    /**
     * Sets the SourceKindStateTestInput property value. Composed type representation for type {@link SourceKindStateTestInput}
     * @param value Value to set for the SourceKindStateTestInput property.
     */
    public void setSourceKindStateTestInput(@jakarta.annotation.Nullable final SourceKindStateTestInput value) {
        this.backingStore.set("sourceKindStateTestInput", value);
    }
}
