package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Why a table is loaded anew: it stood still for longer than deletions are remembered, the Instance&apos;s own database was moved to another server or restored from a backup, the table was dropped from the customer&apos;s database, somebody asked for it, or a new version of the app writes columns that the rows sent before lack.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WarehouseFeedStartOverReason implements ValuedEnum {
    Stood_still("stood_still"),
    Database_moved("database_moved"),
    Table_missing("table_missing"),
    By_hand("by_hand"),
    Columns_gained("columns_gained");
    public final String value;
    WarehouseFeedStartOverReason(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WarehouseFeedStartOverReason forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "stood_still": return Stood_still;
            case "database_moved": return Database_moved;
            case "table_missing": return Table_missing;
            case "by_hand": return By_hand;
            case "columns_gained": return Columns_gained;
            default: return null;
        }
    }
}
