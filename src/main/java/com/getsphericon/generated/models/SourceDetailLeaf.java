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
 * A test of one detail of the Contact&apos;s first or last source. A text test compares as on a Contactattribute. A detail the source does not give, and every detail of an unknown source, is a missingvalue: it fails every text test, `neq` included, and holds for `notSet`. `referrer` is the pagebefore the visit as the source keeps it: scheme, host and path, such as`https://news.example.com/post`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SourceDetailLeaf implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link SourceDetailLeaf} and sets the default values.
     */
    public SourceDetailLeaf() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SourceDetailLeaf}
     */
    @jakarta.annotation.Nonnull
    public static SourceDetailLeaf createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SourceDetailLeaf();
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
     * Gets the detail property value. The detail tested
     * @return a {@link SourceDetail}
     */
    @jakarta.annotation.Nullable
    public SourceDetail getDetail() {
        return this.backingStore.get("detail");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("detail", (n) -> { this.setDetail(n.getEnumValue(SourceDetail::forValue)); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(SourceDetailLeafKind::forValue)); });
        deserializerMap.put("position", (n) -> { this.setPosition(n.getEnumValue(SourcePosition::forValue)); });
        deserializerMap.put("test", (n) -> { this.setTest(n.getObjectValue(AttributeTest::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link SourceDetailLeafKind}
     */
    @jakarta.annotation.Nullable
    public SourceDetailLeafKind getKind() {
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
     * Gets the test property value. What it asks of the detail
     * @return a {@link AttributeTest}
     */
    @jakarta.annotation.Nullable
    public AttributeTest getTest() {
        return this.backingStore.get("test");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("detail", this.getDetail());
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
     * Sets the detail property value. The detail tested
     * @param value Value to set for the detail property.
     */
    public void setDetail(@jakarta.annotation.Nullable final SourceDetail value) {
        this.backingStore.set("detail", value);
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final SourceDetailLeafKind value) {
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
     * Sets the test property value. What it asks of the detail
     * @param value Value to set for the test property.
     */
    public void setTest(@jakarta.annotation.Nullable final AttributeTest value) {
        this.backingStore.set("test", value);
    }
}
