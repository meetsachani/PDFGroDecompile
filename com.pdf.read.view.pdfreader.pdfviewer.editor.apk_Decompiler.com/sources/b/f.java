package b;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.d9;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oo000.C3240HISPj7KHQ7;
import oOOO0O0O.o00oo000.OooO0o;

public class f implements Serializable, Comparable<f> {
    static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b  reason: collision with root package name */
    public static final f f3150b = a(new byte[0]);
    final byte[] c;
    transient int d;
    transient String e;

    public f(byte[] bArr) {
        this.c = bArr;
    }

    public byte a(int i) {
        return this.c[i];
    }

    /* renamed from: b */
    public int compareTo(f fVar) {
        int h = h();
        int h2 = fVar.h();
        int min = Math.min(h, h2);
        for (int i = 0; i < min; i++) {
            byte a2 = a(i) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            byte a3 = fVar.a(i) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (a2 != a3) {
                return a2 < a3 ? -1 : 1;
            }
        }
        if (h == h2) {
            return 0;
        }
        return h < h2 ? -1 : 1;
    }

    public f c() {
        return d(SameMD5.TAG);
    }

    public f d() {
        return d("SHA-1");
    }

    public f e() {
        return d("SHA-256");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            int h = fVar.h();
            byte[] bArr = this.c;
            if (h == bArr.length && fVar.a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        byte[] bArr = this.c;
        char[] cArr = new char[(bArr.length * 2)];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            char[] cArr2 = a;
            cArr[i] = (char) ((char) ((char) ((char) cArr2[(b2 >> 4) & 15])));
            i += 2;
            cArr[i2] = (char) ((char) ((char) ((char) cArr2[b2 & 15])));
        }
        return new String(cArr);
    }

    public f g() {
        int i = 0;
        while (true) {
            byte[] bArr = this.c;
            if (i >= bArr.length) {
                return this;
            }
            byte b2 = bArr[i];
            if (b2 < 65 || b2 > 90) {
                i++;
            } else {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) ((byte) ((byte) ((byte) ((byte) (b2 + 32)))));
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b3 = bArr2[i2];
                    if (b3 >= 65 && b3 <= 90) {
                        bArr2[i2] = (byte) ((byte) ((byte) ((byte) ((byte) (b3 + 32)))));
                    }
                }
                return new f(bArr2);
            }
        }
    }

    public int h() {
        return this.c.length;
    }

    public int hashCode() {
        int i = this.d;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.c);
        this.d = hashCode;
        return hashCode;
    }

    public byte[] i() {
        return (byte[]) this.c.clone();
    }

    public byte[] j() {
        return this.c;
    }

    public String toString() {
        StringBuilder sb;
        StringBuilder sb2;
        if (this.c.length == 0) {
            return "[size=0]";
        }
        String a2 = a();
        int a3 = a(a2, 64);
        if (a3 == -1) {
            if (this.c.length <= 64) {
                sb2 = C2371HISPj7KHQ7.OooOO0O("[hex=");
                sb2.append(f());
                sb2.append(d9.i.e);
            } else {
                sb2 = C2371HISPj7KHQ7.OooOO0O("[size=");
                sb2.append(this.c.length);
                sb2.append(" hex=");
                sb2.append(a(0, 64).f());
                sb2.append("…]");
            }
            return sb2.toString();
        }
        String replace = a2.substring(0, a3).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (a3 < a2.length()) {
            sb = C2371HISPj7KHQ7.OooOO0O("[size=");
            OooOOO0.OooOOo0(sb, this.c.length, " text=", replace, "…]");
        } else {
            sb = new StringBuilder();
            sb.append("[text=");
            sb.append(replace);
            sb.append(d9.i.e);
        }
        return sb.toString();
    }

    private static int a(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        char c3 = 'a';
        if (c2 < 'a' || c2 > 'f') {
            c3 = 'A';
            if (c2 < 'A' || c2 > 'F') {
                throw new IllegalArgumentException("Unexpected hex digit: " + c2);
            }
        }
        return (c2 - c3) + 10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0078, code lost:
        r6 = null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static b.f b(java.lang.String r15) {
        /*
            if (r15 == 0) goto L_0x00ef
            int r0 = r15.length()
        L_0x0006:
            r1 = 9
            r2 = 32
            r3 = 13
            r4 = 10
            if (r0 <= 0) goto L_0x0026
            int r5 = r0 + -1
            char r5 = r15.charAt(r5)
            r6 = 61
            if (r5 == r6) goto L_0x0023
            if (r5 == r4) goto L_0x0023
            if (r5 == r3) goto L_0x0023
            if (r5 == r2) goto L_0x0023
            if (r5 == r1) goto L_0x0023
            goto L_0x0026
        L_0x0023:
            int r0 = r0 + -1
            goto L_0x0006
        L_0x0026:
            long r5 = (long) r0
            r7 = 6
            long r5 = r5 * r7
            r7 = 8
            long r5 = r5 / r7
            int r5 = (int) r5
            byte[] r6 = new byte[r5]
            r7 = 0
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
        L_0x0035:
            r12 = 0
            if (r8 >= r0) goto L_0x00ac
            char r13 = r15.charAt(r8)
            r14 = 65
            if (r13 < r14) goto L_0x0047
            r14 = 90
            if (r13 > r14) goto L_0x0047
            int r13 = r13 + -65
            goto L_0x0080
        L_0x0047:
            r14 = 97
            if (r13 < r14) goto L_0x0052
            r14 = 122(0x7a, float:1.71E-43)
            if (r13 > r14) goto L_0x0052
            int r13 = r13 + -71
            goto L_0x0080
        L_0x0052:
            r14 = 48
            if (r13 < r14) goto L_0x005d
            r14 = 57
            if (r13 > r14) goto L_0x005d
            int r13 = r13 + 4
            goto L_0x0080
        L_0x005d:
            r14 = 43
            if (r13 == r14) goto L_0x007e
            r14 = 45
            if (r13 != r14) goto L_0x0066
            goto L_0x007e
        L_0x0066:
            r14 = 47
            if (r13 == r14) goto L_0x007b
            r14 = 95
            if (r13 != r14) goto L_0x006f
            goto L_0x007b
        L_0x006f:
            if (r13 == r4) goto L_0x00a9
            if (r13 == r3) goto L_0x00a9
            if (r13 == r2) goto L_0x00a9
            if (r13 != r1) goto L_0x0078
            goto L_0x00a9
        L_0x0078:
            r6 = r12
            goto L_0x00e7
        L_0x007b:
            r13 = 63
            goto L_0x0080
        L_0x007e:
            r13 = 62
        L_0x0080:
            byte r12 = (byte) r13
            int r11 = r11 << 6
            r11 = r11 | r12
            int r9 = r9 + 1
            int r12 = r9 % 4
            if (r12 != 0) goto L_0x00a9
            int r12 = r10 + 1
            int r13 = r11 >> 16
            byte r13 = (byte) r13
            byte r13 = (byte) r13
            byte r13 = (byte) r13
            byte r13 = (byte) r13
            byte r13 = (byte) r13
            r6[r10] = r13
            int r13 = r10 + 2
            int r14 = r11 >> 8
            byte r14 = (byte) r14
            byte r14 = (byte) r14
            byte r14 = (byte) r14
            byte r14 = (byte) r14
            byte r14 = (byte) r14
            r6[r12] = r14
            byte r12 = (byte) r11
            byte r12 = (byte) r12
            byte r12 = (byte) r12
            byte r12 = (byte) r12
            byte r12 = (byte) r12
            r6[r13] = r12
            int r10 = r10 + 3
        L_0x00a9:
            int r8 = r8 + 1
            goto L_0x0035
        L_0x00ac:
            int r9 = r9 % 4
            r15 = 1
            if (r9 != r15) goto L_0x00b2
            goto L_0x0078
        L_0x00b2:
            r15 = 2
            if (r9 != r15) goto L_0x00c3
            int r15 = r11 << 12
            int r15 = r15 >> 16
            byte r15 = (byte) r15
            byte r15 = (byte) r15
            byte r15 = (byte) r15
            byte r15 = (byte) r15
            byte r15 = (byte) r15
            r6[r10] = r15
            int r10 = r10 + 1
            goto L_0x00de
        L_0x00c3:
            r15 = 3
            if (r9 != r15) goto L_0x00de
            int r15 = r11 << 6
            int r0 = r10 + 1
            int r1 = r15 >> 16
            byte r1 = (byte) r1
            byte r1 = (byte) r1
            byte r1 = (byte) r1
            byte r1 = (byte) r1
            byte r1 = (byte) r1
            r6[r10] = r1
            int r10 = r10 + 2
            int r15 = r15 >> 8
            byte r15 = (byte) r15
            byte r15 = (byte) r15
            byte r15 = (byte) r15
            byte r15 = (byte) r15
            byte r15 = (byte) r15
            r6[r0] = r15
        L_0x00de:
            if (r10 != r5) goto L_0x00e1
            goto L_0x00e7
        L_0x00e1:
            byte[] r15 = new byte[r10]
            java.lang.System.arraycopy(r6, r7, r15, r7, r10)
            r6 = r15
        L_0x00e7:
            if (r6 == 0) goto L_0x00ee
            b.f r12 = new b.f
            r12.<init>(r6)
        L_0x00ee:
            return r12
        L_0x00ef:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "base64 == null"
            r15.<init>(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: b.f.b(java.lang.String):b.f");
    }

    public static f c(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        } else if (str.length() % 2 == 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((byte) ((byte) ((byte) ((byte) ((a(str.charAt(i2)) << 4) + a(str.charAt(i2 + 1)))))));
            }
            return a(bArr);
        } else {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str));
        }
    }

    private f d(String str) {
        try {
            return a(MessageDigest.getInstance(str).digest(this.c));
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    public static int a(String str, int i) {
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            if (i3 == i) {
                return i2;
            }
            int codePointAt = str.codePointAt(i2);
            if ((Character.isISOControl(codePointAt) && codePointAt != 10 && codePointAt != 13) || codePointAt == 65533) {
                return -1;
            }
            i3++;
            i2 += Character.charCount(codePointAt);
        }
        return str.length();
    }

    public f a(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.c;
            if (i2 <= bArr.length) {
                int i3 = i2 - i;
                if (i3 < 0) {
                    throw new IllegalArgumentException("endIndex < beginIndex");
                } else if (i == 0 && i2 == bArr.length) {
                    return this;
                } else {
                    byte[] bArr2 = new byte[i3];
                    System.arraycopy(bArr, i, bArr2, 0, i3);
                    return new f(bArr2);
                }
            } else {
                throw new IllegalArgumentException("endIndex > length(" + this.c.length + ")");
            }
        } else {
            throw new IllegalArgumentException("beginIndex < 0");
        }
    }

    public String b() {
        return C3240HISPj7KHQ7.HISPj7KHQ7(this.c);
    }

    public static f a(String str) {
        if (str != null) {
            f fVar = new f(str.getBytes(OooO0o.HISPj7KHQ7));
            fVar.e = str;
            return fVar;
        }
        throw new IllegalArgumentException("s == null");
    }

    public static f a(String str, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        } else if (charset != null) {
            return new f(str.getBytes(charset));
        } else {
            throw new IllegalArgumentException("charset == null");
        }
    }

    public static f a(byte... bArr) {
        if (bArr != null) {
            return new f((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public String a() {
        String str = this.e;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.c, OooO0o.HISPj7KHQ7);
        this.e = str2;
        return str2;
    }

    public void a(HISPj7KHQ7 hISPj7KHQ7) {
        byte[] bArr = this.c;
        hISPj7KHQ7.OyIbF7L6XB(bArr, 0, bArr.length);
    }

    public boolean a(int i, f fVar, int i2, int i3) {
        return fVar.a(i2, this.c, i, i3);
    }

    public boolean a(int i, byte[] bArr, int i2, int i3) {
        if (i >= 0) {
            byte[] bArr2 = this.c;
            if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
                Charset charset = OooO0o.HISPj7KHQ7;
                int i4 = 0;
                while (i4 < i3) {
                    if (bArr2[i4 + i] == bArr[i4 + i2]) {
                        i4++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean a(f fVar) {
        return a(0, fVar, 0, fVar.h());
    }
}
