package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * What one campaign spent on one day. The account, the campaign and the day name the row: sent again,it replaces the one before whole
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AdSpendInput implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link AdSpendInput} and sets the default values.
     */
    public AdSpendInput() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AdSpendInput}
     */
    @jakarta.annotation.Nonnull
    public static AdSpendInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AdSpendInput();
    }
    /**
     * Gets the accountId property value. The ad account, when you know it. It is a part of the row&apos;s name: send it always or never
     * @return a {@link AdPlatformId}
     */
    @jakarta.annotation.Nullable
    public AdPlatformId getAccountId() {
        return this.backingStore.get("accountId");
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
     * Gets the campaignId property value. The campaign&apos;s id at its platform, which names the campaign. Send it whenever you know it: acampaign can be renamed
     * @return a {@link AdPlatformId}
     */
    @jakarta.annotation.Nullable
    public AdPlatformId getCampaignId() {
        return this.backingStore.get("campaignId");
    }
    /**
     * Gets the campaignName property value. The campaign&apos;s name. Without `campaignId` it names the campaign, letter for letter: a row with an idand the same name is the same campaign, and the one sent last replaces the other. A name thatseveral ids have that day is refused
     * @return a {@link AdCampaignName}
     */
    @jakarta.annotation.Nullable
    public AdCampaignName getCampaignName() {
        return this.backingStore.get("campaignName");
    }
    /**
     * Gets the clicks property value. How often the ads were clicked; unknown when omitted
     * @return a {@link AdSpendCount}
     */
    @jakarta.annotation.Nullable
    public AdSpendCount getClicks() {
        return this.backingStore.get("clicks");
    }
    /**
     * Gets the currency property value. The currency of `spend`
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.backingStore.get("currency");
    }
    /**
     * Gets the day property value. The day, in the ad account&apos;s own time zone
     * @return a {@link LocalDate}
     */
    @jakarta.annotation.Nullable
    public LocalDate getDay() {
        return this.backingStore.get("day");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("accountId", (n) -> { this.setAccountId(n.getObjectValue(AdPlatformId::createFromDiscriminatorValue)); });
        deserializerMap.put("campaignId", (n) -> { this.setCampaignId(n.getObjectValue(AdPlatformId::createFromDiscriminatorValue)); });
        deserializerMap.put("campaignName", (n) -> { this.setCampaignName(n.getObjectValue(AdCampaignName::createFromDiscriminatorValue)); });
        deserializerMap.put("clicks", (n) -> { this.setClicks(n.getObjectValue(AdSpendCount::createFromDiscriminatorValue)); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("day", (n) -> { this.setDay(n.getLocalDateValue()); });
        deserializerMap.put("impressions", (n) -> { this.setImpressions(n.getObjectValue(AdSpendCount::createFromDiscriminatorValue)); });
        deserializerMap.put("spend", (n) -> { this.setSpend(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the impressions property value. How often the ads were shown; unknown when omitted
     * @return a {@link AdSpendCount}
     */
    @jakarta.annotation.Nullable
    public AdSpendCount getImpressions() {
        return this.backingStore.get("impressions");
    }
    /**
     * Gets the spend property value. What the campaign spent that day, a decimal in the main unit of the currency with no more placesthan the currency has: `12.50` for USD, `1250` for JPY. Never negative
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSpend() {
        return this.backingStore.get("spend");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("accountId", this.getAccountId());
        writer.writeObjectValue("campaignId", this.getCampaignId());
        writer.writeObjectValue("campaignName", this.getCampaignName());
        writer.writeObjectValue("clicks", this.getClicks());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeLocalDateValue("day", this.getDay());
        writer.writeObjectValue("impressions", this.getImpressions());
        writer.writeStringValue("spend", this.getSpend());
    }
    /**
     * Sets the accountId property value. The ad account, when you know it. It is a part of the row&apos;s name: send it always or never
     * @param value Value to set for the accountId property.
     */
    public void setAccountId(@jakarta.annotation.Nullable final AdPlatformId value) {
        this.backingStore.set("accountId", value);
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
     * Sets the campaignId property value. The campaign&apos;s id at its platform, which names the campaign. Send it whenever you know it: acampaign can be renamed
     * @param value Value to set for the campaignId property.
     */
    public void setCampaignId(@jakarta.annotation.Nullable final AdPlatformId value) {
        this.backingStore.set("campaignId", value);
    }
    /**
     * Sets the campaignName property value. The campaign&apos;s name. Without `campaignId` it names the campaign, letter for letter: a row with an idand the same name is the same campaign, and the one sent last replaces the other. A name thatseveral ids have that day is refused
     * @param value Value to set for the campaignName property.
     */
    public void setCampaignName(@jakarta.annotation.Nullable final AdCampaignName value) {
        this.backingStore.set("campaignName", value);
    }
    /**
     * Sets the clicks property value. How often the ads were clicked; unknown when omitted
     * @param value Value to set for the clicks property.
     */
    public void setClicks(@jakarta.annotation.Nullable final AdSpendCount value) {
        this.backingStore.set("clicks", value);
    }
    /**
     * Sets the currency property value. The currency of `spend`
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("currency", value);
    }
    /**
     * Sets the day property value. The day, in the ad account&apos;s own time zone
     * @param value Value to set for the day property.
     */
    public void setDay(@jakarta.annotation.Nullable final LocalDate value) {
        this.backingStore.set("day", value);
    }
    /**
     * Sets the impressions property value. How often the ads were shown; unknown when omitted
     * @param value Value to set for the impressions property.
     */
    public void setImpressions(@jakarta.annotation.Nullable final AdSpendCount value) {
        this.backingStore.set("impressions", value);
    }
    /**
     * Sets the spend property value. What the campaign spent that day, a decimal in the main unit of the currency with no more placesthan the currency has: `12.50` for USD, `1250` for JPY. Never negative
     * @param value Value to set for the spend property.
     */
    public void setSpend(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("spend", value);
    }
}
