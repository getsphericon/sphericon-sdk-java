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
 * The value of one variable, as stored
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class StoredWhatsAppVariable implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link StoredWhatsAppVariable} and sets the default values.
     */
    public StoredWhatsAppVariable() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link StoredWhatsAppVariable}
     */
    @jakarta.annotation.Nonnull
    public static StoredWhatsAppVariable createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new StoredWhatsAppVariable();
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
        deserializerMap.put("parameterName", (n) -> { this.setParameterName(n.getStringValue()); });
        deserializerMap.put("placeholder", (n) -> { this.setPlaceholder(n.getStringValue()); });
        deserializerMap.put("value", (n) -> { this.setValue(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the parameterName property value. The name the value is sent under, as the template list gives it: empty for a numbered variable, whose value goes by its place
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParameterName() {
        return this.backingStore.get("parameterName");
    }
    /**
     * Gets the placeholder property value. What stands between the braces in the template&apos;s text, such as `1` or `first_name`
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPlaceholder() {
        return this.backingStore.get("placeholder");
    }
    /**
     * Gets the value property value. A Liquid expression the value is rendered from
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getValue() {
        return this.backingStore.get("value");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("parameterName", this.getParameterName());
        writer.writeStringValue("placeholder", this.getPlaceholder());
        writer.writeStringValue("value", this.getValue());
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
     * Sets the parameterName property value. The name the value is sent under, as the template list gives it: empty for a numbered variable, whose value goes by its place
     * @param value Value to set for the parameterName property.
     */
    public void setParameterName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("parameterName", value);
    }
    /**
     * Sets the placeholder property value. What stands between the braces in the template&apos;s text, such as `1` or `first_name`
     * @param value Value to set for the placeholder property.
     */
    public void setPlaceholder(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("placeholder", value);
    }
    /**
     * Sets the value property value. A Liquid expression the value is rendered from
     * @param value Value to set for the value property.
     */
    public void setValue(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("value", value);
    }
}
