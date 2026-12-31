package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * What one Variant of a Split test did (ADR 0152), counted as the broadcast&apos;s own figures are.Recipients of the rest that wait for a Winner belong to no Variant yet.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BroadcastVariantFigures implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link BroadcastVariantFigures} and sets the default values.
     */
    public BroadcastVariantFigures() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BroadcastVariantFigures}
     */
    @jakarta.annotation.Nonnull
    public static BroadcastVariantFigures createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BroadcastVariantFigures();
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
     * Gets the backingStore property value. Stores model information.
     * @return a {@link BackingStore}
     */
    @jakarta.annotation.Nonnull
    public BackingStore getBackingStore() {
        return this.backingStore;
    }
    /**
     * Gets the cancelledCount property value. Recipients a Cancel left unsent: no message was created for them (ADR 0150). Zero unless the broadcast is cancelled.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getCancelledCount() {
        return this.backingStore.get("cancelledCount");
    }
    /**
     * Gets the clickedCount property value. Tracked messages that were clicked
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getClickedCount() {
        return this.backingStore.get("clickedCount");
    }
    /**
     * Gets the clickRate property value. Unique clicks  tracked messages sent (01)
     * @return a {@link Float}
     */
    @jakarta.annotation.Nullable
    public Float getClickRate() {
        return this.backingStore.get("clickRate");
    }
    /**
     * Gets the failedCount property value. Messages that failed to send
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getFailedCount() {
        return this.backingStore.get("failedCount");
    }
    /**
     * Gets the failureRate property value. Send failures  recipients targeted (01)
     * @return a {@link Float}
     */
    @jakarta.annotation.Nullable
    public Float getFailureRate() {
        return this.backingStore.get("failureRate");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(21);
        deserializerMap.put("cancelledCount", (n) -> { this.setCancelledCount(n.getIntegerValue()); });
        deserializerMap.put("clickedCount", (n) -> { this.setClickedCount(n.getIntegerValue()); });
        deserializerMap.put("clickRate", (n) -> { this.setClickRate(n.getFloatValue()); });
        deserializerMap.put("failedCount", (n) -> { this.setFailedCount(n.getIntegerValue()); });
        deserializerMap.put("failureRate", (n) -> { this.setFailureRate(n.getFloatValue()); });
        deserializerMap.put("openedCount", (n) -> { this.setOpenedCount(n.getObjectValue(OpenCount::createFromDiscriminatorValue)); });
        deserializerMap.put("openRate", (n) -> { this.setOpenRate(n.getObjectValue(OpenRate::createFromDiscriminatorValue)); });
        deserializerMap.put("pendingCount", (n) -> { this.setPendingCount(n.getIntegerValue()); });
        deserializerMap.put("recipientsTotal", (n) -> { this.setRecipientsTotal(n.getIntegerValue()); });
        deserializerMap.put("results", (n) -> { this.setResults(n.getCollectionOfObjectValues(WorkspaceResultNamedFigure::createFromDiscriminatorValue)); });
        deserializerMap.put("revenue", (n) -> { this.setRevenue(n.getObjectValue(MessageRevenue::createFromDiscriminatorValue)); });
        deserializerMap.put("revenuePerRecipient", (n) -> { this.setRevenuePerRecipient(n.getObjectValue(RevenuePerRecipient::createFromDiscriminatorValue)); });
        deserializerMap.put("sentCount", (n) -> { this.setSentCount(n.getIntegerValue()); });
        deserializerMap.put("skippedByReason", (n) -> { this.setSkippedByReason(n.getCollectionOfObjectValues(SkippedReasonCount::createFromDiscriminatorValue)); });
        deserializerMap.put("skippedCount", (n) -> { this.setSkippedCount(n.getIntegerValue()); });
        deserializerMap.put("unconfirmedCount", (n) -> { this.setUnconfirmedCount(n.getIntegerValue()); });
        deserializerMap.put("unsubscribedCount", (n) -> { this.setUnsubscribedCount(n.getIntegerValue()); });
        deserializerMap.put("unsubscribeRate", (n) -> { this.setUnsubscribeRate(n.getFloatValue()); });
        deserializerMap.put("untrackedCount", (n) -> { this.setUntrackedCount(n.getIntegerValue()); });
        deserializerMap.put("variantId", (n) -> { this.setVariantId(n.getStringValue()); });
        deserializerMap.put("waitingByCause", (n) -> { this.setWaitingByCause(n.getCollectionOfObjectValues(DeferralCauseCount::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the openedCount property value. Tracked messages that were opened; null on a Channel that cannot tell
     * @return a {@link OpenCount}
     */
    @jakarta.annotation.Nullable
    public OpenCount getOpenedCount() {
        return this.backingStore.get("openedCount");
    }
    /**
     * Gets the openRate property value. Unique opens over tracked messages sent (0-1); null on a Channel that reports no opens
     * @return a {@link OpenRate}
     */
    @jakarta.annotation.Nullable
    public OpenRate getOpenRate() {
        return this.backingStore.get("openRate");
    }
    /**
     * Gets the pendingCount property value. Recipients whose send has not ended yet; none on a cancelled broadcast but a message already handed over
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPendingCount() {
        return this.backingStore.get("pendingCount");
    }
    /**
     * Gets the recipientsTotal property value. Number of recipients the broadcast targets
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getRecipientsTotal() {
        return this.backingStore.get("recipientsTotal");
    }
    /**
     * Gets the results property value. Each Result after a click on this Variant (ADR 0404), in the list&apos;s order. No Winner is picked by one
     * @return a {@link java.util.List<WorkspaceResultNamedFigure>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WorkspaceResultNamedFigure> getResults() {
        return this.backingStore.get("results");
    }
    /**
     * Gets the revenue property value. Orders credited to the broadcast by a click on this Variant, and their net revenue (ADR 0064)
     * @return a {@link MessageRevenue}
     */
    @jakarta.annotation.Nullable
    public MessageRevenue getRevenue() {
        return this.backingStore.get("revenue");
    }
    /**
     * Gets the revenuePerRecipient property value. The Variant&apos;s attributed revenue over its tracked messages (ADR 0191)
     * @return a {@link RevenuePerRecipient}
     */
    @jakarta.annotation.Nullable
    public RevenuePerRecipient getRevenuePerRecipient() {
        return this.backingStore.get("revenuePerRecipient");
    }
    /**
     * Gets the sentCount property value. Messages successfully handed to the provider
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSentCount() {
        return this.backingStore.get("sentCount");
    }
    /**
     * Gets the skippedByReason property value. The skipped recipients by Skipped reason (ADR 0178): every reason of the closed list in its order, one none was skipped for at zero; they add up to `skippedCount`
     * @return a {@link java.util.List<SkippedReasonCount>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<SkippedReasonCount> getSkippedByReason() {
        return this.backingStore.get("skippedByReason");
    }
    /**
     * Gets the skippedCount property value. Recipients skipped at send time: no destination any more, or an opt-out that landed after planning
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSkippedCount() {
        return this.backingStore.get("skippedCount");
    }
    /**
     * Gets the unconfirmedCount property value. Messages handed to the provider whose answer never came (ADR 0245): they may or may not have gone out, and are never sent again. Not in `sentCount`
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getUnconfirmedCount() {
        return this.backingStore.get("unconfirmedCount");
    }
    /**
     * Gets the unsubscribedCount property value. Recipients that unsubscribed via this broadcast
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getUnsubscribedCount() {
        return this.backingStore.get("unsubscribedCount");
    }
    /**
     * Gets the unsubscribeRate property value. Unsubscribes  messages sent (01)
     * @return a {@link Float}
     */
    @jakarta.annotation.Nullable
    public Float getUnsubscribeRate() {
        return this.backingStore.get("unsubscribeRate");
    }
    /**
     * Gets the untrackedCount property value. Messages sent that are not tracked: sent untracked, or whose tracking was withdrawn since (ADR 0120). They count in no click figure, and the tracked messages are the sent count less these.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getUntrackedCount() {
        return this.backingStore.get("untrackedCount");
    }
    /**
     * Gets the variantId property value. The Variant the figures are of
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVariantId() {
        return this.backingStore.get("variantId");
    }
    /**
     * Gets the waitingByCause property value. The pending recipients whose send waits now, by the cause of its latest Deferral (ADR 0178): every cause of the closed list in its order, one none waits for at zero; all zero once the broadcast is no longer sending
     * @return a {@link java.util.List<DeferralCauseCount>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DeferralCauseCount> getWaitingByCause() {
        return this.backingStore.get("waitingByCause");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("cancelledCount", this.getCancelledCount());
        writer.writeIntegerValue("clickedCount", this.getClickedCount());
        writer.writeFloatValue("clickRate", this.getClickRate());
        writer.writeIntegerValue("failedCount", this.getFailedCount());
        writer.writeFloatValue("failureRate", this.getFailureRate());
        writer.writeObjectValue("openedCount", this.getOpenedCount());
        writer.writeObjectValue("openRate", this.getOpenRate());
        writer.writeIntegerValue("pendingCount", this.getPendingCount());
        writer.writeIntegerValue("recipientsTotal", this.getRecipientsTotal());
        writer.writeCollectionOfObjectValues("results", this.getResults());
        writer.writeObjectValue("revenue", this.getRevenue());
        writer.writeObjectValue("revenuePerRecipient", this.getRevenuePerRecipient());
        writer.writeIntegerValue("sentCount", this.getSentCount());
        writer.writeCollectionOfObjectValues("skippedByReason", this.getSkippedByReason());
        writer.writeIntegerValue("skippedCount", this.getSkippedCount());
        writer.writeIntegerValue("unconfirmedCount", this.getUnconfirmedCount());
        writer.writeIntegerValue("unsubscribedCount", this.getUnsubscribedCount());
        writer.writeFloatValue("unsubscribeRate", this.getUnsubscribeRate());
        writer.writeIntegerValue("untrackedCount", this.getUntrackedCount());
        writer.writeStringValue("variantId", this.getVariantId());
        writer.writeCollectionOfObjectValues("waitingByCause", this.getWaitingByCause());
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
     * Sets the backingStore property value. Stores model information.
     * @param value Value to set for the backingStore property.
     */
    public void setBackingStore(@jakarta.annotation.Nonnull final BackingStore value) {
        Objects.requireNonNull(value);
        this.backingStore = value;
    }
    /**
     * Sets the cancelledCount property value. Recipients a Cancel left unsent: no message was created for them (ADR 0150). Zero unless the broadcast is cancelled.
     * @param value Value to set for the cancelledCount property.
     */
    public void setCancelledCount(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("cancelledCount", value);
    }
    /**
     * Sets the clickedCount property value. Tracked messages that were clicked
     * @param value Value to set for the clickedCount property.
     */
    public void setClickedCount(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("clickedCount", value);
    }
    /**
     * Sets the clickRate property value. Unique clicks  tracked messages sent (01)
     * @param value Value to set for the clickRate property.
     */
    public void setClickRate(@jakarta.annotation.Nullable final Float value) {
        this.backingStore.set("clickRate", value);
    }
    /**
     * Sets the failedCount property value. Messages that failed to send
     * @param value Value to set for the failedCount property.
     */
    public void setFailedCount(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("failedCount", value);
    }
    /**
     * Sets the failureRate property value. Send failures  recipients targeted (01)
     * @param value Value to set for the failureRate property.
     */
    public void setFailureRate(@jakarta.annotation.Nullable final Float value) {
        this.backingStore.set("failureRate", value);
    }
    /**
     * Sets the openedCount property value. Tracked messages that were opened; null on a Channel that cannot tell
     * @param value Value to set for the openedCount property.
     */
    public void setOpenedCount(@jakarta.annotation.Nullable final OpenCount value) {
        this.backingStore.set("openedCount", value);
    }
    /**
     * Sets the openRate property value. Unique opens over tracked messages sent (0-1); null on a Channel that reports no opens
     * @param value Value to set for the openRate property.
     */
    public void setOpenRate(@jakarta.annotation.Nullable final OpenRate value) {
        this.backingStore.set("openRate", value);
    }
    /**
     * Sets the pendingCount property value. Recipients whose send has not ended yet; none on a cancelled broadcast but a message already handed over
     * @param value Value to set for the pendingCount property.
     */
    public void setPendingCount(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("pendingCount", value);
    }
    /**
     * Sets the recipientsTotal property value. Number of recipients the broadcast targets
     * @param value Value to set for the recipientsTotal property.
     */
    public void setRecipientsTotal(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("recipientsTotal", value);
    }
    /**
     * Sets the results property value. Each Result after a click on this Variant (ADR 0404), in the list&apos;s order. No Winner is picked by one
     * @param value Value to set for the results property.
     */
    public void setResults(@jakarta.annotation.Nullable final java.util.List<WorkspaceResultNamedFigure> value) {
        this.backingStore.set("results", value);
    }
    /**
     * Sets the revenue property value. Orders credited to the broadcast by a click on this Variant, and their net revenue (ADR 0064)
     * @param value Value to set for the revenue property.
     */
    public void setRevenue(@jakarta.annotation.Nullable final MessageRevenue value) {
        this.backingStore.set("revenue", value);
    }
    /**
     * Sets the revenuePerRecipient property value. The Variant&apos;s attributed revenue over its tracked messages (ADR 0191)
     * @param value Value to set for the revenuePerRecipient property.
     */
    public void setRevenuePerRecipient(@jakarta.annotation.Nullable final RevenuePerRecipient value) {
        this.backingStore.set("revenuePerRecipient", value);
    }
    /**
     * Sets the sentCount property value. Messages successfully handed to the provider
     * @param value Value to set for the sentCount property.
     */
    public void setSentCount(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("sentCount", value);
    }
    /**
     * Sets the skippedByReason property value. The skipped recipients by Skipped reason (ADR 0178): every reason of the closed list in its order, one none was skipped for at zero; they add up to `skippedCount`
     * @param value Value to set for the skippedByReason property.
     */
    public void setSkippedByReason(@jakarta.annotation.Nullable final java.util.List<SkippedReasonCount> value) {
        this.backingStore.set("skippedByReason", value);
    }
    /**
     * Sets the skippedCount property value. Recipients skipped at send time: no destination any more, or an opt-out that landed after planning
     * @param value Value to set for the skippedCount property.
     */
    public void setSkippedCount(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("skippedCount", value);
    }
    /**
     * Sets the unconfirmedCount property value. Messages handed to the provider whose answer never came (ADR 0245): they may or may not have gone out, and are never sent again. Not in `sentCount`
     * @param value Value to set for the unconfirmedCount property.
     */
    public void setUnconfirmedCount(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("unconfirmedCount", value);
    }
    /**
     * Sets the unsubscribedCount property value. Recipients that unsubscribed via this broadcast
     * @param value Value to set for the unsubscribedCount property.
     */
    public void setUnsubscribedCount(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("unsubscribedCount", value);
    }
    /**
     * Sets the unsubscribeRate property value. Unsubscribes  messages sent (01)
     * @param value Value to set for the unsubscribeRate property.
     */
    public void setUnsubscribeRate(@jakarta.annotation.Nullable final Float value) {
        this.backingStore.set("unsubscribeRate", value);
    }
    /**
     * Sets the untrackedCount property value. Messages sent that are not tracked: sent untracked, or whose tracking was withdrawn since (ADR 0120). They count in no click figure, and the tracked messages are the sent count less these.
     * @param value Value to set for the untrackedCount property.
     */
    public void setUntrackedCount(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("untrackedCount", value);
    }
    /**
     * Sets the variantId property value. The Variant the figures are of
     * @param value Value to set for the variantId property.
     */
    public void setVariantId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("variantId", value);
    }
    /**
     * Sets the waitingByCause property value. The pending recipients whose send waits now, by the cause of its latest Deferral (ADR 0178): every cause of the closed list in its order, one none waits for at zero; all zero once the broadcast is no longer sending
     * @param value Value to set for the waitingByCause property.
     */
    public void setWaitingByCause(@jakarta.annotation.Nullable final java.util.List<DeferralCauseCount> value) {
        this.backingStore.set("waitingByCause", value);
    }
}
