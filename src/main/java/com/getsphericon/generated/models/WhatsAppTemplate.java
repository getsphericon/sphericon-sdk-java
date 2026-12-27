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
 * An approved marketing template of a number&apos;s Messaging account
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhatsAppTemplate implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link WhatsAppTemplate} and sets the default values.
     */
    public WhatsAppTemplate() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WhatsAppTemplate}
     */
    @jakarta.annotation.Nonnull
    public static WhatsAppTemplate createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WhatsAppTemplate();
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
     * Gets the body property value. The body
     * @return a {@link WhatsAppTemplateBody}
     */
    @jakarta.annotation.Nullable
    public WhatsAppTemplateBody getBody() {
        return this.backingStore.get("body");
    }
    /**
     * Gets the buttons property value. The buttons, in their order
     * @return a {@link java.util.List<WhatsAppTemplateButton>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WhatsAppTemplateButton> getButtons() {
        return this.backingStore.get("buttons");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("body", (n) -> { this.setBody(n.getObjectValue(WhatsAppTemplateBody::createFromDiscriminatorValue)); });
        deserializerMap.put("buttons", (n) -> { this.setButtons(n.getCollectionOfObjectValues(WhatsAppTemplateButton::createFromDiscriminatorValue)); });
        deserializerMap.put("footer", (n) -> { this.setFooter(n.getStringValue()); });
        deserializerMap.put("header", (n) -> { this.setHeader(n.getObjectValue(WhatsAppTemplateHeader::createFromDiscriminatorValue)); });
        deserializerMap.put("language", (n) -> { this.setLanguage(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the footer property value. The footer&apos;s text, empty when it has none
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFooter() {
        return this.backingStore.get("footer");
    }
    /**
     * Gets the header property value. The header, null when it has none
     * @return a {@link WhatsAppTemplateHeader}
     */
    @jakarta.annotation.Nullable
    public WhatsAppTemplateHeader getHeader() {
        return this.backingStore.get("header");
    }
    /**
     * Gets the language property value. Its language code
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLanguage() {
        return this.backingStore.get("language");
    }
    /**
     * Gets the name property value. The template&apos;s name
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.backingStore.get("name");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("body", this.getBody());
        writer.writeCollectionOfObjectValues("buttons", this.getButtons());
        writer.writeStringValue("footer", this.getFooter());
        writer.writeObjectValue("header", this.getHeader());
        writer.writeStringValue("language", this.getLanguage());
        writer.writeStringValue("name", this.getName());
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
     * Sets the body property value. The body
     * @param value Value to set for the body property.
     */
    public void setBody(@jakarta.annotation.Nullable final WhatsAppTemplateBody value) {
        this.backingStore.set("body", value);
    }
    /**
     * Sets the buttons property value. The buttons, in their order
     * @param value Value to set for the buttons property.
     */
    public void setButtons(@jakarta.annotation.Nullable final java.util.List<WhatsAppTemplateButton> value) {
        this.backingStore.set("buttons", value);
    }
    /**
     * Sets the footer property value. The footer&apos;s text, empty when it has none
     * @param value Value to set for the footer property.
     */
    public void setFooter(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("footer", value);
    }
    /**
     * Sets the header property value. The header, null when it has none
     * @param value Value to set for the header property.
     */
    public void setHeader(@jakarta.annotation.Nullable final WhatsAppTemplateHeader value) {
        this.backingStore.set("header", value);
    }
    /**
     * Sets the language property value. Its language code
     * @param value Value to set for the language property.
     */
    public void setLanguage(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("language", value);
    }
    /**
     * Sets the name property value. The template&apos;s name
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("name", value);
    }
}
