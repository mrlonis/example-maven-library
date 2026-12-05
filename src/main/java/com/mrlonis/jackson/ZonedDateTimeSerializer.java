package com.mrlonis.jackson;

import java.time.ZonedDateTime;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;

public final class ZonedDateTimeSerializer extends ValueSerializer<ZonedDateTime> {
    @Override
    public void serialize(ZonedDateTime value, JsonGenerator generator, SerializationContext context) {
        generator.writeString(value.toString());
    }
}
