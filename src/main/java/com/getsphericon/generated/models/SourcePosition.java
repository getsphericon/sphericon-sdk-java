package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Which of a Contact&apos;s two sources a test reads
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SourcePosition implements ValuedEnum {
    First("first"),
    Last("last");
    public final String value;
    SourcePosition(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SourcePosition forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "first": return First;
            case "last": return Last;
            default: return null;
        }
    }
}
