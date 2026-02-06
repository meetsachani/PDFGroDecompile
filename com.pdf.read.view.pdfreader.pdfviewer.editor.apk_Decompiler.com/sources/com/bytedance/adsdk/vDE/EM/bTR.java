package com.bytedance.adsdk.vDE.EM;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class bTR {
    private final eV Is;

    public bTR(eV eVVar) {
        this.Is = eVVar;
    }

    private File vDE(String str) throws FileNotFoundException {
        File file = new File(Is(), Is(str, Eq.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(Is(), Is(str, Eq.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.util.Pair<com.bytedance.adsdk.vDE.EM.Eq, java.io.InputStream> Is(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            java.io.File r4 = r3.vDE(r4)     // Catch:{ FileNotFoundException -> 0x0027 }
            if (r4 != 0) goto L_0x0008
            return r0
        L_0x0008:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch:{  }
            r1.<init>(r4)     // Catch:{  }
            java.lang.String r0 = r4.getAbsolutePath()
            java.lang.String r2 = ".zip"
            boolean r0 = r0.endsWith(r2)
            if (r0 == 0) goto L_0x001c
            com.bytedance.adsdk.vDE.EM.Eq r0 = com.bytedance.adsdk.vDE.EM.Eq.ZIP
            goto L_0x001e
        L_0x001c:
            com.bytedance.adsdk.vDE.EM.Eq r0 = com.bytedance.adsdk.vDE.EM.Eq.JSON
        L_0x001e:
            r4.getAbsolutePath()
            android.util.Pair r4 = new android.util.Pair
            r4.<init>(r0, r1)
            return r4
        L_0x0027:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.EM.bTR.Is(java.lang.String):android.util.Pair");
    }

    public File Is(String str, InputStream inputStream, Eq eq) throws IOException {
        FileOutputStream fileOutputStream;
        File file = new File(Is(), Is(str, eq, true));
        try {
            fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    inputStream.close();
                    return file;
                }
            }
        } catch (Throwable th) {
            inputStream.close();
            throw th;
        }
    }

    public void Is(String str, Eq eq) {
        File file = new File(Is(), Is(str, eq, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean renameTo = file.renameTo(file2);
        file2.toString();
        if (!renameTo) {
            file.getAbsolutePath();
            file2.getAbsolutePath();
        }
    }

    private File Is() {
        File Is2 = this.Is.Is();
        if (Is2.isFile()) {
            Is2.delete();
        }
        if (!Is2.exists()) {
            Is2.mkdirs();
        }
        return Is2;
    }

    private static String Is(String str, Eq eq, boolean z) {
        StringBuilder sb = new StringBuilder("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z ? eq.Is() : eq.Eq);
        return sb.toString();
    }
}
