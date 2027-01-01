package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * What a source says beside its kind
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SourceDetail implements ValuedEnum {
    CampaignId("campaignId"),
    CampaignName("campaignName"),
    UtmSource("utmSource"),
    UtmMedium("utmMedium"),
    UtmTerm("utmTerm"),
    UtmContent("utmContent"),
    Referrer("referrer");
    public final String value;
    SourceDetail(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SourceDetail forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "campaignId": return CampaignId;
            case "campaignName": return CampaignName;
            case "utmSource": return UtmSource;
            case "utmMedium": return UtmMedium;
            case "utmTerm": return UtmTerm;
            case "utmContent": return UtmContent;
            case "referrer": return Referrer;
            default: return null;
        }
    }
}
