package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Where a row of ad spend came from
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AdSpendOrigin implements ValuedEnum {
    File("file"),
    Api("api"),
    Manual("manual"),
    Connection("connection");
    public final String value;
    AdSpendOrigin(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AdSpendOrigin forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "file": return File;
            case "api": return Api;
            case "manual": return Manual;
            case "connection": return Connection;
            default: return null;
        }
    }
}
