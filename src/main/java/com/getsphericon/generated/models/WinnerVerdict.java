package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * How the Winner was picked
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WinnerVerdict implements ValuedEnum {
    Picked_by_hand("picked_by_hand"),
    Significant("significant"),
    No_significant_winner("no_significant_winner");
    public final String value;
    WinnerVerdict(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WinnerVerdict forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "picked_by_hand": return Picked_by_hand;
            case "significant": return Significant;
            case "no_significant_winner": return No_significant_winner;
            default: return null;
        }
    }
}
