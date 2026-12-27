package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The kind of file a template&apos;s media header carries
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WhatsAppMediaKind implements ValuedEnum {
    Image("image"),
    Video("video"),
    Document("document");
    public final String value;
    WhatsAppMediaKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WhatsAppMediaKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "image": return Image;
            case "video": return Video;
            case "document": return Document;
            default: return null;
        }
    }
}
