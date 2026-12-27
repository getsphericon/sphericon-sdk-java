package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The event type: a System event&apos;s action, an operational subscription, or a customer&apos;s own action
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WhatsappConfirmedWebhookEventType implements ValuedEnum {
    WhatsappConfirmed("whatsapp.confirmed");
    public final String value;
    WhatsappConfirmedWebhookEventType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WhatsappConfirmedWebhookEventType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "whatsapp.confirmed": return WhatsappConfirmed;
            default: return null;
        }
    }
}
