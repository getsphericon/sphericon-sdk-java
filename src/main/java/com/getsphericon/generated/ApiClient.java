package com.getsphericon.generated;

import com.getsphericon.generated.adspend.AdSpendRequestBuilder;
import com.getsphericon.generated.adspendloads.AdSpendLoadsRequestBuilder;
import com.getsphericon.generated.analytics.AnalyticsRequestBuilder;
import com.getsphericon.generated.attention.AttentionRequestBuilder;
import com.getsphericon.generated.auditentries.AuditEntriesRequestBuilder;
import com.getsphericon.generated.automations.AutomationsRequestBuilder;
import com.getsphericon.generated.brandkit.BrandKitRequestBuilder;
import com.getsphericon.generated.broadcasts.BroadcastsRequestBuilder;
import com.getsphericon.generated.businesseventdeliveries.BusinessEventDeliveriesRequestBuilder;
import com.getsphericon.generated.capturedmessages.CapturedMessagesRequestBuilder;
import com.getsphericon.generated.confirmations.ConfirmationsRequestBuilder;
import com.getsphericon.generated.connections.ConnectionsRequestBuilder;
import com.getsphericon.generated.contacts.ContactsRequestBuilder;
import com.getsphericon.generated.customfields.CustomFieldsRequestBuilder;
import com.getsphericon.generated.destinationlookups.DestinationLookupsRequestBuilder;
import com.getsphericon.generated.emailbroadcasts.EmailBroadcastsRequestBuilder;
import com.getsphericon.generated.emaillintreports.EmailLintReportsRequestBuilder;
import com.getsphericon.generated.emails.EmailsRequestBuilder;
import com.getsphericon.generated.engagementtrackingconsents.EngagementTrackingConsentsRequestBuilder;
import com.getsphericon.generated.engagementtrackinggrants.EngagementTrackingGrantsRequestBuilder;
import com.getsphericon.generated.engagementtrackingrefusals.EngagementTrackingRefusalsRequestBuilder;
import com.getsphericon.generated.enrollments.EnrollmentsRequestBuilder;
import com.getsphericon.generated.events.EventsRequestBuilder;
import com.getsphericon.generated.httpsteppreviews.HttpStepPreviewsRequestBuilder;
import com.getsphericon.generated.images.ImagesRequestBuilder;
import com.getsphericon.generated.initialtokens.InitialTokensRequestBuilder;
import com.getsphericon.generated.integrations.IntegrationsRequestBuilder;
import com.getsphericon.generated.me.MeRequestBuilder;
import com.getsphericon.generated.messages.MessagesRequestBuilder;
import com.getsphericon.generated.organizations.OrganizationsRequestBuilder;
import com.getsphericon.generated.preferencelinks.PreferenceLinksRequestBuilder;
import com.getsphericon.generated.privacydataexports.PrivacyDataExportsRequestBuilder;
import com.getsphericon.generated.privacyerasures.PrivacyErasuresRequestBuilder;
import com.getsphericon.generated.providers.ProvidersRequestBuilder;
import com.getsphericon.generated.rules.RulesRequestBuilder;
import com.getsphericon.generated.segments.SegmentsRequestBuilder;
import com.getsphericon.generated.sendingdomains.SendingDomainsRequestBuilder;
import com.getsphericon.generated.smsbroadcasts.SmsBroadcastsRequestBuilder;
import com.getsphericon.generated.suppressions.SuppressionsRequestBuilder;
import com.getsphericon.generated.tags.TagsRequestBuilder;
import com.getsphericon.generated.telegrambroadcasts.TelegramBroadcastsRequestBuilder;
import com.getsphericon.generated.templates.TemplatesRequestBuilder;
import com.getsphericon.generated.tokens.TokensRequestBuilder;
import com.getsphericon.generated.topics.TopicsRequestBuilder;
import com.getsphericon.generated.trackingdomains.TrackingDomainsRequestBuilder;
import com.getsphericon.generated.unsubscribelifts.UnsubscribeLiftsRequestBuilder;
import com.getsphericon.generated.unsubscribes.UnsubscribesRequestBuilder;
import com.getsphericon.generated.visitors.VisitorsRequestBuilder;
import com.getsphericon.generated.webhookattempts.WebhookAttemptsRequestBuilder;
import com.getsphericon.generated.webhooks.WebhooksRequestBuilder;
import com.getsphericon.generated.whatsappbroadcasts.WhatsappBroadcastsRequestBuilder;
import com.getsphericon.generated.workspace.WorkspaceRequestBuilder;
import com.getsphericon.generated.workspaceresults.WorkspaceResultsRequestBuilder;
import com.microsoft.kiota.ApiClientBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.serialization.FormParseNodeFactory;
import com.microsoft.kiota.serialization.FormSerializationWriterFactory;
import com.microsoft.kiota.serialization.JsonParseNodeFactory;
import com.microsoft.kiota.serialization.JsonSerializationWriterFactory;
import com.microsoft.kiota.serialization.MultipartSerializationWriterFactory;
import com.microsoft.kiota.serialization.ParseNodeFactoryRegistry;
import com.microsoft.kiota.serialization.SerializationWriterFactoryRegistry;
import com.microsoft.kiota.serialization.TextParseNodeFactory;
import com.microsoft.kiota.serialization.TextSerializationWriterFactory;
import com.microsoft.kiota.store.BackingStoreFactory;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.util.HashMap;
import java.util.Objects;
/**
 * The main entry point of the SDK, exposes the configuration and the fluent API.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ApiClient extends BaseRequestBuilder {
    /**
     * The adSpend property
     * @return a {@link AdSpendRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AdSpendRequestBuilder adSpend() {
        return new AdSpendRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The adSpendLoads property
     * @return a {@link AdSpendLoadsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AdSpendLoadsRequestBuilder adSpendLoads() {
        return new AdSpendLoadsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The analytics property
     * @return a {@link AnalyticsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AnalyticsRequestBuilder analytics() {
        return new AnalyticsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The attention property
     * @return a {@link AttentionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AttentionRequestBuilder attention() {
        return new AttentionRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The auditEntries property
     * @return a {@link AuditEntriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AuditEntriesRequestBuilder auditEntries() {
        return new AuditEntriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The automations property
     * @return a {@link AutomationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AutomationsRequestBuilder automations() {
        return new AutomationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The brandKit property
     * @return a {@link BrandKitRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BrandKitRequestBuilder brandKit() {
        return new BrandKitRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The broadcasts property
     * @return a {@link BroadcastsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BroadcastsRequestBuilder broadcasts() {
        return new BroadcastsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The businessEventDeliveries property
     * @return a {@link BusinessEventDeliveriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BusinessEventDeliveriesRequestBuilder businessEventDeliveries() {
        return new BusinessEventDeliveriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The capturedMessages property
     * @return a {@link CapturedMessagesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CapturedMessagesRequestBuilder capturedMessages() {
        return new CapturedMessagesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The confirmations property
     * @return a {@link ConfirmationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConfirmationsRequestBuilder confirmations() {
        return new ConfirmationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The connections property
     * @return a {@link ConnectionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConnectionsRequestBuilder connections() {
        return new ConnectionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The contacts property
     * @return a {@link ContactsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ContactsRequestBuilder contacts() {
        return new ContactsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The customFields property
     * @return a {@link CustomFieldsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CustomFieldsRequestBuilder customFields() {
        return new CustomFieldsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The destinationLookups property
     * @return a {@link DestinationLookupsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DestinationLookupsRequestBuilder destinationLookups() {
        return new DestinationLookupsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The emailBroadcasts property
     * @return a {@link EmailBroadcastsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EmailBroadcastsRequestBuilder emailBroadcasts() {
        return new EmailBroadcastsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The emailLintReports property
     * @return a {@link EmailLintReportsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EmailLintReportsRequestBuilder emailLintReports() {
        return new EmailLintReportsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The emails property
     * @return a {@link EmailsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EmailsRequestBuilder emails() {
        return new EmailsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The engagementTrackingConsents property
     * @return a {@link EngagementTrackingConsentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EngagementTrackingConsentsRequestBuilder engagementTrackingConsents() {
        return new EngagementTrackingConsentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The engagementTrackingGrants property
     * @return a {@link EngagementTrackingGrantsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EngagementTrackingGrantsRequestBuilder engagementTrackingGrants() {
        return new EngagementTrackingGrantsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The engagementTrackingRefusals property
     * @return a {@link EngagementTrackingRefusalsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EngagementTrackingRefusalsRequestBuilder engagementTrackingRefusals() {
        return new EngagementTrackingRefusalsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The enrollments property
     * @return a {@link EnrollmentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EnrollmentsRequestBuilder enrollments() {
        return new EnrollmentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The events property
     * @return a {@link EventsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EventsRequestBuilder events() {
        return new EventsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The httpStepPreviews property
     * @return a {@link HttpStepPreviewsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public HttpStepPreviewsRequestBuilder httpStepPreviews() {
        return new HttpStepPreviewsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The images property
     * @return a {@link ImagesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ImagesRequestBuilder images() {
        return new ImagesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The initialTokens property
     * @return a {@link InitialTokensRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InitialTokensRequestBuilder initialTokens() {
        return new InitialTokensRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The integrations property
     * @return a {@link IntegrationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IntegrationsRequestBuilder integrations() {
        return new IntegrationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The me property
     * @return a {@link MeRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MeRequestBuilder me() {
        return new MeRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The messages property
     * @return a {@link MessagesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MessagesRequestBuilder messages() {
        return new MessagesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The organizations property
     * @return a {@link OrganizationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OrganizationsRequestBuilder organizations() {
        return new OrganizationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The preferenceLinks property
     * @return a {@link PreferenceLinksRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PreferenceLinksRequestBuilder preferenceLinks() {
        return new PreferenceLinksRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The privacyDataExports property
     * @return a {@link PrivacyDataExportsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PrivacyDataExportsRequestBuilder privacyDataExports() {
        return new PrivacyDataExportsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The privacyErasures property
     * @return a {@link PrivacyErasuresRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PrivacyErasuresRequestBuilder privacyErasures() {
        return new PrivacyErasuresRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The providers property
     * @return a {@link ProvidersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ProvidersRequestBuilder providers() {
        return new ProvidersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The rules property
     * @return a {@link RulesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RulesRequestBuilder rules() {
        return new RulesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The segments property
     * @return a {@link SegmentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SegmentsRequestBuilder segments() {
        return new SegmentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The sendingDomains property
     * @return a {@link SendingDomainsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SendingDomainsRequestBuilder sendingDomains() {
        return new SendingDomainsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The smsBroadcasts property
     * @return a {@link SmsBroadcastsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SmsBroadcastsRequestBuilder smsBroadcasts() {
        return new SmsBroadcastsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The suppressions property
     * @return a {@link SuppressionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SuppressionsRequestBuilder suppressions() {
        return new SuppressionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The tags property
     * @return a {@link TagsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TagsRequestBuilder tags() {
        return new TagsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The telegramBroadcasts property
     * @return a {@link TelegramBroadcastsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TelegramBroadcastsRequestBuilder telegramBroadcasts() {
        return new TelegramBroadcastsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The templates property
     * @return a {@link TemplatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TemplatesRequestBuilder templates() {
        return new TemplatesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The tokens property
     * @return a {@link TokensRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TokensRequestBuilder tokens() {
        return new TokensRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The topics property
     * @return a {@link TopicsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TopicsRequestBuilder topics() {
        return new TopicsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The trackingDomains property
     * @return a {@link TrackingDomainsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TrackingDomainsRequestBuilder trackingDomains() {
        return new TrackingDomainsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The unsubscribeLifts property
     * @return a {@link UnsubscribeLiftsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UnsubscribeLiftsRequestBuilder unsubscribeLifts() {
        return new UnsubscribeLiftsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The unsubscribes property
     * @return a {@link UnsubscribesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UnsubscribesRequestBuilder unsubscribes() {
        return new UnsubscribesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The visitors property
     * @return a {@link VisitorsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public VisitorsRequestBuilder visitors() {
        return new VisitorsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The webhookAttempts property
     * @return a {@link WebhookAttemptsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WebhookAttemptsRequestBuilder webhookAttempts() {
        return new WebhookAttemptsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The webhooks property
     * @return a {@link WebhooksRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WebhooksRequestBuilder webhooks() {
        return new WebhooksRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The whatsappBroadcasts property
     * @return a {@link WhatsappBroadcastsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WhatsappBroadcastsRequestBuilder whatsappBroadcasts() {
        return new WhatsappBroadcastsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The workspace property
     * @return a {@link WorkspaceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WorkspaceRequestBuilder workspace() {
        return new WorkspaceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The workspaceResults property
     * @return a {@link WorkspaceResultsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WorkspaceResultsRequestBuilder workspaceResults() {
        return new WorkspaceResultsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link ApiClient} and sets the default values.
     * @param backingStore The backing store to use for the models.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ApiClient(@jakarta.annotation.Nonnull final RequestAdapter requestAdapter, @jakarta.annotation.Nullable final BackingStoreFactory backingStore) {
        super(requestAdapter, "{+baseurl}");
        this.pathParameters = new HashMap<>();
        ApiClientBuilder.registerDefaultSerializer(() -> new JsonSerializationWriterFactory());
        ApiClientBuilder.registerDefaultSerializer(() -> new TextSerializationWriterFactory());
        ApiClientBuilder.registerDefaultSerializer(() -> new FormSerializationWriterFactory());
        ApiClientBuilder.registerDefaultSerializer(() -> new MultipartSerializationWriterFactory());
        ApiClientBuilder.registerDefaultDeserializer(() -> new JsonParseNodeFactory());
        ApiClientBuilder.registerDefaultDeserializer(() -> new FormParseNodeFactory());
        ApiClientBuilder.registerDefaultDeserializer(() -> new TextParseNodeFactory());
        if (requestAdapter.getBaseUrl() == null || requestAdapter.getBaseUrl().isEmpty()) {
            requestAdapter.setBaseUrl("https://api.sphericon.app");
        }
        pathParameters.put("baseurl", requestAdapter.getBaseUrl());
        this.requestAdapter.enableBackingStore(backingStore);
    }
}
