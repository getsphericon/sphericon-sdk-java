package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * What a Needs attention item is about
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AttentionKind implements ValuedEnum {
    SendingDomainVerificationLost("sendingDomainVerificationLost"),
    SendingDomainEnvelopeBroken("sendingDomainEnvelopeBroken"),
    ConnectionProviderStopped("connectionProviderStopped"),
    ConnectionProviderRefused("connectionProviderRefused"),
    IntegrationProviderRefused("integrationProviderRefused"),
    ConnectionSettingsUnusable("connectionSettingsUnusable"),
    ConnectionImportStreamNotOffered("connectionImportStreamNotOffered"),
    ConnectionTopicNotOffered("connectionTopicNotOffered"),
    BroadcastHeld("broadcastHeld"),
    AutomationCannotSend("automationCannotSend"),
    DeliverabilityWarning("deliverabilityWarning"),
    SendCapSpent("sendCapSpent"),
    ProviderLimitSpent("providerLimitSpent"),
    ScheduledBroadcastOverSendCap("scheduledBroadcastOverSendCap"),
    ScheduledBroadcastOverProviderLimit("scheduledBroadcastOverProviderLimit"),
    ConnectionProviderProbation("connectionProviderProbation"),
    ConnectionProviderSandbox("connectionProviderSandbox"),
    ConnectionProviderSilent("connectionProviderSilent"),
    EnrollmentsFailed("enrollmentsFailed"),
    BroadcastFailed("broadcastFailed"),
    WebhookDisabled("webhookDisabled"),
    WebhookDeliveriesLate("webhookDeliveriesLate"),
    WarehouseFeedFailing("warehouseFeedFailing"),
    AdSpendReadingFailing("adSpendReadingFailing"),
    AdSpendOverlap("adSpendOverlap"),
    SendingDomainNotBulkReady("sendingDomainNotBulkReady"),
    IntegrationNoInboundAdapter("integrationNoInboundAdapter"),
    IntegrationSilentIngestHook("integrationSilentIngestHook"),
    IntegrationNumberlessMessages("integrationNumberlessMessages"),
    PostalAddressMissing("postalAddressMissing"),
    ConsentStatementMissing("consentStatementMissing"),
    VerifiedAddressRuleHeldBack("verifiedAddressRuleHeldBack"),
    NotifyCapReached("notifyCapReached"),
    MailboxProviderRejectsSendingDomain("mailboxProviderRejectsSendingDomain"),
    EventSourceQuiet("eventSourceQuiet"),
    AutomationTriggerQuiet("automationTriggerQuiet");
    public final String value;
    AttentionKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AttentionKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "sendingDomainVerificationLost": return SendingDomainVerificationLost;
            case "sendingDomainEnvelopeBroken": return SendingDomainEnvelopeBroken;
            case "connectionProviderStopped": return ConnectionProviderStopped;
            case "connectionProviderRefused": return ConnectionProviderRefused;
            case "integrationProviderRefused": return IntegrationProviderRefused;
            case "connectionSettingsUnusable": return ConnectionSettingsUnusable;
            case "connectionImportStreamNotOffered": return ConnectionImportStreamNotOffered;
            case "connectionTopicNotOffered": return ConnectionTopicNotOffered;
            case "broadcastHeld": return BroadcastHeld;
            case "automationCannotSend": return AutomationCannotSend;
            case "deliverabilityWarning": return DeliverabilityWarning;
            case "sendCapSpent": return SendCapSpent;
            case "providerLimitSpent": return ProviderLimitSpent;
            case "scheduledBroadcastOverSendCap": return ScheduledBroadcastOverSendCap;
            case "scheduledBroadcastOverProviderLimit": return ScheduledBroadcastOverProviderLimit;
            case "connectionProviderProbation": return ConnectionProviderProbation;
            case "connectionProviderSandbox": return ConnectionProviderSandbox;
            case "connectionProviderSilent": return ConnectionProviderSilent;
            case "enrollmentsFailed": return EnrollmentsFailed;
            case "broadcastFailed": return BroadcastFailed;
            case "webhookDisabled": return WebhookDisabled;
            case "webhookDeliveriesLate": return WebhookDeliveriesLate;
            case "warehouseFeedFailing": return WarehouseFeedFailing;
            case "adSpendReadingFailing": return AdSpendReadingFailing;
            case "adSpendOverlap": return AdSpendOverlap;
            case "sendingDomainNotBulkReady": return SendingDomainNotBulkReady;
            case "integrationNoInboundAdapter": return IntegrationNoInboundAdapter;
            case "integrationSilentIngestHook": return IntegrationSilentIngestHook;
            case "integrationNumberlessMessages": return IntegrationNumberlessMessages;
            case "postalAddressMissing": return PostalAddressMissing;
            case "consentStatementMissing": return ConsentStatementMissing;
            case "verifiedAddressRuleHeldBack": return VerifiedAddressRuleHeldBack;
            case "notifyCapReached": return NotifyCapReached;
            case "mailboxProviderRejectsSendingDomain": return MailboxProviderRejectsSendingDomain;
            case "eventSourceQuiet": return EventSourceQuiet;
            case "automationTriggerQuiet": return AutomationTriggerQuiet;
            default: return null;
        }
    }
}
