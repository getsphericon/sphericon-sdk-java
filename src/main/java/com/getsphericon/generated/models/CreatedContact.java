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
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * A created contact, with what of it is worth a look
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CreatedContact implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link CreatedContact} and sets the default values.
     */
    public CreatedContact() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreatedContact}
     */
    @jakarta.annotation.Nonnull
    public static CreatedContact createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreatedContact();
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
     * Gets the avatar property value. https URL of the contact&apos;s photo
     * @return a {@link ImageUrl}
     */
    @jakarta.annotation.Nullable
    public ImageUrl getAvatar() {
        return this.backingStore.get("avatar");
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
     * Gets the birthday property value. Date of birth
     * @return a {@link CreatedContactBirthday}
     */
    @jakarta.annotation.Nullable
    public CreatedContactBirthday getBirthday() {
        return this.backingStore.get("birthday");
    }
    /**
     * Gets the city property value. City
     * @return a {@link ContactCity}
     */
    @jakarta.annotation.Nullable
    public ContactCity getCity() {
        return this.backingStore.get("city");
    }
    /**
     * Gets the country property value. ISO 3166-1 alpha-2 country code
     * @return a {@link CountryCode}
     */
    @jakarta.annotation.Nullable
    public CountryCode getCountry() {
        return this.backingStore.get("country");
    }
    /**
     * Gets the createdAt property value. Creation timestamp
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.backingStore.get("createdAt");
    }
    /**
     * Gets the customFields property value. Typed custom field values keyed by the field&apos;s machine key
     * @return a {@link JsonObject}
     */
    @jakarta.annotation.Nullable
    public JsonObject getCustomFields() {
        return this.backingStore.get("customFields");
    }
    /**
     * Gets the email property value. Email address  an alias key. May be null for anonymous contacts.
     * @return a {@link EmailAddress}
     */
    @jakarta.annotation.Nullable
    public EmailAddress getEmail() {
        return this.backingStore.get("email");
    }
    /**
     * Gets the emailVerified property value. Whether the email address is known to be the person&apos;s. It says nothing about consent
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEmailVerified() {
        return this.backingStore.get("emailVerified");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(21);
        deserializerMap.put("avatar", (n) -> { this.setAvatar(n.getObjectValue(ImageUrl::createFromDiscriminatorValue)); });
        deserializerMap.put("birthday", (n) -> { this.setBirthday(n.getObjectValue(CreatedContactBirthday::createFromDiscriminatorValue)); });
        deserializerMap.put("city", (n) -> { this.setCity(n.getObjectValue(ContactCity::createFromDiscriminatorValue)); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getObjectValue(CountryCode::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(JsonObject::createFromDiscriminatorValue)); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(EmailAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("emailVerified", (n) -> { this.setEmailVerified(n.getBooleanValue()); });
        deserializerMap.put("firstName", (n) -> { this.setFirstName(n.getObjectValue(ContactName::createFromDiscriminatorValue)); });
        deserializerMap.put("firstSource", (n) -> { this.setFirstSource(n.getObjectValue(ContactSource::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastName", (n) -> { this.setLastName(n.getObjectValue(ContactName::createFromDiscriminatorValue)); });
        deserializerMap.put("lastSource", (n) -> { this.setLastSource(n.getObjectValue(ContactSource::createFromDiscriminatorValue)); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getObjectValue(LocaleTag::createFromDiscriminatorValue)); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getObjectValue(CreatedContactPhone::createFromDiscriminatorValue)); });
        deserializerMap.put("revision", (n) -> { this.setRevision(n.getIntegerValue()); });
        deserializerMap.put("subjectId", (n) -> { this.setSubjectId(n.getObjectValue(CreatedContactSubjectId::createFromDiscriminatorValue)); });
        deserializerMap.put("suggestedEmail", (n) -> { this.setSuggestedEmail(n.getObjectValue(EmailAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("timeZone", (n) -> { this.setTimeZone(n.getObjectValue(TimeZoneName::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("warnings", (n) -> { this.setWarnings(n.getCollectionOfEnumValues(ContactCreateWarning::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the firstName property value. First name
     * @return a {@link ContactName}
     */
    @jakarta.annotation.Nullable
    public ContactName getFirstName() {
        return this.backingStore.get("firstName");
    }
    /**
     * Gets the firstSource property value. What brought the contact first: its earliest visit seen or ad lead, a direct visit included. Nullwhen unknown: no visit or lead was seen, as of an imported contact or one that refused tracking, which is not `direct`
     * @return a {@link ContactSource}
     */
    @jakarta.annotation.Nullable
    public ContactSource getFirstSource() {
        return this.backingStore.get("firstSource");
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
     * Gets the lastName property value. Last name
     * @return a {@link ContactName}
     */
    @jakarta.annotation.Nullable
    public ContactName getLastName() {
        return this.backingStore.get("lastName");
    }
    /**
     * Gets the lastSource property value. What brought the contact last: its latest visit or ad lead that was not direct, and a direct one onlywhen there is no other. Null when unknown. A change of the sources alone does not move `updatedAt` or `revision`
     * @return a {@link ContactSource}
     */
    @jakarta.annotation.Nullable
    public ContactSource getLastSource() {
        return this.backingStore.get("lastSource");
    }
    /**
     * Gets the locale property value. BCP 47 language tag of the language the contact reads in
     * @return a {@link LocaleTag}
     */
    @jakarta.annotation.Nullable
    public LocaleTag getLocale() {
        return this.backingStore.get("locale");
    }
    /**
     * Gets the phone property value. Phone number in E.164 (`+14155550100`)  an alias key. May be null.
     * @return a {@link CreatedContactPhone}
     */
    @jakarta.annotation.Nullable
    public CreatedContactPhone getPhone() {
        return this.backingStore.get("phone");
    }
    /**
     * Gets the revision property value. The revision of the state this answer shows (ADR 0119, 0222), which is also the answer&apos;s `ETag`: an update names it in `If-Match`. Every write of the contact moves it: an update, an Identify or import that changes it, a tag applied or removed
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getRevision() {
        return this.backingStore.get("revision");
    }
    /**
     * Gets the subjectId property value. The customer&apos;s own user id  an alias key. May be null.
     * @return a {@link CreatedContactSubjectId}
     */
    @jakarta.annotation.Nullable
    public CreatedContactSubjectId getSubjectId() {
        return this.backingStore.get("subjectId");
    }
    /**
     * Gets the suggestedEmail property value. The address the contact likely meant, set with the `email_typo` warning; null otherwise
     * @return a {@link EmailAddress}
     */
    @jakarta.annotation.Nullable
    public EmailAddress getSuggestedEmail() {
        return this.backingStore.get("suggestedEmail");
    }
    /**
     * Gets the timeZone property value. IANA time zone identifier
     * @return a {@link TimeZoneName}
     */
    @jakarta.annotation.Nullable
    public TimeZoneName getTimeZone() {
        return this.backingStore.get("timeZone");
    }
    /**
     * Gets the updatedAt property value. Last update timestamp
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.backingStore.get("updatedAt");
    }
    /**
     * Gets the warnings property value. The warnings that hold for the contact&apos;s email address; empty when none does
     * @return a {@link java.util.List<ContactCreateWarning>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ContactCreateWarning> getWarnings() {
        return this.backingStore.get("warnings");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("avatar", this.getAvatar());
        writer.writeObjectValue("birthday", this.getBirthday());
        writer.writeObjectValue("city", this.getCity());
        writer.writeObjectValue("country", this.getCountry());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeObjectValue("email", this.getEmail());
        writer.writeBooleanValue("emailVerified", this.getEmailVerified());
        writer.writeObjectValue("firstName", this.getFirstName());
        writer.writeObjectValue("firstSource", this.getFirstSource());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("lastName", this.getLastName());
        writer.writeObjectValue("lastSource", this.getLastSource());
        writer.writeObjectValue("locale", this.getLocale());
        writer.writeObjectValue("phone", this.getPhone());
        writer.writeIntegerValue("revision", this.getRevision());
        writer.writeObjectValue("subjectId", this.getSubjectId());
        writer.writeObjectValue("suggestedEmail", this.getSuggestedEmail());
        writer.writeObjectValue("timeZone", this.getTimeZone());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeCollectionOfEnumValues("warnings", this.getWarnings());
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
     * Sets the avatar property value. https URL of the contact&apos;s photo
     * @param value Value to set for the avatar property.
     */
    public void setAvatar(@jakarta.annotation.Nullable final ImageUrl value) {
        this.backingStore.set("avatar", value);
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
     * Sets the birthday property value. Date of birth
     * @param value Value to set for the birthday property.
     */
    public void setBirthday(@jakarta.annotation.Nullable final CreatedContactBirthday value) {
        this.backingStore.set("birthday", value);
    }
    /**
     * Sets the city property value. City
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final ContactCity value) {
        this.backingStore.set("city", value);
    }
    /**
     * Sets the country property value. ISO 3166-1 alpha-2 country code
     * @param value Value to set for the country property.
     */
    public void setCountry(@jakarta.annotation.Nullable final CountryCode value) {
        this.backingStore.set("country", value);
    }
    /**
     * Sets the createdAt property value. Creation timestamp
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("createdAt", value);
    }
    /**
     * Sets the customFields property value. Typed custom field values keyed by the field&apos;s machine key
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final JsonObject value) {
        this.backingStore.set("customFields", value);
    }
    /**
     * Sets the email property value. Email address  an alias key. May be null for anonymous contacts.
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final EmailAddress value) {
        this.backingStore.set("email", value);
    }
    /**
     * Sets the emailVerified property value. Whether the email address is known to be the person&apos;s. It says nothing about consent
     * @param value Value to set for the emailVerified property.
     */
    public void setEmailVerified(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("emailVerified", value);
    }
    /**
     * Sets the firstName property value. First name
     * @param value Value to set for the firstName property.
     */
    public void setFirstName(@jakarta.annotation.Nullable final ContactName value) {
        this.backingStore.set("firstName", value);
    }
    /**
     * Sets the firstSource property value. What brought the contact first: its earliest visit seen or ad lead, a direct visit included. Nullwhen unknown: no visit or lead was seen, as of an imported contact or one that refused tracking, which is not `direct`
     * @param value Value to set for the firstSource property.
     */
    public void setFirstSource(@jakarta.annotation.Nullable final ContactSource value) {
        this.backingStore.set("firstSource", value);
    }
    /**
     * Sets the id property value. Unique identifier
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("id", value);
    }
    /**
     * Sets the lastName property value. Last name
     * @param value Value to set for the lastName property.
     */
    public void setLastName(@jakarta.annotation.Nullable final ContactName value) {
        this.backingStore.set("lastName", value);
    }
    /**
     * Sets the lastSource property value. What brought the contact last: its latest visit or ad lead that was not direct, and a direct one onlywhen there is no other. Null when unknown. A change of the sources alone does not move `updatedAt` or `revision`
     * @param value Value to set for the lastSource property.
     */
    public void setLastSource(@jakarta.annotation.Nullable final ContactSource value) {
        this.backingStore.set("lastSource", value);
    }
    /**
     * Sets the locale property value. BCP 47 language tag of the language the contact reads in
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final LocaleTag value) {
        this.backingStore.set("locale", value);
    }
    /**
     * Sets the phone property value. Phone number in E.164 (`+14155550100`)  an alias key. May be null.
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final CreatedContactPhone value) {
        this.backingStore.set("phone", value);
    }
    /**
     * Sets the revision property value. The revision of the state this answer shows (ADR 0119, 0222), which is also the answer&apos;s `ETag`: an update names it in `If-Match`. Every write of the contact moves it: an update, an Identify or import that changes it, a tag applied or removed
     * @param value Value to set for the revision property.
     */
    public void setRevision(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("revision", value);
    }
    /**
     * Sets the subjectId property value. The customer&apos;s own user id  an alias key. May be null.
     * @param value Value to set for the subjectId property.
     */
    public void setSubjectId(@jakarta.annotation.Nullable final CreatedContactSubjectId value) {
        this.backingStore.set("subjectId", value);
    }
    /**
     * Sets the suggestedEmail property value. The address the contact likely meant, set with the `email_typo` warning; null otherwise
     * @param value Value to set for the suggestedEmail property.
     */
    public void setSuggestedEmail(@jakarta.annotation.Nullable final EmailAddress value) {
        this.backingStore.set("suggestedEmail", value);
    }
    /**
     * Sets the timeZone property value. IANA time zone identifier
     * @param value Value to set for the timeZone property.
     */
    public void setTimeZone(@jakarta.annotation.Nullable final TimeZoneName value) {
        this.backingStore.set("timeZone", value);
    }
    /**
     * Sets the updatedAt property value. Last update timestamp
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("updatedAt", value);
    }
    /**
     * Sets the warnings property value. The warnings that hold for the contact&apos;s email address; empty when none does
     * @param value Value to set for the warnings property.
     */
    public void setWarnings(@jakarta.annotation.Nullable final java.util.List<ContactCreateWarning> value) {
        this.backingStore.set("warnings", value);
    }
    /**
     * Composed type wrapper for classes {@link CreatedContactBirthdayMember1}, {@link LocalDate}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CreatedContactBirthday implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link CreatedContactBirthday} and sets the default values.
         */
        public CreatedContactBirthday() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CreatedContactBirthday}
         */
        @jakarta.annotation.Nonnull
        public static CreatedContactBirthday createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CreatedContactBirthday result = new CreatedContactBirthday();
            if (parseNode.getLocalDateValue() != null) {
                result.setDateOnly(parseNode.getLocalDateValue());
            } else {
                result.setCreatedContactBirthdayMember1(new CreatedContactBirthdayMember1());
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
         * Gets the CreatedContact_birthdayMember1 property value. Composed type representation for type {@link CreatedContactBirthdayMember1}
         * @return a {@link CreatedContactBirthdayMember1}
         */
        @jakarta.annotation.Nullable
        public CreatedContactBirthdayMember1 getCreatedContactBirthdayMember1() {
            return this.backingStore.get("createdContactBirthdayMember1");
        }
        /**
         * Gets the DateOnly property value. Composed type representation for type {@link LocalDate}
         * @return a {@link LocalDate}
         */
        @jakarta.annotation.Nullable
        public LocalDate getDateOnly() {
            return this.backingStore.get("dateOnly");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCreatedContactBirthdayMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCreatedContactBirthdayMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDateOnly() != null) {
                writer.writeLocalDateValue(null, this.getDateOnly());
            } else {
                writer.writeObjectValue(null, this.getCreatedContactBirthdayMember1());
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
         * Sets the CreatedContact_birthdayMember1 property value. Composed type representation for type {@link CreatedContactBirthdayMember1}
         * @param value Value to set for the CreatedContact_birthdayMember1 property.
         */
        public void setCreatedContactBirthdayMember1(@jakarta.annotation.Nullable final CreatedContactBirthdayMember1 value) {
            this.backingStore.set("createdContactBirthdayMember1", value);
        }
        /**
         * Sets the DateOnly property value. Composed type representation for type {@link LocalDate}
         * @param value Value to set for the DateOnly property.
         */
        public void setDateOnly(@jakarta.annotation.Nullable final LocalDate value) {
            this.backingStore.set("dateOnly", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link CreatedContactPhoneMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CreatedContactPhone implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link CreatedContactPhone} and sets the default values.
         */
        public CreatedContactPhone() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CreatedContactPhone}
         */
        @jakarta.annotation.Nonnull
        public static CreatedContactPhone createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CreatedContactPhone result = new CreatedContactPhone();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCreatedContactPhoneMember1(new CreatedContactPhoneMember1());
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
         * Gets the CreatedContact_phoneMember1 property value. Composed type representation for type {@link CreatedContactPhoneMember1}
         * @return a {@link CreatedContactPhoneMember1}
         */
        @jakarta.annotation.Nullable
        public CreatedContactPhoneMember1 getCreatedContactPhoneMember1() {
            return this.backingStore.get("createdContactPhoneMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCreatedContactPhoneMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCreatedContactPhoneMember1());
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
                writer.writeObjectValue(null, this.getCreatedContactPhoneMember1());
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
         * Sets the CreatedContact_phoneMember1 property value. Composed type representation for type {@link CreatedContactPhoneMember1}
         * @param value Value to set for the CreatedContact_phoneMember1 property.
         */
        public void setCreatedContactPhoneMember1(@jakarta.annotation.Nullable final CreatedContactPhoneMember1 value) {
            this.backingStore.set("createdContactPhoneMember1", value);
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.backingStore.set("string", value);
        }
    }
    /**
     * Composed type wrapper for classes {@link CreatedContactSubjectIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CreatedContactSubjectId implements BackedModel, ComposedTypeWrapper, Parsable {
        /**
         * Stores model information.
         */
        @jakarta.annotation.Nonnull
        protected BackingStore backingStore;
        /**
         * Instantiates a new {@link CreatedContactSubjectId} and sets the default values.
         */
        public CreatedContactSubjectId() {
            this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        }
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CreatedContactSubjectId}
         */
        @jakarta.annotation.Nonnull
        public static CreatedContactSubjectId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CreatedContactSubjectId result = new CreatedContactSubjectId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCreatedContactSubjectIdMember1(new CreatedContactSubjectIdMember1());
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
         * Gets the CreatedContact_subjectIdMember1 property value. Composed type representation for type {@link CreatedContactSubjectIdMember1}
         * @return a {@link CreatedContactSubjectIdMember1}
         */
        @jakarta.annotation.Nullable
        public CreatedContactSubjectIdMember1 getCreatedContactSubjectIdMember1() {
            return this.backingStore.get("createdContactSubjectIdMember1");
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCreatedContactSubjectIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCreatedContactSubjectIdMember1());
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
                writer.writeObjectValue(null, this.getCreatedContactSubjectIdMember1());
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
         * Sets the CreatedContact_subjectIdMember1 property value. Composed type representation for type {@link CreatedContactSubjectIdMember1}
         * @param value Value to set for the CreatedContact_subjectIdMember1 property.
         */
        public void setCreatedContactSubjectIdMember1(@jakarta.annotation.Nullable final CreatedContactSubjectIdMember1 value) {
            this.backingStore.set("createdContactSubjectIdMember1", value);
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
