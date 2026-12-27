package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The event type: a System event&apos;s action, an operational subscription, or a customer&apos;s own action
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WhatsappEngagementTrackingDeniedWebhookEventType implements ValuedEnum {
    WhatsappEngagement_tracking_denied("whatsapp.engagement_tracking_denied");
    public final String value;
    WhatsappEngagementTrackingDeniedWebhookEventType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WhatsappEngagementTrackingDeniedWebhookEventType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "whatsapp.engagement_tracking_denied": return WhatsappEngagement_tracking_denied;
            default: return null;
        }
    }
}
