package com.mrlonis.jackson;

import java.util.Locale;
import tools.jackson.databind.util.StdConverter;

public final class LocaleConverters {
    private LocaleConverters() {}

    public static final class ToLanguageTag extends StdConverter<Locale, String> {
        @Override
        public String convert(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    public static final class FromLanguageTag extends StdConverter<String, Locale> {
        @Override
        public Locale convert(String tag) {
            return new Locale.Builder().setLanguageTag(tag).build();
        }
    }
}
