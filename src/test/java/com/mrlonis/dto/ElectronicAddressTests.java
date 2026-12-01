package com.mrlonis.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mrlonis.dto.base.AuditableEntityTests;
import com.mrlonis.enums.ElectronicAddressType;
import com.mrlonis.test.BaseXmlTests;
import java.util.UUID;
import org.junit.jupiter.api.Test;

public class ElectronicAddressTests extends BaseXmlTests<ElectronicAddress> {
    private static final UUID ID = UUID.randomUUID();
    private static final String VALUE = "john.doe@example.com";
    private static final ElectronicAddressType TYPE = ElectronicAddressType.EMAIL;

    public String getExpectedBaseXml() {
        return "<id>" + ID + "</id><version>" + AuditableEntityTests.VERSION + "</version><createdBy>"
                + AuditableEntityTests.CREATED_BY + "</createdBy><createdDate>" + AuditableEntityTests.CREATED_DATE
                + "</createdDate><lastModifiedBy>" + AuditableEntityTests.LAST_MODIFIED_BY
                + "</lastModifiedBy><lastModifiedDate>" + AuditableEntityTests.LAST_MODIFIED_DATE
                + "</lastModifiedDate><value>" + VALUE + "</value><type>" + TYPE + "</type>"
                + "<primary>true</primary><verified>true</verified>";
    }

    @Override
    public String getExpectedXml() {
        return "<ElectronicAddress>" + getExpectedBaseXml() + "</ElectronicAddress>";
    }

    @Override
    public String getExpectedJson() {
        return "{\"id\":\"" + ID + "\",\"version\":" + AuditableEntityTests.VERSION + ",\"createdBy\":\""
                + AuditableEntityTests.CREATED_BY
                + "\",\"createdDate\":\"" + AuditableEntityTests.CREATED_DATE
                + "\",\"lastModifiedBy\":\"" + AuditableEntityTests.LAST_MODIFIED_BY + "\",\"lastModifiedDate\":\""
                + AuditableEntityTests.LAST_MODIFIED_DATE + "\",\"value\":\"" + VALUE + "\",\"type\":\"" + TYPE
                + "\",\"primary\":true,\"verified\":true}";
    }

    @Override
    public ElectronicAddress createObject() {
        return ElectronicAddress.builder()
                .id(ID)
                .version(AuditableEntityTests.VERSION)
                .createdBy(AuditableEntityTests.CREATED_BY)
                .createdDate(AuditableEntityTests.CREATED_DATE)
                .lastModifiedBy(AuditableEntityTests.LAST_MODIFIED_BY)
                .lastModifiedDate(AuditableEntityTests.LAST_MODIFIED_DATE)
                .value(VALUE)
                .type(TYPE)
                .primary(true)
                .verified(true)
                .build();
    }

    @Override
    public void assertObject(ElectronicAddress object) {
        assertNotNull(object);
        assertEquals(ID, object.getId());
        assertEquals(AuditableEntityTests.VERSION, object.getVersion());
        assertEquals(AuditableEntityTests.CREATED_BY, object.getCreatedBy());
        assertEquals(AuditableEntityTests.CREATED_DATE, object.getCreatedDate());
        assertEquals(AuditableEntityTests.LAST_MODIFIED_BY, object.getLastModifiedBy());
        assertEquals(AuditableEntityTests.LAST_MODIFIED_DATE, object.getLastModifiedDate());
        assertEquals(VALUE, object.getValue());
        assertEquals(TYPE, object.getType());
        assertTrue(object.isPrimary());
        assertTrue(object.isVerified());
    }

    @Test
    void defaultsUnspecifiedContactFlagsToFalse() throws Exception {
        ElectronicAddress defaults = ElectronicAddress.builder().build();
        assertFalse(defaults.isPrimary());
        assertFalse(defaults.isVerified());

        ElectronicAddress primary = OBJECT_MAPPER.readValue("{\"primary\":true}", ElectronicAddress.class);
        assertTrue(primary.isPrimary());
        assertFalse(primary.isVerified());

        ElectronicAddress verified = XML_MAPPER.readValue(
                "<ElectronicAddress><verified>true</verified></ElectronicAddress>", ElectronicAddress.class);
        assertFalse(verified.isPrimary());
        assertTrue(verified.isVerified());
    }

    @Override
    public Class<ElectronicAddress> getObjectClass() {
        return ElectronicAddress.class;
    }
}
