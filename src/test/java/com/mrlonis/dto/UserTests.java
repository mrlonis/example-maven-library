package com.mrlonis.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.mrlonis.dto.base.AuditableEntityTests;
import com.mrlonis.test.BaseXmlTests;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.Locale;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class UserTests extends BaseXmlTests<User> {
    private static final UUID ID = UUID.randomUUID();
    private static final String FIRST_NAME = "John";
    private static final String LAST_NAME = "Doe";
    private static final String DISPLAY_NAME = "Johnny Doe";
    private static final String USERNAME = "jdoe";
    private static final Locale LOCALE = Locale.forLanguageTag("sr-Latn-RS");
    private static final ZoneId TIME_ZONE = ZoneId.of("Europe/Paris");
    private static final LocalDate BIRTH_DATE = LocalDate.of(2000, 2, 29);

    @Override
    public String getExpectedXml() {
        return "<User><id>" + ID + "</id><version>" + AuditableEntityTests.VERSION + "</version><createdBy>"
                + AuditableEntityTests.CREATED_BY
                + "</createdBy><createdDate>" + AuditableEntityTests.CREATED_DATE
                + "</createdDate><lastModifiedBy>" + AuditableEntityTests.LAST_MODIFIED_BY
                + "</lastModifiedBy><lastModifiedDate>" + AuditableEntityTests.LAST_MODIFIED_DATE
                + "</lastModifiedDate><firstName>" + FIRST_NAME + "</firstName><lastName>" + LAST_NAME
                + "</lastName><displayName>" + DISPLAY_NAME + "</displayName><username>" + USERNAME
                + "</username><active>false</active><locale>sr-Latn-RS</locale><timeZone>" + TIME_ZONE
                + "</timeZone><birthDate>" + BIRTH_DATE + "</birthDate><addresses><address>"
                + new AddressTests().getExpectedBaseXml()
                + "</address></addresses><electronicAddresses><electronicAddress>"
                + new ElectronicAddressTests().getExpectedBaseXml()
                + "</electronicAddress></electronicAddresses><phoneNumbers><phoneNumber>"
                + new PhoneNumberTests().getExpectedBaseXml() + "</phoneNumber></phoneNumbers></User>";
    }

    @Override
    public String getExpectedJson() {
        return "{\"id\":\"" + ID + "\",\"version\":" + AuditableEntityTests.VERSION + ",\"createdBy\":\""
                + AuditableEntityTests.CREATED_BY
                + "\",\"createdDate\":\"" + AuditableEntityTests.CREATED_DATE
                + "\",\"lastModifiedBy\":\"" + AuditableEntityTests.LAST_MODIFIED_BY
                + "\",\"lastModifiedDate\":\"" + AuditableEntityTests.LAST_MODIFIED_DATE
                + "\",\"firstName\":\"" + FIRST_NAME + "\",\"lastName\":\"" + LAST_NAME
                + "\",\"displayName\":\"" + DISPLAY_NAME + "\",\"username\":\"" + USERNAME
                + "\",\"active\":false,\"locale\":\"sr-Latn-RS\",\"timeZone\":\"" + TIME_ZONE
                + "\",\"birthDate\":\"" + BIRTH_DATE + "\",\"addresses\":[" + new AddressTests().getExpectedJson()
                + "],\"electronicAddresses\":[" + new ElectronicAddressTests().getExpectedJson()
                + "],\"phoneNumbers\":[" + new PhoneNumberTests().getExpectedJson() + "]}";
    }

    @Override
    public User createObject() {
        return User.builder()
                .id(ID)
                .version(AuditableEntityTests.VERSION)
                .createdBy(AuditableEntityTests.CREATED_BY)
                .createdDate(AuditableEntityTests.CREATED_DATE)
                .lastModifiedBy(AuditableEntityTests.LAST_MODIFIED_BY)
                .lastModifiedDate(AuditableEntityTests.LAST_MODIFIED_DATE)
                .firstName(FIRST_NAME)
                .lastName(LAST_NAME)
                .displayName(DISPLAY_NAME)
                .username(USERNAME)
                .active(false)
                .locale(LOCALE)
                .timeZone(TIME_ZONE)
                .birthDate(BIRTH_DATE)
                .addresses(Collections.singletonList(new AddressTests().createObject()))
                .electronicAddresses(Collections.singletonList(new ElectronicAddressTests().createObject()))
                .phoneNumbers(Collections.singletonList(new PhoneNumberTests().createObject()))
                .build();
    }

    @Override
    public void assertObject(User object) {
        assertNotNull(object);
        assertEquals(ID, object.getId());
        assertEquals(AuditableEntityTests.VERSION, object.getVersion());
        assertEquals(AuditableEntityTests.CREATED_BY, object.getCreatedBy());
        assertEquals(AuditableEntityTests.CREATED_DATE, object.getCreatedDate());
        assertEquals(AuditableEntityTests.LAST_MODIFIED_BY, object.getLastModifiedBy());
        assertEquals(AuditableEntityTests.LAST_MODIFIED_DATE, object.getLastModifiedDate());
        assertEquals(FIRST_NAME, object.getFirstName());
        assertEquals(LAST_NAME, object.getLastName());
        assertEquals(DISPLAY_NAME, object.getDisplayName());
        assertEquals(USERNAME, object.getUsername());
        assertFalse(object.isActive());
        assertEquals(LOCALE, object.getLocale());
        assertEquals(TIME_ZONE, object.getTimeZone());
        assertEquals(BIRTH_DATE, object.getBirthDate());
        assertNotNull(object.getAddresses());
        assertEquals(1, object.getAddresses().size());
        new AddressTests().assertObject(object.getAddresses().get(0));
        assertNotNull(object.getElectronicAddresses());
        assertEquals(1, object.getElectronicAddresses().size());
        new ElectronicAddressTests()
                .assertObject(object.getElectronicAddresses().get(0));
        assertNotNull(object.getPhoneNumbers());
        assertEquals(1, object.getPhoneNumbers().size());
        new PhoneNumberTests().assertObject(object.getPhoneNumbers().get(0));
    }

    @Override
    public Class<User> getObjectClass() {
        return User.class;
    }

    @Test
    void omitsNullPropertiesAndKeepsNonNullValuesInOrder() throws Exception {
        User user = User.builder()
                .createdDate(null)
                .lastModifiedDate(null)
                .lastModifiedBy(AuditableEntityTests.LAST_MODIFIED_BY)
                .firstName("")
                .build();
        assertEquals(
                "{\"version\":1,\"lastModifiedBy\":\"editor\",\"firstName\":\"\",\"active\":true}",
                CUSTOM_OBJECT_MAPPER.writeValueAsString(user));
        assertEquals(
                "<User><version>1</version><lastModifiedBy>editor</lastModifiedBy><firstName></firstName><active>true</active></User>",
                CUSTOM_XML_MAPPER.writeValueAsString(user));
    }

    @Test
    void ignoresUnknownPropertiesAndKeepsDefaults() throws Exception {
        String json = "{\"future\":{\"value\":1},\"firstName\":\"John\"}";
        String xml = "<User><future><value>1</value></future><firstName>John</firstName></User>";
        for (User user : new User[] {
            CUSTOM_OBJECT_MAPPER.readValue(json, User.class), CUSTOM_XML_MAPPER.readValue(xml, User.class)
        }) {
            assertEquals(FIRST_NAME, user.getFirstName());
            assertNull(user.getId());
            assertTrue(user.isActive());
            assertEquals(1, user.getVersion());
            assertNotNull(user.getCreatedDate());
            assertNotNull(user.getLastModifiedDate());
        }
    }

    @Test
    void handlesExplicitNullsForAuditFieldsAndActive() throws Exception {
        String json = "{\"version\":null,\"createdDate\":null,\"lastModifiedDate\":null,\"active\":null}";
        String xml = "<User xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"><version"
                + " xsi:nil=\"true\"/><createdDate xsi:nil=\"true\"/><lastModifiedDate xsi:nil=\"true\"/><active xsi:nil=\"true\"/></User>";
        for (User user : new User[] {
            OBJECT_MAPPER.readValue(json, User.class), XML_MAPPER.readValue(xml, User.class),
            CUSTOM_OBJECT_MAPPER.readValue(json, User.class), CUSTOM_XML_MAPPER.readValue(xml, User.class)
        }) {
            assertEquals(0, user.getVersion());
            assertTrue(user.isActive());
            assertNull(user.getCreatedDate());
            assertNull(user.getLastModifiedDate());
        }
    }

    @ParameterizedTest
    @CsvSource(
            delimiter = '|',
            value = {
                "2026-01-01T01:02Z                         | 2026-01-01T01:02Z",
                "2026-01-01T01:02:03.123456789+05:30       | 2026-01-01T01:02:03.123456789+05:30",
                "2026-01-01T01:02:03-0530                  | 2026-01-01T01:02:03-05:30",
                "Thu, 1 Jan 2026 01:02:03 GMT              | 2026-01-01T01:02:03Z",
                "2026-07-01T01:02:03                       | 2026-07-01T01:02:03-04:00[America/New_York]",
                "2026-01-01 01:02:03.123                   | 2026-01-01T01:02:03.123-05:00[America/New_York]",
                "2026-01-01                                | 2026-01-01T00:00-05:00[America/New_York]"
            })
    void readsTextFormats(String input, String expected) throws Exception {
        String json = "{\"createdDate\":" + OBJECT_MAPPER.writeValueAsString(input) + "}";
        String xml = "<User><lastModifiedDate>" + input + "</lastModifiedDate></User>";
        assertEquals(
                ZonedDateTime.parse(expected),
                OBJECT_MAPPER.readValue(json, User.class).getCreatedDate());
        assertEquals(
                ZonedDateTime.parse(expected),
                XML_MAPPER.readValue(xml, User.class).getLastModifiedDate());
    }

    @Test
    void preservesRegionAndOffsetDuringDaylightSavingOverlap() throws Exception {
        ZonedDateTime later = ZonedDateTime.parse("2026-10-25T02:30:00.123456789+01:00[Europe/Paris]")
                .withLaterOffsetAtOverlap();
        User user = User.builder()
                .createdDate(later.withEarlierOffsetAtOverlap())
                .lastModifiedDate(later)
                .build();
        for (ObjectMapper mapper : new ObjectMapper[] {OBJECT_MAPPER, XML_MAPPER}) {
            User decoded = mapper.readValue(mapper.writeValueAsString(user), User.class);
            assertEquals(user.getCreatedDate(), decoded.getCreatedDate());
            assertEquals(user.getLastModifiedDate(), decoded.getLastModifiedDate());
        }
    }

    @Test
    void readsLegacyEpochTimestamps() throws Exception {
        Instant expected = Instant.ofEpochSecond(-1, 999999999);
        User json = OBJECT_MAPPER.readValue("{\"createdDate\":-0.000000001,\"lastModifiedDate\":2}", User.class);
        User xml = XML_MAPPER.readValue("<User><createdDate>-0.000000001</createdDate></User>", User.class);
        assertEquals(expected, json.getCreatedDate().toInstant());
        assertEquals(expected, xml.getCreatedDate().toInstant());
        assertEquals(Instant.ofEpochSecond(2), json.getLastModifiedDate().toInstant());

        User millis = OBJECT_MAPPER
                .readerFor(User.class)
                .without(DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS)
                .readValue("{\"createdDate\":1234}");
        assertEquals(Instant.ofEpochMilli(1234), millis.getCreatedDate().toInstant());
    }

    @Test
    void rejectsInvalidCalendarDates() {
        assertThrows(
                InvalidFormatException.class,
                () -> OBJECT_MAPPER.readValue("{\"createdDate\":\"2026-02-30T12:00:00Z\"}", User.class));
    }
}
