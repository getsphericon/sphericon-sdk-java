package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * A trait of an item worth the importer&apos;s attention; the contact is stored all the same.`disposable_email`: an address at a throwaway mailbox provider. `role_email`: an address of afunction rather than a person, such as `info@` or `sales@`. `email_typo`: an address whose domainlooks like a typo of a big mailbox domain; it is never corrected, and `suggestedEmail` holds thelikely address. `consent_time_in_future`: a consent&apos;s`occurredAt` was in the future, so it was dropped and the consent recorded as given now.`keys_name_two_contacts`: another contact holds the item&apos;s `email` or `phone`. Each taken keywas left out, even if the matched contact had none. A skipped email verifies neither contact.`phone_consent_not_carried`: the item replaced a `phone`that had a confirmation and the new number has none, so consent to texts did not move with it andtexts to the contact stop until the new number is confirmed; the item is written, and the oldnumber keeps its confirmation. To avoid it, send `smsConsent` or `whatsappConsent` with the new number, or ask theperson to confirm it. A changed `email` raises no such warning.`email_not_verified`: the item gave the contact an email address it did not have, and nobody has saidthat it is the person&apos;s; `emailConsent` does not say so. Marketing email skips the address while theWorkspace&apos;s `requireVerifiedAddress` is on. Once your site has verified it, send`emailVerified: true` with the `email`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ContactBatchWarning implements ValuedEnum {
    Disposable_email("disposable_email"),
    Role_email("role_email"),
    Email_typo("email_typo"),
    Consent_time_in_future("consent_time_in_future"),
    Keys_name_two_contacts("keys_name_two_contacts"),
    Phone_consent_not_carried("phone_consent_not_carried"),
    Email_not_verified("email_not_verified");
    public final String value;
    ContactBatchWarning(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ContactBatchWarning forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "disposable_email": return Disposable_email;
            case "role_email": return Role_email;
            case "email_typo": return Email_typo;
            case "consent_time_in_future": return Consent_time_in_future;
            case "keys_name_two_contacts": return Keys_name_two_contacts;
            case "phone_consent_not_carried": return Phone_consent_not_carried;
            case "email_not_verified": return Email_not_verified;
            default: return null;
        }
    }
}
