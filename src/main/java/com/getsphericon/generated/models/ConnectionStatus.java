package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The one status of a Connection, in the order it is decided: the first that holds (ADR 0327).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ConnectionStatus implements ValuedEnum {
    Paused("paused"),
    Settings_unusable("settings_unusable"),
    Provider_stopped("provider_stopped"),
    Provider_refused("provider_refused"),
    Needs_attention("needs_attention"),
    Needs_setup("needs_setup"),
    Working("working");
    public final String value;
    ConnectionStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ConnectionStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "paused": return Paused;
            case "settings_unusable": return Settings_unusable;
            case "provider_stopped": return Provider_stopped;
            case "provider_refused": return Provider_refused;
            case "needs_attention": return Needs_attention;
            case "needs_setup": return Needs_setup;
            case "working": return Working;
            default: return null;
        }
    }
}
