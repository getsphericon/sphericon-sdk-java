package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * A table of a Warehouse feed, by the name it has in the customer&apos;s database.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WarehouseFeedTableName implements ValuedEnum {
    Events("events"),
    Contacts("contacts"),
    Tags("tags"),
    Orders("orders"),
    Order_movements("order_movements"),
    Broadcasts("broadcasts"),
    Automations("automations"),
    Ad_spend("ad_spend");
    public final String value;
    WarehouseFeedTableName(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WarehouseFeedTableName forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "events": return Events;
            case "contacts": return Contacts;
            case "tags": return Tags;
            case "orders": return Orders;
            case "order_movements": return Order_movements;
            case "broadcasts": return Broadcasts;
            case "automations": return Automations;
            case "ad_spend": return Ad_spend;
            default: return null;
        }
    }
}
