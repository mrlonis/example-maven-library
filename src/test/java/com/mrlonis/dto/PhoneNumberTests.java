package com.mrlonis.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.mrlonis.dto.base.AuditableEntityTests;
import com.mrlonis.enums.PhoneNumberType;
import com.mrlonis.test.BaseXmlTests;

public class PhoneNumberTests extends BaseXmlTests<PhoneNumber> {
    private static final String VALUE = "+1-202-555-0147";
    private static final PhoneNumberType TYPE = PhoneNumberType.MOBILE;

    public String getExpectedBaseXml() {
        return "<version>" + AuditableEntityTests.VERSION + "</version><createdBy>"
                + AuditableEntityTests.CREATED_BY + "</createdBy><createdDate>" + AuditableEntityTests.CREATED_DATE
                + "</createdDate><lastModifiedBy>" + AuditableEntityTests.LAST_MODIFIED_BY
                + "</lastModifiedBy><lastModifiedDate>" + AuditableEntityTests.LAST_MODIFIED_DATE
                + "</lastModifiedDate><value>" + VALUE + "</value><type>" + TYPE + "</type>";
    }

    @Override
    public String getExpectedXml() {
        return "<PhoneNumber>" + getExpectedBaseXml() + "</PhoneNumber>";
    }

    @Override
    public String getExpectedJson() {
        return "{\"version\":" + AuditableEntityTests.VERSION + ",\"createdBy\":\"" + AuditableEntityTests.CREATED_BY
                + "\",\"createdDate\":\"" + AuditableEntityTests.CREATED_DATE
                + "\",\"lastModifiedBy\":\"" + AuditableEntityTests.LAST_MODIFIED_BY + "\",\"lastModifiedDate\":\""
                + AuditableEntityTests.LAST_MODIFIED_DATE + "\",\"value\":\"" + VALUE + "\",\"type\":\"" + TYPE + "\"}";
    }

    @Override
    public PhoneNumber createObject() {
        return PhoneNumber.builder()
                .version(AuditableEntityTests.VERSION)
                .createdBy(AuditableEntityTests.CREATED_BY)
                .createdDate(AuditableEntityTests.CREATED_DATE)
                .lastModifiedBy(AuditableEntityTests.LAST_MODIFIED_BY)
                .lastModifiedDate(AuditableEntityTests.LAST_MODIFIED_DATE)
                .value(VALUE)
                .type(TYPE)
                .build();
    }

    @Override
    public void assertObject(PhoneNumber object) {
        assertNotNull(object);
        assertEquals(AuditableEntityTests.VERSION, object.getVersion());
        assertEquals(AuditableEntityTests.CREATED_BY, object.getCreatedBy());
        assertEquals(AuditableEntityTests.CREATED_DATE, object.getCreatedDate());
        assertEquals(AuditableEntityTests.LAST_MODIFIED_BY, object.getLastModifiedBy());
        assertEquals(AuditableEntityTests.LAST_MODIFIED_DATE, object.getLastModifiedDate());
        assertEquals(VALUE, object.getValue());
        assertEquals(TYPE, object.getType());
    }

    @Override
    public Class<PhoneNumber> getObjectClass() {
        return PhoneNumber.class;
    }
}
