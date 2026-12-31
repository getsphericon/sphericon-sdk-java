package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Picks by
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WinnerMetric implements ValuedEnum {
    Click_rate("click_rate"),
    Revenue_per_recipient("revenue_per_recipient");
    public final String value;
    WinnerMetric(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WinnerMetric forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "click_rate": return Click_rate;
            case "revenue_per_recipient": return Revenue_per_recipient;
            default: return null;
        }
    }
}
