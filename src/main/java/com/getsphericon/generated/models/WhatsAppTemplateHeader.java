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
 * A template&apos;s header: a text, or a file of `mediaKind`
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhatsAppTemplateHeader implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link WhatsAppTemplateHeader} and sets the default values.
     */
    public WhatsAppTemplateHeader() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WhatsAppTemplateHeader}
     */
    @jakarta.annotation.Nonnull
    public static WhatsAppTemplateHeader createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WhatsAppTemplateHeader();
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
        deserializerMap.put("mediaKind", (n) -> { this.setMediaKind(n.getEnumValue(WhatsAppMediaKind::forValue)); });
        deserializerMap.put("text", (n) -> { this.setText(n.getStringValue()); });
        deserializerMap.put("variables", (n) -> { this.setVariables(n.getCollectionOfObjectValues(WhatsAppTemplateVariable::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the mediaKind property value. The kind of file a media header takes, null for a text header
     * @return a {@link WhatsAppMediaKind}
     */
    @jakarta.annotation.Nullable
    public WhatsAppMediaKind getMediaKind() {
        return this.backingStore.get("mediaKind");
    }
    /**
     * Gets the text property value. The header&apos;s text, empty for a media header
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getText() {
        return this.backingStore.get("text");
    }
    /**
     * Gets the variables property value. The text&apos;s variable
     * @return a {@link java.util.List<WhatsAppTemplateVariable>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WhatsAppTemplateVariable> getVariables() {
        return this.backingStore.get("variables");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("mediaKind", this.getMediaKind());
        writer.writeStringValue("text", this.getText());
        writer.writeCollectionOfObjectValues("variables", this.getVariables());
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
     * Sets the mediaKind property value. The kind of file a media header takes, null for a text header
     * @param value Value to set for the mediaKind property.
     */
    public void setMediaKind(@jakarta.annotation.Nullable final WhatsAppMediaKind value) {
        this.backingStore.set("mediaKind", value);
    }
    /**
     * Sets the text property value. The header&apos;s text, empty for a media header
     * @param value Value to set for the text property.
     */
    public void setText(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("text", value);
    }
    /**
     * Sets the variables property value. The text&apos;s variable
     * @param value Value to set for the variables property.
     */
    public void setVariables(@jakarta.annotation.Nullable final java.util.List<WhatsAppTemplateVariable> value) {
        this.backingStore.set("variables", value);
    }
}
