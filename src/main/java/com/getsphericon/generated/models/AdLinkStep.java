package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * What a person does with a link suffix in its ad platform
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AdLinkStep implements ValuedEnum {
    Paste("paste"),
    Name_campaigns("name_campaigns"),
    Add_to_address("add_to_address");
    public final String value;
    AdLinkStep(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AdLinkStep forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "paste": return Paste;
            case "name_campaigns": return Name_campaigns;
            case "add_to_address": return Add_to_address;
            default: return null;
        }
    }
}
