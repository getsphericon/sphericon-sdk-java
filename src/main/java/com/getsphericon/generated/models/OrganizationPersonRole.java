package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * A Role in a Workspace
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OrganizationPersonRole implements ValuedEnum {
    Member("member"),
    Admin("admin"),
    Owner("owner");
    public final String value;
    OrganizationPersonRole(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OrganizationPersonRole forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "member": return Member;
            case "admin": return Admin;
            case "owner": return Owner;
            default: return null;
        }
    }
}
