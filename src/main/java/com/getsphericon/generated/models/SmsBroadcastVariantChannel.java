package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The Channel the content is for
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SmsBroadcastVariantChannel implements ValuedEnum {
    Sms("sms");
    public final String value;
    SmsBroadcastVariantChannel(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SmsBroadcastVariantChannel forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "sms": return Sms;
            default: return null;
        }
    }
}
