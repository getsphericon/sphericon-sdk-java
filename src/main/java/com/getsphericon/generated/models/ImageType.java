package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The type of an Image&apos;s file, read from its bytes. Open: a client accepts a value it does not know.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ImageType implements ValuedEnum {
    Png("png"),
    Jpeg("jpeg"),
    Gif("gif");
    public final String value;
    ImageType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ImageType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "png": return Png;
            case "jpeg": return Jpeg;
            case "gif": return Gif;
            default: return null;
        }
    }
}
