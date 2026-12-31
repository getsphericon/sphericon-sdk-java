package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * System Event actions that may be a Result on at least one Channel (ADR 0404): those a goal mayname, less every Event about a message.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WorkspaceResultAction implements ValuedEnum {
    Onsite_formClicked("onsite_form.clicked"),
    Onsite_formSubmitted("onsite_form.submitted"),
    ContactCreated("contact.created"),
    EmailConfirmed("email.confirmed"),
    EmailVerified("email.verified"),
    ContactTagged("contact.tagged"),
    ContactUntagged("contact.untagged"),
    ContactField_changed("contact.field_changed"),
    AutomationEnrolled("automation.enrolled"),
    AutomationCompleted("automation.completed"),
    AutomationGoal_reached("automation.goal_reached"),
    AutomationExited("automation.exited"),
    TelegramBound("telegram.bound"),
    SmsConfirmed("sms.confirmed"),
    WhatsappConfirmed("whatsapp.confirmed"),
    WhatsappNumber_changed("whatsapp.number_changed"),
    WhatsappEngagement_tracking_granted("whatsapp.engagement_tracking_granted"),
    WhatsappEngagement_tracking_denied("whatsapp.engagement_tracking_denied"),
    EmailEngagement_tracking_granted("email.engagement_tracking_granted"),
    EmailEngagement_tracking_denied("email.engagement_tracking_denied"),
    SmsEngagement_tracking_granted("sms.engagement_tracking_granted"),
    SmsEngagement_tracking_denied("sms.engagement_tracking_denied"),
    TelegramEngagement_tracking_granted("telegram.engagement_tracking_granted"),
    TelegramEngagement_tracking_denied("telegram.engagement_tracking_denied");
    public final String value;
    WorkspaceResultAction(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WorkspaceResultAction forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "onsite_form.clicked": return Onsite_formClicked;
            case "onsite_form.submitted": return Onsite_formSubmitted;
            case "contact.created": return ContactCreated;
            case "email.confirmed": return EmailConfirmed;
            case "email.verified": return EmailVerified;
            case "contact.tagged": return ContactTagged;
            case "contact.untagged": return ContactUntagged;
            case "contact.field_changed": return ContactField_changed;
            case "automation.enrolled": return AutomationEnrolled;
            case "automation.completed": return AutomationCompleted;
            case "automation.goal_reached": return AutomationGoal_reached;
            case "automation.exited": return AutomationExited;
            case "telegram.bound": return TelegramBound;
            case "sms.confirmed": return SmsConfirmed;
            case "whatsapp.confirmed": return WhatsappConfirmed;
            case "whatsapp.number_changed": return WhatsappNumber_changed;
            case "whatsapp.engagement_tracking_granted": return WhatsappEngagement_tracking_granted;
            case "whatsapp.engagement_tracking_denied": return WhatsappEngagement_tracking_denied;
            case "email.engagement_tracking_granted": return EmailEngagement_tracking_granted;
            case "email.engagement_tracking_denied": return EmailEngagement_tracking_denied;
            case "sms.engagement_tracking_granted": return SmsEngagement_tracking_granted;
            case "sms.engagement_tracking_denied": return SmsEngagement_tracking_denied;
            case "telegram.engagement_tracking_granted": return TelegramEngagement_tracking_granted;
            case "telegram.engagement_tracking_denied": return TelegramEngagement_tracking_denied;
            default: return null;
        }
    }
}
