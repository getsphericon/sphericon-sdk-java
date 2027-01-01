package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * What becomes of ad spend given by hand, by file or through the API for the campaigns and days a Connection reads. It holds for the places of `overlap` and for every read from then on, and any other place is asked about.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AdSpendOverlapChoice implements ValuedEnum {
    Replace("replace"),
    Add("add");
    public final String value;
    AdSpendOverlapChoice(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AdSpendOverlapChoice forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "replace": return Replace;
            case "add": return Add;
            default: return null;
        }
    }
}
