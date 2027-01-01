package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * What brought a contact: an ad (`paid_*`), an unpaid search result, a link in a social network or an email, a broadcast or automation of this workspace (`message`), an AI assistant, another site (`referral`), or nothing that is known of the visit (`direct`)
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ContactSourceKind implements ValuedEnum {
    Paid_search("paid_search"),
    Paid_social("paid_social"),
    Paid_other("paid_other"),
    Organic_search("organic_search"),
    Organic_social("organic_social"),
    Email("email"),
    Message("message"),
    Ai_assistant("ai_assistant"),
    Referral("referral"),
    Direct("direct");
    public final String value;
    ContactSourceKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ContactSourceKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "paid_search": return Paid_search;
            case "paid_social": return Paid_social;
            case "paid_other": return Paid_other;
            case "organic_search": return Organic_search;
            case "organic_social": return Organic_social;
            case "email": return Email;
            case "message": return Message;
            case "ai_assistant": return Ai_assistant;
            case "referral": return Referral;
            case "direct": return Direct;
            default: return null;
        }
    }
}
