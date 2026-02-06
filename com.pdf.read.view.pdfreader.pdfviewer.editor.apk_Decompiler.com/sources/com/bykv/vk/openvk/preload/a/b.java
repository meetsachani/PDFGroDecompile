package com.bykv.vk.openvk.preload.a;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.lang.reflect.Field;
import java.util.Locale;

public enum b implements c {
    ;

    static {
        a = new b("IDENTITY") {
            public final String a(Field field) {
                return field.getName();
            }
        };
        f3981b = new b("UPPER_CAMEL_CASE") {
            public final String a(Field field) {
                return b.a(field.getName());
            }
        };
        c = new b("UPPER_CAMEL_CASE_WITH_SPACES") {
            public final String a(Field field) {
                return b.a(b.a(field.getName(), MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR));
            }
        };
        d = new b("LOWER_CASE_WITH_UNDERSCORES") {
            public final String a(Field field) {
                return b.a(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        };
        e = new b("LOWER_CASE_WITH_DASHES") {
            public final String a(Field field) {
                return b.a(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        };
        f = new b("LOWER_CASE_WITH_DOTS") {
            public final String a(Field field) {
                return b.a(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        };
    }

    public static String a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public static String a(String str) {
        int length = str.length() - 1;
        int i = 0;
        while (!Character.isLetter(str.charAt(i)) && i < length) {
            i++;
        }
        char charAt = str.charAt(i);
        if (Character.isUpperCase(charAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(charAt);
        if (i == 0) {
            return upperCase + str.substring(1);
        }
        return str.substring(0, i) + upperCase + str.substring(i + 1);
    }
}
