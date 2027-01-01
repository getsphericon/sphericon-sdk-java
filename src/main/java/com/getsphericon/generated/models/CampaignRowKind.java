package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * What a row of the report of campaigns is of
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CampaignRowKind implements ValuedEnum {
    Campaign("campaign"),
    Spend_without_visits("spend_without_visits"),
    Visits_without_campaign("visits_without_campaign"),
    Orders_without_source("orders_without_source");
    public final String value;
    CampaignRowKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CampaignRowKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "campaign": return Campaign;
            case "spend_without_visits": return Spend_without_visits;
            case "visits_without_campaign": return Visits_without_campaign;
            case "orders_without_source": return Orders_without_source;
            default: return null;
        }
    }
}
