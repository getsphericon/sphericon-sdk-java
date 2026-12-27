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
 * What a check found of one sender of the account
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConnectionSenderCheck implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link ConnectionSenderCheck} and sets the default values.
     */
    public ConnectionSenderCheck() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConnectionSenderCheck}
     */
    @jakarta.annotation.Nonnull
    public static ConnectionSenderCheck createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConnectionSenderCheck();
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
     * Gets the availability property value. Whether the sender can send: `unavailable` for a number that is not connected, or one the Provider refuses
     * @return a {@link ConnectionCheckState}
     */
    @jakarta.annotation.Nullable
    public ConnectionCheckState getAvailability() {
        return this.backingStore.get("availability");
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("availability", (n) -> { this.setAvailability(n.getEnumValue(ConnectionCheckState::forValue)); });
        deserializerMap.put("integrationId", (n) -> { this.setIntegrationId(n.getStringValue()); });
        deserializerMap.put("issue", (n) -> { this.setIssue(n.getEnumValue(ConnectionCheckIssue::forValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("perDay", (n) -> { this.setPerDay(n.getObjectValue(ConnectionSenderCheckPerDay::createFromDiscriminatorValue)); });
        deserializerMap.put("perSecond", (n) -> { this.setPerSecond(n.getObjectValue(ConnectionSenderCheckPerSecond::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the integrationId property value. An id: a decimal string
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIntegrationId() {
        return this.backingStore.get("integrationId");
    }
    /**
     * Gets the issue property value. Why it cannot, when the Provider says
     * @return a {@link ConnectionCheckIssue}
     */
    @jakarta.annotation.Nullable
    public ConnectionCheckIssue getIssue() {
        return this.backingStore.get("issue");
    }
    /**
     * Gets the name property value. The Integration&apos;s name
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.backingStore.get("name");
    }
    /**
     * Gets the perDay property value. The recipients a day the Provider allows the account this sender belongs to; null when it reports none
     * @return a {@link ConnectionSenderCheckPerDay}
     */
    @jakarta.annotation.Nullable
    public ConnectionSenderCheckPerDay getPerDay() {
        return this.backingStore.get("perDay");
    }
    /**
     * Gets the perSecond property value. The messages a second the Provider takes through this sender; null when it reports none
     * @return a {@link ConnectionSenderCheckPerSecond}
     */
    @jakarta.annotation.Nullable
    public ConnectionSenderCheckPerSecond getPerSecond() {
        return this.backingStore.get("perSecond");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("availability", this.getAvailability());
        writer.writeStringValue("integrationId", this.getIntegrationId());
        writer.writeEnumValue("issue", this.getIssue());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("perDay", this.getPerDay());
        writer.writeObjectValue("perSecond", this.getPerSecond());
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
     * Sets the availability property value. Whether the sender can send: `unavailable` for a number that is not connected, or one the Provider refuses
     * @param value Value to set for the availability property.
     */
    public void setAvailability(@jakarta.annotation.Nullable final ConnectionCheckState value) {
        this.backingStore.set("availability", value);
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
     * Sets the integrationId property value. An id: a decimal string
     * @param value Value to set for the integrationId property.
     */
    public void setIntegrationId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("integrationId", value);
    }
    /**
     * Sets the issue property value. Why it cannot, when the Provider says
     * @param value Value to set for the issue property.
     */
    public void setIssue(@jakarta.annotation.Nullable final ConnectionCheckIssue value) {
        this.backingStore.set("issue", value);
    }
    /**
     * Sets the name property value. The Integration&apos;s name
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("name", value);
    }
    /**
     * Sets the perDay property value. The recipients a day the Provider allows the account this sender belongs to; null when it reports none
     * @param value Value to set for the perDay property.
     */
    public void setPerDay(@jakarta.annotation.Nullable final ConnectionSenderCheckPerDay value) {
        this.backingStore.set("perDay", value);
    }
    /**
     * Sets the perSecond property value. The messages a second the Provider takes through this sender; null when it reports none
     * @param value Value to set for the perSecond property.
     */
    public void setPerSecond(@jakarta.annotation.Nullable final ConnectionSenderCheckPerSecond value) {
        this.backingStore.set("perSecond", value);
    }
    /**
     * Composed type wrapper for classes {@link ConnectionSenderCheckPerDayMember1}, {@link Integer}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ConnectionSenderCheckPerDay implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link ConnectionSenderCheckPerDay} and sets the default values.
         */
        public ConnectionSenderCheckPerDay() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ConnectionSenderCheckPerDay}
         */
        @jakarta.annotation.Nonnull
        public static ConnectionSenderCheckPerDay createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ConnectionSenderCheckPerDay result = new ConnectionSenderCheckPerDay();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setConnectionSenderCheckPerDayMember1(new ConnectionSenderCheckPerDayMember1());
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
         * Gets the ConnectionSenderCheck_perDayMember1 property value. Composed type representation for type {@link ConnectionSenderCheckPerDayMember1}
         * @return a {@link ConnectionSenderCheckPerDayMember1}
         */
        @jakarta.annotation.Nullable
        public ConnectionSenderCheckPerDayMember1 getConnectionSenderCheckPerDayMember1() {
            return this.backingStore.get("connectionSenderCheckPerDayMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getConnectionSenderCheckPerDayMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getConnectionSenderCheckPerDayMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the integer property value. Composed type representation for type {@link Integer}
         * @return a {@link Integer}
         */
        @jakarta.annotation.Nullable
        public Integer getInteger() {
            return this.backingStore.get("integer");
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            } else {
                writer.writeObjectValue(null, this.getConnectionSenderCheckPerDayMember1());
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
         * Sets the ConnectionSenderCheck_perDayMember1 property value. Composed type representation for type {@link ConnectionSenderCheckPerDayMember1}
         * @param value Value to set for the ConnectionSenderCheck_perDayMember1 property.
         */
        public void setConnectionSenderCheckPerDayMember1(@jakarta.annotation.Nullable final ConnectionSenderCheckPerDayMember1 value) {
            this.backingStore.set("connectionSenderCheckPerDayMember1", value);
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.backingStore.set("integer", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link ConnectionSenderCheckPerSecondMember1}, {@link Integer}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ConnectionSenderCheckPerSecond implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link ConnectionSenderCheckPerSecond} and sets the default values.
         */
        public ConnectionSenderCheckPerSecond() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ConnectionSenderCheckPerSecond}
         */
        @jakarta.annotation.Nonnull
        public static ConnectionSenderCheckPerSecond createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ConnectionSenderCheckPerSecond result = new ConnectionSenderCheckPerSecond();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setConnectionSenderCheckPerSecondMember1(new ConnectionSenderCheckPerSecondMember1());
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
         * Gets the ConnectionSenderCheck_perSecondMember1 property value. Composed type representation for type {@link ConnectionSenderCheckPerSecondMember1}
         * @return a {@link ConnectionSenderCheckPerSecondMember1}
         */
        @jakarta.annotation.Nullable
        public ConnectionSenderCheckPerSecondMember1 getConnectionSenderCheckPerSecondMember1() {
            return this.backingStore.get("connectionSenderCheckPerSecondMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getConnectionSenderCheckPerSecondMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getConnectionSenderCheckPerSecondMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the integer property value. Composed type representation for type {@link Integer}
         * @return a {@link Integer}
         */
        @jakarta.annotation.Nullable
        public Integer getInteger() {
            return this.backingStore.get("integer");
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            } else {
                writer.writeObjectValue(null, this.getConnectionSenderCheckPerSecondMember1());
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
         * Sets the ConnectionSenderCheck_perSecondMember1 property value. Composed type representation for type {@link ConnectionSenderCheckPerSecondMember1}
         * @param value Value to set for the ConnectionSenderCheck_perSecondMember1 property.
         */
        public void setConnectionSenderCheckPerSecondMember1(@jakarta.annotation.Nullable final ConnectionSenderCheckPerSecondMember1 value) {
            this.backingStore.set("connectionSenderCheckPerSecondMember1", value);
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.backingStore.set("integer", value);
        }
    }
}
