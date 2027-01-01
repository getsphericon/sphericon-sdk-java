package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * What of a new contact is worth a look; the contact is created all the same.`email_not_verified`: nobody has said that its email address is the person&apos;s. Marketing email skipsthe address while the Workspace&apos;s `requireVerifiedAddress` is on. Once your site has verified it, send`emailVerified: true` with the `email`. `email_typo`: the address&apos;s domain looks like a typo of a bigmailbox domain; it is never corrected, and `suggestedEmail` holds the likely address.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ContactCreateWarning implements ValuedEnum {
    Email_not_verified("email_not_verified"),
    Email_typo("email_typo");
    public final String value;
    ContactCreateWarning(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ContactCreateWarning forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "email_not_verified": return Email_not_verified;
            case "email_typo": return Email_typo;
            default: return null;
        }
    }
}
