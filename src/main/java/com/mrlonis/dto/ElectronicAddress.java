package com.mrlonis.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.mrlonis.dto.base.AuditableEntity;
import com.mrlonis.enums.ElectronicAddressType;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@Jacksonized
@JsonRootName("ElectronicAddress")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonPropertyOrder({
    "id",
    "version",
    "createdBy",
    "createdDate",
    "lastModifiedBy",
    "lastModifiedDate",
    "value",
    "type",
    "primary",
    "verified"
})
public class ElectronicAddress extends AuditableEntity {
    @JsonProperty("value")
    private String value;

    @JsonProperty("type")
    private ElectronicAddressType type;

    @JsonProperty("primary")
    @JsonSetter(nulls = Nulls.SKIP)
    private boolean primary;

    @JsonProperty("verified")
    @JsonSetter(nulls = Nulls.SKIP)
    @Builder.Default
    private boolean verified = false;
}
