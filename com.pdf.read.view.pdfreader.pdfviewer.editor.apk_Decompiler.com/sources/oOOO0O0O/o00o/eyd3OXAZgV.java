package oOOO0O0O.o00O;

import androidx.media3.common.Metadata;
import androidx.media3.extractor.metadata.id3.ApicFrame;
import androidx.media3.extractor.metadata.id3.ChapterFrame;
import androidx.media3.extractor.metadata.id3.ChapterTocFrame;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.GeobFrame;
import androidx.media3.extractor.metadata.id3.Id3Frame;
import androidx.media3.extractor.metadata.id3.MlltFrame;
import androidx.media3.extractor.metadata.id3.PrivFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import androidx.media3.extractor.metadata.id3.UrlLinkFrame;
import com.facebook.OyIbF7L6XB;
import com.google.common.collect.ImmutableList;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import oOOO0O0O.o00O000.C1886Oooo00O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00O0oOO.C2240Wja3o2vx62;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public final class eyd3OXAZgV extends Wja3o2vx62 {
    private static final int FRAME_FLAG_V3_HAS_GROUP_IDENTIFIER = 32;
    private static final int FRAME_FLAG_V3_IS_COMPRESSED = 128;
    private static final int FRAME_FLAG_V3_IS_ENCRYPTED = 64;
    private static final int FRAME_FLAG_V4_HAS_DATA_LENGTH = 1;
    private static final int FRAME_FLAG_V4_HAS_GROUP_IDENTIFIER = 64;
    private static final int FRAME_FLAG_V4_IS_COMPRESSED = 8;
    private static final int FRAME_FLAG_V4_IS_ENCRYPTED = 4;
    private static final int FRAME_FLAG_V4_IS_UNSYNCHRONIZED = 2;
    public static final OyIbF7L6XB HISPj7KHQ7 = new OyIbF7L6XB(25);
    private static final int ID3_TEXT_ENCODING_ISO_8859_1 = 0;
    private static final int ID3_TEXT_ENCODING_UTF_16 = 1;
    private static final int ID3_TEXT_ENCODING_UTF_16BE = 2;
    private static final int ID3_TEXT_ENCODING_UTF_8 = 3;
    private static final String TAG = "Id3Decoder";
    private final HISPj7KHQ7 framePredicate;

    public eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7) {
        this.framePredicate = hISPj7KHQ7;
    }

    public static ApicFrame OooooO0(C1913OooOOOo oooOOOo, int i, int i2) {
        int i3;
        String str;
        int OooOOo = oooOOOo.OooOOo();
        Charset o00oO0o = o00oO0o(OooOOo);
        int i4 = i - 1;
        byte[] bArr = new byte[i4];
        oooOOOo.OooO00o(bArr, 0, i4);
        if (i2 == 2) {
            str = "image/" + C5362HISPj7KHQ7.eyd3OXAZgV(new String(bArr, 0, 3, C5391OyIbF7L6XB.Wja3o2vx62));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            i3 = 2;
        } else {
            i3 = o0ooOOo(bArr, 0);
            String eyd3OXAZgV = C5362HISPj7KHQ7.eyd3OXAZgV(new String(bArr, 0, i3, C5391OyIbF7L6XB.Wja3o2vx62));
            str = eyd3OXAZgV.indexOf(47) == -1 ? "image/".concat(eyd3OXAZgV) : eyd3OXAZgV;
        }
        byte b2 = bArr[i3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i5 = i3 + 2;
        int o0ooOO0 = o0ooOO0(i5, OooOOo, bArr);
        String str2 = new String(bArr, i5, o0ooOO0 - i5, o00oO0o);
        int oo000o = oo000o(OooOOo) + o0ooOO0;
        return new ApicFrame(str, str2, b2, i4 <= oo000o ? C1919OooOo0o.R7N8DF4OVS : Arrays.copyOfRange(bArr, oo000o, i4));
    }

    public static ChapterFrame OooooOO(C1913OooOOOo oooOOOo, int i, int i2, boolean z, int i3, HISPj7KHQ7 hISPj7KHQ7) {
        C1913OooOOOo oooOOOo2 = oooOOOo;
        int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
        int o0ooOOo = o0ooOOo(oooOOOo.DxDJysLV5r(), BsUTWEAMAI);
        String str = new String(oooOOOo.DxDJysLV5r(), BsUTWEAMAI, o0ooOOo - BsUTWEAMAI, C5391OyIbF7L6XB.Wja3o2vx62);
        oooOOOo.OooOooO(o0ooOOo + 1);
        int OooO0OO = oooOOOo.OooO0OO();
        int OooO0OO2 = oooOOOo.OooO0OO();
        long OooOo00 = oooOOOo.OooOo00();
        long j = OooOo00 == 4294967295L ? -1 : OooOo00;
        long OooOo002 = oooOOOo.OooOo00();
        long j2 = OooOo002 == 4294967295L ? -1 : OooOo002;
        ArrayList arrayList = new ArrayList();
        int i4 = BsUTWEAMAI + i;
        while (oooOOOo.BsUTWEAMAI() < i4) {
            Id3Frame Oooooo = Oooooo(i2, oooOOOo, z, i3, hISPj7KHQ7);
            if (Oooooo != null) {
                arrayList.add(Oooooo);
            }
        }
        return new ChapterFrame(str, OooO0OO, OooO0OO2, j, j2, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    public static ChapterTocFrame OooooOo(C1913OooOOOo oooOOOo, int i, int i2, boolean z, int i3, HISPj7KHQ7 hISPj7KHQ7) {
        C1913OooOOOo oooOOOo2 = oooOOOo;
        int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
        int o0ooOOo = o0ooOOo(oooOOOo.DxDJysLV5r(), BsUTWEAMAI);
        String str = new String(oooOOOo.DxDJysLV5r(), BsUTWEAMAI, o0ooOOo - BsUTWEAMAI, C5391OyIbF7L6XB.Wja3o2vx62);
        oooOOOo2.OooOooO(o0ooOOo + 1);
        int OooOOo = oooOOOo.OooOOo();
        boolean z2 = (OooOOo & 2) != 0;
        boolean z3 = (OooOOo & 1) != 0;
        int OooOOo2 = oooOOOo.OooOOo();
        String[] strArr = new String[OooOOo2];
        for (int i4 = 0; i4 < OooOOo2; i4++) {
            int BsUTWEAMAI2 = oooOOOo.BsUTWEAMAI();
            int o0ooOOo2 = o0ooOOo(oooOOOo.DxDJysLV5r(), BsUTWEAMAI2);
            strArr[i4] = new String(oooOOOo.DxDJysLV5r(), BsUTWEAMAI2, o0ooOOo2 - BsUTWEAMAI2, C5391OyIbF7L6XB.Wja3o2vx62);
            oooOOOo2.OooOooO(o0ooOOo2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = BsUTWEAMAI + i;
        while (oooOOOo.BsUTWEAMAI() < i5) {
            Id3Frame Oooooo = Oooooo(i2, oooOOOo2, z, i3, hISPj7KHQ7);
            if (Oooooo != null) {
                arrayList.add(Oooooo);
            }
        }
        return new ChapterTocFrame(str, z2, z3, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0191, code lost:
        if (r13 == 67) goto L_0x0193;
     */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x020e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.media3.extractor.metadata.id3.Id3Frame Oooooo(int r19, oOOO0O0O.o00O00O.C1913OooOOOo r20, boolean r21, int r22, oOOO0O0O.o00O.HISPj7KHQ7 r23) {
        /*
            r7 = r19
            r8 = r20
            int r9 = r20.OooOOo()
            int r10 = r20.OooOOo()
            int r11 = r20.OooOOo()
            r12 = 3
            if (r7 < r12) goto L_0x0019
            int r1 = r20.OooOOo()
            r13 = r1
            goto L_0x001a
        L_0x0019:
            r13 = 0
        L_0x001a:
            r14 = 4
            if (r7 != r14) goto L_0x003c
            int r1 = r20.OooOo0O()
            if (r21 != 0) goto L_0x003a
            r2 = r1 & 255(0xff, float:3.57E-43)
            int r3 = r1 >> 8
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 7
            r2 = r2 | r3
            int r3 = r1 >> 16
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 14
            r2 = r2 | r3
            int r1 = r1 >> 24
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 21
            r1 = r1 | r2
        L_0x003a:
            r15 = r1
            goto L_0x0048
        L_0x003c:
            if (r7 != r12) goto L_0x0043
            int r1 = r20.OooOo0O()
            goto L_0x003a
        L_0x0043:
            int r1 = r20.OooOo0()
            goto L_0x003a
        L_0x0048:
            if (r7 < r12) goto L_0x0050
            int r1 = r20.OooOo()
            r6 = r1
            goto L_0x0051
        L_0x0050:
            r6 = 0
        L_0x0051:
            r16 = 0
            if (r9 != 0) goto L_0x0067
            if (r10 != 0) goto L_0x0067
            if (r11 != 0) goto L_0x0067
            if (r13 != 0) goto L_0x0067
            if (r15 != 0) goto L_0x0067
            if (r6 != 0) goto L_0x0067
            int r0 = r20.R7N8DF4OVS()
            r8.OooOooO(r0)
            return r16
        L_0x0067:
            int r1 = r20.BsUTWEAMAI()
            int r5 = r1 + r15
            int r1 = r20.R7N8DF4OVS()
            java.lang.String r4 = "Id3Decoder"
            if (r5 <= r1) goto L_0x0082
            java.lang.String r0 = "Frame size exceeds remaining tag data"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r4, r0)
            int r0 = r20.R7N8DF4OVS()
            r8.OooOooO(r0)
            return r16
        L_0x0082:
            if (r23 == 0) goto L_0x009a
            r1 = r23
            r2 = r19
            r3 = r9
            r17 = r4
            r4 = r10
            r14 = r5
            r5 = r11
            r0 = r6
            r6 = r13
            boolean r1 = r1.evaluate(r2, r3, r4, r5, r6)
            if (r1 != 0) goto L_0x009e
            r8.OooOooO(r14)
            return r16
        L_0x009a:
            r17 = r4
            r14 = r5
            r0 = r6
        L_0x009e:
            r1 = 1
            if (r7 != r12) goto L_0x00ba
            r2 = r0 & 128(0x80, float:1.794E-43)
            if (r2 == 0) goto L_0x00a7
            r2 = r1
            goto L_0x00a8
        L_0x00a7:
            r2 = 0
        L_0x00a8:
            r3 = r0 & 64
            if (r3 == 0) goto L_0x00ae
            r3 = r1
            goto L_0x00af
        L_0x00ae:
            r3 = 0
        L_0x00af:
            r0 = r0 & 32
            if (r0 == 0) goto L_0x00b5
            r0 = r1
            goto L_0x00b6
        L_0x00b5:
            r0 = 0
        L_0x00b6:
            r4 = r3
            r5 = 0
            r3 = r2
            goto L_0x00eb
        L_0x00ba:
            r2 = 4
            if (r7 != r2) goto L_0x00e6
            r2 = r0 & 64
            if (r2 == 0) goto L_0x00c3
            r2 = r1
            goto L_0x00c4
        L_0x00c3:
            r2 = 0
        L_0x00c4:
            r3 = r0 & 8
            if (r3 == 0) goto L_0x00ca
            r3 = r1
            goto L_0x00cb
        L_0x00ca:
            r3 = 0
        L_0x00cb:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x00d1
            r4 = r1
            goto L_0x00d2
        L_0x00d1:
            r4 = 0
        L_0x00d2:
            r5 = r0 & 2
            if (r5 == 0) goto L_0x00d8
            r5 = r1
            goto L_0x00d9
        L_0x00d8:
            r5 = 0
        L_0x00d9:
            r0 = r0 & r1
            if (r0 == 0) goto L_0x00de
            r0 = r1
            goto L_0x00df
        L_0x00de:
            r0 = 0
        L_0x00df:
            r18 = r3
            r3 = r0
            r0 = r2
            r2 = r18
            goto L_0x00eb
        L_0x00e6:
            r0 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
        L_0x00eb:
            if (r2 != 0) goto L_0x00ef
            if (r4 == 0) goto L_0x00f3
        L_0x00ef:
            r2 = r17
            goto L_0x022e
        L_0x00f3:
            if (r0 == 0) goto L_0x00fa
            int r15 = r15 + -1
            r8.OooOooo(r1)
        L_0x00fa:
            if (r3 == 0) goto L_0x0102
            int r15 = r15 + -4
            r0 = 4
            r8.OooOooo(r0)
        L_0x0102:
            if (r5 == 0) goto L_0x0108
            int r15 = o0ooOoO(r15, r8)
        L_0x0108:
            r0 = 2
            r1 = 84
            r2 = 88
            if (r9 != r1) goto L_0x0126
            if (r10 != r2) goto L_0x0126
            if (r11 != r2) goto L_0x0126
            if (r7 == r0) goto L_0x0117
            if (r13 != r2) goto L_0x0126
        L_0x0117:
            androidx.media3.extractor.metadata.id3.TextInformationFrame r0 = o00Ooo(r15, r8)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            goto L_0x01fb
        L_0x011d:
            r0 = move-exception
            goto L_0x0205
        L_0x0120:
            r0 = move-exception
            goto L_0x0209
        L_0x0123:
            r0 = move-exception
            goto L_0x0209
        L_0x0126:
            if (r9 != r1) goto L_0x0132
            java.lang.String r0 = o00oO0O(r7, r9, r10, r11, r13)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            androidx.media3.extractor.metadata.id3.TextInformationFrame r0 = o00O0O(r15, r0, r8)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            goto L_0x01fb
        L_0x0132:
            r3 = 87
            if (r9 != r3) goto L_0x0144
            if (r10 != r2) goto L_0x0144
            if (r11 != r2) goto L_0x0144
            if (r7 == r0) goto L_0x013e
            if (r13 != r2) goto L_0x0144
        L_0x013e:
            androidx.media3.extractor.metadata.id3.UrlLinkFrame r0 = o00ooo(r15, r8)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            goto L_0x01fb
        L_0x0144:
            if (r9 != r3) goto L_0x0150
            java.lang.String r0 = o00oO0O(r7, r9, r10, r11, r13)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            androidx.media3.extractor.metadata.id3.UrlLinkFrame r0 = o00o0O(r15, r0, r8)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            goto L_0x01fb
        L_0x0150:
            r2 = 73
            r3 = 80
            if (r9 != r3) goto L_0x0166
            r4 = 82
            if (r10 != r4) goto L_0x0166
            if (r11 != r2) goto L_0x0166
            r4 = 86
            if (r13 != r4) goto L_0x0166
            androidx.media3.extractor.metadata.id3.PrivFrame r0 = o0OoOo0(r15, r8)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            goto L_0x01fb
        L_0x0166:
            r4 = 71
            r5 = 79
            if (r9 != r4) goto L_0x017e
            r4 = 69
            if (r10 != r4) goto L_0x017e
            if (r11 != r5) goto L_0x017e
            r4 = 66
            if (r13 == r4) goto L_0x0178
            if (r7 != r0) goto L_0x017e
        L_0x0178:
            androidx.media3.extractor.metadata.id3.GeobFrame r0 = OoooooO(r15, r8)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            goto L_0x01fb
        L_0x017e:
            r4 = 65
            r6 = 67
            if (r7 != r0) goto L_0x018b
            if (r9 != r3) goto L_0x0199
            if (r10 != r2) goto L_0x0199
            if (r11 != r6) goto L_0x0199
            goto L_0x0193
        L_0x018b:
            if (r9 != r4) goto L_0x0199
            if (r10 != r3) goto L_0x0199
            if (r11 != r2) goto L_0x0199
            if (r13 != r6) goto L_0x0199
        L_0x0193:
            androidx.media3.extractor.metadata.id3.ApicFrame r0 = OooooO0(r8, r15, r7)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            goto L_0x01fb
        L_0x0199:
            r2 = 77
            if (r9 != r6) goto L_0x01aa
            if (r10 != r5) goto L_0x01aa
            if (r11 != r2) goto L_0x01aa
            if (r13 == r2) goto L_0x01a5
            if (r7 != r0) goto L_0x01aa
        L_0x01a5:
            androidx.media3.extractor.metadata.id3.CommentFrame r0 = Oooooo0(r15, r8)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            goto L_0x01fb
        L_0x01aa:
            if (r9 != r6) goto L_0x01c4
            r0 = 72
            if (r10 != r0) goto L_0x01c4
            if (r11 != r4) goto L_0x01c4
            if (r13 != r3) goto L_0x01c4
            r1 = r20
            r2 = r15
            r3 = r19
            r4 = r21
            r5 = r22
            r6 = r23
            androidx.media3.extractor.metadata.id3.ChapterFrame r0 = OooooOO(r1, r2, r3, r4, r5, r6)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            goto L_0x01fb
        L_0x01c4:
            if (r9 != r6) goto L_0x01dc
            if (r10 != r1) goto L_0x01dc
            if (r11 != r5) goto L_0x01dc
            if (r13 != r6) goto L_0x01dc
            r1 = r20
            r2 = r15
            r3 = r19
            r4 = r21
            r5 = r22
            r6 = r23
            androidx.media3.extractor.metadata.id3.ChapterTocFrame r0 = OooooOo(r1, r2, r3, r4, r5, r6)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            goto L_0x01fb
        L_0x01dc:
            if (r9 != r2) goto L_0x01eb
            r0 = 76
            if (r10 != r0) goto L_0x01eb
            if (r11 != r0) goto L_0x01eb
            if (r13 != r1) goto L_0x01eb
            androidx.media3.extractor.metadata.id3.MlltFrame r0 = Ooooooo(r15, r8)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            goto L_0x01fb
        L_0x01eb:
            java.lang.String r0 = o00oO0O(r7, r9, r10, r11, r13)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            byte[] r1 = new byte[r15]     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            r2 = 0
            r8.OooO00o(r1, r2, r15)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            androidx.media3.extractor.metadata.id3.BinaryFrame r2 = new androidx.media3.extractor.metadata.id3.BinaryFrame     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            r2.<init>(r0, r1)     // Catch:{ OutOfMemoryError -> 0x0123, Exception -> 0x0120, all -> 0x011d }
            r0 = r2
        L_0x01fb:
            r8.OooOooO(r14)
            r18 = r16
            r16 = r0
            r0 = r18
            goto L_0x020c
        L_0x0205:
            r8.OooOooO(r14)
            throw r0
        L_0x0209:
            r8.OooOooO(r14)
        L_0x020c:
            if (r16 != 0) goto L_0x022d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to decode frame: id="
            r1.<init>(r2)
            java.lang.String r2 = o00oO0O(r7, r9, r10, r11, r13)
            r1.append(r2)
            java.lang.String r2 = ", frameSize="
            r1.append(r2)
            r1.append(r15)
            java.lang.String r1 = r1.toString()
            r2 = r17
            oOOO0O0O.o00O00O.OooO.cWbN6pumKk(r2, r1, r0)
        L_0x022d:
            return r16
        L_0x022e:
            java.lang.String r0 = "Skipping unsupported compressed or encrypted frame"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r2, r0)
            r8.OooOooO(r14)
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O.eyd3OXAZgV.Oooooo(int, oOOO0O0O.o00O00O.OooOOOo, boolean, int, oOOO0O0O.o00O.HISPj7KHQ7):androidx.media3.extractor.metadata.id3.Id3Frame");
    }

    public static CommentFrame Oooooo0(int i, C1913OooOOOo oooOOOo) {
        if (i < 4) {
            return null;
        }
        int OooOOo = oooOOOo.OooOOo();
        Charset o00oO0o = o00oO0o(OooOOo);
        byte[] bArr = new byte[3];
        oooOOOo.OooO00o(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        oooOOOo.OooO00o(bArr2, 0, i2);
        int o0ooOO0 = o0ooOO0(0, OooOOo, bArr2);
        String str2 = new String(bArr2, 0, o0ooOO0, o00oO0o);
        int oo000o = oo000o(OooOOo) + o0ooOO0;
        return new CommentFrame(str, str2, ooOO(bArr2, oo000o, o0ooOO0(oo000o, OooOOo, bArr2), o00oO0o));
    }

    public static GeobFrame OoooooO(int i, C1913OooOOOo oooOOOo) {
        int OooOOo = oooOOOo.OooOOo();
        Charset o00oO0o = o00oO0o(OooOOo);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        oooOOOo.OooO00o(bArr, 0, i2);
        int o0ooOOo = o0ooOOo(bArr, 0);
        String OyIbF7L6XB = C1886Oooo00O.OyIbF7L6XB(new String(bArr, 0, o0ooOOo, C5391OyIbF7L6XB.Wja3o2vx62));
        int i3 = o0ooOOo + 1;
        int o0ooOO0 = o0ooOO0(i3, OooOOo, bArr);
        String ooOO = ooOO(bArr, i3, o0ooOO0, o00oO0o);
        int oo000o = oo000o(OooOOo) + o0ooOO0;
        int o0ooOO02 = o0ooOO0(oo000o, OooOOo, bArr);
        String ooOO2 = ooOO(bArr, oo000o, o0ooOO02, o00oO0o);
        int oo000o2 = oo000o(OooOOo) + o0ooOO02;
        return new GeobFrame(OyIbF7L6XB, ooOO, ooOO2, i2 <= oo000o2 ? C1919OooOo0o.R7N8DF4OVS : Arrays.copyOfRange(bArr, oo000o2, i2));
    }

    public static MlltFrame Ooooooo(int i, C1913OooOOOo oooOOOo) {
        int OooOo = oooOOOo.OooOo();
        int OooOo0 = oooOOOo.OooOo0();
        int OooOo02 = oooOOOo.OooOo0();
        int OooOOo = oooOOOo.OooOOo();
        int OooOOo2 = oooOOOo.OooOOo();
        OooOOOO oooOOOO = new OooOOOO();
        oooOOOO.OooO0OO(oooOOOo);
        int i2 = ((i - 10) * 8) / (OooOOo + OooOOo2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int SJowARcXwM = oooOOOO.SJowARcXwM(OooOOo);
            int SJowARcXwM2 = oooOOOO.SJowARcXwM(OooOOo2);
            iArr[i3] = SJowARcXwM;
            iArr2[i3] = SJowARcXwM2;
        }
        return new MlltFrame(OooOo, OooOo0, OooOo02, iArr, iArr2);
    }

    public static TextInformationFrame o00O0O(int i, String str, C1913OooOOOo oooOOOo) {
        if (i < 1) {
            return null;
        }
        int OooOOo = oooOOOo.OooOOo();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        oooOOOo.OooO00o(bArr, 0, i2);
        return new TextInformationFrame(str, (String) null, o00Oo0(OooOOo, 0, bArr));
    }

    public static ImmutableList o00Oo0(int i, int i2, byte[] bArr) {
        if (i2 >= bArr.length) {
            return ImmutableList.of("");
        }
        o00O0O builder = ImmutableList.builder();
        int o0ooOO0 = o0ooOO0(i2, i, bArr);
        while (i2 < o0ooOO0) {
            builder.Ooooo0o(new String(bArr, i2, o0ooOO0 - i2, o00oO0o(i)));
            i2 = oo000o(i) + o0ooOO0;
            o0ooOO0 = o0ooOO0(i2, i, bArr);
        }
        ImmutableList OoooooO = builder.OoooooO();
        return OoooooO.isEmpty() ? ImmutableList.of("") : OoooooO;
    }

    public static TextInformationFrame o00Ooo(int i, C1913OooOOOo oooOOOo) {
        if (i < 1) {
            return null;
        }
        int OooOOo = oooOOOo.OooOOo();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        oooOOOo.OooO00o(bArr, 0, i2);
        int o0ooOO0 = o0ooOO0(0, OooOOo, bArr);
        return new TextInformationFrame("TXXX", new String(bArr, 0, o0ooOO0, o00oO0o(OooOOo)), o00Oo0(OooOOo, oo000o(OooOOo) + o0ooOO0, bArr));
    }

    public static UrlLinkFrame o00o0O(int i, String str, C1913OooOOOo oooOOOo) {
        byte[] bArr = new byte[i];
        oooOOOo.OooO00o(bArr, 0, i);
        return new UrlLinkFrame(str, (String) null, new String(bArr, 0, o0ooOOo(bArr, 0), C5391OyIbF7L6XB.Wja3o2vx62));
    }

    public static String o00oO0O(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}) : String.format(Locale.US, "%c%c%c%c", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)});
    }

    public static Charset o00oO0o(int i) {
        return i != 1 ? i != 2 ? i != 3 ? C5391OyIbF7L6XB.Wja3o2vx62 : C5391OyIbF7L6XB.eyd3OXAZgV : C5391OyIbF7L6XB.DxDJysLV5r : C5391OyIbF7L6XB.R7N8DF4OVS;
    }

    public static UrlLinkFrame o00ooo(int i, C1913OooOOOo oooOOOo) {
        if (i < 1) {
            return null;
        }
        int OooOOo = oooOOOo.OooOOo();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        oooOOOo.OooO00o(bArr, 0, i2);
        int o0ooOO0 = o0ooOO0(0, OooOOo, bArr);
        String str = new String(bArr, 0, o0ooOO0, o00oO0o(OooOOo));
        int oo000o = oo000o(OooOOo) + o0ooOO0;
        return new UrlLinkFrame("WXXX", str, ooOO(bArr, oo000o, o0ooOOo(bArr, oo000o), C5391OyIbF7L6XB.Wja3o2vx62));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0079, code lost:
        if ((r10 & 1) != 0) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0089, code lost:
        if ((r10 & 128) != 0) goto L_0x008e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x009b A[SYNTHETIC, Splitter:B:48:0x009b] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0097 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean o0OOO0o(oOOO0O0O.o00O00O.C1913OooOOOo r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r18.BsUTWEAMAI()
        L_0x0008:
            int r3 = r18.HISPj7KHQ7()     // Catch:{ all -> 0x0022 }
            r4 = 1
            r5 = r20
            if (r3 < r5) goto L_0x00ae
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L_0x0025
            int r7 = r18.OooO0OO()     // Catch:{ all -> 0x0022 }
            long r8 = r18.OooOo00()     // Catch:{ all -> 0x0022 }
            int r10 = r18.OooOo()     // Catch:{ all -> 0x0022 }
            goto L_0x002f
        L_0x0022:
            r0 = move-exception
            goto L_0x00b2
        L_0x0025:
            int r7 = r18.OooOo0()     // Catch:{ all -> 0x0022 }
            int r8 = r18.OooOo0()     // Catch:{ all -> 0x0022 }
            long r8 = (long) r8
            r10 = r6
        L_0x002f:
            r11 = 0
            if (r7 != 0) goto L_0x003d
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L_0x003d
            if (r10 != 0) goto L_0x003d
            r1.OooOooO(r2)
            return r4
        L_0x003d:
            r7 = 4
            if (r0 != r7) goto L_0x006e
            if (r21 != 0) goto L_0x006e
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L_0x004e
            r1.OooOooO(r2)
            return r6
        L_0x004e:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L_0x006e:
            if (r0 != r7) goto L_0x007e
            r3 = r10 & 64
            if (r3 == 0) goto L_0x0076
            r3 = r4
            goto L_0x0077
        L_0x0076:
            r3 = r6
        L_0x0077:
            r7 = r10 & 1
            if (r7 == 0) goto L_0x007c
            goto L_0x008e
        L_0x007c:
            r4 = r6
            goto L_0x008e
        L_0x007e:
            if (r0 != r3) goto L_0x008c
            r3 = r10 & 32
            if (r3 == 0) goto L_0x0086
            r3 = r4
            goto L_0x0087
        L_0x0086:
            r3 = r6
        L_0x0087:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L_0x007c
            goto L_0x008e
        L_0x008c:
            r3 = r6
            r4 = r3
        L_0x008e:
            if (r4 == 0) goto L_0x0092
            int r3 = r3 + 4
        L_0x0092:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x009b
            r1.OooOooO(r2)
            return r6
        L_0x009b:
            int r3 = r18.HISPj7KHQ7()     // Catch:{ all -> 0x0022 }
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto L_0x00a8
            r1.OooOooO(r2)
            return r6
        L_0x00a8:
            int r3 = (int) r8
            r1.OooOooo(r3)     // Catch:{ all -> 0x0022 }
            goto L_0x0008
        L_0x00ae:
            r1.OooOooO(r2)
            return r4
        L_0x00b2:
            r1.OooOooO(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O.eyd3OXAZgV.o0OOO0o(oOOO0O0O.o00O00O.OooOOOo, int, int, boolean):boolean");
    }

    public static PrivFrame o0OoOo0(int i, C1913OooOOOo oooOOOo) {
        byte[] bArr = new byte[i];
        oooOOOo.OooO00o(bArr, 0, i);
        int o0ooOOo = o0ooOOo(bArr, 0);
        String str = new String(bArr, 0, o0ooOOo, C5391OyIbF7L6XB.Wja3o2vx62);
        int i2 = o0ooOOo + 1;
        return new PrivFrame(str, i <= i2 ? C1919OooOo0o.R7N8DF4OVS : Arrays.copyOfRange(bArr, i2, i));
    }

    public static int o0ooOO0(int i, int i2, byte[] bArr) {
        int o0ooOOo = o0ooOOo(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return o0ooOOo;
        }
        while (o0ooOOo < bArr.length - 1) {
            if ((o0ooOOo - i) % 2 == 0 && bArr[o0ooOOo + 1] == 0) {
                return o0ooOOo;
            }
            o0ooOOo = o0ooOOo(bArr, o0ooOOo + 1);
        }
        return bArr.length;
    }

    public static int o0ooOOo(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static int o0ooOoO(int i, C1913OooOOOo oooOOOo) {
        byte[] DxDJysLV5r = oooOOOo.DxDJysLV5r();
        int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
        int i2 = BsUTWEAMAI;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= BsUTWEAMAI + i) {
                return i;
            }
            if ((DxDJysLV5r[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 255 && DxDJysLV5r[i3] == 0) {
                System.arraycopy(DxDJysLV5r, i2 + 2, DxDJysLV5r, i3, (i - (i2 - BsUTWEAMAI)) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    public static int oo000o(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public static String ooOO(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    public final Metadata OooOOOo(C2240Wja3o2vx62 wja3o2vx62, ByteBuffer byteBuffer) {
        return Ooooo0o(byteBuffer.limit(), byteBuffer.array());
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x009b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x009c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.media3.common.Metadata Ooooo0o(int r13, byte[] r14) {
        /*
            r12 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            oOOO0O0O.o00O00O.OooOOOo r1 = new oOOO0O0O.o00O00O.OooOOOo
            r1.<init>(r14, r13)
            int r13 = r1.HISPj7KHQ7()
            r14 = 2
            java.lang.String r2 = "Id3Decoder"
            r3 = 10
            r4 = 0
            r5 = 1
            r6 = 0
            r7 = 4
            if (r13 >= r3) goto L_0x0021
            java.lang.String r13 = "Data too short to be an ID3 tag"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r2, r13)
        L_0x001e:
            r10 = r6
            goto L_0x0099
        L_0x0021:
            int r13 = r1.OooOo0()
            r8 = 4801587(0x494433, float:6.728456E-39)
            if (r13 == r8) goto L_0x0042
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r8 = "%06X"
            java.lang.String r13 = java.lang.String.format(r8, r13)
            java.lang.String r8 = "Unexpected first three bytes of ID3 tag header: 0x"
            java.lang.String r13 = r8.concat(r13)
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r2, r13)
            goto L_0x001e
        L_0x0042:
            int r13 = r1.OooOOo()
            r1.OooOooo(r5)
            int r8 = r1.OooOOo()
            int r9 = r1.OooOOo0()
            if (r13 != r14) goto L_0x005d
            r10 = r8 & 64
            if (r10 == 0) goto L_0x0084
            java.lang.String r13 = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r2, r13)
            goto L_0x001e
        L_0x005d:
            r10 = 3
            if (r13 != r10) goto L_0x006e
            r10 = r8 & 64
            if (r10 == 0) goto L_0x0084
            int r10 = r1.OooO0OO()
            r1.OooOooo(r10)
            int r10 = r10 + r7
            int r9 = r9 - r10
            goto L_0x0084
        L_0x006e:
            if (r13 != r7) goto L_0x0093
            r10 = r8 & 64
            if (r10 == 0) goto L_0x007e
            int r10 = r1.OooOOo0()
            int r11 = r10 + -4
            r1.OooOooo(r11)
            int r9 = r9 - r10
        L_0x007e:
            r10 = r8 & 16
            if (r10 == 0) goto L_0x0084
            int r9 = r9 + -10
        L_0x0084:
            if (r13 >= r7) goto L_0x008c
            r8 = r8 & 128(0x80, float:1.794E-43)
            if (r8 == 0) goto L_0x008c
            r8 = r5
            goto L_0x008d
        L_0x008c:
            r8 = r4
        L_0x008d:
            oOOO0O0O.o00O.Wja3o2vx62 r10 = new oOOO0O0O.o00O.Wja3o2vx62
            r10.<init>(r13, r8, r9)
            goto L_0x0099
        L_0x0093:
            java.lang.String r8 = "Skipped ID3 tag with unsupported majorVersion="
            oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r13, r8, r2)
            goto L_0x001e
        L_0x0099:
            if (r10 != 0) goto L_0x009c
            return r6
        L_0x009c:
            int r13 = r1.BsUTWEAMAI()
            int r8 = r10.majorVersion
            if (r8 != r14) goto L_0x00a7
            r3 = 6
        L_0x00a7:
            int r14 = r10.framesSize
            boolean r8 = r10.isUnsynchronized
            if (r8 == 0) goto L_0x00b9
            int r14 = r10.framesSize
            int r14 = o0ooOoO(r14, r1)
        L_0x00b9:
            int r13 = r13 + r14
            r1.OooOoo(r13)
            int r13 = r10.majorVersion
            boolean r13 = o0OOO0o(r1, r13, r3, r4)
            if (r13 != 0) goto L_0x00eb
            int r13 = r10.majorVersion
            if (r13 != r7) goto L_0x00d5
            boolean r13 = o0OOO0o(r1, r7, r3, r5)
            if (r13 == 0) goto L_0x00d5
            r4 = r5
            goto L_0x00eb
        L_0x00d5:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Failed to validate ID3 tag with majorVersion="
            r13.<init>(r14)
            int r14 = r10.majorVersion
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r2, r13)
            return r6
        L_0x00eb:
            int r13 = r1.HISPj7KHQ7()
            if (r13 < r3) goto L_0x0101
            int r13 = r10.majorVersion
            oOOO0O0O.o00O.HISPj7KHQ7 r14 = r12.framePredicate
            androidx.media3.extractor.metadata.id3.Id3Frame r13 = Oooooo(r13, r1, r4, r3, r14)
            if (r13 == 0) goto L_0x00eb
            r0.add(r13)
            goto L_0x00eb
        L_0x0101:
            androidx.media3.common.Metadata r13 = new androidx.media3.common.Metadata
            r13.<init>((java.util.List) r0)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O.eyd3OXAZgV.Ooooo0o(int, byte[]):androidx.media3.common.Metadata");
    }
}
