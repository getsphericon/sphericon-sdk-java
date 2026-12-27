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
 * What one Channel&apos;s messages led to. The count is by the day of the Event, the rate is of thetracked messages sent on those days, whenever the Event came: do not divide one by the other.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AnalyticsResultChannel implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link AnalyticsResultChannel} and sets the default values.
     */
    public AnalyticsResultChannel() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AnalyticsResultChannel}
     */
    @jakarta.annotation.Nonnull
    public static AnalyticsResultChannel createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AnalyticsResultChannel();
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
     * Gets the channel property value. A Channel a Result&apos;s figures are split by
     * @return a {@link AnalyticsResultChannelName}
     */
    @jakarta.annotation.Nullable
    public AnalyticsResultChannelName getChannel() {
        return this.backingStore.get("channel");
    }
    /**
     * Gets the current property value. A report&apos;s figure of one Result over its messages (ADR 0404)
     * @return a {@link WorkspaceResultFigure}
     */
    @jakarta.annotation.Nullable
    public WorkspaceResultFigure getCurrent() {
        return this.backingStore.get("current");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getEnumValue(AnalyticsResultChannelName::forValue)); });
        deserializerMap.put("current", (n) -> { this.setCurrent(n.getObjectValue(WorkspaceResultFigure::createFromDiscriminatorValue)); });
        deserializerMap.put("previous", (n) -> { this.setPrevious(n.getObjectValue(WorkspaceResultFigure::createFromDiscriminatorValue)); });
        deserializerMap.put("previousTracked", (n) -> { this.setPreviousTracked(n.getIntegerValue()); });
        deserializerMap.put("tracked", (n) -> { this.setTracked(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the previous property value. A report&apos;s figure of one Result over its messages (ADR 0404)
     * @return a {@link WorkspaceResultFigure}
     */
    @jakarta.annotation.Nullable
    public WorkspaceResultFigure getPrevious() {
        return this.backingStore.get("previous");
    }
    /**
     * Gets the previousTracked property value. The previousTracked property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPreviousTracked() {
        return this.backingStore.get("previousTracked");
    }
    /**
     * Gets the tracked property value. Tracked messages sent in the period: the rate&apos;s denominator
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTracked() {
        return this.backingStore.get("tracked");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("channel", this.getChannel());
        writer.writeObjectValue("current", this.getCurrent());
        writer.writeObjectValue("previous", this.getPrevious());
        writer.writeIntegerValue("previousTracked", this.getPreviousTracked());
        writer.writeIntegerValue("tracked", this.getTracked());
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
     * Sets the channel property value. A Channel a Result&apos;s figures are split by
     * @param value Value to set for the channel property.
     */
    public void setChannel(@jakarta.annotation.Nullable final AnalyticsResultChannelName value) {
        this.backingStore.set("channel", value);
    }
    /**
     * Sets the current property value. A report&apos;s figure of one Result over its messages (ADR 0404)
     * @param value Value to set for the current property.
     */
    public void setCurrent(@jakarta.annotation.Nullable final WorkspaceResultFigure value) {
        this.backingStore.set("current", value);
    }
    /**
     * Sets the previous property value. A report&apos;s figure of one Result over its messages (ADR 0404)
     * @param value Value to set for the previous property.
     */
    public void setPrevious(@jakarta.annotation.Nullable final WorkspaceResultFigure value) {
        this.backingStore.set("previous", value);
    }
    /**
     * Sets the previousTracked property value. The previousTracked property
     * @param value Value to set for the previousTracked property.
     */
    public void setPreviousTracked(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("previousTracked", value);
    }
    /**
     * Sets the tracked property value. Tracked messages sent in the period: the rate&apos;s denominator
     * @param value Value to set for the tracked property.
     */
    public void setTracked(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("tracked", value);
    }
}
