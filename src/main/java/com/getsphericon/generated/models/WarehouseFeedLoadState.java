package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * How far a table has come: `first` until the whole history is in it, then `following`. `again` while everything is loaded into a new table that then takes the place of this one: until then this one stays as it was, or is absent if it was dropped.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WarehouseFeedLoadState implements ValuedEnum {
    First("first"),
    Following("following"),
    Again("again");
    public final String value;
    WarehouseFeedLoadState(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WarehouseFeedLoadState forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "first": return First;
            case "following": return Following;
            case "again": return Again;
            default: return null;
        }
    }
}
