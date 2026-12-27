package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The Channel the content is for: the Broadcast&apos;s own, which an update cannot change
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum UpdateEmailBroadcastVariantInputChannel implements ValuedEnum {
    Email("email");
    public final String value;
    UpdateEmailBroadcastVariantInputChannel(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static UpdateEmailBroadcastVariantInputChannel forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "email": return Email;
            default: return null;
        }
    }
}
