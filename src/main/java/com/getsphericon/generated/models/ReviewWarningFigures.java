package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * The figures behind a warning; each is present for the warnings it is about
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ReviewWarningFigures implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link ReviewWarningFigures} and sets the default values.
     */
    public ReviewWarningFigures() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ReviewWarningFigures}
     */
    @jakarta.annotation.Nonnull
    public static ReviewWarningFigures createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ReviewWarningFigures();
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
     * Gets the busiestDay property value. The most messages the sending domain sent in one day over the last 90 days, in the workspace&apos;s time zone, test sends left out; zero without history (`volume_jump`)
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getBusiestDay() {
        return this.backingStore.get("busiestDay");
    }
    /**
     * Gets the connection property value. The Connection whose Provider limit it is (`provider_limit`)
     * @return a {@link ReviewWarningConnection}
     */
    @jakarta.annotation.Nullable
    public ReviewWarningConnection getConnection() {
        return this.backingStore.get("connection");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("busiestDay", (n) -> { this.setBusiestDay(n.getIntegerValue()); });
        deserializerMap.put("connection", (n) -> { this.setConnection(n.getObjectValue(ReviewWarningConnection::createFromDiscriminatorValue)); });
        deserializerMap.put("finishesAt", (n) -> { this.setFinishesAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("perDay", (n) -> { this.setPerDay(n.getIntegerValue()); });
        deserializerMap.put("recipients", (n) -> { this.setRecipients(n.getIntegerValue()); });
        deserializerMap.put("sendingDomain", (n) -> { this.setSendingDomain(n.getStringValue()); });
        deserializerMap.put("smallAudience", (n) -> { this.setSmallAudience(n.getIntegerValue()); });
        deserializerMap.put("variants", (n) -> { this.setVariants(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the finishesAt property value. About when the broadcast would have gone out in full (`send_cap`, `provider_limit`)
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getFinishesAt() {
        return this.backingStore.get("finishesAt");
    }
    /**
     * Gets the perDay property value. The messages per 24 hours the send cap or the Provider limit lets broadcasts send (`send_cap`, `provider_limit`)
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPerDay() {
        return this.backingStore.get("perDay");
    }
    /**
     * Gets the recipients property value. The recipients the broadcast would take now (`send_cap`, `provider_limit`, `volume_jump`, `split_test_variants`)
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getRecipients() {
        return this.backingStore.get("recipients");
    }
    /**
     * Gets the sendingDomain property value. The sending domain the broadcast goes out from (`volume_jump`)
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSendingDomain() {
        return this.backingStore.get("sendingDomain");
    }
    /**
     * Gets the smallAudience property value. The recipients under which so many Variants are warned of (`split_test_variants`)
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSmallAudience() {
        return this.backingStore.get("smallAudience");
    }
    /**
     * Gets the variants property value. How many Variants the broadcast has (`split_test_variants`)
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getVariants() {
        return this.backingStore.get("variants");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("busiestDay", this.getBusiestDay());
        writer.writeObjectValue("connection", this.getConnection());
        writer.writeOffsetDateTimeValue("finishesAt", this.getFinishesAt());
        writer.writeIntegerValue("perDay", this.getPerDay());
        writer.writeIntegerValue("recipients", this.getRecipients());
        writer.writeStringValue("sendingDomain", this.getSendingDomain());
        writer.writeIntegerValue("smallAudience", this.getSmallAudience());
        writer.writeIntegerValue("variants", this.getVariants());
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
     * Sets the busiestDay property value. The most messages the sending domain sent in one day over the last 90 days, in the workspace&apos;s time zone, test sends left out; zero without history (`volume_jump`)
     * @param value Value to set for the busiestDay property.
     */
    public void setBusiestDay(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("busiestDay", value);
    }
    /**
     * Sets the connection property value. The Connection whose Provider limit it is (`provider_limit`)
     * @param value Value to set for the connection property.
     */
    public void setConnection(@jakarta.annotation.Nullable final ReviewWarningConnection value) {
        this.backingStore.set("connection", value);
    }
    /**
     * Sets the finishesAt property value. About when the broadcast would have gone out in full (`send_cap`, `provider_limit`)
     * @param value Value to set for the finishesAt property.
     */
    public void setFinishesAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("finishesAt", value);
    }
    /**
     * Sets the perDay property value. The messages per 24 hours the send cap or the Provider limit lets broadcasts send (`send_cap`, `provider_limit`)
     * @param value Value to set for the perDay property.
     */
    public void setPerDay(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("perDay", value);
    }
    /**
     * Sets the recipients property value. The recipients the broadcast would take now (`send_cap`, `provider_limit`, `volume_jump`, `split_test_variants`)
     * @param value Value to set for the recipients property.
     */
    public void setRecipients(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("recipients", value);
    }
    /**
     * Sets the sendingDomain property value. The sending domain the broadcast goes out from (`volume_jump`)
     * @param value Value to set for the sendingDomain property.
     */
    public void setSendingDomain(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("sendingDomain", value);
    }
    /**
     * Sets the smallAudience property value. The recipients under which so many Variants are warned of (`split_test_variants`)
     * @param value Value to set for the smallAudience property.
     */
    public void setSmallAudience(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("smallAudience", value);
    }
    /**
     * Sets the variants property value. How many Variants the broadcast has (`split_test_variants`)
     * @param value Value to set for the variants property.
     */
    public void setVariants(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("variants", value);
    }
}
