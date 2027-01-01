package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Where the reading of a Connection&apos;s ad spend stands.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AdSpendReadingState implements ValuedEnum {
    History("history"),
    Following("following"),
    Overlap("overlap"),
    Paused("paused");
    public final String value;
    AdSpendReadingState(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AdSpendReadingState forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "history": return History;
            case "following": return Following;
            case "overlap": return Overlap;
            case "paused": return Paused;
            default: return null;
        }
    }
}
