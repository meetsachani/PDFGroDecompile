package oOOO0O0O.o0o0O0oO;

import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.pdf417.encoder.Compaction;
import com.inmobi.commons.core.configs.AdConfig;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0o0O0oO.R7N8DF4OVS  reason: case insensitive filesystem */
public abstract class C6250R7N8DF4OVS {
    private static final int BYTE_COMPACTION = 1;
    private static final Charset DEFAULT_ENCODING = StandardCharsets.ISO_8859_1;
    private static final int ECI_CHARSET = 927;
    private static final int ECI_GENERAL_PURPOSE = 926;
    private static final int ECI_USER_DEFINED = 925;
    private static final int LATCH_TO_BYTE = 924;
    private static final int LATCH_TO_BYTE_PADDED = 901;
    private static final int LATCH_TO_NUMERIC = 902;
    private static final int LATCH_TO_TEXT = 900;
    private static final byte[] MIXED;
    private static final int NUMERIC_COMPACTION = 2;
    private static final byte[] PUNCTUATION = new byte[128];
    private static final int SHIFT_TO_BYTE = 913;
    private static final int SUBMODE_ALPHA = 0;
    private static final int SUBMODE_LOWER = 1;
    private static final int SUBMODE_MIXED = 2;
    private static final int SUBMODE_PUNCTUATION = 3;
    private static final int TEXT_COMPACTION = 0;
    private static final byte[] TEXT_MIXED_RAW = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};
    private static final byte[] TEXT_PUNCTUATION_RAW = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};

    static {
        int i = 0;
        byte[] bArr = new byte[128];
        MIXED = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i2 = 0;
        while (true) {
            byte[] bArr2 = TEXT_MIXED_RAW;
            if (i2 >= bArr2.length) {
                break;
            }
            byte b2 = bArr2[i2];
            if (b2 > 0) {
                MIXED[b2] = (byte) i2;
            }
            i2++;
        }
        Arrays.fill(PUNCTUATION, (byte) -1);
        while (true) {
            byte[] bArr3 = TEXT_PUNCTUATION_RAW;
            if (i < bArr3.length) {
                byte b3 = bArr3[i];
                if (b3 > 0) {
                    PUNCTUATION[b3] = (byte) i;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static boolean BsUTWEAMAI(char c) {
        if (c != ' ') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:66:0x00ec A[EDGE_INSN: B:66:0x00ec->B:53:0x00ec ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x000e A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int DxDJysLV5r(java.lang.CharSequence r17, int r18, int r19, java.lang.StringBuilder r20, int r21) {
        /*
            r0 = r17
            r1 = r19
            r2 = r20
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r1)
            r5 = r21
            r6 = 0
        L_0x000e:
            int r7 = r18 + r6
            char r8 = r0.charAt(r7)
            r9 = 2
            r10 = 1
            r11 = -1
            r12 = 26
            r13 = 32
            r14 = 27
            r15 = 28
            r4 = 29
            if (r5 == 0) goto L_0x00b6
            if (r5 == r10) goto L_0x007b
            if (r5 == r9) goto L_0x0038
            byte[] r7 = PUNCTUATION
            byte r7 = r7[r8]
            if (r7 == r11) goto L_0x0033
            char r7 = (char) r7
            r3.append(r7)
            goto L_0x00e8
        L_0x0033:
            r3.append(r4)
        L_0x0036:
            r5 = 0
            goto L_0x000e
        L_0x0038:
            byte[] r12 = MIXED
            byte r12 = r12[r8]
            if (r12 == r11) goto L_0x0044
            char r7 = (char) r12
            r3.append(r7)
            goto L_0x00e8
        L_0x0044:
            boolean r12 = R7N8DF4OVS(r8)
            if (r12 == 0) goto L_0x004e
            r3.append(r15)
            goto L_0x0036
        L_0x004e:
            boolean r12 = BsUTWEAMAI(r8)
            if (r12 == 0) goto L_0x0059
            r3.append(r14)
        L_0x0057:
            r5 = r10
            goto L_0x000e
        L_0x0059:
            int r7 = r7 + 1
            if (r7 >= r1) goto L_0x006e
            char r7 = r0.charAt(r7)
            byte[] r10 = PUNCTUATION
            byte r7 = r10[r7]
            if (r7 == r11) goto L_0x006e
            r4 = 25
            r3.append(r4)
            r5 = 3
            goto L_0x000e
        L_0x006e:
            r3.append(r4)
            byte[] r7 = PUNCTUATION
            byte r7 = r7[r8]
            char r7 = (char) r7
            r3.append(r7)
            goto L_0x00e8
        L_0x007b:
            boolean r7 = BsUTWEAMAI(r8)
            if (r7 == 0) goto L_0x008e
            if (r8 != r13) goto L_0x0087
            r3.append(r12)
            goto L_0x00e8
        L_0x0087:
            int r8 = r8 + -97
            char r7 = (char) r8
            r3.append(r7)
            goto L_0x00e8
        L_0x008e:
            boolean r7 = R7N8DF4OVS(r8)
            if (r7 == 0) goto L_0x009e
            r3.append(r14)
            int r8 = r8 + -65
            char r7 = (char) r8
            r3.append(r7)
            goto L_0x00e8
        L_0x009e:
            byte[] r7 = MIXED
            byte r7 = r7[r8]
            if (r7 == r11) goto L_0x00aa
            r3.append(r15)
        L_0x00a7:
            r5 = r9
            goto L_0x000e
        L_0x00aa:
            r3.append(r4)
            byte[] r7 = PUNCTUATION
            byte r7 = r7[r8]
            char r7 = (char) r7
            r3.append(r7)
            goto L_0x00e8
        L_0x00b6:
            boolean r7 = R7N8DF4OVS(r8)
            if (r7 == 0) goto L_0x00c9
            if (r8 != r13) goto L_0x00c2
            r3.append(r12)
            goto L_0x00e8
        L_0x00c2:
            int r8 = r8 + -65
            char r7 = (char) r8
            r3.append(r7)
            goto L_0x00e8
        L_0x00c9:
            boolean r7 = BsUTWEAMAI(r8)
            if (r7 == 0) goto L_0x00d3
            r3.append(r14)
            goto L_0x0057
        L_0x00d3:
            byte[] r7 = MIXED
            byte r7 = r7[r8]
            if (r7 == r11) goto L_0x00dd
            r3.append(r15)
            goto L_0x00a7
        L_0x00dd:
            r3.append(r4)
            byte[] r7 = PUNCTUATION
            byte r7 = r7[r8]
            char r7 = (char) r7
            r3.append(r7)
        L_0x00e8:
            int r6 = r6 + 1
            if (r6 < r1) goto L_0x000e
            int r0 = r3.length()
            r1 = 0
            r16 = 0
        L_0x00f3:
            if (r1 >= r0) goto L_0x0110
            int r6 = r1 % 2
            if (r6 == 0) goto L_0x0108
            int r16 = r16 * 30
            char r6 = r3.charAt(r1)
            int r6 = r6 + r16
            char r6 = (char) r6
            r2.append(r6)
        L_0x0105:
            r16 = r6
            goto L_0x010d
        L_0x0108:
            char r6 = r3.charAt(r1)
            goto L_0x0105
        L_0x010d:
            int r1 = r1 + 1
            goto L_0x00f3
        L_0x0110:
            int r0 = r0 % r9
            if (r0 == 0) goto L_0x011b
            int r16 = r16 * 30
            int r0 = r16 + 29
            char r0 = (char) r0
            r2.append(r0)
        L_0x011b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0O0oO.C6250R7N8DF4OVS.DxDJysLV5r(java.lang.CharSequence, int, int, java.lang.StringBuilder, int):int");
    }

    public static void HISPj7KHQ7(int i, int i2, StringBuilder sb, byte[] bArr) {
        if (i == 1 && i2 == 0) {
            sb.append(913);
        } else if (i % 6 == 0) {
            sb.append(924);
        } else {
            sb.append(901);
        }
        int i3 = 0;
        if (i >= 6) {
            char[] cArr = new char[5];
            int i4 = 0;
            while (i - i4 >= 6) {
                long j = 0;
                for (int i5 = 0; i5 < 6; i5++) {
                    j = (j << 8) + ((long) (bArr[i4 + i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                }
                for (int i6 = 0; i6 < 5; i6++) {
                    cArr[i6] = (char) ((int) (j % 900));
                    j /= 900;
                }
                for (int i7 = 4; i7 >= 0; i7--) {
                    sb.append(cArr[i7]);
                }
                i4 += 6;
            }
            i3 = i4;
        }
        while (i3 < i) {
            sb.append((char) (bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
            i3++;
        }
    }

    public static boolean R7N8DF4OVS(char c) {
        if (c != ' ') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    public static String Wja3o2vx62(String str, Compaction compaction, Charset charset) {
        int i;
        int i2;
        CharacterSetECI characterSetECIByName;
        String str2 = str;
        Charset charset2 = charset;
        StringBuilder sb = new StringBuilder(str.length());
        if (charset2 == null) {
            charset2 = DEFAULT_ENCODING;
        } else if (!DEFAULT_ENCODING.equals(charset2) && (characterSetECIByName = CharacterSetECI.getCharacterSetECIByName(charset.name())) != null) {
            int value = characterSetECIByName.getValue();
            if (value >= 0 && value < 900) {
                sb.append(927);
                sb.append((char) value);
            } else if (value < 810900) {
                sb.append(926);
                sb.append((char) ((value / 900) - 1));
                sb.append((char) (value % 900));
            } else if (value < 811800) {
                sb.append(925);
                sb.append((char) (810900 - value));
            } else {
                throw new WriterException("ECI number not in valid range from 0..811799, but was ".concat(String.valueOf(value)));
            }
        }
        int length = str.length();
        int i3 = C6247BsUTWEAMAI.HISPj7KHQ7[compaction.ordinal()];
        if (i3 == 1) {
            DxDJysLV5r(str2, 0, length, sb, 0);
        } else if (i3 != 2) {
            char c = 902;
            if (i3 != 3) {
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (i4 < length) {
                    int length2 = str.length();
                    if (i4 < length2) {
                        char charAt = str2.charAt(i4);
                        int i7 = i4;
                        int i8 = 0;
                        while (charAt >= '0' && charAt <= '9' && i7 < length2) {
                            i8++;
                            i7++;
                            if (i7 < length2) {
                                charAt = str2.charAt(i7);
                            }
                        }
                        i = i8;
                    } else {
                        i = 0;
                    }
                    if (i >= 13) {
                        sb.append(c);
                        eyd3OXAZgV(i4, i, str2, sb);
                        i4 += i;
                        i5 = 0;
                        i6 = 2;
                    } else {
                        int length3 = str.length();
                        int i9 = i4;
                        while (true) {
                            if (i9 >= length3) {
                                break;
                            }
                            char charAt2 = str2.charAt(i9);
                            int i10 = 0;
                            while (i10 < 13 && charAt2 >= '0' && charAt2 <= '9' && i9 < length3) {
                                i10++;
                                i9++;
                                if (i9 < length3) {
                                    charAt2 = str2.charAt(i9);
                                }
                            }
                            if (i10 < 13) {
                                if (i10 <= 0) {
                                    char charAt3 = str2.charAt(i9);
                                    if (charAt3 != 9 && charAt3 != 10 && charAt3 != 13 && (charAt3 < ' ' || charAt3 > '~')) {
                                        break;
                                    }
                                    i9++;
                                }
                            } else {
                                i2 = (i9 - i4) - i10;
                                break;
                            }
                        }
                        i2 = i9 - i4;
                        if (i2 >= 5 || i == length) {
                            if (i6 != 0) {
                                sb.append(900);
                                i5 = 0;
                                i6 = 0;
                            }
                            i5 = DxDJysLV5r(str2, i4, i2, sb, i5);
                            i4 += i2;
                        } else {
                            CharsetEncoder newEncoder = charset2.newEncoder();
                            int length4 = str.length();
                            int i11 = i4;
                            while (i11 < length4) {
                                char charAt4 = str2.charAt(i11);
                                int i12 = 0;
                                while (i12 < 13 && charAt4 >= '0' && charAt4 <= '9') {
                                    i12++;
                                    int i13 = i11 + i12;
                                    if (i13 >= length4) {
                                        break;
                                    }
                                    charAt4 = str2.charAt(i13);
                                }
                                if (i12 >= 13) {
                                    break;
                                }
                                char charAt5 = str2.charAt(i11);
                                if (newEncoder.canEncode(charAt5)) {
                                    i11++;
                                } else {
                                    throw new WriterException("Non-encodable character detected: " + charAt5 + " (Unicode: " + charAt5 + ')');
                                }
                            }
                            int i14 = i11 - i4;
                            if (i14 == 0) {
                                i14 = 1;
                            }
                            int i15 = i4 + i14;
                            byte[] bytes = str2.substring(i4, i15).getBytes(charset2);
                            if (bytes.length == 1 && i6 == 0) {
                                HISPj7KHQ7(1, 0, sb, bytes);
                            } else {
                                HISPj7KHQ7(bytes.length, i6, sb, bytes);
                                i6 = 1;
                                i5 = 0;
                            }
                            i4 = i15;
                        }
                        c = 902;
                    }
                }
            } else {
                sb.append(LATCH_TO_NUMERIC);
                eyd3OXAZgV(0, length, str2, sb);
            }
        } else {
            byte[] bytes2 = str2.getBytes(charset2);
            HISPj7KHQ7(bytes2.length, 1, sb, bytes2);
        }
        return sb.toString();
    }

    public static void eyd3OXAZgV(int i, int i2, String str, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder((i2 / 3) + 1);
        BigInteger valueOf = BigInteger.valueOf(900);
        BigInteger valueOf2 = BigInteger.valueOf(0);
        int i3 = 0;
        while (i3 < i2) {
            sb2.setLength(0);
            int min = Math.min(44, i2 - i3);
            StringBuilder sb3 = new StringBuilder("1");
            int i4 = i + i3;
            sb3.append(str.substring(i4, i4 + min));
            BigInteger bigInteger = new BigInteger(sb3.toString());
            do {
                sb2.append((char) bigInteger.mod(valueOf).intValue());
                bigInteger = bigInteger.divide(valueOf);
            } while (!bigInteger.equals(valueOf2));
            for (int length = sb2.length() - 1; length >= 0; length--) {
                sb.append(sb2.charAt(length));
            }
            i3 += min;
        }
    }
}
