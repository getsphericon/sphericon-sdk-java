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
 * The WhatsApp template message a send Step would send: the values rendered for the Contact. Meta keeps the template&apos;s text, which the Integration&apos;s template list reads.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PathPreviewWhatsApp implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link PathPreviewWhatsApp} and sets the default values.
     */
    public PathPreviewWhatsApp() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PathPreviewWhatsApp}
     */
    @jakarta.annotation.Nonnull
    public static PathPreviewWhatsApp createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PathPreviewWhatsApp();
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
     * Gets the body property value. The values of the body&apos;s variables, in the content&apos;s order
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getBody() {
        return this.backingStore.get("body");
    }
    /**
     * Gets the buttons property value. The suffixes of the URL buttons that take one, in the content&apos;s order. A full link of a button whose `tracksSuffix` is set is the page the button opens: a send puts a short link in its place
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getButtons() {
        return this.backingStore.get("buttons");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("body", (n) -> { this.setBody(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("buttons", (n) -> { this.setButtons(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("headerMediaUrl", (n) -> { this.setHeaderMediaUrl(n.getStringValue()); });
        deserializerMap.put("headerText", (n) -> { this.setHeaderText(n.getStringValue()); });
        deserializerMap.put("integrationId", (n) -> { this.setIntegrationId(n.getStringValue()); });
        deserializerMap.put("templateLanguage", (n) -> { this.setTemplateLanguage(n.getStringValue()); });
        deserializerMap.put("templateName", (n) -> { this.setTemplateName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the headerMediaUrl property value. The media header&apos;s URL, empty when there is none
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getHeaderMediaUrl() {
        return this.backingStore.get("headerMediaUrl");
    }
    /**
     * Gets the headerText property value. The value of the text header&apos;s variable, empty when there is none
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getHeaderText() {
        return this.backingStore.get("headerText");
    }
    /**
     * Gets the integrationId property value. The Integration the message would go through, omitted when the Workspace is held or has none for WhatsApp
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIntegrationId() {
        return this.backingStore.get("integrationId");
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
        writer.writeCollectionOfPrimitiveValues("body", this.getBody());
        writer.writeCollectionOfPrimitiveValues("buttons", this.getButtons());
        writer.writeStringValue("headerMediaUrl", this.getHeaderMediaUrl());
        writer.writeStringValue("headerText", this.getHeaderText());
        writer.writeStringValue("integrationId", this.getIntegrationId());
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
     * Sets the body property value. The values of the body&apos;s variables, in the content&apos;s order
     * @param value Value to set for the body property.
     */
    public void setBody(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.backingStore.set("body", value);
    }
    /**
     * Sets the buttons property value. The suffixes of the URL buttons that take one, in the content&apos;s order. A full link of a button whose `tracksSuffix` is set is the page the button opens: a send puts a short link in its place
     * @param value Value to set for the buttons property.
     */
    public void setButtons(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.backingStore.set("buttons", value);
    }
    /**
     * Sets the headerMediaUrl property value. The media header&apos;s URL, empty when there is none
     * @param value Value to set for the headerMediaUrl property.
     */
    public void setHeaderMediaUrl(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("headerMediaUrl", value);
    }
    /**
     * Sets the headerText property value. The value of the text header&apos;s variable, empty when there is none
     * @param value Value to set for the headerText property.
     */
    public void setHeaderText(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("headerText", value);
    }
    /**
     * Sets the integrationId property value. The Integration the message would go through, omitted when the Workspace is held or has none for WhatsApp
     * @param value Value to set for the integrationId property.
     */
    public void setIntegrationId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("integrationId", value);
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
