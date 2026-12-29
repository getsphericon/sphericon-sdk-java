package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * A Role a person can be given from the Organization: `owner` is given in the Workspace alone
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OrganizationGrantedRole implements ValuedEnum {
    Member("member"),
    Admin("admin");
    public final String value;
    OrganizationGrantedRole(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OrganizationGrantedRole forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "member": return Member;
            case "admin": return Admin;
            default: return null;
        }
    }
}
