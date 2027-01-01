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
 * What each campaign cost and brought. The two rows of no campaign come first, when anythingcame to them, then the campaigns, the most spent first
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CampaignReport implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link CampaignReport} and sets the default values.
     */
    public CampaignReport() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CampaignReport}
     */
    @jakarta.annotation.Nonnull
    public static CampaignReport createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CampaignReport();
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
     * Gets the adWindowDays property value. How many days before an Order its source may be
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAdWindowDays() {
        return this.backingStore.get("adWindowDays");
    }
    /**
     * Gets the allVisitsRead property value. False when the visits of the period, or its leads, name more than 10,000 campaigns: only the most visited ofthem have a row then, and no campaign is told to have no visits
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAllVisitsRead() {
        return this.backingStore.get("allVisitsRead");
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("adWindowDays", (n) -> { this.setAdWindowDays(n.getIntegerValue()); });
        deserializerMap.put("allVisitsRead", (n) -> { this.setAllVisitsRead(n.getBooleanValue()); });
        deserializerMap.put("items", (n) -> { this.setItems(n.getCollectionOfObjectValues(CampaignRow::createFromDiscriminatorValue)); });
        deserializerMap.put("otherCurrencyOrders", (n) -> { this.setOtherCurrencyOrders(n.getCollectionOfObjectValues(CampaignOrdersInCurrency::createFromDiscriminatorValue)); });
        deserializerMap.put("overlappingCampaigns", (n) -> { this.setOverlappingCampaigns(n.getIntegerValue()); });
        deserializerMap.put("period", (n) -> { this.setPeriod(n.getObjectValue(AnalyticsDays::createFromDiscriminatorValue)); });
        deserializerMap.put("reportingCurrency", (n) -> { this.setReportingCurrency(n.getObjectValue(CurrencyCode::createFromDiscriminatorValue)); });
        deserializerMap.put("total", (n) -> { this.setTotal(n.getObjectValue(CampaignFigures::createFromDiscriminatorValue)); });
        deserializerMap.put("totalItems", (n) -> { this.setTotalItems(n.getIntegerValue()); });
        deserializerMap.put("totalPages", (n) -> { this.setTotalPages(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the items property value. The items of the page, in the order of the list
     * @return a {@link java.util.List<CampaignRow>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CampaignRow> getItems() {
        return this.backingStore.get("items");
    }
    /**
     * Gets the otherCurrencyOrders property value. Orders placed in the period in another currency, in no figure
     * @return a {@link java.util.List<CampaignOrdersInCurrency>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CampaignOrdersInCurrency> getOtherCurrencyOrders() {
        return this.backingStore.get("otherCurrencyOrders");
    }
    /**
     * Gets the overlappingCampaigns property value. How many campaigns have an `overlap`
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getOverlappingCampaigns() {
        return this.backingStore.get("overlappingCampaigns");
    }
    /**
     * Gets the period property value. The period asked for
     * @return a {@link AnalyticsDays}
     */
    @jakarta.annotation.Nullable
    public AnalyticsDays getPeriod() {
        return this.backingStore.get("period");
    }
    /**
     * Gets the reportingCurrency property value. The currency of every `revenue`; null until the first Order or an owner or admin sets it
     * @return a {@link CurrencyCode}
     */
    @jakarta.annotation.Nullable
    public CurrencyCode getReportingCurrency() {
        return this.backingStore.get("reportingCurrency");
    }
    /**
     * Gets the total property value. The rows of every page together, each Order once
     * @return a {@link CampaignFigures}
     */
    @jakarta.annotation.Nullable
    public CampaignFigures getTotal() {
        return this.backingStore.get("total");
    }
    /**
     * Gets the totalItems property value. How many items the whole list holds, whatever the page
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTotalItems() {
        return this.backingStore.get("totalItems");
    }
    /**
     * Gets the totalPages property value. How many pages the list holds at this `pageSize`; 0 for an empty list
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTotalPages() {
        return this.backingStore.get("totalPages");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("adWindowDays", this.getAdWindowDays());
        writer.writeBooleanValue("allVisitsRead", this.getAllVisitsRead());
        writer.writeCollectionOfObjectValues("items", this.getItems());
        writer.writeCollectionOfObjectValues("otherCurrencyOrders", this.getOtherCurrencyOrders());
        writer.writeIntegerValue("overlappingCampaigns", this.getOverlappingCampaigns());
        writer.writeObjectValue("period", this.getPeriod());
        writer.writeObjectValue("reportingCurrency", this.getReportingCurrency());
        writer.writeObjectValue("total", this.getTotal());
        writer.writeIntegerValue("totalItems", this.getTotalItems());
        writer.writeIntegerValue("totalPages", this.getTotalPages());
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
     * Sets the adWindowDays property value. How many days before an Order its source may be
     * @param value Value to set for the adWindowDays property.
     */
    public void setAdWindowDays(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("adWindowDays", value);
    }
    /**
     * Sets the allVisitsRead property value. False when the visits of the period, or its leads, name more than 10,000 campaigns: only the most visited ofthem have a row then, and no campaign is told to have no visits
     * @param value Value to set for the allVisitsRead property.
     */
    public void setAllVisitsRead(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("allVisitsRead", value);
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
     * Sets the items property value. The items of the page, in the order of the list
     * @param value Value to set for the items property.
     */
    public void setItems(@jakarta.annotation.Nullable final java.util.List<CampaignRow> value) {
        this.backingStore.set("items", value);
    }
    /**
     * Sets the otherCurrencyOrders property value. Orders placed in the period in another currency, in no figure
     * @param value Value to set for the otherCurrencyOrders property.
     */
    public void setOtherCurrencyOrders(@jakarta.annotation.Nullable final java.util.List<CampaignOrdersInCurrency> value) {
        this.backingStore.set("otherCurrencyOrders", value);
    }
    /**
     * Sets the overlappingCampaigns property value. How many campaigns have an `overlap`
     * @param value Value to set for the overlappingCampaigns property.
     */
    public void setOverlappingCampaigns(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("overlappingCampaigns", value);
    }
    /**
     * Sets the period property value. The period asked for
     * @param value Value to set for the period property.
     */
    public void setPeriod(@jakarta.annotation.Nullable final AnalyticsDays value) {
        this.backingStore.set("period", value);
    }
    /**
     * Sets the reportingCurrency property value. The currency of every `revenue`; null until the first Order or an owner or admin sets it
     * @param value Value to set for the reportingCurrency property.
     */
    public void setReportingCurrency(@jakarta.annotation.Nullable final CurrencyCode value) {
        this.backingStore.set("reportingCurrency", value);
    }
    /**
     * Sets the total property value. The rows of every page together, each Order once
     * @param value Value to set for the total property.
     */
    public void setTotal(@jakarta.annotation.Nullable final CampaignFigures value) {
        this.backingStore.set("total", value);
    }
    /**
     * Sets the totalItems property value. How many items the whole list holds, whatever the page
     * @param value Value to set for the totalItems property.
     */
    public void setTotalItems(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("totalItems", value);
    }
    /**
     * Sets the totalPages property value. How many pages the list holds at this `pageSize`; 0 for an empty list
     * @param value Value to set for the totalPages property.
     */
    public void setTotalPages(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("totalPages", value);
    }
}
