package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SourceDetailLeafInputKind implements ValuedEnum {
    SourceDetail("sourceDetail");
    public final String value;
    SourceDetailLeafInputKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SourceDetailLeafInputKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "sourceDetail": return SourceDetail;
            default: return null;
        }
    }
}
