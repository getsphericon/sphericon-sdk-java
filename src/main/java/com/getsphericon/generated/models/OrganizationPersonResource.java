package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * One person of the Organization: everything they have in it, and nothing of another. A row with no`userId`, `organizationRole`, `memberships` or `invitations` is an address invited as a Billingmember, a role the console alone gives
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OrganizationPersonResource implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link OrganizationPersonResource} and sets the default values.
     */
    public OrganizationPersonResource() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OrganizationPersonResource}
     */
    @jakarta.annotation.Nonnull
    public static OrganizationPersonResource createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OrganizationPersonResource();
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
     * Gets the email property value. The person&apos;s address, which tells the rows apart
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEmail() {
        return this.backingStore.get("email");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("email", (n) -> { this.setEmail(n.getStringValue()); });
        deserializerMap.put("invitations", (n) -> { this.setInvitations(n.getCollectionOfObjectValues(OrganizationPersonInvitation::createFromDiscriminatorValue)); });
        deserializerMap.put("memberships", (n) -> { this.setMemberships(n.getCollectionOfObjectValues(OrganizationMembershipResource::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getObjectValue(OrganizationPersonResourceName::createFromDiscriminatorValue)); });
        deserializerMap.put("organizationRole", (n) -> { this.setOrganizationRole(n.getEnumValue(OrganizationPersonOrganizationRole::forValue)); });
        deserializerMap.put("userId", (n) -> { this.setUserId(n.getObjectValue(EntityId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the invitations property value. The Workspaces the person is invited to and has not joined
     * @return a {@link java.util.List<OrganizationPersonInvitation>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OrganizationPersonInvitation> getInvitations() {
        return this.backingStore.get("invitations");
    }
    /**
     * Gets the memberships property value. The Workspaces the person is in, the Deactivated Memberships among them
     * @return a {@link java.util.List<OrganizationMembershipResource>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OrganizationMembershipResource> getMemberships() {
        return this.backingStore.get("memberships");
    }
    /**
     * Gets the name property value. The person&apos;s name; null for an address that is only invited
     * @return a {@link OrganizationPersonResourceName}
     */
    @jakarta.annotation.Nullable
    public OrganizationPersonResourceName getName() {
        return this.backingStore.get("name");
    }
    /**
     * Gets the organizationRole property value. The person&apos;s role in the Organization; null for most people
     * @return a {@link OrganizationPersonOrganizationRole}
     */
    @jakarta.annotation.Nullable
    public OrganizationPersonOrganizationRole getOrganizationRole() {
        return this.backingStore.get("organizationRole");
    }
    /**
     * Gets the userId property value. The person&apos;s User id, which a Deactivation names; null for an address that is only invited
     * @return a {@link EntityId}
     */
    @jakarta.annotation.Nullable
    public EntityId getUserId() {
        return this.backingStore.get("userId");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("email", this.getEmail());
        writer.writeCollectionOfObjectValues("invitations", this.getInvitations());
        writer.writeCollectionOfObjectValues("memberships", this.getMemberships());
        writer.writeObjectValue("name", this.getName());
        writer.writeEnumValue("organizationRole", this.getOrganizationRole());
        writer.writeObjectValue("userId", this.getUserId());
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
     * Sets the email property value. The person&apos;s address, which tells the rows apart
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("email", value);
    }
    /**
     * Sets the invitations property value. The Workspaces the person is invited to and has not joined
     * @param value Value to set for the invitations property.
     */
    public void setInvitations(@jakarta.annotation.Nullable final java.util.List<OrganizationPersonInvitation> value) {
        this.backingStore.set("invitations", value);
    }
    /**
     * Sets the memberships property value. The Workspaces the person is in, the Deactivated Memberships among them
     * @param value Value to set for the memberships property.
     */
    public void setMemberships(@jakarta.annotation.Nullable final java.util.List<OrganizationMembershipResource> value) {
        this.backingStore.set("memberships", value);
    }
    /**
     * Sets the name property value. The person&apos;s name; null for an address that is only invited
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final OrganizationPersonResourceName value) {
        this.backingStore.set("name", value);
    }
    /**
     * Sets the organizationRole property value. The person&apos;s role in the Organization; null for most people
     * @param value Value to set for the organizationRole property.
     */
    public void setOrganizationRole(@jakarta.annotation.Nullable final OrganizationPersonOrganizationRole value) {
        this.backingStore.set("organizationRole", value);
    }
    /**
     * Sets the userId property value. The person&apos;s User id, which a Deactivation names; null for an address that is only invited
     * @param value Value to set for the userId property.
     */
    public void setUserId(@jakarta.annotation.Nullable final EntityId value) {
        this.backingStore.set("userId", value);
    }
    /**
     * Composed type wrapper for classes {@link OrganizationPersonResourceNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPersonResourceName implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link OrganizationPersonResourceName} and sets the default values.
         */
        public OrganizationPersonResourceName() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPersonResourceName}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPersonResourceName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPersonResourceName result = new OrganizationPersonResourceName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPersonResourceNameMember1(new OrganizationPersonResourceNameMember1());
            }
            return result;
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
            if (this.getOrganizationPersonResourceNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPersonResourceNameMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the OrganizationPersonResource_nameMember1 property value. Composed type representation for type {@link OrganizationPersonResourceNameMember1}
         * @return a {@link OrganizationPersonResourceNameMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPersonResourceNameMember1 getOrganizationPersonResourceNameMember1() {
            return this.backingStore.get("organizationPersonResourceNameMember1");
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.backingStore.get("string");
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getOrganizationPersonResourceNameMember1());
            }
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
         * Sets the OrganizationPersonResource_nameMember1 property value. Composed type representation for type {@link OrganizationPersonResourceNameMember1}
         * @param value Value to set for the OrganizationPersonResource_nameMember1 property.
         */
        public void setOrganizationPersonResourceNameMember1(@jakarta.annotation.Nullable final OrganizationPersonResourceNameMember1 value) {
            this.backingStore.set("organizationPersonResourceNameMember1", value);
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.backingStore.set("string", value);
        }
    }
}
