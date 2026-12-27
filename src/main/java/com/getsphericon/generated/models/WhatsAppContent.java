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
 * A WhatsApp message: a template Meta approved, by name and language, and the values it takes. Meta keeps the template&apos;s text, so it can change there.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhatsAppContent implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link WhatsAppContent} and sets the default values.
     */
    public WhatsAppContent() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WhatsAppContent}
     */
    @jakarta.annotation.Nonnull
    public static WhatsAppContent createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WhatsAppContent();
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
     * @return a {@link java.util.List<WhatsAppVariable>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WhatsAppVariable> getBody() {
        return this.backingStore.get("body");
    }
    /**
     * Gets the buttons property value. The suffixes of the URL buttons that take one
     * @return a {@link java.util.List<WhatsAppButtonValue>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WhatsAppButtonValue> getButtons() {
        return this.backingStore.get("buttons");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("body", (n) -> { this.setBody(n.getCollectionOfObjectValues(WhatsAppVariable::createFromDiscriminatorValue)); });
        deserializerMap.put("buttons", (n) -> { this.setButtons(n.getCollectionOfObjectValues(WhatsAppButtonValue::createFromDiscriminatorValue)); });
        deserializerMap.put("headerMedia", (n) -> { this.setHeaderMedia(n.getObjectValue(WhatsAppHeaderMedia::createFromDiscriminatorValue)); });
        deserializerMap.put("headerText", (n) -> { this.setHeaderText(n.getObjectValue(WhatsAppVariable::createFromDiscriminatorValue)); });
        deserializerMap.put("templateLanguage", (n) -> { this.setTemplateLanguage(n.getStringValue()); });
        deserializerMap.put("templateName", (n) -> { this.setTemplateName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the headerMedia property value. The file of a media header, omitted when the template has none
     * @return a {@link WhatsAppHeaderMedia}
     */
    @jakarta.annotation.Nullable
    public WhatsAppHeaderMedia getHeaderMedia() {
        return this.backingStore.get("headerMedia");
    }
    /**
     * Gets the headerText property value. The text header&apos;s variable, omitted when the header has none
     * @return a {@link WhatsAppVariable}
     */
    @jakarta.annotation.Nullable
    public WhatsAppVariable getHeaderText() {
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
    public void setBody(@jakarta.annotation.Nullable final java.util.List<WhatsAppVariable> value) {
        this.backingStore.set("body", value);
    }
    /**
     * Sets the buttons property value. The suffixes of the URL buttons that take one
     * @param value Value to set for the buttons property.
     */
    public void setButtons(@jakarta.annotation.Nullable final java.util.List<WhatsAppButtonValue> value) {
        this.backingStore.set("buttons", value);
    }
    /**
     * Sets the headerMedia property value. The file of a media header, omitted when the template has none
     * @param value Value to set for the headerMedia property.
     */
    public void setHeaderMedia(@jakarta.annotation.Nullable final WhatsAppHeaderMedia value) {
        this.backingStore.set("headerMedia", value);
    }
    /**
     * Sets the headerText property value. The text header&apos;s variable, omitted when the header has none
     * @param value Value to set for the headerText property.
     */
    public void setHeaderText(@jakarta.annotation.Nullable final WhatsAppVariable value) {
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
