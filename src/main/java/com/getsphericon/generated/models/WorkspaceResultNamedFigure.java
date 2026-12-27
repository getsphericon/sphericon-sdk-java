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
 * One Result&apos;s figure
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WorkspaceResultNamedFigure implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link WorkspaceResultNamedFigure} and sets the default values.
     */
    public WorkspaceResultNamedFigure() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WorkspaceResultNamedFigure}
     */
    @jakarta.annotation.Nonnull
    public static WorkspaceResultNamedFigure createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WorkspaceResultNamedFigure();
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
     * Gets the count property value. Credited Events
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getCount() {
        return this.backingStore.get("count");
    }
    /**
     * Gets the counting property value. Share of the past credited, while partial
     * @return a {@link WorkspaceResultNamedFigureCounting}
     */
    @jakarta.annotation.Nullable
    public WorkspaceResultNamedFigureCounting getCounting() {
        return this.backingStore.get("counting");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("count", (n) -> { this.setCount(n.getIntegerValue()); });
        deserializerMap.put("counting", (n) -> { this.setCounting(n.getObjectValue(WorkspaceResultNamedFigureCounting::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("rate", (n) -> { this.setRate(n.getFloatValue()); });
        deserializerMap.put("resultId", (n) -> { this.setResultId(n.getStringValue()); });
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
     * Gets the rate property value. Share of tracked messages with one (0-1)
     * @return a {@link Float}
     */
    @jakarta.annotation.Nullable
    public Float getRate() {
        return this.backingStore.get("rate");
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("count", this.getCount());
        writer.writeObjectValue("counting", this.getCounting());
        writer.writeStringValue("name", this.getName());
        writer.writeFloatValue("rate", this.getRate());
        writer.writeStringValue("resultId", this.getResultId());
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
     * Sets the count property value. Credited Events
     * @param value Value to set for the count property.
     */
    public void setCount(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("count", value);
    }
    /**
     * Sets the counting property value. Share of the past credited, while partial
     * @param value Value to set for the counting property.
     */
    public void setCounting(@jakarta.annotation.Nullable final WorkspaceResultNamedFigureCounting value) {
        this.backingStore.set("counting", value);
    }
    /**
     * Sets the name property value. Surrounding spaces are trimmed; a name empty then is refused (400)
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("name", value);
    }
    /**
     * Sets the rate property value. Share of tracked messages with one (0-1)
     * @param value Value to set for the rate property.
     */
    public void setRate(@jakarta.annotation.Nullable final Float value) {
        this.backingStore.set("rate", value);
    }
    /**
     * Sets the resultId property value. An id: a decimal string
     * @param value Value to set for the resultId property.
     */
    public void setResultId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("resultId", value);
    }
    /**
     * Composed type wrapper for classes {@link Float}, {@link WorkspaceResultNamedFigureCountingMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WorkspaceResultNamedFigureCounting implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link WorkspaceResultNamedFigureCounting} and sets the default values.
         */
        public WorkspaceResultNamedFigureCounting() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WorkspaceResultNamedFigureCounting}
         */
        @jakarta.annotation.Nonnull
        public static WorkspaceResultNamedFigureCounting createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WorkspaceResultNamedFigureCounting result = new WorkspaceResultNamedFigureCounting();
            if (parseNode.getFloatValue() != null) {
                result.setFloat(parseNode.getFloatValue());
            } else {
                result.setWorkspaceResultNamedFigureCountingMember1(new WorkspaceResultNamedFigureCountingMember1());
            }
            return result;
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
            if (this.getWorkspaceResultNamedFigureCountingMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWorkspaceResultNamedFigureCountingMember1());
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
         * Gets the WorkspaceResultNamedFigure_countingMember1 property value. Composed type representation for type {@link WorkspaceResultNamedFigureCountingMember1}
         * @return a {@link WorkspaceResultNamedFigureCountingMember1}
         */
        @jakarta.annotation.Nullable
        public WorkspaceResultNamedFigureCountingMember1 getWorkspaceResultNamedFigureCountingMember1() {
            return this.backingStore.get("workspaceResultNamedFigureCountingMember1");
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
                writer.writeObjectValue(null, this.getWorkspaceResultNamedFigureCountingMember1());
            }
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
        /**
         * Sets the WorkspaceResultNamedFigure_countingMember1 property value. Composed type representation for type {@link WorkspaceResultNamedFigureCountingMember1}
         * @param value Value to set for the WorkspaceResultNamedFigure_countingMember1 property.
         */
        public void setWorkspaceResultNamedFigureCountingMember1(@jakarta.annotation.Nullable final WorkspaceResultNamedFigureCountingMember1 value) {
            this.backingStore.set("workspaceResultNamedFigureCountingMember1", value);
        }
    }
}
