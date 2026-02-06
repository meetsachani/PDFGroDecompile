package com.bytedance.sdk.component.pglcrypt;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import org.json.JSONException;
import org.json.JSONObject;

public class PglCryptUtils {
    public static final int BASE64_FAILED = 504;
    public static final int COMPRESS_FAILED = 503;
    public static final int CRYPT_OK = 0;
    public static final int CYPHER_VERSION = 4;
    public static final int DECRYPT_FAILED = 506;
    public static final int ENCRYPT_FAILED = 505;
    public static final int INPUT_INVALID = 502;
    private static volatile PglCryptUtils Is = null;
    public static final String KEY_CYPHER = "cypher";
    public static final String KEY_MESSAGE = "message";
    public static final int LOAD_SO_FAILED = 501;
    public static final int UNKNOWN_ERR = 507;
    private static volatile boolean vDE = true;

    private PglCryptUtils() {
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: byte[]} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v1, types: [java.io.OutputStream] */
    /* JADX WARNING: type inference failed for: r1v5 */
    /* JADX WARNING: type inference failed for: r1v8 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x004d A[SYNTHETIC, Splitter:B:28:0x004d] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0052 A[Catch:{ Exception -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x005c A[SYNTHETIC, Splitter:B:33:0x005c] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0064 A[Catch:{ Exception -> 0x0060 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static byte[] Is(java.lang.String r5) {
        /*
            java.lang.String r0 = "ARMOR"
            r1 = 0
            if (r5 == 0) goto L_0x0073
            int r2 = r5.length()
            if (r2 != 0) goto L_0x000d
            goto L_0x0073
        L_0x000d:
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch:{ Exception -> 0x0041, all -> 0x003e }
            r2.<init>()     // Catch:{ Exception -> 0x0041, all -> 0x003e }
            java.util.zip.GZIPOutputStream r3 = new java.util.zip.GZIPOutputStream     // Catch:{ Exception -> 0x003b, all -> 0x0039 }
            r3.<init>(r2)     // Catch:{ Exception -> 0x003b, all -> 0x0039 }
            java.lang.String r4 = "utf-8"
            byte[] r5 = r5.getBytes(r4)     // Catch:{ Exception -> 0x0037 }
            r3.write(r5)     // Catch:{ Exception -> 0x0037 }
            r3.close()     // Catch:{ Exception -> 0x002b }
            byte[] r1 = r2.toByteArray()     // Catch:{ Exception -> 0x002b }
            r2.close()     // Catch:{ Exception -> 0x002b }
            goto L_0x0059
        L_0x002b:
            r5 = move-exception
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r0, r5)
            goto L_0x0059
        L_0x0034:
            r5 = move-exception
            r1 = r3
            goto L_0x005a
        L_0x0037:
            r5 = move-exception
            goto L_0x0044
        L_0x0039:
            r5 = move-exception
            goto L_0x005a
        L_0x003b:
            r5 = move-exception
            r3 = r1
            goto L_0x0044
        L_0x003e:
            r5 = move-exception
            r2 = r1
            goto L_0x005a
        L_0x0041:
            r5 = move-exception
            r2 = r1
            r3 = r2
        L_0x0044:
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0034 }
            android.util.Log.e(r0, r5)     // Catch:{ all -> 0x0034 }
            if (r3 == 0) goto L_0x0050
            r3.close()     // Catch:{ Exception -> 0x002b }
        L_0x0050:
            if (r2 == 0) goto L_0x0059
            byte[] r1 = r2.toByteArray()     // Catch:{ Exception -> 0x002b }
            r2.close()     // Catch:{ Exception -> 0x002b }
        L_0x0059:
            return r1
        L_0x005a:
            if (r1 == 0) goto L_0x0062
            r1.close()     // Catch:{ Exception -> 0x0060 }
            goto L_0x0062
        L_0x0060:
            r1 = move-exception
            goto L_0x006b
        L_0x0062:
            if (r2 == 0) goto L_0x0072
            r2.toByteArray()     // Catch:{ Exception -> 0x0060 }
            r2.close()     // Catch:{ Exception -> 0x0060 }
            goto L_0x0072
        L_0x006b:
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r0, r1)
        L_0x0072:
            throw r5
        L_0x0073:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.pglcrypt.PglCryptUtils.Is(java.lang.String):byte[]");
    }

    public static native byte[] bc(int i, byte[] bArr);

    public static PglCryptUtils getInstance() {
        if (Is == null) {
            synchronized (PglCryptUtils.class) {
                try {
                    if (Is == null) {
                        System.loadLibrary("pglarmor");
                        Is = new PglCryptUtils();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public Pair<Integer, String> cypher4Decrypt(String str) {
        byte[] bArr;
        if (!vDE) {
            return new Pair<>(501, (Object) null);
        }
        if (str == null || str.length() == 0) {
            return new Pair<>(502, (Object) null);
        }
        byte[] decode = Base64.decode(str, 0);
        if (decode == null || decode.length == 0) {
            return new Pair<>(Integer.valueOf(BASE64_FAILED), (Object) null);
        }
        try {
            bArr = bc(1011, decode);
        } catch (Throwable th) {
            Log.e("ARMOR", th.toString());
            bArr = null;
        }
        if (bArr == null || bArr.length == 0) {
            return new Pair<>(506, (Object) null);
        }
        String Is2 = Is(bArr);
        return TextUtils.isEmpty(Is2) ? new Pair<>(Integer.valueOf(COMPRESS_FAILED), (Object) null) : new Pair<>(0, Is2);
    }

    public Pair<Integer, JSONObject> cypher4Encrypt(JSONObject jSONObject) throws JSONException {
        Pair<Integer, String> cypher4EncryptWithNoWrapBase64 = cypher4EncryptWithNoWrapBase64(jSONObject.toString());
        if (cypher4EncryptWithNoWrapBase64 == null) {
            return new Pair<>(Integer.valueOf(UNKNOWN_ERR), (Object) null);
        }
        if (((Integer) cypher4EncryptWithNoWrapBase64.first).intValue() != 0) {
            return new Pair<>(cypher4EncryptWithNoWrapBase64.first, (Object) null);
        }
        JSONObject jSONObject2 = new JSONObject();
        String str = (String) cypher4EncryptWithNoWrapBase64.second;
        if (TextUtils.isEmpty(str)) {
            return new Pair<>(Integer.valueOf(BASE64_FAILED), (Object) null);
        }
        jSONObject2.put("message", str);
        jSONObject2.put("cypher", 4);
        return new Pair<>(0, jSONObject2);
    }

    public Pair<Integer, String> cypher4EncryptWithNoWrapBase64(String str) {
        if (!vDE) {
            return new Pair<>(501, (Object) null);
        }
        if (TextUtils.isEmpty(str)) {
            return new Pair<>(502, (Object) null);
        }
        byte[] Is2 = Is(str);
        if (Is2 == null || Is2.length == 0) {
            return new Pair<>(Integer.valueOf(COMPRESS_FAILED), (Object) null);
        }
        Pair<Integer, byte[]> cypher4Encrypt = cypher4Encrypt(Is2);
        if (cypher4Encrypt == null) {
            return new Pair<>(Integer.valueOf(UNKNOWN_ERR), (Object) null);
        }
        if (((Integer) cypher4Encrypt.first).intValue() != 0) {
            return new Pair<>(cypher4Encrypt.first, (Object) null);
        }
        String encodeToString = Base64.encodeToString((byte[]) cypher4Encrypt.second, 2);
        return TextUtils.isEmpty(encodeToString) ? new Pair<>(Integer.valueOf(BASE64_FAILED), (Object) null) : new Pair<>(0, encodeToString);
    }

    public Pair<Integer, byte[]> cypher4Encrypt(byte[] bArr) {
        byte[] bArr2;
        if (!vDE) {
            return new Pair<>(501, (Object) null);
        }
        if (bArr == null || bArr.length == 0) {
            return new Pair<>(502, (Object) null);
        }
        try {
            bArr2 = bc(1010, bArr);
        } catch (Throwable th) {
            Log.e("ARMOR", th.toString());
            bArr2 = null;
        }
        if (bArr2 == null || bArr2.length == 0) {
            return new Pair<>(505, (Object) null);
        }
        return new Pair<>(0, bArr2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0065 A[SYNTHETIC, Splitter:B:34:0x0065] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x006d A[Catch:{ Exception -> 0x0069 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x007c A[SYNTHETIC, Splitter:B:43:0x007c] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0084 A[Catch:{ Exception -> 0x0080 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String Is(byte[] r8) {
        /*
            java.lang.String r0 = "ARMOR"
            r1 = 0
            if (r8 == 0) goto L_0x0090
            int r2 = r8.length
            if (r2 != 0) goto L_0x000a
            goto L_0x0090
        L_0x000a:
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ Exception -> 0x0058, all -> 0x0053 }
            r2.<init>(r8)     // Catch:{ Exception -> 0x0058, all -> 0x0053 }
            java.io.ByteArrayOutputStream r8 = new java.io.ByteArrayOutputStream     // Catch:{ Exception -> 0x0058, all -> 0x0053 }
            r8.<init>()     // Catch:{ Exception -> 0x0058, all -> 0x0053 }
            java.util.zip.GZIPInputStream r3 = new java.util.zip.GZIPInputStream     // Catch:{ Exception -> 0x004f }
            r3.<init>(r2)     // Catch:{ Exception -> 0x004f }
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]     // Catch:{ Exception -> 0x002c, all -> 0x0029 }
        L_0x001d:
            int r5 = r3.read(r4)     // Catch:{ Exception -> 0x002c, all -> 0x0029 }
            r6 = -1
            if (r5 == r6) goto L_0x0032
            r6 = 0
            r8.write(r4, r6, r5)     // Catch:{ Exception -> 0x002c, all -> 0x0029 }
            goto L_0x001d
        L_0x0029:
            r1 = move-exception
            goto L_0x007a
        L_0x002c:
            r2 = move-exception
            r7 = r2
            r2 = r1
            r1 = r3
            r3 = r7
            goto L_0x005c
        L_0x0032:
            java.lang.String r4 = "utf-8"
            java.lang.String r1 = r8.toString(r4)     // Catch:{ Exception -> 0x002c, all -> 0x0029 }
            r2.close()     // Catch:{ Exception -> 0x002c, all -> 0x0029 }
            r3.close()     // Catch:{ Exception -> 0x0042 }
            r8.close()     // Catch:{ Exception -> 0x0042 }
            goto L_0x0079
        L_0x0042:
            r8 = move-exception
            java.lang.String r8 = r8.toString()
            android.util.Log.e(r0, r8)
            goto L_0x0079
        L_0x004b:
            r2 = move-exception
            r3 = r1
            r1 = r2
            goto L_0x007a
        L_0x004f:
            r2 = move-exception
            r3 = r2
            r2 = r1
            goto L_0x005c
        L_0x0053:
            r8 = move-exception
            r3 = r1
            r1 = r8
            r8 = r3
            goto L_0x007a
        L_0x0058:
            r2 = move-exception
            r8 = r1
            r3 = r2
            r2 = r8
        L_0x005c:
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x004b }
            android.util.Log.e(r0, r3)     // Catch:{ all -> 0x004b }
            if (r1 == 0) goto L_0x006b
            r1.close()     // Catch:{ Exception -> 0x0069 }
            goto L_0x006b
        L_0x0069:
            r8 = move-exception
            goto L_0x0071
        L_0x006b:
            if (r8 == 0) goto L_0x0078
            r8.close()     // Catch:{ Exception -> 0x0069 }
            goto L_0x0078
        L_0x0071:
            java.lang.String r8 = r8.toString()
            android.util.Log.e(r0, r8)
        L_0x0078:
            r1 = r2
        L_0x0079:
            return r1
        L_0x007a:
            if (r3 == 0) goto L_0x0082
            r3.close()     // Catch:{ Exception -> 0x0080 }
            goto L_0x0082
        L_0x0080:
            r8 = move-exception
            goto L_0x0088
        L_0x0082:
            if (r8 == 0) goto L_0x008f
            r8.close()     // Catch:{ Exception -> 0x0080 }
            goto L_0x008f
        L_0x0088:
            java.lang.String r8 = r8.toString()
            android.util.Log.e(r0, r8)
        L_0x008f:
            throw r1
        L_0x0090:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.pglcrypt.PglCryptUtils.Is(byte[]):java.lang.String");
    }
}
