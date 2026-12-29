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
 * Addresses to invite into several Workspaces of the Organization at once
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CreateOrganizationInvitationsInput implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link CreateOrganizationInvitationsInput} and sets the default values.
     */
    public CreateOrganizationInvitationsInput() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreateOrganizationInvitationsInput}
     */
    @jakarta.annotation.Nonnull
    public static CreateOrganizationInvitationsInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreateOrganizationInvitationsInput();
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
     * Gets the emails property value. The addresses to invite
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getEmails() {
        return this.backingStore.get("emails");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("emails", (n) -> { this.setEmails(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("workspaces", (n) -> { this.setWorkspaces(n.getCollectionOfObjectValues(OrganizationInvitationWorkspaceInput::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the workspaces property value. The Workspaces, with a Role in each. A Workspace named twice counts once
     * @return a {@link java.util.List<OrganizationInvitationWorkspaceInput>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OrganizationInvitationWorkspaceInput> getWorkspaces() {
        return this.backingStore.get("workspaces");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("emails", this.getEmails());
        writer.writeCollectionOfObjectValues("workspaces", this.getWorkspaces());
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
     * Sets the emails property value. The addresses to invite
     * @param value Value to set for the emails property.
     */
    public void setEmails(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.backingStore.set("emails", value);
    }
    /**
     * Sets the workspaces property value. The Workspaces, with a Role in each. A Workspace named twice counts once
     * @param value Value to set for the workspaces property.
     */
    public void setWorkspaces(@jakarta.annotation.Nullable final java.util.List<OrganizationInvitationWorkspaceInput> value) {
        this.backingStore.set("workspaces", value);
    }
}
