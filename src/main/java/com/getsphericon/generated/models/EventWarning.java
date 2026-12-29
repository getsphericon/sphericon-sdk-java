package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * A trait of an accepted Event worth the importer&apos;s attention. `contact_not_found`: the Event wasrecorded without a Contact, because its keys name none, and it is not linked to one later. Only abackfilled Event can have it: a live one creates the Contact.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventWarning implements ValuedEnum {
    Contact_not_found("contact_not_found");
    public final String value;
    EventWarning(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventWarning forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "contact_not_found": return Contact_not_found;
            default: return null;
        }
    }
}
