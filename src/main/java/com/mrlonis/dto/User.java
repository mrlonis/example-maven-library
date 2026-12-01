package com.mrlonis.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.mrlonis.dto.base.AuditableEntity;
import java.util.List;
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
    "version",
    "createdBy",
    "createdDate",
    "lastModifiedBy",
    "lastModifiedDate",
    "firstName",
    "lastName",
    "addresses",
    "electronicAddresses",
    "phoneNumbers"
})
public class User extends AuditableEntity {
    @JsonProperty("firstName")
    private String firstName;

    @JsonProperty("lastName")
    private String lastName;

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
