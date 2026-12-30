package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Why a delivery to a webhook endpoint failed. A closed set: `timeout` (no answer intime), `blocked_address` (the URL names an address this instance does not permit),`http_status` (a non-2xx answer, see `status`), `dns` (the host name did not resolve),`connection_refused` (nothing accepts connections on the port), `connection_reset` (theconnection was reset or closed before an answer), `tls` (the handshake failed or thecertificate was not accepted), `protocol` (the answer is not HTTP), `network` (anyother transport failure) and `expired` (no request was made: the delivery had waited for72 hours, for example while its endpoint was disabled, and was given up; it can beredelivered).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WebhookErrorKind implements ValuedEnum {
    Timeout("timeout"),
    Blocked_address("blocked_address"),
    Http_status("http_status"),
    Dns("dns"),
    Connection_refused("connection_refused"),
    Connection_reset("connection_reset"),
    Tls("tls"),
    Protocol("protocol"),
    Network("network"),
    Expired("expired");
    public final String value;
    WebhookErrorKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WebhookErrorKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "timeout": return Timeout;
            case "blocked_address": return Blocked_address;
            case "http_status": return Http_status;
            case "dns": return Dns;
            case "connection_refused": return Connection_refused;
            case "connection_reset": return Connection_reset;
            case "tls": return Tls;
            case "protocol": return Protocol;
            case "network": return Network;
            case "expired": return Expired;
            default: return null;
        }
    }
}
