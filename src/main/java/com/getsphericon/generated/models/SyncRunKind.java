package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * What runs: a Member&apos;s import, the schedule&apos;s reconciliation, a load of a Warehouse feed, or a read of ad spend.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SyncRunKind implements ValuedEnum {
    Import("import"),
    Reconciliation("reconciliation"),
    Warehouse_feed("warehouse_feed"),
    Ad_spend("ad_spend");
    public final String value;
    SyncRunKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SyncRunKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "import": return Import;
            case "reconciliation": return Reconciliation;
            case "warehouse_feed": return Warehouse_feed;
            case "ad_spend": return Ad_spend;
            default: return null;
        }
    }
}
