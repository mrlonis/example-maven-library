package com.mrlonis.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.mrlonis.dto.base.AuditableEntity;
import com.mrlonis.jackson.LocaleConverters;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Locale;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@Jacksonized
@JsonRootName("User")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonPropertyOrder({
    "id",
    "version",
    "createdBy",
    "createdDate",
    "lastModifiedBy",
    "lastModifiedDate",
    "firstName",
    "lastName",
    "displayName",
    "username",
    "active",
    "locale",
    "timeZone",
    "birthDate",
    "addresses",
    "electronicAddresses",
    "phoneNumbers"
})
public class User extends AuditableEntity {
    @JsonProperty("firstName")
    private String firstName;

    @JsonProperty("lastName")
    private String lastName;

    @JsonProperty("displayName")
    private String displayName;

    @JsonProperty("username")
    private String username;

    @JsonProperty("active")
    @JsonSetter(nulls = Nulls.SKIP)
    @Builder.Default
    private boolean active = true;

    @JsonProperty("locale")
    @JsonSerialize(converter = LocaleConverters.ToLanguageTag.class)
    @JsonDeserialize(converter = LocaleConverters.FromLanguageTag.class)
    private Locale locale;

    @JsonProperty("timeZone")
    private ZoneId timeZone;

    @JsonProperty("birthDate")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private LocalDate birthDate;

    @JacksonXmlElementWrapper(localName = "addresses")
    @JacksonXmlProperty(localName = "address")
    @JsonProperty("addresses")
    private List<Address> addresses;

    @JacksonXmlElementWrapper(localName = "electronicAddresses")
    @JacksonXmlProperty(localName = "electronicAddress")
    @JsonProperty("electronicAddresses")
    private List<ElectronicAddress> electronicAddresses;

    @JacksonXmlElementWrapper(localName = "phoneNumbers")
    @JacksonXmlProperty(localName = "phoneNumber")
    @JsonProperty("phoneNumbers")
    private List<PhoneNumber> phoneNumbers;
}
