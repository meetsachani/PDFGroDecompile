package oOOO0O0O.oO00ooOO;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO00ooOO.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C7548eyd3OXAZgV {
    private static final String LOG_TAG = "LocaleUtil";
    private static final List<String> NEW_ISO_CODES = Arrays.asList(new String[]{"he", "yi", "id"});

    public static Locale HISPj7KHQ7(String str) {
        Locale locale;
        Locale locale2;
        Class<Locale> cls = Locale.class;
        Class<String> cls2 = String.class;
        String str2 = LOG_TAG;
        C7543eyd3OXAZgV.Wja3o2vx62(str2, "Assuming Locale.getDefault()", new Object[0]);
        Locale locale3 = Locale.getDefault();
        if (!C7545DxDJysLV5r.HISPj7KHQ7(str)) {
            return locale3;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, "-");
        int countTokens = stringTokenizer.countTokens();
        int i = 2;
        if (countTokens == 1 || countTokens == 2) {
            if (countTokens != 1) {
                i = 5;
            }
            if (i != str.length()) {
                C7543eyd3OXAZgV.Wja3o2vx62(str2, "number of tokens is correct but the length of the locale string does not match the expected length", new Object[0]);
                return locale3;
            }
            String nextToken = stringTokenizer.nextToken();
            String upperCase = (stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : "").toUpperCase(Locale.US);
            if (NEW_ISO_CODES.contains(nextToken)) {
                C7543eyd3OXAZgV.Wja3o2vx62(str2, "New ISO-6390-Alpha3 locale detected trying to create new locale per reflection", new Object[0]);
                Locale locale4 = null;
                try {
                    Method declaredMethod = cls.getDeclaredMethod("createConstant", new Class[]{cls2, cls2});
                    declaredMethod.setAccessible(true);
                    locale2 = (Locale) declaredMethod.invoke((Object) null, new Object[]{nextToken, upperCase});
                } catch (Exception e) {
                    C7543eyd3OXAZgV.eyd3OXAZgV(LOG_TAG, "Unable to create ISO-6390-Alpha3 per reflection", e, new Object[0]);
                    locale2 = null;
                }
                if (locale2 == null) {
                    try {
                        Constructor<Locale> declaredConstructor = cls.getDeclaredConstructor(new Class[]{Boolean.TYPE, cls2, cls2});
                        declaredConstructor.setAccessible(true);
                        locale4 = declaredConstructor.newInstance(new Object[]{Boolean.TRUE, nextToken, upperCase});
                    } catch (Exception e2) {
                        C7543eyd3OXAZgV.eyd3OXAZgV(LOG_TAG, "Unable to create ISO-6390-Alpha3 per reflection", e2, new Object[0]);
                    }
                    locale2 = locale4;
                }
                if (locale2 != null) {
                    return locale2;
                }
                locale = new Locale(nextToken, upperCase);
            } else {
                locale = new Locale(nextToken, upperCase);
            }
            return locale;
        }
        C7543eyd3OXAZgV.OyIbF7L6XB(str2, "Unexpected number of tokens, must be at least one and at most two", new Object[0]);
        return locale3;
    }

    public static String Wja3o2vx62(Locale locale) {
        if (locale == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(locale.getLanguage());
        if (C7545DxDJysLV5r.HISPj7KHQ7(locale.getCountry())) {
            sb.append("-");
            sb.append(locale.getCountry().toLowerCase(Locale.US));
        }
        return sb.toString();
    }
}
