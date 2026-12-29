package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * A role in the Organization itself, which only the console gives and takes
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OrganizationPersonOrganizationRole implements ValuedEnum {
    Owner("owner"),
    Billing_member("billing_member");
    public final String value;
    OrganizationPersonOrganizationRole(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OrganizationPersonOrganizationRole forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "owner": return Owner;
            case "billing_member": return Billing_member;
            default: return null;
        }
    }
}
