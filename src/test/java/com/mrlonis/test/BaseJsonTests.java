package com.mrlonis.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.Nulls;
import java.util.TimeZone;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.MapperFeature;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.cfg.MapperBuilder;
import tools.jackson.databind.json.JsonMapper;

public abstract class BaseJsonTests<T> {
    public static final TimeZone TEST_TIME_ZONE = TimeZone.getTimeZone("America/New_York");
    public static final ObjectMapper OBJECT_MAPPER =
            JsonMapper.builder().defaultTimeZone(TEST_TIME_ZONE).build();
    public static final ObjectMapper CUSTOM_OBJECT_MAPPER = buildCustomMapper(JsonMapper.builder());

    // The POJO annotations must preserve the wire format even with these mapper defaults.
    static <M extends ObjectMapper> M buildCustomMapper(MapperBuilder<M, ?> builder) {
        return builder.defaultTimeZone(TEST_TIME_ZONE)
                .propertyNamingStrategy(PropertyNamingStrategies.UPPER_SNAKE_CASE)
                .changeDefaultPropertyInclusion(inclusion ->
                        JsonInclude.Value.construct(JsonInclude.Include.ALWAYS, JsonInclude.Include.ALWAYS))
                .changeDefaultNullHandling(setter -> setter.withValueNulls(Nulls.SKIP))
                .enable(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY)
                .enable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .enable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES)
                .build();
    }

    public abstract String getExpectedJson();

    public abstract T createObject();

    public abstract void assertObject(T object);

    public abstract Class<T> getObjectClass();

    @Test
    void testJsonSerialization() throws Exception {
        T object = createObject();
        String json = OBJECT_MAPPER.writeValueAsString(object);
        String expectedJson = getExpectedJson();
        assertEquals(expectedJson, json);
    }

    @Test
    void testJsonDeserialization() throws Exception {
        String json = getExpectedJson();
        T object = OBJECT_MAPPER.readValue(json, getObjectClass());
        assertObject(object);
    }

    @Test
    void testJsonSerializationWithCustomMapper() throws Exception {
        assertEquals(getExpectedJson(), CUSTOM_OBJECT_MAPPER.writeValueAsString(createObject()));
    }

    @Test
    void testJsonDeserializationWithCustomMapper() throws Exception {
        T object = CUSTOM_OBJECT_MAPPER.readValue(getExpectedJson(), getObjectClass());
        assertObject(object);
    }
}
