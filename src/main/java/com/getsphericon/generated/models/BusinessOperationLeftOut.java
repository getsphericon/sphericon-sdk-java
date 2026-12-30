package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * What the claim of a person was written without: a core attribute whose trait was no valid value of it, or a phone that cannot be read
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum BusinessOperationLeftOut implements ValuedEnum {
    Phone("phone"),
    FirstName("firstName"),
    LastName("lastName"),
    TimeZone("timeZone"),
    Country("country"),
    Locale("locale"),
    Birthday("birthday"),
    City("city"),
    Avatar("avatar");
    public final String value;
    BusinessOperationLeftOut(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static BusinessOperationLeftOut forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "phone": return Phone;
            case "firstName": return FirstName;
            case "lastName": return LastName;
            case "timeZone": return TimeZone;
            case "country": return Country;
            case "locale": return Locale;
            case "birthday": return Birthday;
            case "city": return City;
            case "avatar": return Avatar;
            default: return null;
        }
    }
}
