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
 * A WhatsApp message as a Broadcast keeps it: its template and the values it takes
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class StoredWhatsAppContent implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link StoredWhatsAppContent} and sets the default values.
     */
    public StoredWhatsAppContent() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link StoredWhatsAppContent}
     */
    @jakarta.annotation.Nonnull
    public static StoredWhatsAppContent createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new StoredWhatsAppContent();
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
     * Gets the body property value. The body&apos;s variables, in the template&apos;s order
     * @return a {@link java.util.List<StoredWhatsAppVariable>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<StoredWhatsAppVariable> getBody() {
        return this.backingStore.get("body");
    }
    /**
     * Gets the buttons property value. The suffixes of the URL buttons that take one
     * @return a {@link java.util.List<StoredWhatsAppButtonValue>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<StoredWhatsAppButtonValue> getButtons() {
        return this.backingStore.get("buttons");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("body", (n) -> { this.setBody(n.getCollectionOfObjectValues(StoredWhatsAppVariable::createFromDiscriminatorValue)); });
        deserializerMap.put("buttons", (n) -> { this.setButtons(n.getCollectionOfObjectValues(StoredWhatsAppButtonValue::createFromDiscriminatorValue)); });
        deserializerMap.put("headerMedia", (n) -> { this.setHeaderMedia(n.getObjectValue(StoredWhatsAppHeaderMedia::createFromDiscriminatorValue)); });
        deserializerMap.put("headerText", (n) -> { this.setHeaderText(n.getObjectValue(StoredWhatsAppVariable::createFromDiscriminatorValue)); });
        deserializerMap.put("templateLanguage", (n) -> { this.setTemplateLanguage(n.getStringValue()); });
        deserializerMap.put("templateName", (n) -> { this.setTemplateName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the headerMedia property value. The file of a media header, omitted when the template has none
     * @return a {@link StoredWhatsAppHeaderMedia}
     */
    @jakarta.annotation.Nullable
    public StoredWhatsAppHeaderMedia getHeaderMedia() {
        return this.backingStore.get("headerMedia");
    }
    /**
     * Gets the headerText property value. The text header&apos;s variable, omitted when the header has none
     * @return a {@link StoredWhatsAppVariable}
     */
    @jakarta.annotation.Nullable
    public StoredWhatsAppVariable getHeaderText() {
        return this.backingStore.get("headerText");
    }
    /**
     * Gets the templateLanguage property value. The template&apos;s language code, such as `en_US`
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTemplateLanguage() {
        return this.backingStore.get("templateLanguage");
    }
    /**
     * Gets the templateName property value. The template&apos;s name
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTemplateName() {
        return this.backingStore.get("templateName");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("body", this.getBody());
        writer.writeCollectionOfObjectValues("buttons", this.getButtons());
        writer.writeObjectValue("headerMedia", this.getHeaderMedia());
        writer.writeObjectValue("headerText", this.getHeaderText());
        writer.writeStringValue("templateLanguage", this.getTemplateLanguage());
        writer.writeStringValue("templateName", this.getTemplateName());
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
     * Sets the body property value. The body&apos;s variables, in the template&apos;s order
     * @param value Value to set for the body property.
     */
    public void setBody(@jakarta.annotation.Nullable final java.util.List<StoredWhatsAppVariable> value) {
        this.backingStore.set("body", value);
    }
    /**
     * Sets the buttons property value. The suffixes of the URL buttons that take one
     * @param value Value to set for the buttons property.
     */
    public void setButtons(@jakarta.annotation.Nullable final java.util.List<StoredWhatsAppButtonValue> value) {
        this.backingStore.set("buttons", value);
    }
    /**
     * Sets the headerMedia property value. The file of a media header, omitted when the template has none
     * @param value Value to set for the headerMedia property.
     */
    public void setHeaderMedia(@jakarta.annotation.Nullable final StoredWhatsAppHeaderMedia value) {
        this.backingStore.set("headerMedia", value);
    }
    /**
     * Sets the headerText property value. The text header&apos;s variable, omitted when the header has none
     * @param value Value to set for the headerText property.
     */
    public void setHeaderText(@jakarta.annotation.Nullable final StoredWhatsAppVariable value) {
        this.backingStore.set("headerText", value);
    }
    /**
     * Sets the templateLanguage property value. The template&apos;s language code, such as `en_US`
     * @param value Value to set for the templateLanguage property.
     */
    public void setTemplateLanguage(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("templateLanguage", value);
    }
    /**
     * Sets the templateName property value. The template&apos;s name
     * @param value Value to set for the templateName property.
     */
    public void setTemplateName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("templateName", value);
    }
}
