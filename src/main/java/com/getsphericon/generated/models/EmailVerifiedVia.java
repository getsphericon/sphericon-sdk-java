package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * How an email address was verified (ADR 0428). `person`: the person confirmed it from an email sentto it. `server`: the customer&apos;s server said so. `import`: an import said so. `connection`:somebody vouched for the subscribers of a connected service.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EmailVerifiedVia implements ValuedEnum {
    Person("person"),
    Server("server"),
    Import("import"),
    Connection("connection");
    public final String value;
    EmailVerifiedVia(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EmailVerifiedVia forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "person": return Person;
            case "server": return Server;
            case "import": return Import;
            case "connection": return Connection;
            default: return null;
        }
    }
}
