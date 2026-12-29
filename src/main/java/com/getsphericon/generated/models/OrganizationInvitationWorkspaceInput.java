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
 * A Workspace to invite into, and the Role there
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OrganizationInvitationWorkspaceInput implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link OrganizationInvitationWorkspaceInput} and sets the default values.
     */
    public OrganizationInvitationWorkspaceInput() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OrganizationInvitationWorkspaceInput}
     */
    @jakarta.annotation.Nonnull
    public static OrganizationInvitationWorkspaceInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OrganizationInvitationWorkspaceInput();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("role", (n) -> { this.setRole(n.getEnumValue(OrganizationGrantedRole::forValue)); });
        deserializerMap.put("workspaceId", (n) -> { this.setWorkspaceId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the role property value. The Role the Invitation gives there
     * @return a {@link OrganizationGrantedRole}
     */
    @jakarta.annotation.Nullable
    public OrganizationGrantedRole getRole() {
        return this.backingStore.get("role");
    }
    /**
     * Gets the workspaceId property value. The Workspace id
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWorkspaceId() {
        return this.backingStore.get("workspaceId");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("role", this.getRole());
        writer.writeStringValue("workspaceId", this.getWorkspaceId());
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
     * Sets the role property value. The Role the Invitation gives there
     * @param value Value to set for the role property.
     */
    public void setRole(@jakarta.annotation.Nullable final OrganizationGrantedRole value) {
        this.backingStore.set("role", value);
    }
    /**
     * Sets the workspaceId property value. The Workspace id
     * @param value Value to set for the workspaceId property.
     */
    public void setWorkspaceId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("workspaceId", value);
    }
}
