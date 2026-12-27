package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The Channel the content is for: the Broadcast&apos;s own
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum UpdateWhatsAppBroadcastVariantInputChannel implements ValuedEnum {
    Whatsapp("whatsapp");
    public final String value;
    UpdateWhatsAppBroadcastVariantInputChannel(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static UpdateWhatsAppBroadcastVariantInputChannel forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "whatsapp": return Whatsapp;
            default: return null;
        }
    }
}
