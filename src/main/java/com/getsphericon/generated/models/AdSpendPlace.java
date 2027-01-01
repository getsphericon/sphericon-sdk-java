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
 * A place that spend was given in, as `overlap` names it.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AdSpendPlace implements BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link AdSpendPlace} and sets the default values.
     */
    public AdSpendPlace() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AdSpendPlace}
     */
    @jakarta.annotation.Nonnull
    public static AdSpendPlace createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AdSpendPlace();
    }
    /**
     * Gets the accountId property value. The ad account; null for the rows of none.
     * @return a {@link AdPlatformId}
     */
    @jakarta.annotation.Nullable
    public AdPlatformId getAccountId() {
        return this.backingStore.get("accountId");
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
        deserializerMap.put("accountId", (n) -> { this.setAccountId(n.getObjectValue(AdPlatformId::createFromDiscriminatorValue)); });
        deserializerMap.put("origin", (n) -> { this.setOrigin(n.getEnumValue(AdSpendOrigin::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the origin property value. Who gave it.
     * @return a {@link AdSpendOrigin}
     */
    @jakarta.annotation.Nullable
    public AdSpendOrigin getOrigin() {
        return this.backingStore.get("origin");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("accountId", this.getAccountId());
        writer.writeEnumValue("origin", this.getOrigin());
    }
    /**
     * Sets the accountId property value. The ad account; null for the rows of none.
     * @param value Value to set for the accountId property.
     */
    public void setAccountId(@jakarta.annotation.Nullable final AdPlatformId value) {
        this.backingStore.set("accountId", value);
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
     * Sets the origin property value. Who gave it.
     * @param value Value to set for the origin property.
     */
    public void setOrigin(@jakarta.annotation.Nullable final AdSpendOrigin value) {
        this.backingStore.set("origin", value);
    }
}
