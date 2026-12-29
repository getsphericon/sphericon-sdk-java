package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Why an address was not invited to a Workspace
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OrganizationInvitationSkipReason implements ValuedEnum {
    Already_member("already_member"),
    Deactivated_member("deactivated_member");
    public final String value;
    OrganizationInvitationSkipReason(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OrganizationInvitationSkipReason forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "already_member": return Already_member;
            case "deactivated_member": return Deactivated_member;
            default: return null;
        }
    }
}
