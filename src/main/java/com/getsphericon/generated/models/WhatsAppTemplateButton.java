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
 * One button of a template
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhatsAppTemplateButton implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link WhatsAppTemplateButton} and sets the default values.
     */
    public WhatsAppTemplateButton() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WhatsAppTemplateButton}
     */
    @jakarta.annotation.Nonnull
    public static WhatsAppTemplateButton createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WhatsAppTemplateButton();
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
     * Gets the breaksUnsubscribeLink property value. Whether `{{ unsubscribe_url }}` in the suffix would make a broken link, which Schedule and Publish refuse: the button&apos;s URL is on the tracking domain and is not the start of the unsubscribe link. With this and `opensUnsubscribeLink` both false the whole link is added to the button&apos;s URL
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getBreaksUnsubscribeLink() {
        return this.backingStore.get("breaksUnsubscribeLink");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("breaksUnsubscribeLink", (n) -> { this.setBreaksUnsubscribeLink(n.getBooleanValue()); });
        deserializerMap.put("index", (n) -> { this.setIndex(n.getIntegerValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(WhatsAppButtonKind::forValue)); });
        deserializerMap.put("opensUnsubscribeLink", (n) -> { this.setOpensUnsubscribeLink(n.getBooleanValue()); });
        deserializerMap.put("optOut", (n) -> { this.setOptOut(n.getBooleanValue()); });
        deserializerMap.put("phoneNumber", (n) -> { this.setPhoneNumber(n.getStringValue()); });
        deserializerMap.put("text", (n) -> { this.setText(n.getStringValue()); });
        deserializerMap.put("tracksSuffix", (n) -> { this.setTracksSuffix(n.getBooleanValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        deserializerMap.put("variables", (n) -> { this.setVariables(n.getCollectionOfObjectValues(WhatsAppTemplateVariable::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the index property value. The button&apos;s place among the template&apos;s buttons, from 0
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getIndex() {
        return this.backingStore.get("index");
    }
    /**
     * Gets the kind property value. What the button does
     * @return a {@link WhatsAppButtonKind}
     */
    @jakarta.annotation.Nullable
    public WhatsAppButtonKind getKind() {
        return this.backingStore.get("kind");
    }
    /**
     * Gets the opensUnsubscribeLink property value. Whether `{{ unsubscribe_url }}` in the suffix opens the unsubscribe page: the button&apos;s URL is the start of the unsubscribe link
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getOpensUnsubscribeLink() {
        return this.backingStore.get("opensUnsubscribeLink");
    }
    /**
     * Gets the optOut property value. Whether a tap on the button unsubscribes the person: a quick reply whose label is the opt-out of a marketing template. A tap on any other button is an ordinary reply
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getOptOut() {
        return this.backingStore.get("optOut");
    }
    /**
     * Gets the phoneNumber property value. The number of a phone button, else empty
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPhoneNumber() {
        return this.backingStore.get("phoneNumber");
    }
    /**
     * Gets the text property value. The button&apos;s label
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getText() {
        return this.backingStore.get("text");
    }
    /**
     * Gets the tracksSuffix property value. Whether a full link mapped to the suffix is tracked: the button&apos;s URL starts with the Workspace&apos;s Tracking domain
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getTracksSuffix() {
        return this.backingStore.get("tracksSuffix");
    }
    /**
     * Gets the url property value. The URL of a URL button, else empty
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.backingStore.get("url");
    }
    /**
     * Gets the variables property value. The URL&apos;s variable, whose value is the button&apos;s suffix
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
        writer.writeBooleanValue("breaksUnsubscribeLink", this.getBreaksUnsubscribeLink());
        writer.writeIntegerValue("index", this.getIndex());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeBooleanValue("opensUnsubscribeLink", this.getOpensUnsubscribeLink());
        writer.writeBooleanValue("optOut", this.getOptOut());
        writer.writeStringValue("phoneNumber", this.getPhoneNumber());
        writer.writeStringValue("text", this.getText());
        writer.writeBooleanValue("tracksSuffix", this.getTracksSuffix());
        writer.writeStringValue("url", this.getUrl());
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
     * Sets the breaksUnsubscribeLink property value. Whether `{{ unsubscribe_url }}` in the suffix would make a broken link, which Schedule and Publish refuse: the button&apos;s URL is on the tracking domain and is not the start of the unsubscribe link. With this and `opensUnsubscribeLink` both false the whole link is added to the button&apos;s URL
     * @param value Value to set for the breaksUnsubscribeLink property.
     */
    public void setBreaksUnsubscribeLink(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("breaksUnsubscribeLink", value);
    }
    /**
     * Sets the index property value. The button&apos;s place among the template&apos;s buttons, from 0
     * @param value Value to set for the index property.
     */
    public void setIndex(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("index", value);
    }
    /**
     * Sets the kind property value. What the button does
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final WhatsAppButtonKind value) {
        this.backingStore.set("kind", value);
    }
    /**
     * Sets the opensUnsubscribeLink property value. Whether `{{ unsubscribe_url }}` in the suffix opens the unsubscribe page: the button&apos;s URL is the start of the unsubscribe link
     * @param value Value to set for the opensUnsubscribeLink property.
     */
    public void setOpensUnsubscribeLink(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("opensUnsubscribeLink", value);
    }
    /**
     * Sets the optOut property value. Whether a tap on the button unsubscribes the person: a quick reply whose label is the opt-out of a marketing template. A tap on any other button is an ordinary reply
     * @param value Value to set for the optOut property.
     */
    public void setOptOut(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("optOut", value);
    }
    /**
     * Sets the phoneNumber property value. The number of a phone button, else empty
     * @param value Value to set for the phoneNumber property.
     */
    public void setPhoneNumber(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("phoneNumber", value);
    }
    /**
     * Sets the text property value. The button&apos;s label
     * @param value Value to set for the text property.
     */
    public void setText(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("text", value);
    }
    /**
     * Sets the tracksSuffix property value. Whether a full link mapped to the suffix is tracked: the button&apos;s URL starts with the Workspace&apos;s Tracking domain
     * @param value Value to set for the tracksSuffix property.
     */
    public void setTracksSuffix(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("tracksSuffix", value);
    }
    /**
     * Sets the url property value. The URL of a URL button, else empty
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("url", value);
    }
    /**
     * Sets the variables property value. The URL&apos;s variable, whose value is the button&apos;s suffix
     * @param value Value to set for the variables property.
     */
    public void setVariables(@jakarta.annotation.Nullable final java.util.List<WhatsAppTemplateVariable> value) {
        this.backingStore.set("variables", value);
    }
}
