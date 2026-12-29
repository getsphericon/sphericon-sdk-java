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
 * A person&apos;s Membership in one Workspace of the Organization
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OrganizationMembershipResource implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link OrganizationMembershipResource} and sets the default values.
     */
    public OrganizationMembershipResource() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OrganizationMembershipResource}
     */
    @jakarta.annotation.Nonnull
    public static OrganizationMembershipResource createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OrganizationMembershipResource();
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
     * Gets the deactivatedAt property value. When the person was deactivated there; null while they have access
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getDeactivatedAt() {
        return this.backingStore.get("deactivatedAt");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("deactivatedAt", (n) -> { this.setDeactivatedAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("role", (n) -> { this.setRole(n.getEnumValue(OrganizationPersonRole::forValue)); });
        deserializerMap.put("workspace", (n) -> { this.setWorkspace(n.getObjectValue(OrganizationPersonWorkspace::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The Membership id, which a Role change names
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.backingStore.get("id");
    }
    /**
     * Gets the role property value. The person&apos;s Role there
     * @return a {@link OrganizationPersonRole}
     */
    @jakarta.annotation.Nullable
    public OrganizationPersonRole getRole() {
        return this.backingStore.get("role");
    }
    /**
     * Gets the workspace property value. A Workspace of the Organization, as a person&apos;s place names it
     * @return a {@link OrganizationPersonWorkspace}
     */
    @jakarta.annotation.Nullable
    public OrganizationPersonWorkspace getWorkspace() {
        return this.backingStore.get("workspace");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("deactivatedAt", this.getDeactivatedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("role", this.getRole());
        writer.writeObjectValue("workspace", this.getWorkspace());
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
     * Sets the deactivatedAt property value. When the person was deactivated there; null while they have access
     * @param value Value to set for the deactivatedAt property.
     */
    public void setDeactivatedAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("deactivatedAt", value);
    }
    /**
     * Sets the id property value. The Membership id, which a Role change names
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("id", value);
    }
    /**
     * Sets the role property value. The person&apos;s Role there
     * @param value Value to set for the role property.
     */
    public void setRole(@jakarta.annotation.Nullable final OrganizationPersonRole value) {
        this.backingStore.set("role", value);
    }
    /**
     * Sets the workspace property value. A Workspace of the Organization, as a person&apos;s place names it
     * @param value Value to set for the workspace property.
     */
    public void setWorkspace(@jakarta.annotation.Nullable final OrganizationPersonWorkspace value) {
        this.backingStore.set("workspace", value);
    }
}
