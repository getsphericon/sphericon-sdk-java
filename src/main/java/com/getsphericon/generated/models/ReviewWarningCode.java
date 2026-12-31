package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * What a review warns of (ADR 0272)
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ReviewWarningCode implements ValuedEnum {
    Content("content"),
    Send_cap("send_cap"),
    Provider_limit("provider_limit"),
    Volume_jump("volume_jump"),
    Split_test_variants("split_test_variants");
    public final String value;
    ReviewWarningCode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ReviewWarningCode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "content": return Content;
            case "send_cap": return Send_cap;
            case "provider_limit": return Provider_limit;
            case "volume_jump": return Volume_jump;
            case "split_test_variants": return Split_test_variants;
            default: return null;
        }
    }
}
