package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The Channel the content is for: the Broadcast&apos;s own, which an update cannot change
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum UpdateSmsBroadcastVariantInputChannel implements ValuedEnum {
    Sms("sms");
    public final String value;
    UpdateSmsBroadcastVariantInputChannel(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static UpdateSmsBroadcastVariantInputChannel forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "sms": return Sms;
            default: return null;
        }
    }
}
