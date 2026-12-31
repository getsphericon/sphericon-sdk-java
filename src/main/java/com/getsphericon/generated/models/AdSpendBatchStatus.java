package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Outcome of one row of an ad spend batch
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AdSpendBatchStatus implements ValuedEnum {
    Saved("saved"),
    Failed("failed");
    public final String value;
    AdSpendBatchStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AdSpendBatchStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "saved": return Saved;
            case "failed": return Failed;
            default: return null;
        }
    }
}
