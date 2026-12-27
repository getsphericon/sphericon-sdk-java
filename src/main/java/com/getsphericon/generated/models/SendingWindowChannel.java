package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * A Channel a Sending window holds (ADR 0134): SMS and WhatsApp, since email and Telegram go out atany hour
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SendingWindowChannel implements ValuedEnum {
    Sms("sms"),
    Whatsapp("whatsapp");
    public final String value;
    SendingWindowChannel(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SendingWindowChannel forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "sms": return Sms;
            case "whatsapp": return Whatsapp;
            default: return null;
        }
    }
}
