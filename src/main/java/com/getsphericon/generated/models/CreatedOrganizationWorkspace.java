package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * The new Workspace, with the API token that was asked for
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CreatedOrganizationWorkspace implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link CreatedOrganizationWorkspace} and sets the default values.
     */
    public CreatedOrganizationWorkspace() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreatedOrganizationWorkspace}
     */
    @jakarta.annotation.Nonnull
    public static CreatedOrganizationWorkspace createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreatedOrganizationWorkspace();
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
     * Gets the apiToken property value. The API token of the new Workspace with its secret, shown once; null when none was asked for
     * @return a {@link CreateApiTokenResponse}
     */
    @jakarta.annotation.Nullable
    public CreateApiTokenResponse getApiToken() {
        return this.backingStore.get("apiToken");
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
     * Gets the createdAt property value. When the Workspace was created
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.backingStore.get("createdAt");
    }
    /**
     * Gets the discardedAt property value. When it was deleted; null while it is live
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getDiscardedAt() {
        return this.backingStore.get("discardedAt");
    }
    /**
     * Gets the eraseAt property value. When the data of a deleted Workspace will be erased; null while it is live
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getEraseAt() {
        return this.backingStore.get("eraseAt");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("apiToken", (n) -> { this.setApiToken(n.getObjectValue(CreateApiTokenResponse::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("discardedAt", (n) -> { this.setDiscardedAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        deserializerMap.put("eraseAt", (n) -> { this.setEraseAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("revision", (n) -> { this.setRevision(n.getIntegerValue()); });
        deserializerMap.put("suspendedAt", (n) -> { this.setSuspendedAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The Workspace id
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.backingStore.get("id");
    }
    /**
     * Gets the name property value. The Workspace&apos;s name
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.backingStore.get("name");
    }
    /**
     * Gets the revision property value. The revision of the Workspace this answer shows (ADR 0119): a rename names it in `If-Match`
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getRevision() {
        return this.backingStore.get("revision");
    }
    /**
     * Gets the suspendedAt property value. When it was suspended; null while it is not
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getSuspendedAt() {
        return this.backingStore.get("suspendedAt");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("apiToken", this.getApiToken());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("discardedAt", this.getDiscardedAt());
        writer.writeObjectValue("eraseAt", this.getEraseAt());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("name", this.getName());
        writer.writeIntegerValue("revision", this.getRevision());
        writer.writeObjectValue("suspendedAt", this.getSuspendedAt());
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
     * Sets the apiToken property value. The API token of the new Workspace with its secret, shown once; null when none was asked for
     * @param value Value to set for the apiToken property.
     */
    public void setApiToken(@jakarta.annotation.Nullable final CreateApiTokenResponse value) {
        this.backingStore.set("apiToken", value);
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
     * Sets the createdAt property value. When the Workspace was created
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("createdAt", value);
    }
    /**
     * Sets the discardedAt property value. When it was deleted; null while it is live
     * @param value Value to set for the discardedAt property.
     */
    public void setDiscardedAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("discardedAt", value);
    }
    /**
     * Sets the eraseAt property value. When the data of a deleted Workspace will be erased; null while it is live
     * @param value Value to set for the eraseAt property.
     */
    public void setEraseAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("eraseAt", value);
    }
    /**
     * Sets the id property value. The Workspace id
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("id", value);
    }
    /**
     * Sets the name property value. The Workspace&apos;s name
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("name", value);
    }
    /**
     * Sets the revision property value. The revision of the Workspace this answer shows (ADR 0119): a rename names it in `If-Match`
     * @param value Value to set for the revision property.
     */
    public void setRevision(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("revision", value);
    }
    /**
     * Sets the suspendedAt property value. When it was suspended; null while it is not
     * @param value Value to set for the suspendedAt property.
     */
    public void setSuspendedAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("suspendedAt", value);
    }
}
