package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * An email broadcast
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EmailBroadcastResource implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link EmailBroadcastResource} and sets the default values.
     */
    public EmailBroadcastResource() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EmailBroadcastResource}
     */
    @jakarta.annotation.Nonnull
    public static EmailBroadcastResource createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EmailBroadcastResource();
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        Map<String, Object> value = this.backingStore.get("additionalData");
        if(value == null) {
            value = new HashMap<>();
            this.setAdditionalData(value);
        }
        return value;
    }
    /**
     * Gets the archivedAt property value. When the broadcast was archived; null while it is kept. An archived broadcast is read-only until it is unarchived.
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getArchivedAt() {
        return this.backingStore.get("archivedAt");
    }
    /**
     * Gets the backingStore property value. Stores model information.
     * @return a {@link BackingStore}
     */
    @jakarta.annotation.Nonnull
    public BackingStore getBackingStore() {
        return this.backingStore;
    }
    /**
     * Gets the channel property value. The Channel the broadcast sends on, fixed when it was created
     * @return a {@link EmailBroadcastResourceChannel}
     */
    @jakarta.annotation.Nullable
    public EmailBroadcastResourceChannel getChannel() {
        return this.backingStore.get("channel");
    }
    /**
     * Gets the createdAt property value. Creation timestamp
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.backingStore.get("createdAt");
    }
    /**
     * Gets the failedAt property value. When the broadcast failed
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getFailedAt() {
        return this.backingStore.get("failedAt");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(22);
        deserializerMap.put("archivedAt", (n) -> { this.setArchivedAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getEnumValue(EmailBroadcastResourceChannel::forValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("failedAt", (n) -> { this.setFailedAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        deserializerMap.put("fromEmail", (n) -> { this.setFromEmail(n.getObjectValue(EmailAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("revision", (n) -> { this.setRevision(n.getIntegerValue()); });
        deserializerMap.put("schedule", (n) -> { this.setSchedule(n.getObjectValue(BroadcastSchedule::createFromDiscriminatorValue)); });
        deserializerMap.put("segmentId", (n) -> { this.setSegmentId(n.getObjectValue(EntityId::createFromDiscriminatorValue)); });
        deserializerMap.put("segmentVersion", (n) -> { this.setSegmentVersion(n.getObjectValue(VersionNumber::createFromDiscriminatorValue)); });
        deserializerMap.put("sendState", (n) -> { this.setSendState(n.getEnumValue(BroadcastSendState::forValue)); });
        deserializerMap.put("sentAt", (n) -> { this.setSentAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        deserializerMap.put("testDuration", (n) -> { this.setTestDuration(n.getObjectValue(EmailBroadcastResourceTestDuration::createFromDiscriminatorValue)); });
        deserializerMap.put("testEndsAt", (n) -> { this.setTestEndsAt(n.getObjectValue(Timestamp::createFromDiscriminatorValue)); });
        deserializerMap.put("testShare", (n) -> { this.setTestShare(n.getObjectValue(EmailBroadcastResourceTestShare::createFromDiscriminatorValue)); });
        deserializerMap.put("topicId", (n) -> { this.setTopicId(n.getObjectValue(EntityId::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("variants", (n) -> { this.setVariants(n.getCollectionOfObjectValues(EmailBroadcastVariant::createFromDiscriminatorValue)); });
        deserializerMap.put("winnerMetric", (n) -> { this.setWinnerMetric(n.getEnumValue(WinnerMetric::forValue)); });
        deserializerMap.put("winnerVariantId", (n) -> { this.setWinnerVariantId(n.getObjectValue(EntityId::createFromDiscriminatorValue)); });
        deserializerMap.put("winnerVerdict", (n) -> { this.setWinnerVerdict(n.getEnumValue(WinnerVerdict::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the fromEmail property value. Sender email address; null is the integration&apos;s default
     * @return a {@link EmailAddress}
     */
    @jakarta.annotation.Nullable
    public EmailAddress getFromEmail() {
        return this.backingStore.get("fromEmail");
    }
    /**
     * Gets the id property value. Unique identifier
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.backingStore.get("id");
    }
    /**
     * Gets the name property value. Internal broadcast name
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.backingStore.get("name");
    }
    /**
     * Gets the revision property value. The revision of the state this answer shows (ADR 0119): an update, a change of its segment and Schedule name it
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getRevision() {
        return this.backingStore.get("revision");
    }
    /**
     * Gets the schedule property value. When the broadcast is scheduled to send, or null while it is not scheduled
     * @return a {@link BroadcastSchedule}
     */
    @jakarta.annotation.Nullable
    public BroadcastSchedule getSchedule() {
        return this.backingStore.get("schedule");
    }
    /**
     * Gets the segmentId property value. Segment this broadcast goes to; null while its audience is not chosen, which Schedule refuses (ADR 0149). All contacts is a segment whose condition is empty. Once the broadcast leaves draft it pins the segment&apos;s latest version (`segmentVersion`), which its recipients are resolved from.
     * @return a {@link EntityId}
     */
    @jakarta.annotation.Nullable
    public EntityId getSegmentId() {
        return this.backingStore.get("segmentId");
    }
    /**
     * Gets the segmentVersion property value. The version of its segment the broadcast pinned when it was last scheduled or sent (ADR 0316): its recipients are resolved from that version&apos;s condition, so a later edit of the segment changes nothing for it. Null on a draft, which follows the segment&apos;s latest version; Unschedule and Cancel to draft drop the pin, and Schedule again, on a scheduled broadcast too, pins the then latest one
     * @return a {@link VersionNumber}
     */
    @jakarta.annotation.Nullable
    public VersionNumber getSegmentVersion() {
        return this.backingStore.get("segmentVersion");
    }
    /**
     * Gets the sendState property value. Where the broadcast is in its sending. Broadcasts created here are always drafts.
     * @return a {@link BroadcastSendState}
     */
    @jakarta.annotation.Nullable
    public BroadcastSendState getSendState() {
        return this.backingStore.get("sendState");
    }
    /**
     * Gets the sentAt property value. When the broadcast finished sending
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getSentAt() {
        return this.backingStore.get("sentAt");
    }
    /**
     * Gets the testDuration property value. How many hours the test window stays open; null for a broadcast that was never a Split test
     * @return a {@link EmailBroadcastResourceTestDuration}
     */
    @jakarta.annotation.Nullable
    public EmailBroadcastResourceTestDuration getTestDuration() {
        return this.backingStore.get("testDuration");
    }
    /**
     * Gets the testEndsAt property value. When the Split test&apos;s window ends: the test duration after the last message of the test share went out. Null until it did, and for a broadcast that is no Split test
     * @return a {@link Timestamp}
     */
    @jakarta.annotation.Nullable
    public Timestamp getTestEndsAt() {
        return this.backingStore.get("testEndsAt");
    }
    /**
     * Gets the testShare property value. The percent of the audience that receives the test share; null for a broadcast that was never a Split test
     * @return a {@link EmailBroadcastResourceTestShare}
     */
    @jakarta.annotation.Nullable
    public EmailBroadcastResourceTestShare getTestShare() {
        return this.backingStore.get("testShare");
    }
    /**
     * Gets the topicId property value. The topic the broadcast belongs to (ADR 0276); null for none. An opt-out of it stops the broadcast&apos;s email with an opt-out of all broadcasts, and the broadcast&apos;s unsubscribe link leaves the topic. It is chosen while the broadcast is a draft and fixed with its content.
     * @return a {@link EntityId}
     */
    @jakarta.annotation.Nullable
    public EntityId getTopicId() {
        return this.backingStore.get("topicId");
    }
    /**
     * Gets the updatedAt property value. Last update timestamp
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.backingStore.get("updatedAt");
    }
    /**
     * Gets the variants property value. What the broadcast says: its Variants, each in the shape of its Channel (ADR 0152). One, or up to 8 for a Split test.
     * @return a {@link java.util.List<EmailBroadcastVariant>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EmailBroadcastVariant> getVariants() {
        return this.backingStore.get("variants");
    }
    /**
     * Gets the winnerMetric property value. What the Split test&apos;s Winner is picked by; null for a broadcast that was never a Split test
     * @return a {@link WinnerMetric}
     */
    @jakarta.annotation.Nullable
    public WinnerMetric getWinnerMetric() {
        return this.backingStore.get("winnerMetric");
    }
    /**
     * Gets the winnerVariantId property value. The Variant picked as the Winner of the Split test; null while none is
     * @return a {@link EntityId}
     */
    @jakarta.annotation.Nullable
    public EntityId getWinnerVariantId() {
        return this.backingStore.get("winnerVariantId");
    }
    /**
     * Gets the winnerVerdict property value. How it was picked, read once; null while no Winner is
     * @return a {@link WinnerVerdict}
     */
    @jakarta.annotation.Nullable
    public WinnerVerdict getWinnerVerdict() {
        return this.backingStore.get("winnerVerdict");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("archivedAt", this.getArchivedAt());
        writer.writeEnumValue("channel", this.getChannel());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("failedAt", this.getFailedAt());
        writer.writeObjectValue("fromEmail", this.getFromEmail());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("name", this.getName());
        writer.writeIntegerValue("revision", this.getRevision());
        writer.writeObjectValue("schedule", this.getSchedule());
        writer.writeObjectValue("segmentId", this.getSegmentId());
        writer.writeObjectValue("segmentVersion", this.getSegmentVersion());
        writer.writeEnumValue("sendState", this.getSendState());
        writer.writeObjectValue("sentAt", this.getSentAt());
        writer.writeObjectValue("testDuration", this.getTestDuration());
        writer.writeObjectValue("testEndsAt", this.getTestEndsAt());
        writer.writeObjectValue("testShare", this.getTestShare());
        writer.writeObjectValue("topicId", this.getTopicId());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeCollectionOfObjectValues("variants", this.getVariants());
        writer.writeEnumValue("winnerMetric", this.getWinnerMetric());
        writer.writeObjectValue("winnerVariantId", this.getWinnerVariantId());
        writer.writeEnumValue("winnerVerdict", this.getWinnerVerdict());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.backingStore.set("additionalData", value);
    }
    /**
     * Sets the archivedAt property value. When the broadcast was archived; null while it is kept. An archived broadcast is read-only until it is unarchived.
     * @param value Value to set for the archivedAt property.
     */
    public void setArchivedAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("archivedAt", value);
    }
    /**
     * Sets the backingStore property value. Stores model information.
     * @param value Value to set for the backingStore property.
     */
    public void setBackingStore(@jakarta.annotation.Nonnull final BackingStore value) {
        Objects.requireNonNull(value);
        this.backingStore = value;
    }
    /**
     * Sets the channel property value. The Channel the broadcast sends on, fixed when it was created
     * @param value Value to set for the channel property.
     */
    public void setChannel(@jakarta.annotation.Nullable final EmailBroadcastResourceChannel value) {
        this.backingStore.set("channel", value);
    }
    /**
     * Sets the createdAt property value. Creation timestamp
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("createdAt", value);
    }
    /**
     * Sets the failedAt property value. When the broadcast failed
     * @param value Value to set for the failedAt property.
     */
    public void setFailedAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("failedAt", value);
    }
    /**
     * Sets the fromEmail property value. Sender email address; null is the integration&apos;s default
     * @param value Value to set for the fromEmail property.
     */
    public void setFromEmail(@jakarta.annotation.Nullable final EmailAddress value) {
        this.backingStore.set("fromEmail", value);
    }
    /**
     * Sets the id property value. Unique identifier
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("id", value);
    }
    /**
     * Sets the name property value. Internal broadcast name
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("name", value);
    }
    /**
     * Sets the revision property value. The revision of the state this answer shows (ADR 0119): an update, a change of its segment and Schedule name it
     * @param value Value to set for the revision property.
     */
    public void setRevision(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("revision", value);
    }
    /**
     * Sets the schedule property value. When the broadcast is scheduled to send, or null while it is not scheduled
     * @param value Value to set for the schedule property.
     */
    public void setSchedule(@jakarta.annotation.Nullable final BroadcastSchedule value) {
        this.backingStore.set("schedule", value);
    }
    /**
     * Sets the segmentId property value. Segment this broadcast goes to; null while its audience is not chosen, which Schedule refuses (ADR 0149). All contacts is a segment whose condition is empty. Once the broadcast leaves draft it pins the segment&apos;s latest version (`segmentVersion`), which its recipients are resolved from.
     * @param value Value to set for the segmentId property.
     */
    public void setSegmentId(@jakarta.annotation.Nullable final EntityId value) {
        this.backingStore.set("segmentId", value);
    }
    /**
     * Sets the segmentVersion property value. The version of its segment the broadcast pinned when it was last scheduled or sent (ADR 0316): its recipients are resolved from that version&apos;s condition, so a later edit of the segment changes nothing for it. Null on a draft, which follows the segment&apos;s latest version; Unschedule and Cancel to draft drop the pin, and Schedule again, on a scheduled broadcast too, pins the then latest one
     * @param value Value to set for the segmentVersion property.
     */
    public void setSegmentVersion(@jakarta.annotation.Nullable final VersionNumber value) {
        this.backingStore.set("segmentVersion", value);
    }
    /**
     * Sets the sendState property value. Where the broadcast is in its sending. Broadcasts created here are always drafts.
     * @param value Value to set for the sendState property.
     */
    public void setSendState(@jakarta.annotation.Nullable final BroadcastSendState value) {
        this.backingStore.set("sendState", value);
    }
    /**
     * Sets the sentAt property value. When the broadcast finished sending
     * @param value Value to set for the sentAt property.
     */
    public void setSentAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("sentAt", value);
    }
    /**
     * Sets the testDuration property value. How many hours the test window stays open; null for a broadcast that was never a Split test
     * @param value Value to set for the testDuration property.
     */
    public void setTestDuration(@jakarta.annotation.Nullable final EmailBroadcastResourceTestDuration value) {
        this.backingStore.set("testDuration", value);
    }
    /**
     * Sets the testEndsAt property value. When the Split test&apos;s window ends: the test duration after the last message of the test share went out. Null until it did, and for a broadcast that is no Split test
     * @param value Value to set for the testEndsAt property.
     */
    public void setTestEndsAt(@jakarta.annotation.Nullable final Timestamp value) {
        this.backingStore.set("testEndsAt", value);
    }
    /**
     * Sets the testShare property value. The percent of the audience that receives the test share; null for a broadcast that was never a Split test
     * @param value Value to set for the testShare property.
     */
    public void setTestShare(@jakarta.annotation.Nullable final EmailBroadcastResourceTestShare value) {
        this.backingStore.set("testShare", value);
    }
    /**
     * Sets the topicId property value. The topic the broadcast belongs to (ADR 0276); null for none. An opt-out of it stops the broadcast&apos;s email with an opt-out of all broadcasts, and the broadcast&apos;s unsubscribe link leaves the topic. It is chosen while the broadcast is a draft and fixed with its content.
     * @param value Value to set for the topicId property.
     */
    public void setTopicId(@jakarta.annotation.Nullable final EntityId value) {
        this.backingStore.set("topicId", value);
    }
    /**
     * Sets the updatedAt property value. Last update timestamp
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("updatedAt", value);
    }
    /**
     * Sets the variants property value. What the broadcast says: its Variants, each in the shape of its Channel (ADR 0152). One, or up to 8 for a Split test.
     * @param value Value to set for the variants property.
     */
    public void setVariants(@jakarta.annotation.Nullable final java.util.List<EmailBroadcastVariant> value) {
        this.backingStore.set("variants", value);
    }
    /**
     * Sets the winnerMetric property value. What the Split test&apos;s Winner is picked by; null for a broadcast that was never a Split test
     * @param value Value to set for the winnerMetric property.
     */
    public void setWinnerMetric(@jakarta.annotation.Nullable final WinnerMetric value) {
        this.backingStore.set("winnerMetric", value);
    }
    /**
     * Sets the winnerVariantId property value. The Variant picked as the Winner of the Split test; null while none is
     * @param value Value to set for the winnerVariantId property.
     */
    public void setWinnerVariantId(@jakarta.annotation.Nullable final EntityId value) {
        this.backingStore.set("winnerVariantId", value);
    }
    /**
     * Sets the winnerVerdict property value. How it was picked, read once; null while no Winner is
     * @param value Value to set for the winnerVerdict property.
     */
    public void setWinnerVerdict(@jakarta.annotation.Nullable final WinnerVerdict value) {
        this.backingStore.set("winnerVerdict", value);
    }
    /**
     * Composed type wrapper for classes {@link EmailBroadcastResourceTestDurationMember1}, {@link Integer}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class EmailBroadcastResourceTestDuration implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link EmailBroadcastResourceTestDuration} and sets the default values.
         */
        public EmailBroadcastResourceTestDuration() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link EmailBroadcastResourceTestDuration}
         */
        @jakarta.annotation.Nonnull
        public static EmailBroadcastResourceTestDuration createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final EmailBroadcastResourceTestDuration result = new EmailBroadcastResourceTestDuration();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setEmailBroadcastResourceTestDurationMember1(new EmailBroadcastResourceTestDurationMember1());
            }
            return result;
        }
        /**
         * Gets the backingStore property value. Stores model information.
         * @return a {@link BackingStore}
         */
        @jakarta.annotation.Nonnull
        public BackingStore getBackingStore() {
            return this.backingStore;
        }
        /**
         * Gets the EmailBroadcastResource_testDurationMember1 property value. Composed type representation for type {@link EmailBroadcastResourceTestDurationMember1}
         * @return a {@link EmailBroadcastResourceTestDurationMember1}
         */
        @jakarta.annotation.Nullable
        public EmailBroadcastResourceTestDurationMember1 getEmailBroadcastResourceTestDurationMember1() {
            return this.backingStore.get("emailBroadcastResourceTestDurationMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getEmailBroadcastResourceTestDurationMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getEmailBroadcastResourceTestDurationMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the integer property value. Composed type representation for type {@link Integer}
         * @return a {@link Integer}
         */
        @jakarta.annotation.Nullable
        public Integer getInteger() {
            return this.backingStore.get("integer");
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            } else {
                writer.writeObjectValue(null, this.getEmailBroadcastResourceTestDurationMember1());
            }
        }
        /**
         * Sets the backingStore property value. Stores model information.
         * @param value Value to set for the backingStore property.
         */
        public void setBackingStore(@jakarta.annotation.Nonnull final BackingStore value) {
            Objects.requireNonNull(value);
            this.backingStore = value;
        }
        /**
         * Sets the EmailBroadcastResource_testDurationMember1 property value. Composed type representation for type {@link EmailBroadcastResourceTestDurationMember1}
         * @param value Value to set for the EmailBroadcastResource_testDurationMember1 property.
         */
        public void setEmailBroadcastResourceTestDurationMember1(@jakarta.annotation.Nullable final EmailBroadcastResourceTestDurationMember1 value) {
            this.backingStore.set("emailBroadcastResourceTestDurationMember1", value);
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.backingStore.set("integer", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link EmailBroadcastResourceTestShareMember1}, {@link Integer}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class EmailBroadcastResourceTestShare implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link EmailBroadcastResourceTestShare} and sets the default values.
         */
        public EmailBroadcastResourceTestShare() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link EmailBroadcastResourceTestShare}
         */
        @jakarta.annotation.Nonnull
        public static EmailBroadcastResourceTestShare createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final EmailBroadcastResourceTestShare result = new EmailBroadcastResourceTestShare();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setEmailBroadcastResourceTestShareMember1(new EmailBroadcastResourceTestShareMember1());
            }
            return result;
        }
        /**
         * Gets the backingStore property value. Stores model information.
         * @return a {@link BackingStore}
         */
        @jakarta.annotation.Nonnull
        public BackingStore getBackingStore() {
            return this.backingStore;
        }
        /**
         * Gets the EmailBroadcastResource_testShareMember1 property value. Composed type representation for type {@link EmailBroadcastResourceTestShareMember1}
         * @return a {@link EmailBroadcastResourceTestShareMember1}
         */
        @jakarta.annotation.Nullable
        public EmailBroadcastResourceTestShareMember1 getEmailBroadcastResourceTestShareMember1() {
            return this.backingStore.get("emailBroadcastResourceTestShareMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getEmailBroadcastResourceTestShareMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getEmailBroadcastResourceTestShareMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the integer property value. Composed type representation for type {@link Integer}
         * @return a {@link Integer}
         */
        @jakarta.annotation.Nullable
        public Integer getInteger() {
            return this.backingStore.get("integer");
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            } else {
                writer.writeObjectValue(null, this.getEmailBroadcastResourceTestShareMember1());
            }
        }
        /**
         * Sets the backingStore property value. Stores model information.
         * @param value Value to set for the backingStore property.
         */
        public void setBackingStore(@jakarta.annotation.Nonnull final BackingStore value) {
            Objects.requireNonNull(value);
            this.backingStore = value;
        }
        /**
         * Sets the EmailBroadcastResource_testShareMember1 property value. Composed type representation for type {@link EmailBroadcastResourceTestShareMember1}
         * @param value Value to set for the EmailBroadcastResource_testShareMember1 property.
         */
        public void setEmailBroadcastResourceTestShareMember1(@jakarta.annotation.Nullable final EmailBroadcastResourceTestShareMember1 value) {
            this.backingStore.set("emailBroadcastResourceTestShareMember1", value);
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.backingStore.set("integer", value);
        }
    }
}
