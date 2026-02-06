package io.ktor.http;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.dc;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8194OooOooO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOOoO.C8297HISPj7KHQ7;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public abstract class HISPj7KHQ7 {
    @NotNull
    private static final Set<Character> ATTRIBUTE_CHARACTERS = C8194OooOooO.OooooOo(URL_ALPHABET_CHARS, C8179OooO0oO.o00000O0(new Character[]{'!', '#', '$', '&', '+', '-', '.', '^', '_', '`', '|', '~'}));
    @NotNull
    private static final Set<Character> HEX_ALPHABET = OooOO0.o000OoO(OooOO0.o0000OOo(new C8297HISPj7KHQ7('0', '9'), OooOO0.o0000Oo(new C8297HISPj7KHQ7('a', 'f'), new C8297HISPj7KHQ7('A', 'F'))));
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    @NotNull
    public static final List<Byte> SPECIAL_SYMBOLS;
    /* access modifiers changed from: private */
    @NotNull
    public static final Set<Byte> URL_ALPHABET;
    @NotNull
    private static final Set<Character> URL_ALPHABET_CHARS = OooOO0.o000OoO(OooOO0.o0000OOo(new C8297HISPj7KHQ7('0', '9'), OooOO0.o0000Oo(new C8297HISPj7KHQ7('a', 'z'), new C8297HISPj7KHQ7('A', 'Z'))));
    /* access modifiers changed from: private */
    @NotNull
    public static final List<Byte> URL_PROTOCOL_PART;
    @NotNull
    private static final Set<Character> VALID_PATH_PART = C8179OooO0oO.o00000O0(new Character[]{':', '@', '!', '$', '&', '\'', '(', ')', '*', '+', ',', ';', Character.valueOf(dc.T), '-', '.', '_', '~'});

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oOOoO.HISPj7KHQ7, oOOO0O0O.oO0oOOoO.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r3v0, types: [oOOO0O0O.oO0oOOoO.HISPj7KHQ7, oOOO0O0O.oO0oOOoO.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r0v5, types: [oOOO0O0O.oO0oOOoO.HISPj7KHQ7, oOOO0O0O.oO0oOOoO.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r2v1, types: [oOOO0O0O.oO0oOOoO.HISPj7KHQ7, oOOO0O0O.oO0oOOoO.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r0v9, types: [oOOO0O0O.oO0oOOoO.HISPj7KHQ7, oOOO0O0O.oO0oOOoO.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oO0oOOoO.HISPj7KHQ7, oOOO0O0O.oO0oOOoO.eyd3OXAZgV] */
    static {
        ArrayList o0000OOo = OooOO0.o0000OOo(new C8297HISPj7KHQ7('0', '9'), OooOO0.o0000Oo(new C8297HISPj7KHQ7('a', 'z'), new C8297HISPj7KHQ7('A', 'Z')));
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(o0000OOo, 10));
        Iterator it2 = o0000OOo.iterator();
        while (it2.hasNext()) {
            arrayList.add(Byte.valueOf((byte) ((Character) it2.next()).charValue()));
        }
        URL_ALPHABET = OooOO0.o000OoO(arrayList);
        Iterable<Character> o00000O0 = C8179OooO0oO.o00000O0(new Character[]{':', '/', '?', '#', '[', ']', '@', '!', '$', '&', '\'', '(', ')', '*', ',', ';', Character.valueOf(dc.T), '-', '.', '_', '~', '+'});
        ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000O0, 10));
        for (Character charValue : o00000O0) {
            arrayList2.add(Byte.valueOf((byte) charValue.charValue()));
        }
        URL_PROTOCOL_PART = arrayList2;
        Iterable<Character> o00Ooo = OooOO0O.o00Ooo('-', '.', '_', '~');
        ArrayList arrayList3 = new ArrayList(C8181OooOO0o.o0ooOO0(o00Ooo, 10));
        for (Character charValue2 : o00Ooo) {
            arrayList3.add(Byte.valueOf((byte) charValue2.charValue()));
        }
        SPECIAL_SYMBOLS = arrayList3;
    }

    public static final int BsUTWEAMAI(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        if ('a' > c || c >= 'g') {
            return -1;
        }
        return c - 'W';
    }

    public static final String DxDJysLV5r(byte b2) {
        int i = (b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4;
        byte b3 = b2 & 15;
        return new String(new char[]{'%', (char) ((i < 0 || i >= 10) ? ((char) (i + 65)) - 10 : i + 48), (char) ((b3 < 0 || b3 >= 10) ? ((char) (b3 + 65)) - 10 : b3 + 48)});
    }

    public static final String OooO00o(String str) {
        int i;
        C8255OooO0o0.OooOOO0(str, "<this>");
        StringBuilder sb = new StringBuilder();
        Charset charset = eyd3OXAZgV.HISPj7KHQ7;
        int i2 = 0;
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            if (URL_ALPHABET_CHARS.contains(Character.valueOf(charAt)) || VALID_PATH_PART.contains(Character.valueOf(charAt))) {
                sb.append(charAt);
                i2++;
            } else {
                if (charAt == '%' && (i = i2 + 2) < str.length()) {
                    Set<Character> set = HEX_ALPHABET;
                    int i3 = i2 + 1;
                    if (set.contains(Character.valueOf(str.charAt(i3))) && set.contains(Character.valueOf(str.charAt(i)))) {
                        sb.append(charAt);
                        sb.append(str.charAt(i3));
                        sb.append(str.charAt(i));
                        i2 += 3;
                    }
                }
                int i4 = (55296 > charAt || charAt >= 57344) ? 1 : 2;
                CharsetEncoder newEncoder = charset.newEncoder();
                C8255OooO0o0.OooOO0o(newEncoder, "charset.newEncoder()");
                int i5 = i4 + i2;
                OooO0O0(C8258OooOO0.OooOOO(newEncoder, str, i2, i5), new CodecsKt$encodeURLPath$1$1(sb));
                i2 = i5;
            }
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0030  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void OooO0O0(oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI r4, kotlin.jvm.functions.Function1 r5) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            r0 = 1
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r1 = r4.o00ooo(r0)
            if (r1 != 0) goto L_0x000d
            goto L_0x002b
        L_0x000d:
            int r2 = r1.OooO0O0()     // Catch:{ all -> 0x0023 }
            int r3 = r1.OyIbF7L6XB()     // Catch:{ all -> 0x0023 }
            if (r2 <= r3) goto L_0x0025
            byte r2 = r1.OooO0OO()     // Catch:{ all -> 0x0023 }
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)     // Catch:{ all -> 0x0023 }
            r5.invoke(r2)     // Catch:{ all -> 0x0023 }
            goto L_0x000d
        L_0x0023:
            r5 = move-exception
            goto L_0x002e
        L_0x0025:
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r1 = oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.eyd3OXAZgV(r4, r1)     // Catch:{ all -> 0x002c }
            if (r1 != 0) goto L_0x000d
        L_0x002b:
            return
        L_0x002c:
            r5 = move-exception
            r0 = 0
        L_0x002e:
            if (r0 == 0) goto L_0x0033
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.HISPj7KHQ7(r4, r1)
        L_0x0033:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.HISPj7KHQ7.OooO0O0(oOOO0O0O.oO0O0ooO.BsUTWEAMAI, kotlin.jvm.functions.Function1):void");
    }

    public static final String OyIbF7L6XB(String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        StringBuilder sb = new StringBuilder();
        CharsetEncoder newEncoder = eyd3OXAZgV.HISPj7KHQ7.newEncoder();
        C8255OooO0o0.OooOO0o(newEncoder, "UTF_8.newEncoder()");
        OooO0O0(C8258OooOO0.OooOOO(newEncoder, str, 0, str.length()), new CodecsKt$encodeURLParameter$1$1(sb, z));
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public static final String R7N8DF4OVS(String str, int i, int i2, boolean z, Charset charset) {
        String str2 = str;
        int i3 = i;
        int i4 = i2;
        int i5 = i3;
        while (i5 < i4) {
            char charAt = str.charAt(i5);
            if (charAt == '%' || (z && charAt == '+')) {
                int i6 = i4 - i3;
                if (i6 > 255) {
                    i6 /= 3;
                }
                StringBuilder sb = new StringBuilder(i6);
                if (i5 > i3) {
                    sb.append(str, i3, i5);
                }
                byte[] bArr = null;
                while (i5 < i4) {
                    char charAt2 = str.charAt(i5);
                    if (z && charAt2 == '+') {
                        sb.append(' ');
                    } else if (charAt2 == '%') {
                        if (bArr == null) {
                            bArr = new byte[((i4 - i5) / 3)];
                        }
                        int i7 = 0;
                        while (i5 < i4 && str.charAt(i5) == '%') {
                            int i8 = i5 + 2;
                            if (i8 < i4) {
                                int i9 = i5 + 1;
                                int BsUTWEAMAI = BsUTWEAMAI(str.charAt(i9));
                                int BsUTWEAMAI2 = BsUTWEAMAI(str.charAt(i8));
                                if (BsUTWEAMAI == -1 || BsUTWEAMAI2 == -1) {
                                    throw new URLDecodeException("Wrong HEX escape: %" + str.charAt(i9) + str.charAt(i8) + ", in " + str + ", at " + i5);
                                }
                                bArr[i7] = (byte) ((BsUTWEAMAI * 16) + BsUTWEAMAI2);
                                i5 += 3;
                                i7++;
                            } else {
                                throw new URLDecodeException("Incomplete trailing HEX escape: " + str.subSequence(i5, str.length()).toString() + ", in " + str + " at " + i5);
                            }
                        }
                        sb.append(new String(bArr, 0, i7, charset));
                    } else {
                        Charset charset2 = charset;
                        sb.append(charAt2);
                    }
                    i5++;
                }
                String sb2 = sb.toString();
                C8255OooO0o0.OooOO0o(sb2, "sb.toString()");
                return sb2;
            }
            i5++;
        }
        if (i3 == 0 && i4 == str.length()) {
            return str2;
        }
        String substring = str.substring(i, i2);
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static String SJowARcXwM(String str, int i, int i2, boolean z, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        Charset charset = eyd3OXAZgV.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(str, "<this>");
        C8255OooO0o0.OooOOO0(charset, dc.M);
        return R7N8DF4OVS(str, i, i2, z, charset);
    }

    public static String cWbN6pumKk(String str) {
        int length = str.length();
        Charset charset = eyd3OXAZgV.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(str, "<this>");
        C8255OooO0o0.OooOOO0(charset, dc.M);
        return R7N8DF4OVS(str, 0, length, false, charset);
    }
}
