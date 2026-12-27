package com.getsphericon.generated.models;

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
 * Request body for adding a Result, which goes after the others
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CreateWorkspaceResultInput implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link CreateWorkspaceResultInput} and sets the default values.
     */
    public CreateWorkspaceResultInput() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreateWorkspaceResultInput}
     */
    @jakarta.annotation.Nonnull
    public static CreateWorkspaceResultInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreateWorkspaceResultInput();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("matcher", (n) -> { this.setMatcher(n.getObjectValue(ResultMatcherInput::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the matcher property value. The Events the Result counts: an Event action, narrowed if wanted by a `filter` on the Event&apos;sproperties. A customer action may be one the Workspace has not recorded yet. A click, an open, adelivery, a reply and any other Event about a message cannot be a Result. An order Event of thetracker is never counted.
     * @return a {@link ResultMatcherInput}
     */
    @jakarta.annotation.Nullable
    public ResultMatcherInput getMatcher() {
        return this.backingStore.get("matcher");
    }
    /**
     * Gets the name property value. The name a report shows the Result under; unique within the list
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.backingStore.get("name");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("matcher", this.getMatcher());
        writer.writeStringValue("name", this.getName());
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
     * Sets the matcher property value. The Events the Result counts: an Event action, narrowed if wanted by a `filter` on the Event&apos;sproperties. A customer action may be one the Workspace has not recorded yet. A click, an open, adelivery, a reply and any other Event about a message cannot be a Result. An order Event of thetracker is never counted.
     * @param value Value to set for the matcher property.
     */
    public void setMatcher(@jakarta.annotation.Nullable final ResultMatcherInput value) {
        this.backingStore.set("matcher", value);
    }
    /**
     * Sets the name property value. The name a report shows the Result under; unique within the list
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("name", value);
    }
}
