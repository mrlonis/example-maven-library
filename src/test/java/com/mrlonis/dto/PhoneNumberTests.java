package com.mrlonis.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mrlonis.dto.base.AuditableEntityTests;
import com.mrlonis.enums.PhoneNumberType;
import com.mrlonis.test.BaseXmlTests;
import java.util.UUID;
import org.junit.jupiter.api.Test;

public class PhoneNumberTests extends BaseXmlTests<PhoneNumber> {
    private static final UUID ID = UUID.randomUUID();
    private static final String VALUE = "+1-202-555-0147";
    private static final PhoneNumberType TYPE = PhoneNumberType.MOBILE;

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
        return "<PhoneNumber>" + getExpectedBaseXml() + "</PhoneNumber>";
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
    public PhoneNumber createObject() {
        return PhoneNumber.builder()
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
    public void assertObject(PhoneNumber object) {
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
        PhoneNumber defaults = PhoneNumber.builder().build();
        assertFalse(defaults.isPrimary());
        assertFalse(defaults.isVerified());

        PhoneNumber primary = OBJECT_MAPPER.readValue("{\"primary\":true}", PhoneNumber.class);
        assertTrue(primary.isPrimary());
        assertFalse(primary.isVerified());

        PhoneNumber verified =
                XML_MAPPER.readValue("<PhoneNumber><verified>true</verified></PhoneNumber>", PhoneNumber.class);
        assertFalse(verified.isPrimary());
        assertTrue(verified.isVerified());
    }

    @Override
    public Class<PhoneNumber> getObjectClass() {
        return PhoneNumber.class;
    }
}
