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
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * One load of a CSV file of ad spend, which a member made in the app. A row is of the load that gave itlast, also when the values were the same, so a later file takes over the rows it has in common with anearlier one
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AdSpendLoadResource implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link AdSpendLoadResource} and sets the default values.
     */
    public AdSpendLoadResource() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AdSpendLoadResource}
     */
    @jakarta.annotation.Nonnull
    public static AdSpendLoadResource createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AdSpendLoadResource();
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
     * Gets the createdAt property value. When the file was loaded
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.backingStore.get("createdAt");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("loadedBy", (n) -> { this.setLoadedBy(n.getObjectValue(AdSpendLoadResourceLoadedBy::createFromDiscriminatorValue)); });
        deserializerMap.put("replacedRows", (n) -> { this.setReplacedRows(n.getIntegerValue()); });
        deserializerMap.put("rowCount", (n) -> { this.setRowCount(n.getIntegerValue()); });
        deserializerMap.put("rowsLeft", (n) -> { this.setRowsLeft(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. Unique identifier
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.backingStore.get("id");
    }
    /**
     * Gets the loadedBy property value. The name of the member who loaded the file; null once they left the workspace
     * @return a {@link AdSpendLoadResourceLoadedBy}
     */
    @jakarta.annotation.Nullable
    public AdSpendLoadResourceLoadedBy getLoadedBy() {
        return this.backingStore.get("loadedBy");
    }
    /**
     * Gets the replacedRows property value. How many of `rowsLeft` took the place of a row that was there before. An undo does not bring it back
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getReplacedRows() {
        return this.backingStore.get("replacedRows");
    }
    /**
     * Gets the rowCount property value. How many rows the file gave
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getRowCount() {
        return this.backingStore.get("rowCount");
    }
    /**
     * Gets the rowsLeft property value. How many rows are still of this load: what an undo deletes
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getRowsLeft() {
        return this.backingStore.get("rowsLeft");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("loadedBy", this.getLoadedBy());
        writer.writeIntegerValue("replacedRows", this.getReplacedRows());
        writer.writeIntegerValue("rowCount", this.getRowCount());
        writer.writeIntegerValue("rowsLeft", this.getRowsLeft());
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
     * Sets the createdAt property value. When the file was loaded
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("createdAt", value);
    }
    /**
     * Sets the id property value. Unique identifier
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("id", value);
    }
    /**
     * Sets the loadedBy property value. The name of the member who loaded the file; null once they left the workspace
     * @param value Value to set for the loadedBy property.
     */
    public void setLoadedBy(@jakarta.annotation.Nullable final AdSpendLoadResourceLoadedBy value) {
        this.backingStore.set("loadedBy", value);
    }
    /**
     * Sets the replacedRows property value. How many of `rowsLeft` took the place of a row that was there before. An undo does not bring it back
     * @param value Value to set for the replacedRows property.
     */
    public void setReplacedRows(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("replacedRows", value);
    }
    /**
     * Sets the rowCount property value. How many rows the file gave
     * @param value Value to set for the rowCount property.
     */
    public void setRowCount(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("rowCount", value);
    }
    /**
     * Sets the rowsLeft property value. How many rows are still of this load: what an undo deletes
     * @param value Value to set for the rowsLeft property.
     */
    public void setRowsLeft(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("rowsLeft", value);
    }
    /**
     * Composed type wrapper for classes {@link AdSpendLoadResourceLoadedByMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AdSpendLoadResourceLoadedBy implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link AdSpendLoadResourceLoadedBy} and sets the default values.
         */
        public AdSpendLoadResourceLoadedBy() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AdSpendLoadResourceLoadedBy}
         */
        @jakarta.annotation.Nonnull
        public static AdSpendLoadResourceLoadedBy createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AdSpendLoadResourceLoadedBy result = new AdSpendLoadResourceLoadedBy();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setAdSpendLoadResourceLoadedByMember1(new AdSpendLoadResourceLoadedByMember1());
            }
            return result;
        }
        /**
         * Gets the AdSpendLoadResource_loadedByMember1 property value. Composed type representation for type {@link AdSpendLoadResourceLoadedByMember1}
         * @return a {@link AdSpendLoadResourceLoadedByMember1}
         */
        @jakarta.annotation.Nullable
        public AdSpendLoadResourceLoadedByMember1 getAdSpendLoadResourceLoadedByMember1() {
            return this.backingStore.get("adSpendLoadResourceLoadedByMember1");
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
            if (this.getAdSpendLoadResourceLoadedByMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAdSpendLoadResourceLoadedByMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.backingStore.get("string");
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getAdSpendLoadResourceLoadedByMember1());
            }
        }
        /**
         * Sets the AdSpendLoadResource_loadedByMember1 property value. Composed type representation for type {@link AdSpendLoadResourceLoadedByMember1}
         * @param value Value to set for the AdSpendLoadResource_loadedByMember1 property.
         */
        public void setAdSpendLoadResourceLoadedByMember1(@jakarta.annotation.Nullable final AdSpendLoadResourceLoadedByMember1 value) {
            this.backingStore.set("adSpendLoadResourceLoadedByMember1", value);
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
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.backingStore.set("string", value);
        }
    }
}
