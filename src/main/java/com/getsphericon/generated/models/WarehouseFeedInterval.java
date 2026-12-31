package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * How often a Warehouse feed loads its tables.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WarehouseFeedInterval implements ValuedEnum {
    ThreeZerom("30m"),
    Oneh("1h"),
    Threeh("3h"),
    Sixh("6h"),
    OneTwoh("12h"),
    TwoFourh("24h");
    public final String value;
    WarehouseFeedInterval(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WarehouseFeedInterval forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "30m": return ThreeZerom;
            case "1h": return Oneh;
            case "3h": return Threeh;
            case "6h": return Sixh;
            case "12h": return OneTwoh;
            case "24h": return TwoFourh;
            default: return null;
        }
    }
}
