package com.dropbox.core;

import java.util.regex.Pattern;
import oOOO0O0O.o0oOo0O0.C4829R7N8DF4OVS;

public abstract class HISPj7KHQ7 {
    public static final String HISPj7KHQ7;

    static {
        try {
            String HISPj7KHQ72 = HISPj7KHQ7();
            if (Pattern.compile("[0-9]+(?:\\.[0-9]+)*(?:-[-_A-Za-z0-9]+)?").matcher(HISPj7KHQ72).matches()) {
                HISPj7KHQ7 = HISPj7KHQ72;
                return;
            }
            throw new l$a("Text doesn't follow expected pattern: " + C4829R7N8DF4OVS.HISPj7KHQ7(HISPj7KHQ72));
        } catch (l$a e) {
            throw new RuntimeException("Error loading version from resource \"sdk-version.txt\": " + e.getMessage());
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:16|17|20|21|22|23|24|25) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:24:0x0053 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String HISPj7KHQ7() {
        /*
            java.lang.String r0 = "Found more than one line.  Second line: "
            java.lang.Class<com.dropbox.core.HISPj7KHQ7> r1 = com.dropbox.core.HISPj7KHQ7.class
            java.lang.String r2 = "/com/dropbox/core/sdk-version.txt"
            java.io.InputStream r1 = r1.getResourceAsStream(r2)     // Catch:{ IOException -> 0x0054 }
            if (r1 == 0) goto L_0x0056
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ all -> 0x0044 }
            int r3 = oOOO0O0O.o0oOo0O0.C4827DxDJysLV5r.HISPj7KHQ7     // Catch:{ all -> 0x0044 }
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch:{ all -> 0x0044 }
            java.nio.charset.Charset r4 = oOOO0O0O.o0oOo0O0.C4829R7N8DF4OVS.HISPj7KHQ7     // Catch:{ all -> 0x0044 }
            java.nio.charset.CharsetDecoder r4 = r4.newDecoder()     // Catch:{ all -> 0x0044 }
            r3.<init>(r1, r4)     // Catch:{ all -> 0x0044 }
            r2.<init>(r3)     // Catch:{ all -> 0x0044 }
            java.lang.String r3 = r2.readLine()     // Catch:{ all -> 0x0044 }
            if (r3 == 0) goto L_0x0046
            java.lang.String r2 = r2.readLine()     // Catch:{ all -> 0x0044 }
            if (r2 != 0) goto L_0x002e
            r1.close()     // Catch:{ IOException -> 0x002d }
        L_0x002d:
            return r3
        L_0x002e:
            com.dropbox.core.l$a r3 = new com.dropbox.core.l$a     // Catch:{ all -> 0x0044 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0044 }
            r4.<init>(r0)     // Catch:{ all -> 0x0044 }
            java.lang.String r0 = oOOO0O0O.o0oOo0O0.C4829R7N8DF4OVS.HISPj7KHQ7(r2)     // Catch:{ all -> 0x0044 }
            r4.append(r0)     // Catch:{ all -> 0x0044 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x0044 }
            r3.<init>(r0)     // Catch:{ all -> 0x0044 }
            throw r3     // Catch:{ all -> 0x0044 }
        L_0x0044:
            r0 = move-exception
            goto L_0x004e
        L_0x0046:
            com.dropbox.core.l$a r0 = new com.dropbox.core.l$a     // Catch:{ all -> 0x0044 }
            java.lang.String r2 = "No lines."
            r0.<init>(r2)     // Catch:{ all -> 0x0044 }
            throw r0     // Catch:{ all -> 0x0044 }
        L_0x004e:
            int r2 = oOOO0O0O.o0oOo0O0.C4827DxDJysLV5r.HISPj7KHQ7     // Catch:{ IOException -> 0x0054 }
            r1.close()     // Catch:{ IOException -> 0x0053 }
        L_0x0053:
            throw r0     // Catch:{ IOException -> 0x0054 }
        L_0x0054:
            r0 = move-exception
            goto L_0x005e
        L_0x0056:
            com.dropbox.core.l$a r0 = new com.dropbox.core.l$a     // Catch:{ IOException -> 0x0054 }
            java.lang.String r1 = "Not found."
            r0.<init>(r1)     // Catch:{ IOException -> 0x0054 }
            throw r0     // Catch:{ IOException -> 0x0054 }
        L_0x005e:
            com.dropbox.core.l$a r1 = new com.dropbox.core.l$a
            java.lang.String r0 = r0.getMessage()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dropbox.core.HISPj7KHQ7.HISPj7KHQ7():java.lang.String");
    }
}
