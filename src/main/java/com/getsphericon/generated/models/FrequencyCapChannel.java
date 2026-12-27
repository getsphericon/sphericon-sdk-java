package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * A Channel a Frequency cap counts marketing messages on (ADR 0137)
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum FrequencyCapChannel implements ValuedEnum {
    Email("email"),
    Telegram("telegram"),
    Sms("sms"),
    Whatsapp("whatsapp");
    public final String value;
    FrequencyCapChannel(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static FrequencyCapChannel forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "email": return Email;
            case "telegram": return Telegram;
            case "sms": return Sms;
            case "whatsapp": return Whatsapp;
            default: return null;
        }
    }
}
