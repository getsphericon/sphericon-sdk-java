package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Whether a Warehouse feed loads: `paused` when a Member paused it, and while its Connection is paused.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WarehouseFeedState implements ValuedEnum {
    Running("running"),
    Paused("paused");
    public final String value;
    WarehouseFeedState(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WarehouseFeedState forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "running": return Running;
            case "paused": return Paused;
            default: return null;
        }
    }
}
