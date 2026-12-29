package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Why an Enrollment failed. A closed set: `invalid_body` (an HTTP step&apos;s body did not renderto valid JSON), `execution` (another Step execution failure) and the kinds of a failed call,as WebhookErrorKind names them (`status` goes with `http_status`).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EnrollmentFailureKind implements ValuedEnum {
    Timeout("timeout"),
    Blocked_address("blocked_address"),
    Http_status("http_status"),
    Dns("dns"),
    Connection_refused("connection_refused"),
    Connection_reset("connection_reset"),
    Tls("tls"),
    Protocol("protocol"),
    Network("network"),
    Execution("execution"),
    Invalid_body("invalid_body");
    public final String value;
    EnrollmentFailureKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EnrollmentFailureKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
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
            case "execution": return Execution;
            case "invalid_body": return Invalid_body;
            default: return null;
        }
    }
}
