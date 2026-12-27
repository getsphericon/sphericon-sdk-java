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
 * Send a single transactional email by rendering a referenced template.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SendTransactionalEmailInput implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link SendTransactionalEmailInput} and sets the default values.
     */
    public SendTransactionalEmailInput() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setTrack(false);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SendTransactionalEmailInput}
     */
    @jakarta.annotation.Nonnull
    public static SendTransactionalEmailInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SendTransactionalEmailInput();
    }
    /**
     * Gets the attachments property value. Files sent with the email. They are not kept: the Message does not name them
     * @return a {@link java.util.List<EmailAttachmentInput>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EmailAttachmentInput> getAttachments() {
        return this.backingStore.get("attachments");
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
     * Gets the bcc property value. Addresses that get a copy no other recipient sees, under the rules of `cc`
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getBcc() {
        return this.backingStore.get("bcc");
    }
    /**
     * Gets the cc property value. Addresses that get a copy and that every recipient sees. The Message is the destination&apos;salone and names no copy. A copy to an address in Suppression is left out and the rest goes; asuppressed `destination` sends nothing to anyone. Copies cannot go with `track`, which could nottell who opened the email.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getCc() {
        return this.backingStore.get("cc");
    }
    /**
     * Gets the destination property value. The destination email address
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDestination() {
        return this.backingStore.get("destination");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("attachments", (n) -> { this.setAttachments(n.getCollectionOfObjectValues(EmailAttachmentInput::createFromDiscriminatorValue)); });
        deserializerMap.put("bcc", (n) -> { this.setBcc(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("cc", (n) -> { this.setCc(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("destination", (n) -> { this.setDestination(n.getStringValue()); });
        deserializerMap.put("replyTo", (n) -> { this.setReplyTo(n.getStringValue()); });
        deserializerMap.put("templateId", (n) -> { this.setTemplateId(n.getStringValue()); });
        deserializerMap.put("track", (n) -> { this.setTrack(n.getBooleanValue()); });
        deserializerMap.put("variables", (n) -> { this.setVariables(n.getObjectValue(JsonObject::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the replyTo property value. Where a reply goes; left out, the Sending domain&apos;s default Reply-To
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReplyTo() {
        return this.backingStore.get("replyTo");
    }
    /**
     * Gets the templateId property value. The Template to render at send time (bound by reference, not copied)
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTemplateId() {
        return this.backingStore.get("templateId");
    }
    /**
     * Gets the track property value. Track opens and clicks of this message (default false). The email then carries an openpixel and its links are rewritten; it stays transactional: no unsubscribe link, the sameeligibility and Suppression. Events attach to the Contact the address resolves to, elseare kept by address.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getTrack() {
        return this.backingStore.get("track");
    }
    /**
     * Gets the variables property value. Per-call variables merged into the template&apos;s subject and body (Liquid `{{ }}`)
     * @return a {@link JsonObject}
     */
    @jakarta.annotation.Nullable
    public JsonObject getVariables() {
        return this.backingStore.get("variables");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("attachments", this.getAttachments());
        writer.writeCollectionOfPrimitiveValues("bcc", this.getBcc());
        writer.writeCollectionOfPrimitiveValues("cc", this.getCc());
        writer.writeStringValue("destination", this.getDestination());
        writer.writeStringValue("replyTo", this.getReplyTo());
        writer.writeStringValue("templateId", this.getTemplateId());
        writer.writeBooleanValue("track", this.getTrack());
        writer.writeObjectValue("variables", this.getVariables());
    }
    /**
     * Sets the attachments property value. Files sent with the email. They are not kept: the Message does not name them
     * @param value Value to set for the attachments property.
     */
    public void setAttachments(@jakarta.annotation.Nullable final java.util.List<EmailAttachmentInput> value) {
        this.backingStore.set("attachments", value);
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
     * Sets the bcc property value. Addresses that get a copy no other recipient sees, under the rules of `cc`
     * @param value Value to set for the bcc property.
     */
    public void setBcc(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.backingStore.set("bcc", value);
    }
    /**
     * Sets the cc property value. Addresses that get a copy and that every recipient sees. The Message is the destination&apos;salone and names no copy. A copy to an address in Suppression is left out and the rest goes; asuppressed `destination` sends nothing to anyone. Copies cannot go with `track`, which could nottell who opened the email.
     * @param value Value to set for the cc property.
     */
    public void setCc(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.backingStore.set("cc", value);
    }
    /**
     * Sets the destination property value. The destination email address
     * @param value Value to set for the destination property.
     */
    public void setDestination(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("destination", value);
    }
    /**
     * Sets the replyTo property value. Where a reply goes; left out, the Sending domain&apos;s default Reply-To
     * @param value Value to set for the replyTo property.
     */
    public void setReplyTo(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("replyTo", value);
    }
    /**
     * Sets the templateId property value. The Template to render at send time (bound by reference, not copied)
     * @param value Value to set for the templateId property.
     */
    public void setTemplateId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("templateId", value);
    }
    /**
     * Sets the track property value. Track opens and clicks of this message (default false). The email then carries an openpixel and its links are rewritten; it stays transactional: no unsubscribe link, the sameeligibility and Suppression. Events attach to the Contact the address resolves to, elseare kept by address.
     * @param value Value to set for the track property.
     */
    public void setTrack(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("track", value);
    }
    /**
     * Sets the variables property value. Per-call variables merged into the template&apos;s subject and body (Liquid `{{ }}`)
     * @param value Value to set for the variables property.
     */
    public void setVariables(@jakarta.annotation.Nullable final JsonObject value) {
        this.backingStore.set("variables", value);
    }
}
