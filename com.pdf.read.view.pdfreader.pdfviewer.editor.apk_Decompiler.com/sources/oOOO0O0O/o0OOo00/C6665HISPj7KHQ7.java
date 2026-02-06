package oOOO0O0O.o0ooO00;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import oOOO0O0O.o000ooo0.OooOOO0;

/* renamed from: oOOO0O0O.o0ooO00.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C6665HISPj7KHQ7 {
    private static final String BASE_PATH = "com/itextpdf/text/l10n/error/";
    private static HashMap<String, String> currentLanguage;
    private static HashMap<String, String> defaultLanguage;

    static {
        defaultLanguage = new HashMap<>();
        try {
            defaultLanguage = eyd3OXAZgV();
        } catch (Exception unused) {
        }
        if (defaultLanguage == null) {
            defaultLanguage = new HashMap<>();
        }
    }

    public static HashMap DxDJysLV5r(InputStream inputStream) {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, C.UTF8_NAME);
        HashMap hashMap = new HashMap();
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return hashMap;
            }
            int indexOf = readLine.indexOf(61);
            if (indexOf >= 0) {
                String trim = readLine.substring(0, indexOf).trim();
                if (!trim.startsWith("#")) {
                    hashMap.put(trim, readLine.substring(indexOf + 1));
                }
            }
        }
    }

    public static String HISPj7KHQ7(int i, String str) {
        return Wja3o2vx62(str, String.valueOf(i), null, null, null);
    }

    public static String Wja3o2vx62(String str, Object... objArr) {
        String str2;
        HashMap<String, String> hashMap = currentLanguage;
        if ((hashMap == null || (str2 = hashMap.get(str)) == null) && (str2 = defaultLanguage.get(str)) == null) {
            str2 = "No message found for ".concat(str);
        }
        int i = 1;
        for (Object obj : objArr) {
            if (obj != null) {
                str2 = str2.replace(OooOOO0.SJowARcXwM("{", i, "}"), obj.toString());
            }
            i++;
        }
        return str2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0037 A[SYNTHETIC, Splitter:B:19:0x0037] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.HashMap eyd3OXAZgV() {
        /*
            java.lang.String r0 = "en"
            java.lang.Class<oOOO0O0O.o0ooO00.HISPj7KHQ7> r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.class
            java.lang.String r2 = "com/itextpdf/text/l10n/error/"
            java.lang.String r3 = ".lng"
            r4 = 0
            java.lang.String r0 = r0.concat(r3)     // Catch:{ all -> 0x0034 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0034 }
            r3.<init>(r2)     // Catch:{ all -> 0x0034 }
            r3.append(r0)     // Catch:{ all -> 0x0034 }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x0034 }
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch:{ all -> 0x0034 }
            java.io.InputStream r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.o00oO0O(r1, r0)     // Catch:{ all -> 0x0034 }
            if (r0 == 0) goto L_0x002e
            java.util.HashMap r1 = DxDJysLV5r(r0)     // Catch:{ all -> 0x002b }
            r0.close()     // Catch:{ Exception -> 0x002a }
        L_0x002a:
            return r1
        L_0x002b:
            r1 = move-exception
            r4 = r0
            goto L_0x0035
        L_0x002e:
            if (r0 == 0) goto L_0x0033
            r0.close()     // Catch:{ Exception -> 0x0033 }
        L_0x0033:
            return r4
        L_0x0034:
            r1 = move-exception
        L_0x0035:
            if (r4 == 0) goto L_0x003a
            r4.close()     // Catch:{ Exception -> 0x003a }
        L_0x003a:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.eyd3OXAZgV():java.util.HashMap");
    }
}
