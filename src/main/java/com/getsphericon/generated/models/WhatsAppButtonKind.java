package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * What a template&apos;s button does
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WhatsAppButtonKind implements ValuedEnum {
    Url("url"),
    Phone_number("phone_number"),
    Quick_reply("quick_reply"),
    Other("other");
    public final String value;
    WhatsAppButtonKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WhatsAppButtonKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "url": return Url;
            case "phone_number": return Phone_number;
            case "quick_reply": return Quick_reply;
            case "other": return Other;
            default: return null;
        }
    }
}
