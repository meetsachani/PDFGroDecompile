package oOOO0O0O.o0O00o0o;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import oOOO0O0O.o0O00OOO.OooO0O0;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0OoO00O.C4734eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0O00o0o.OooO0o  reason: case insensitive filesystem */
public final class C3726OooO0o implements C4734eyd3OXAZgV {
    private static final int AVIF_BRAND = 1635150182;
    private static final int AVIS_BRAND = 1635150195;
    private static final int[] BYTES_PER_FORMAT = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};
    private static final int FTYP_HEADER = 1718909296;
    private static final int GIF_HEADER = 4671814;
    public static final byte[] HISPj7KHQ7 = JPEG_EXIF_SEGMENT_PREAMBLE.getBytes(Charset.forName(C.UTF8_NAME));
    private static final int INTEL_TIFF_MAGIC_NUMBER = 18761;
    private static final String JPEG_EXIF_SEGMENT_PREAMBLE = "Exif\u0000\u0000";
    private static final int MARKER_EOI = 217;
    private static final int MOTOROLA_TIFF_MAGIC_NUMBER = 19789;
    private static final int ORIENTATION_TAG_TYPE = 274;
    private static final int PNG_HEADER = -1991225785;
    private static final int RIFF_HEADER = 1380533830;
    private static final int SEGMENT_SOS = 218;
    private static final String TAG = "DfltImageHeaderParser";
    private static final int VP8_HEADER = 1448097792;
    private static final int VP8_HEADER_MASK = -256;
    private static final int VP8_HEADER_TYPE_EXTENDED = 88;
    private static final int VP8_HEADER_TYPE_LOSSLESS = 76;
    private static final int VP8_HEADER_TYPE_MASK = 255;
    private static final int WEBP_EXTENDED_ALPHA_FLAG = 16;
    private static final int WEBP_EXTENDED_ANIMATION_FLAG = 2;
    private static final int WEBP_HEADER = 1464156752;
    private static final int WEBP_LOSSLESS_ALPHA_FLAG = 8;

    public static int BsUTWEAMAI(C3725OooO0Oo oooO0Oo, Wja3o2vx62 wja3o2vx62) {
        OooO0O0 oooO0O0;
        byte[] bArr;
        try {
            int HISPj7KHQ72 = oooO0Oo.HISPj7KHQ7();
            if ((HISPj7KHQ72 & 65496) == 65496 || HISPj7KHQ72 == MOTOROLA_TIFF_MAGIC_NUMBER || HISPj7KHQ72 == INTEL_TIFF_MAGIC_NUMBER) {
                int cWbN6pumKk = cWbN6pumKk(oooO0Oo);
                if (cWbN6pumKk == -1) {
                    if (Log.isLoggable(TAG, 3)) {
                        Log.d(TAG, "Failed to parse exif segment length, or exif segment not found");
                    }
                    return -1;
                }
                oooO0O0 = (OooO0O0) wja3o2vx62;
                bArr = (byte[]) oooO0O0.eyd3OXAZgV(byte[].class, cWbN6pumKk);
                int SJowARcXwM = SJowARcXwM(oooO0Oo, bArr, cWbN6pumKk);
                oooO0O0.SJowARcXwM(bArr);
                return SJowARcXwM;
            }
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Parser doesn't handle magic number: " + HISPj7KHQ72);
            }
            return -1;
        } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused) {
            return -1;
        } catch (Throwable th) {
            oooO0O0.SJowARcXwM(bArr);
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003b, code lost:
        return com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0039 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bumptech.glide.load.ImageHeaderParser$ImageType R7N8DF4OVS(oOOO0O0O.o0O00o0o.C3725OooO0Oo r8) {
        /*
            int r0 = r8.HISPj7KHQ7()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            r1 = 65496(0xffd8, float:9.178E-41)
            if (r0 != r1) goto L_0x000c
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.JPEG     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            return r8
        L_0x000c:
            int r0 = r0 << 8
            short r1 = r8.eyd3OXAZgV()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            r0 = r0 | r1
            r1 = 4671814(0x474946, float:6.546606E-39)
            if (r0 != r1) goto L_0x001b
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.GIF     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            return r8
        L_0x001b:
            int r0 = r0 << 8
            short r1 = r8.eyd3OXAZgV()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            r0 = r0 | r1
            r1 = -1991225785(0xffffffff89504e47, float:-2.5073895E-33)
            if (r0 != r1) goto L_0x003c
            r0 = 21
            r8.skip(r0)     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            short r8 = r8.eyd3OXAZgV()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0039 }
            r0 = 3
            if (r8 < r0) goto L_0x0036
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG_A     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0039 }
            goto L_0x0038
        L_0x0036:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0039 }
        L_0x0038:
            return r8
        L_0x0039:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            return r8
        L_0x003c:
            r1 = 1380533830(0x52494646, float:2.16116855E11)
            r2 = 4
            if (r0 == r1) goto L_0x00a1
            int r1 = r8.HISPj7KHQ7()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            int r1 = r1 << 16
            int r4 = r8.HISPj7KHQ7()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            r1 = r1 | r4
            r4 = 1718909296(0x66747970, float:2.8862439E23)
            if (r1 == r4) goto L_0x0056
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            goto L_0x00a0
        L_0x0056:
            int r1 = r8.HISPj7KHQ7()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            int r1 = r1 << 16
            int r4 = r8.HISPj7KHQ7()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            r1 = r1 | r4
            r4 = 1635150195(0x61766973, float:2.8409359E20)
            if (r1 != r4) goto L_0x0069
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.ANIMATED_AVIF     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            goto L_0x00a0
        L_0x0069:
            r5 = 1
            r6 = 0
            r7 = 1635150182(0x61766966, float:2.8409336E20)
            if (r1 != r7) goto L_0x0072
            r1 = r5
            goto L_0x0073
        L_0x0072:
            r1 = r6
        L_0x0073:
            r8.skip(r2)     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            int r0 = r0 + -16
            int r2 = r0 % 4
            if (r2 != 0) goto L_0x0099
        L_0x007c:
            r2 = 5
            if (r6 >= r2) goto L_0x0099
            if (r0 <= 0) goto L_0x0099
            int r2 = r8.HISPj7KHQ7()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            int r2 = r2 << 16
            int r3 = r8.HISPj7KHQ7()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            r2 = r2 | r3
            if (r2 != r4) goto L_0x0091
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.ANIMATED_AVIF     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            goto L_0x00a0
        L_0x0091:
            if (r2 != r7) goto L_0x0094
            r1 = r5
        L_0x0094:
            int r6 = r6 + 1
            int r0 = r0 + -4
            goto L_0x007c
        L_0x0099:
            if (r1 == 0) goto L_0x009e
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.AVIF     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            goto L_0x00a0
        L_0x009e:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
        L_0x00a0:
            return r8
        L_0x00a1:
            r8.skip(r2)     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            int r0 = r8.HISPj7KHQ7()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            int r0 = r0 << 16
            int r1 = r8.HISPj7KHQ7()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            r0 = r0 | r1
            r1 = 1464156752(0x57454250, float:2.16888601E14)
            if (r0 == r1) goto L_0x00b7
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            return r8
        L_0x00b7:
            int r0 = r8.HISPj7KHQ7()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            int r0 = r0 << 16
            int r1 = r8.HISPj7KHQ7()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            r0 = r0 | r1
            r1 = r0 & -256(0xffffffffffffff00, float:NaN)
            r4 = 1448097792(0x56503800, float:5.7234734E13)
            if (r1 == r4) goto L_0x00cc
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            return r8
        L_0x00cc:
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 88
            if (r0 != r1) goto L_0x00ea
            r8.skip(r2)     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            short r8 = r8.eyd3OXAZgV()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            r0 = r8 & 2
            if (r0 == 0) goto L_0x00e0
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.ANIMATED_WEBP     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            return r8
        L_0x00e0:
            r8 = r8 & 16
            if (r8 == 0) goto L_0x00e7
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP_A     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            return r8
        L_0x00e7:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            return r8
        L_0x00ea:
            r1 = 76
            if (r0 != r1) goto L_0x00ff
            r8.skip(r2)     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            short r8 = r8.eyd3OXAZgV()     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            r8 = r8 & 8
            if (r8 == 0) goto L_0x00fc
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP_A     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            goto L_0x00fe
        L_0x00fc:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
        L_0x00fe:
            return r8
        L_0x00ff:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP     // Catch:{ DefaultImageHeaderParser$Reader$EndOfFileException -> 0x0102 }
            return r8
        L_0x0102:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00o0o.C3726OooO0o.R7N8DF4OVS(oOOO0O0O.o0O00o0o.OooO0Oo):com.bumptech.glide.load.ImageHeaderParser$ImageType");
    }

    public static int SJowARcXwM(C3725OooO0Oo oooO0Oo, byte[] bArr, int i) {
        ByteOrder byteOrder;
        int Wja3o2vx62 = oooO0Oo.Wja3o2vx62(i, bArr);
        if (Wja3o2vx62 != i) {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Unable to read exif segment data, length: " + i + ", actually read: " + Wja3o2vx62);
            }
            return -1;
        }
        byte[] bArr2 = HISPj7KHQ7;
        boolean z = bArr != null && i > bArr2.length;
        if (z) {
            int i2 = 0;
            while (true) {
                if (i2 >= bArr2.length) {
                    break;
                } else if (bArr[i2] != bArr2[i2]) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (z) {
            C3724OooO0OO oooO0OO = new C3724OooO0OO(bArr, i);
            short HISPj7KHQ72 = oooO0OO.HISPj7KHQ7(6);
            if (HISPj7KHQ72 == INTEL_TIFF_MAGIC_NUMBER) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            } else if (HISPj7KHQ72 != MOTOROLA_TIFF_MAGIC_NUMBER) {
                if (Log.isLoggable(TAG, 3)) {
                    Log.d(TAG, "Unknown endianness = " + HISPj7KHQ72);
                }
                byteOrder = ByteOrder.BIG_ENDIAN;
            } else {
                byteOrder = ByteOrder.BIG_ENDIAN;
            }
            oooO0OO.DxDJysLV5r(byteOrder);
            int Wja3o2vx622 = oooO0OO.Wja3o2vx62(10);
            short HISPj7KHQ73 = oooO0OO.HISPj7KHQ7(Wja3o2vx622 + 6);
            for (int i3 = 0; i3 < HISPj7KHQ73; i3++) {
                int i4 = (i3 * 12) + Wja3o2vx622 + 8;
                short HISPj7KHQ74 = oooO0OO.HISPj7KHQ7(i4);
                if (HISPj7KHQ74 == ORIENTATION_TAG_TYPE) {
                    short HISPj7KHQ75 = oooO0OO.HISPj7KHQ7(i4 + 2);
                    if (HISPj7KHQ75 >= 1 && HISPj7KHQ75 <= 12) {
                        int Wja3o2vx623 = oooO0OO.Wja3o2vx62(i4 + 4);
                        if (Wja3o2vx623 >= 0) {
                            if (Log.isLoggable(TAG, 3)) {
                                StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i3, HISPj7KHQ74, "Got tagIndex=", " tagType=", " formatCode=");
                                BsUTWEAMAI.append(HISPj7KHQ75);
                                BsUTWEAMAI.append(" componentCount=");
                                BsUTWEAMAI.append(Wja3o2vx623);
                                Log.d(TAG, BsUTWEAMAI.toString());
                            }
                            int i5 = Wja3o2vx623 + BYTES_PER_FORMAT[HISPj7KHQ75];
                            if (i5 <= 4) {
                                int i6 = i4 + 8;
                                if (i6 < 0 || i6 > oooO0OO.eyd3OXAZgV()) {
                                    if (Log.isLoggable(TAG, 3)) {
                                        Log.d(TAG, "Illegal tagValueOffset=" + i6 + " tagType=" + HISPj7KHQ74);
                                    }
                                } else if (i5 >= 0 && i5 + i6 <= oooO0OO.eyd3OXAZgV()) {
                                    return oooO0OO.HISPj7KHQ7(i6);
                                } else {
                                    if (Log.isLoggable(TAG, 3)) {
                                        Log.d(TAG, "Illegal number of bytes for TI tag data tagType=" + HISPj7KHQ74);
                                    }
                                }
                            } else if (Log.isLoggable(TAG, 3)) {
                                Log.d(TAG, "Got byte count > 4, not orientation, continuing, formatCode=" + HISPj7KHQ75);
                            }
                        } else if (Log.isLoggable(TAG, 3)) {
                            Log.d(TAG, "Negative tiff component count");
                        }
                    } else if (Log.isLoggable(TAG, 3)) {
                        Log.d(TAG, "Got invalid format code = " + HISPj7KHQ75);
                    }
                }
            }
            return -1;
        }
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "Missing jpeg exif preamble");
        }
        return -1;
    }

    public static int cWbN6pumKk(C3725OooO0Oo oooO0Oo) {
        short eyd3OXAZgV;
        int HISPj7KHQ72;
        long j;
        long skip;
        do {
            short eyd3OXAZgV2 = oooO0Oo.eyd3OXAZgV();
            if (eyd3OXAZgV2 != 255) {
                if (Log.isLoggable(TAG, 3)) {
                    Log.d(TAG, "Unknown segmentId=" + eyd3OXAZgV2);
                }
                return -1;
            }
            eyd3OXAZgV = oooO0Oo.eyd3OXAZgV();
            if (eyd3OXAZgV == 218) {
                return -1;
            }
            if (eyd3OXAZgV == 217) {
                if (Log.isLoggable(TAG, 3)) {
                    Log.d(TAG, "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            HISPj7KHQ72 = oooO0Oo.HISPj7KHQ7() - 2;
            if (eyd3OXAZgV == 225) {
                return HISPj7KHQ72;
            }
            j = (long) HISPj7KHQ72;
            skip = oooO0Oo.skip(j);
        } while (skip == j);
        if (Log.isLoggable(TAG, 3)) {
            StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(eyd3OXAZgV, HISPj7KHQ72, "Unable to skip enough data, type: ", ", wanted to skip: ", ", but actually skipped: ");
            BsUTWEAMAI.append(skip);
            Log.d(TAG, BsUTWEAMAI.toString());
        }
        return -1;
    }

    public final ImageHeaderParser$ImageType DxDJysLV5r(InputStream inputStream) {
        C8368OooOo0o.OooOOo0(inputStream, "Argument must not be null");
        return R7N8DF4OVS(new C3727OooO0o0(inputStream));
    }

    public final int HISPj7KHQ7(InputStream inputStream, Wja3o2vx62 wja3o2vx62) {
        C8368OooOo0o.OooOOo0(inputStream, "Argument must not be null");
        C3727OooO0o0 oooO0o0 = new C3727OooO0o0(inputStream);
        C8368OooOo0o.OooOOo0(wja3o2vx62, "Argument must not be null");
        return BsUTWEAMAI(oooO0o0, wja3o2vx62);
    }

    public final ImageHeaderParser$ImageType Wja3o2vx62(ByteBuffer byteBuffer) {
        C8368OooOo0o.OooOOo0(byteBuffer, "Argument must not be null");
        return R7N8DF4OVS(new C3723OooO0O0(byteBuffer));
    }

    public final int eyd3OXAZgV(ByteBuffer byteBuffer, Wja3o2vx62 wja3o2vx62) {
        C8368OooOo0o.OooOOo0(byteBuffer, "Argument must not be null");
        C3723OooO0O0 oooO0O0 = new C3723OooO0O0(byteBuffer);
        C8368OooOo0o.OooOOo0(wja3o2vx62, "Argument must not be null");
        return BsUTWEAMAI(oooO0O0, wja3o2vx62);
    }
}
