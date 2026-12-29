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
 * A Workspace to create in the Organization
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CreateOrganizationWorkspaceInput implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link CreateOrganizationWorkspaceInput} and sets the default values.
     */
    public CreateOrganizationWorkspaceInput() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreateOrganizationWorkspaceInput}
     */
    @jakarta.annotation.Nonnull
    public static CreateOrganizationWorkspaceInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreateOrganizationWorkspaceInput();
    }
    /**
     * Gets the apiToken property value. One API token of the new Workspace, returned in this answer alone. It may hold any scope but`mcp:persistent_approval`. No operation makes a token for a Workspace that exists
     * @return a {@link CreateApiTokenInput}
     */
    @jakarta.annotation.Nullable
    public CreateApiTokenInput getApiToken() {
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("apiToken", (n) -> { this.setApiToken(n.getObjectValue(CreateApiTokenInput::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("ownerEmail", (n) -> { this.setOwnerEmail(n.getStringValue()); });
        return deserializerMap;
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
     * Gets the ownerEmail property value. The Organization Owner who becomes its Owner. Without one it is the person who made the token,while they are an Organization Owner, and otherwise the oldest Organization Owner
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOwnerEmail() {
        return this.backingStore.get("ownerEmail");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("apiToken", this.getApiToken());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("ownerEmail", this.getOwnerEmail());
    }
    /**
     * Sets the apiToken property value. One API token of the new Workspace, returned in this answer alone. It may hold any scope but`mcp:persistent_approval`. No operation makes a token for a Workspace that exists
     * @param value Value to set for the apiToken property.
     */
    public void setApiToken(@jakarta.annotation.Nullable final CreateApiTokenInput value) {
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
     * Sets the name property value. The Workspace&apos;s name
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("name", value);
    }
    /**
     * Sets the ownerEmail property value. The Organization Owner who becomes its Owner. Without one it is the person who made the token,while they are an Organization Owner, and otherwise the oldest Organization Owner
     * @param value Value to set for the ownerEmail property.
     */
    public void setOwnerEmail(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("ownerEmail", value);
    }
}
