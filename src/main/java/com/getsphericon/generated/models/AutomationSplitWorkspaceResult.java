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
 * One Result of the Workspace&apos;s list over the paths of a Split (ADR 0404). It counts Events, notcredited clicks: the live Events the Result&apos;s matcher selects, by a person, that had their Contactwhen they were recorded, within the Conversion window after the enrollment left the Split,whatever the enrollment did afterwards. An Event loaded as history, one linked to its Contactlater and an order Event of the tracker count for no path, so the figure may differ from theSummary&apos;s
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AutomationSplitWorkspaceResult implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link AutomationSplitWorkspaceResult} and sets the default values.
     */
    public AutomationSplitWorkspaceResult() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AutomationSplitWorkspaceResult}
     */
    @jakarta.annotation.Nonnull
    public static AutomationSplitWorkspaceResult createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AutomationSplitWorkspaceResult();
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
     * Gets the comparisons property value. Each path other than the first against it
     * @return a {@link java.util.List<WorkspaceResultComparison>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WorkspaceResultComparison> getComparisons() {
        return this.backingStore.get("comparisons");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("comparisons", (n) -> { this.setComparisons(n.getCollectionOfObjectValues(WorkspaceResultComparison::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("paths", (n) -> { this.setPaths(n.getCollectionOfObjectValues(AutomationSplitResultPath::createFromDiscriminatorValue)); });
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
     * Gets the paths property value. The Split&apos;s paths in order, the control first
     * @return a {@link java.util.List<AutomationSplitResultPath>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AutomationSplitResultPath> getPaths() {
        return this.backingStore.get("paths");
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
        writer.writeCollectionOfObjectValues("comparisons", this.getComparisons());
        writer.writeStringValue("name", this.getName());
        writer.writeCollectionOfObjectValues("paths", this.getPaths());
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
     * Sets the comparisons property value. Each path other than the first against it
     * @param value Value to set for the comparisons property.
     */
    public void setComparisons(@jakarta.annotation.Nullable final java.util.List<WorkspaceResultComparison> value) {
        this.backingStore.set("comparisons", value);
    }
    /**
     * Sets the name property value. Surrounding spaces are trimmed; a name empty then is refused (400)
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("name", value);
    }
    /**
     * Sets the paths property value. The Split&apos;s paths in order, the control first
     * @param value Value to set for the paths property.
     */
    public void setPaths(@jakarta.annotation.Nullable final java.util.List<AutomationSplitResultPath> value) {
        this.backingStore.set("paths", value);
    }
    /**
     * Sets the resultId property value. An id: a decimal string
     * @param value Value to set for the resultId property.
     */
    public void setResultId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("resultId", value);
    }
}
