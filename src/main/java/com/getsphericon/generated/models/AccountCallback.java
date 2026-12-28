package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * How the callbacks a Provider sends only to the account&apos;s address reach the app (ADR 0309).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccountCallback implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link AccountCallback} and sets the default values.
     */
    public AccountCallback() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccountCallback}
     */
    @jakarta.annotation.Nonnull
    public static AccountCallback createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccountCallback();
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        Map<String, Object> value = this.backingStore.get("additionalData");
        if(value == null) {
            value = new HashMap<>();
            this.setAdditionalData(value);
        }
        return value;
    }
    /**
     * Gets the backingStore property value. Stores model information.
     * @return a {@link BackingStore}
     */
    @jakarta.annotation.Nonnull
    public BackingStore getBackingStore() {
        return this.backingStore;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("setup", (n) -> { this.setSetup(n.getEnumValue(CallbackSetup::forValue)); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        deserializerMap.put("verifyToken", (n) -> { this.setVerifyToken(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the setup property value. How the callbacks of an SMS or a WhatsApp sender reach the Integration&apos;s hook (ADR 0308).
     * @return a {@link CallbackSetup}
     */
    @jakarta.annotation.Nullable
    public CallbackSetup getSetup() {
        return this.backingStore.get("setup");
    }
    /**
     * Gets the url property value. The address to paste into the Provider; present only while `setup` is `manual`.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.backingStore.get("url");
    }
    /**
     * Gets the verifyToken property value. The verify token to paste beside it; present only while `setup` is `manual`.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVerifyToken() {
        return this.backingStore.get("verifyToken");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("setup", this.getSetup());
        writer.writeStringValue("url", this.getUrl());
        writer.writeStringValue("verifyToken", this.getVerifyToken());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.backingStore.set("additionalData", value);
    }
    /**
     * Sets the backingStore property value. Stores model information.
     * @param value Value to set for the backingStore property.
     */
    public void setBackingStore(@jakarta.annotation.Nonnull final BackingStore value) {
        Objects.requireNonNull(value);
        this.backingStore = value;
    }
    /**
     * Sets the setup property value. How the callbacks of an SMS or a WhatsApp sender reach the Integration&apos;s hook (ADR 0308).
     * @param value Value to set for the setup property.
     */
    public void setSetup(@jakarta.annotation.Nullable final CallbackSetup value) {
        this.backingStore.set("setup", value);
    }
    /**
     * Sets the url property value. The address to paste into the Provider; present only while `setup` is `manual`.
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("url", value);
    }
    /**
     * Sets the verifyToken property value. The verify token to paste beside it; present only while `setup` is `manual`.
     * @param value Value to set for the verifyToken property.
     */
    public void setVerifyToken(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("verifyToken", value);
    }
}
