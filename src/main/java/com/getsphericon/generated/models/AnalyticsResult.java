package com.getsphericon.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * One Result of the Workspace&apos;s list. A credit says which message was clicked before the Event,not that it caused it.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AnalyticsResult implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link AnalyticsResult} and sets the default values.
     */
    public AnalyticsResult() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AnalyticsResult}
     */
    @jakarta.annotation.Nonnull
    public static AnalyticsResult createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AnalyticsResult();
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
     * Gets the channels property value. Their credited counts add up to `credited`
     * @return a {@link java.util.List<AnalyticsResultChannel>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AnalyticsResultChannel> getChannels() {
        return this.backingStore.get("channels");
    }
    /**
     * Gets the counting property value. Share of the past credited, while partial
     * @return a {@link AnalyticsResultCounting}
     */
    @jakarta.annotation.Nullable
    public AnalyticsResultCounting getCounting() {
        return this.backingStore.get("counting");
    }
    /**
     * Gets the current property value. The Events of one Result over some Report days: a count is by the day of the Event
     * @return a {@link AnalyticsResultCounts}
     */
    @jakarta.annotation.Nullable
    public AnalyticsResultCounts getCurrent() {
        return this.backingStore.get("current");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("channels", (n) -> { this.setChannels(n.getCollectionOfObjectValues(AnalyticsResultChannel::createFromDiscriminatorValue)); });
        deserializerMap.put("counting", (n) -> { this.setCounting(n.getObjectValue(AnalyticsResultCounting::createFromDiscriminatorValue)); });
        deserializerMap.put("current", (n) -> { this.setCurrent(n.getObjectValue(AnalyticsResultCounts::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("previous", (n) -> { this.setPrevious(n.getObjectValue(AnalyticsResultCounts::createFromDiscriminatorValue)); });
        deserializerMap.put("resultId", (n) -> { this.setResultId(n.getStringValue()); });
        deserializerMap.put("series", (n) -> { this.setSeries(n.getCollectionOfObjectValues(AnalyticsResultCounts::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the name property value. Surrounding spaces are trimmed; a name empty then is refused (400)
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.backingStore.get("name");
    }
    /**
     * Gets the previous property value. The Events of one Result over some Report days: a count is by the day of the Event
     * @return a {@link AnalyticsResultCounts}
     */
    @jakarta.annotation.Nullable
    public AnalyticsResultCounts getPrevious() {
        return this.backingStore.get("previous");
    }
    /**
     * Gets the resultId property value. An id: a decimal string
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getResultId() {
        return this.backingStore.get("resultId");
    }
    /**
     * Gets the series property value. The period by `interval`, oldest first; absent without `interval`
     * @return a {@link java.util.List<AnalyticsResultCounts>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AnalyticsResultCounts> getSeries() {
        return this.backingStore.get("series");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("channels", this.getChannels());
        writer.writeObjectValue("counting", this.getCounting());
        writer.writeObjectValue("current", this.getCurrent());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("previous", this.getPrevious());
        writer.writeStringValue("resultId", this.getResultId());
        writer.writeCollectionOfObjectValues("series", this.getSeries());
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
     * Sets the channels property value. Their credited counts add up to `credited`
     * @param value Value to set for the channels property.
     */
    public void setChannels(@jakarta.annotation.Nullable final java.util.List<AnalyticsResultChannel> value) {
        this.backingStore.set("channels", value);
    }
    /**
     * Sets the counting property value. Share of the past credited, while partial
     * @param value Value to set for the counting property.
     */
    public void setCounting(@jakarta.annotation.Nullable final AnalyticsResultCounting value) {
        this.backingStore.set("counting", value);
    }
    /**
     * Sets the current property value. The Events of one Result over some Report days: a count is by the day of the Event
     * @param value Value to set for the current property.
     */
    public void setCurrent(@jakarta.annotation.Nullable final AnalyticsResultCounts value) {
        this.backingStore.set("current", value);
    }
    /**
     * Sets the name property value. Surrounding spaces are trimmed; a name empty then is refused (400)
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("name", value);
    }
    /**
     * Sets the previous property value. The Events of one Result over some Report days: a count is by the day of the Event
     * @param value Value to set for the previous property.
     */
    public void setPrevious(@jakarta.annotation.Nullable final AnalyticsResultCounts value) {
        this.backingStore.set("previous", value);
    }
    /**
     * Sets the resultId property value. An id: a decimal string
     * @param value Value to set for the resultId property.
     */
    public void setResultId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("resultId", value);
    }
    /**
     * Sets the series property value. The period by `interval`, oldest first; absent without `interval`
     * @param value Value to set for the series property.
     */
    public void setSeries(@jakarta.annotation.Nullable final java.util.List<AnalyticsResultCounts> value) {
        this.backingStore.set("series", value);
    }
    /**
     * Composed type wrapper for classes {@link AnalyticsResultCountingMember1}, {@link Float}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AnalyticsResultCounting implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link AnalyticsResultCounting} and sets the default values.
         */
        public AnalyticsResultCounting() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AnalyticsResultCounting}
         */
        @jakarta.annotation.Nonnull
        public static AnalyticsResultCounting createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AnalyticsResultCounting result = new AnalyticsResultCounting();
            if (parseNode.getFloatValue() != null) {
                result.setFloat(parseNode.getFloatValue());
            } else {
                result.setAnalyticsResultCountingMember1(new AnalyticsResultCountingMember1());
            }
            return result;
        }
        /**
         * Gets the AnalyticsResult_countingMember1 property value. Composed type representation for type {@link AnalyticsResultCountingMember1}
         * @return a {@link AnalyticsResultCountingMember1}
         */
        @jakarta.annotation.Nullable
        public AnalyticsResultCountingMember1 getAnalyticsResultCountingMember1() {
            return this.backingStore.get("analyticsResultCountingMember1");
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
            if (this.getAnalyticsResultCountingMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAnalyticsResultCountingMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the float property value. Composed type representation for type {@link Float}
         * @return a {@link Float}
         */
        @jakarta.annotation.Nullable
        public Float getFloat() {
            return this.backingStore.get("float");
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getFloat() != null) {
                writer.writeFloatValue(null, this.getFloat());
            } else {
                writer.writeObjectValue(null, this.getAnalyticsResultCountingMember1());
            }
        }
        /**
         * Sets the AnalyticsResult_countingMember1 property value. Composed type representation for type {@link AnalyticsResultCountingMember1}
         * @param value Value to set for the AnalyticsResult_countingMember1 property.
         */
        public void setAnalyticsResultCountingMember1(@jakarta.annotation.Nullable final AnalyticsResultCountingMember1 value) {
            this.backingStore.set("analyticsResultCountingMember1", value);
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
         * Sets the float property value. Composed type representation for type {@link Float}
         * @param value Value to set for the float property.
         */
        public void setFloat(@jakarta.annotation.Nullable final Float value) {
            this.backingStore.set("float", value);
        }
    }
}
