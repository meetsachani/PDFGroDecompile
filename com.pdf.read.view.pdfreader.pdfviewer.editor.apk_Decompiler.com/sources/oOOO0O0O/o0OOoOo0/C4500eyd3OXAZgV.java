package oOOO0O0O.o0OOooo0;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0OOoOo.C4430OooOo0;
import oOOO0O0O.o0OOoo0o.C4486DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOooo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4500eyd3OXAZgV extends DxDJysLV5r {
    private static final int FRAME_FLAG_V3_HAS_GROUP_IDENTIFIER = 32;
    private static final int FRAME_FLAG_V3_IS_COMPRESSED = 128;
    private static final int FRAME_FLAG_V3_IS_ENCRYPTED = 64;
    private static final int FRAME_FLAG_V4_HAS_DATA_LENGTH = 1;
    private static final int FRAME_FLAG_V4_HAS_GROUP_IDENTIFIER = 64;
    private static final int FRAME_FLAG_V4_IS_COMPRESSED = 8;
    private static final int FRAME_FLAG_V4_IS_ENCRYPTED = 4;
    private static final int FRAME_FLAG_V4_IS_UNSYNCHRONIZED = 2;
    public static final C4430OooOo0 HISPj7KHQ7 = new C4430OooOo0(7);
    private static final int ID3_TEXT_ENCODING_ISO_8859_1 = 0;
    private static final int ID3_TEXT_ENCODING_UTF_16 = 1;
    private static final int ID3_TEXT_ENCODING_UTF_16BE = 2;
    private static final int ID3_TEXT_ENCODING_UTF_8 = 3;
    private static final String TAG = "Id3Decoder";
    @Nullable
    private final C4498HISPj7KHQ7 framePredicate;

    public C4500eyd3OXAZgV(C4498HISPj7KHQ7 hISPj7KHQ7) {
        this.framePredicate = hISPj7KHQ7;
    }

    public static PrivFrame Oooo(int i, C4643OooOoo0 oooOoo0) {
        byte[] bArr = new byte[i];
        oooOoo0.OyIbF7L6XB(bArr, 0, i);
        int OoooOoO = OoooOoO(bArr, 0);
        String str = new String(bArr, 0, OoooOoO, "ISO-8859-1");
        int i2 = OoooOoO + 1;
        return new PrivFrame(str, i <= i2 ? C4650Oooo0o0.R7N8DF4OVS : Arrays.copyOfRange(bArr, i2, i));
    }

    public static ApicFrame Oooo0(C4643OooOoo0 oooOoo0, int i, int i2) {
        int i3;
        String str;
        int OooOOOo = oooOoo0.OooOOOo();
        String OoooOOO = OoooOOO(OooOOOo);
        int i4 = i - 1;
        byte[] bArr = new byte[i4];
        oooOoo0.OyIbF7L6XB(bArr, 0, i4);
        if (i2 == 2) {
            str = "image/" + C5362HISPj7KHQ7.eyd3OXAZgV(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            i3 = 2;
        } else {
            i3 = OoooOoO(bArr, 0);
            str = C5362HISPj7KHQ7.eyd3OXAZgV(new String(bArr, 0, i3, "ISO-8859-1"));
            if (str.indexOf(47) == -1) {
                str = "image/".concat(str);
            }
        }
        byte b2 = bArr[i3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i5 = i3 + 2;
        int OoooOo0 = OoooOo0(bArr, i5, OooOOOo);
        String str2 = new String(bArr, i5, OoooOo0 - i5, OoooOOO);
        int o000oOoO = o000oOoO(OooOOOo) + OoooOo0;
        return new ApicFrame(str, str2, b2, i4 <= o000oOoO ? C4650Oooo0o0.R7N8DF4OVS : Arrays.copyOfRange(bArr, o000oOoO, i4));
    }

    public static ChapterFrame Oooo0O0(C4643OooOoo0 oooOoo0, int i, int i2, boolean z, int i3, C4498HISPj7KHQ7 hISPj7KHQ7) {
        C4643OooOoo0 oooOoo02 = oooOoo0;
        int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
        int OoooOoO = OoooOoO(oooOoo0.DxDJysLV5r(), BsUTWEAMAI);
        String str = new String(oooOoo0.DxDJysLV5r(), BsUTWEAMAI, OoooOoO - BsUTWEAMAI, "ISO-8859-1");
        oooOoo0.OooOoOO(OoooOoO + 1);
        int OooO00o = oooOoo0.OooO00o();
        int OooO00o2 = oooOoo0.OooO00o();
        long OooOOo = oooOoo0.OooOOo();
        long j = OooOOo == 4294967295L ? -1 : OooOOo;
        long OooOOo2 = oooOoo0.OooOOo();
        long j2 = OooOOo2 == 4294967295L ? -1 : OooOOo2;
        ArrayList arrayList = new ArrayList();
        int i4 = BsUTWEAMAI + i;
        while (oooOoo0.BsUTWEAMAI() < i4) {
            Id3Frame Oooo0o = Oooo0o(i2, oooOoo0, z, i3, hISPj7KHQ7);
            if (Oooo0o != null) {
                arrayList.add(Oooo0o);
            }
        }
        return new ChapterFrame(str, OooO00o, OooO00o2, j, j2, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    public static ChapterTocFrame Oooo0OO(C4643OooOoo0 oooOoo0, int i, int i2, boolean z, int i3, C4498HISPj7KHQ7 hISPj7KHQ7) {
        C4643OooOoo0 oooOoo02 = oooOoo0;
        int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
        int OoooOoO = OoooOoO(oooOoo0.DxDJysLV5r(), BsUTWEAMAI);
        String str = new String(oooOoo0.DxDJysLV5r(), BsUTWEAMAI, OoooOoO - BsUTWEAMAI, "ISO-8859-1");
        oooOoo02.OooOoOO(OoooOoO + 1);
        int OooOOOo = oooOoo0.OooOOOo();
        boolean z2 = (OooOOOo & 2) != 0;
        boolean z3 = (OooOOOo & 1) != 0;
        int OooOOOo2 = oooOoo0.OooOOOo();
        String[] strArr = new String[OooOOOo2];
        for (int i4 = 0; i4 < OooOOOo2; i4++) {
            int BsUTWEAMAI2 = oooOoo0.BsUTWEAMAI();
            int OoooOoO2 = OoooOoO(oooOoo0.DxDJysLV5r(), BsUTWEAMAI2);
            strArr[i4] = new String(oooOoo0.DxDJysLV5r(), BsUTWEAMAI2, OoooOoO2 - BsUTWEAMAI2, "ISO-8859-1");
            oooOoo02.OooOoOO(OoooOoO2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = BsUTWEAMAI + i;
        while (oooOoo0.BsUTWEAMAI() < i5) {
            Id3Frame Oooo0o = Oooo0o(i2, oooOoo02, z, i3, hISPj7KHQ7);
            if (Oooo0o != null) {
                arrayList.add(Oooo0o);
            }
        }
        return new ChapterTocFrame(str, z2, z3, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:132:0x018d, code lost:
        if (r14 == 67) goto L_0x018f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.exoplayer2.metadata.id3.Id3Frame Oooo0o(int r19, oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r20, boolean r21, int r22, oOOO0O0O.o0OOooo0.C4498HISPj7KHQ7 r23) {
        /*
            r0 = r19
            r7 = r20
            java.lang.String r8 = "Failed to decode frame: id="
            int r9 = r20.OooOOOo()
            int r10 = r20.OooOOOo()
            int r11 = r20.OooOOOo()
            r13 = 3
            if (r0 < r13) goto L_0x001b
            int r1 = r20.OooOOOo()
            r14 = r1
            goto L_0x001c
        L_0x001b:
            r14 = 0
        L_0x001c:
            r15 = 4
            if (r0 != r15) goto L_0x003f
            int r1 = r20.OooOo00()
            if (r21 != 0) goto L_0x003c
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
        L_0x003c:
            r16 = r1
            goto L_0x004b
        L_0x003f:
            if (r0 != r13) goto L_0x0046
            int r1 = r20.OooOo00()
            goto L_0x003c
        L_0x0046:
            int r1 = r20.OooOOoo()
            goto L_0x003c
        L_0x004b:
            if (r0 < r13) goto L_0x0053
            int r1 = r20.OooOo0O()
            r6 = r1
            goto L_0x0054
        L_0x0053:
            r6 = 0
        L_0x0054:
            r17 = 0
            if (r9 != 0) goto L_0x006a
            if (r10 != 0) goto L_0x006a
            if (r11 != 0) goto L_0x006a
            if (r14 != 0) goto L_0x006a
            if (r16 != 0) goto L_0x006a
            if (r6 != 0) goto L_0x006a
            int r0 = r20.R7N8DF4OVS()
            r7.OooOoOO(r0)
            return r17
        L_0x006a:
            int r1 = r20.BsUTWEAMAI()
            int r5 = r1 + r16
            int r1 = r20.R7N8DF4OVS()
            java.lang.String r4 = "Id3Decoder"
            if (r5 <= r1) goto L_0x0085
            java.lang.String r0 = "Frame size exceeds remaining tag data"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r4, r0)
            int r0 = r20.R7N8DF4OVS()
            r7.OooOoOO(r0)
            return r17
        L_0x0085:
            if (r23 == 0) goto L_0x009d
            r1 = r23
            r2 = r19
            r3 = r9
            r18 = r4
            r4 = r10
            r12 = r5
            r5 = r11
            r15 = r6
            r6 = r14
            boolean r1 = r1.evaluate(r2, r3, r4, r5, r6)
            if (r1 != 0) goto L_0x00a1
            r7.OooOoOO(r12)
            return r17
        L_0x009d:
            r18 = r4
            r12 = r5
            r15 = r6
        L_0x00a1:
            r1 = 1
            if (r0 != r13) goto L_0x00bc
            r2 = r15 & 128(0x80, float:1.794E-43)
            if (r2 == 0) goto L_0x00aa
            r2 = r1
            goto L_0x00ab
        L_0x00aa:
            r2 = 0
        L_0x00ab:
            r3 = r15 & 64
            if (r3 == 0) goto L_0x00b1
            r3 = r1
            goto L_0x00b2
        L_0x00b1:
            r3 = 0
        L_0x00b2:
            r4 = r15 & 32
            if (r4 == 0) goto L_0x00b8
            r4 = r1
            goto L_0x00b9
        L_0x00b8:
            r4 = 0
        L_0x00b9:
            r6 = r2
            r5 = 0
            goto L_0x00e6
        L_0x00bc:
            r2 = 4
            if (r0 != r2) goto L_0x00e1
            r2 = r15 & 64
            if (r2 == 0) goto L_0x00c5
            r4 = r1
            goto L_0x00c6
        L_0x00c5:
            r4 = 0
        L_0x00c6:
            r2 = r15 & 8
            if (r2 == 0) goto L_0x00cc
            r2 = r1
            goto L_0x00cd
        L_0x00cc:
            r2 = 0
        L_0x00cd:
            r3 = r15 & 4
            if (r3 == 0) goto L_0x00d3
            r3 = r1
            goto L_0x00d4
        L_0x00d3:
            r3 = 0
        L_0x00d4:
            r5 = r15 & 2
            if (r5 == 0) goto L_0x00da
            r5 = r1
            goto L_0x00db
        L_0x00da:
            r5 = 0
        L_0x00db:
            r6 = r15 & 1
            if (r6 == 0) goto L_0x00e5
            r6 = r1
            goto L_0x00e6
        L_0x00e1:
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
        L_0x00e5:
            r6 = 0
        L_0x00e6:
            if (r2 != 0) goto L_0x00ea
            if (r3 == 0) goto L_0x00ee
        L_0x00ea:
            r2 = r18
            goto L_0x0227
        L_0x00ee:
            if (r4 == 0) goto L_0x00f5
            int r16 = r16 + -1
            r7.OooOoo0(r1)
        L_0x00f5:
            if (r6 == 0) goto L_0x00fd
            int r16 = r16 + -4
            r1 = 4
            r7.OooOoo0(r1)
        L_0x00fd:
            r1 = r16
            if (r5 == 0) goto L_0x0105
            int r1 = OoooOoo(r1, r7)
        L_0x0105:
            r13 = r1
            r1 = 2
            r2 = 84
            r3 = 88
            if (r9 != r2) goto L_0x0122
            if (r10 != r3) goto L_0x0122
            if (r11 != r3) goto L_0x0122
            if (r0 == r1) goto L_0x0115
            if (r14 != r3) goto L_0x0122
        L_0x0115:
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1 = OoooO0O(r13, r7)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            goto L_0x01f7
        L_0x011b:
            r0 = move-exception
            goto L_0x0223
        L_0x011e:
            r2 = r18
            goto L_0x021a
        L_0x0122:
            if (r9 != r2) goto L_0x012e
            java.lang.String r1 = OoooOOo(r0, r9, r10, r11, r14)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1 = OoooO0(r13, r1, r7)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            goto L_0x01f7
        L_0x012e:
            r4 = 87
            if (r9 != r4) goto L_0x0140
            if (r10 != r3) goto L_0x0140
            if (r11 != r3) goto L_0x0140
            if (r0 == r1) goto L_0x013a
            if (r14 != r3) goto L_0x0140
        L_0x013a:
            com.google.android.exoplayer2.metadata.id3.UrlLinkFrame r1 = OoooOO0(r13, r7)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            goto L_0x01f7
        L_0x0140:
            if (r9 != r4) goto L_0x014c
            java.lang.String r1 = OoooOOo(r0, r9, r10, r11, r14)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            com.google.android.exoplayer2.metadata.id3.UrlLinkFrame r1 = OoooO(r13, r1, r7)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            goto L_0x01f7
        L_0x014c:
            r3 = 73
            r4 = 80
            if (r9 != r4) goto L_0x0162
            r5 = 82
            if (r10 != r5) goto L_0x0162
            if (r11 != r3) goto L_0x0162
            r5 = 86
            if (r14 != r5) goto L_0x0162
            com.google.android.exoplayer2.metadata.id3.PrivFrame r1 = Oooo(r13, r7)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            goto L_0x01f7
        L_0x0162:
            r5 = 71
            r6 = 79
            if (r9 != r5) goto L_0x017a
            r5 = 69
            if (r10 != r5) goto L_0x017a
            if (r11 != r6) goto L_0x017a
            r5 = 66
            if (r14 == r5) goto L_0x0174
            if (r0 != r1) goto L_0x017a
        L_0x0174:
            com.google.android.exoplayer2.metadata.id3.GeobFrame r1 = Oooo0oO(r13, r7)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            goto L_0x01f7
        L_0x017a:
            r5 = 65
            r15 = 67
            if (r0 != r1) goto L_0x0187
            if (r9 != r4) goto L_0x0195
            if (r10 != r3) goto L_0x0195
            if (r11 != r15) goto L_0x0195
            goto L_0x018f
        L_0x0187:
            if (r9 != r5) goto L_0x0195
            if (r10 != r4) goto L_0x0195
            if (r11 != r3) goto L_0x0195
            if (r14 != r15) goto L_0x0195
        L_0x018f:
            com.google.android.exoplayer2.metadata.id3.ApicFrame r1 = Oooo0(r7, r13, r0)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            goto L_0x01f7
        L_0x0195:
            r3 = 77
            if (r9 != r15) goto L_0x01a6
            if (r10 != r6) goto L_0x01a6
            if (r11 != r3) goto L_0x01a6
            if (r14 == r3) goto L_0x01a1
            if (r0 != r1) goto L_0x01a6
        L_0x01a1:
            com.google.android.exoplayer2.metadata.id3.CommentFrame r1 = Oooo0o0(r13, r7)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            goto L_0x01f7
        L_0x01a6:
            if (r9 != r15) goto L_0x01c0
            r1 = 72
            if (r10 != r1) goto L_0x01c0
            if (r11 != r5) goto L_0x01c0
            if (r14 != r4) goto L_0x01c0
            r1 = r20
            r2 = r13
            r3 = r19
            r4 = r21
            r5 = r22
            r6 = r23
            com.google.android.exoplayer2.metadata.id3.ChapterFrame r1 = Oooo0O0(r1, r2, r3, r4, r5, r6)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            goto L_0x01f7
        L_0x01c0:
            if (r9 != r15) goto L_0x01d8
            if (r10 != r2) goto L_0x01d8
            if (r11 != r6) goto L_0x01d8
            if (r14 != r15) goto L_0x01d8
            r1 = r20
            r2 = r13
            r3 = r19
            r4 = r21
            r5 = r22
            r6 = r23
            com.google.android.exoplayer2.metadata.id3.ChapterTocFrame r1 = Oooo0OO(r1, r2, r3, r4, r5, r6)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            goto L_0x01f7
        L_0x01d8:
            if (r9 != r3) goto L_0x01e7
            r1 = 76
            if (r10 != r1) goto L_0x01e7
            if (r11 != r1) goto L_0x01e7
            if (r14 != r2) goto L_0x01e7
            com.google.android.exoplayer2.metadata.id3.MlltFrame r1 = Oooo0oo(r13, r7)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            goto L_0x01f7
        L_0x01e7:
            java.lang.String r1 = OoooOOo(r0, r9, r10, r11, r14)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            byte[] r2 = new byte[r13]     // Catch:{ UnsupportedEncodingException -> 0x011e }
            r3 = 0
            r7.OyIbF7L6XB(r2, r3, r13)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            com.google.android.exoplayer2.metadata.id3.BinaryFrame r3 = new com.google.android.exoplayer2.metadata.id3.BinaryFrame     // Catch:{ UnsupportedEncodingException -> 0x011e }
            r3.<init>(r1, r2)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            r1 = r3
        L_0x01f7:
            if (r1 != 0) goto L_0x0216
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ UnsupportedEncodingException -> 0x011e }
            r2.<init>(r8)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            java.lang.String r0 = OoooOOo(r0, r9, r10, r11, r14)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            r2.append(r0)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            java.lang.String r0 = ", frameSize="
            r2.append(r0)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            r2.append(r13)     // Catch:{ UnsupportedEncodingException -> 0x011e }
            java.lang.String r0 = r2.toString()     // Catch:{ UnsupportedEncodingException -> 0x011e }
            r2 = r18
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r2, r0)     // Catch:{ UnsupportedEncodingException -> 0x021a }
        L_0x0216:
            r7.OooOoOO(r12)
            return r1
        L_0x021a:
            java.lang.String r0 = "Unsupported character encoding"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r2, r0)     // Catch:{ all -> 0x011b }
            r7.OooOoOO(r12)
            return r17
        L_0x0223:
            r7.OooOoOO(r12)
            throw r0
        L_0x0227:
            java.lang.String r0 = "Skipping unsupported compressed or encrypted frame"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r2, r0)
            r7.OooOoOO(r12)
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOooo0.C4500eyd3OXAZgV.Oooo0o(int, oOOO0O0O.o0Oo0Oo.OooOoo0, boolean, int, oOOO0O0O.o0OOooo0.HISPj7KHQ7):com.google.android.exoplayer2.metadata.id3.Id3Frame");
    }

    public static CommentFrame Oooo0o0(int i, C4643OooOoo0 oooOoo0) {
        if (i < 4) {
            return null;
        }
        int OooOOOo = oooOoo0.OooOOOo();
        String OoooOOO = OoooOOO(OooOOOo);
        byte[] bArr = new byte[3];
        oooOoo0.OyIbF7L6XB(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        oooOoo0.OyIbF7L6XB(bArr2, 0, i2);
        int OoooOo0 = OoooOo0(bArr2, 0, OooOOOo);
        String str2 = new String(bArr2, 0, OoooOo0, OoooOOO);
        int o000oOoO = o000oOoO(OooOOOo) + OoooOo0;
        return new CommentFrame(str, str2, OoooO00(bArr2, o000oOoO, OoooOo0(bArr2, o000oOoO, OooOOOo), OoooOOO));
    }

    public static GeobFrame Oooo0oO(int i, C4643OooOoo0 oooOoo0) {
        int OooOOOo = oooOoo0.OooOOOo();
        String OoooOOO = OoooOOO(OooOOOo);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        oooOoo0.OyIbF7L6XB(bArr, 0, i2);
        int OoooOoO = OoooOoO(bArr, 0);
        String str = new String(bArr, 0, OoooOoO, "ISO-8859-1");
        int i3 = OoooOoO + 1;
        int OoooOo0 = OoooOo0(bArr, i3, OooOOOo);
        String OoooO00 = OoooO00(bArr, i3, OoooOo0, OoooOOO);
        int o000oOoO = o000oOoO(OooOOOo) + OoooOo0;
        int OoooOo02 = OoooOo0(bArr, o000oOoO, OooOOOo);
        String OoooO002 = OoooO00(bArr, o000oOoO, OoooOo02, OoooOOO);
        int o000oOoO2 = o000oOoO(OooOOOo) + OoooOo02;
        return new GeobFrame(str, OoooO00, OoooO002, i2 <= o000oOoO2 ? C4650Oooo0o0.R7N8DF4OVS : Arrays.copyOfRange(bArr, o000oOoO2, i2));
    }

    public static MlltFrame Oooo0oo(int i, C4643OooOoo0 oooOoo0) {
        int OooOo0O = oooOoo0.OooOo0O();
        int OooOOoo = oooOoo0.OooOOoo();
        int OooOOoo2 = oooOoo0.OooOOoo();
        int OooOOOo = oooOoo0.OooOOOo();
        int OooOOOo2 = oooOoo0.OooOOOo();
        C4641OooOoOO oooOoOO = new C4641OooOoOO();
        oooOoOO.OooO0O0(oooOoo0.DxDJysLV5r(), oooOoo0.R7N8DF4OVS());
        oooOoOO.OooO0OO(oooOoo0.BsUTWEAMAI() * 8);
        int i2 = ((i - 10) * 8) / (OooOOOo + OooOOOo2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int SJowARcXwM = oooOoOO.SJowARcXwM(OooOOOo);
            int SJowARcXwM2 = oooOoOO.SJowARcXwM(OooOOOo2);
            iArr[i3] = SJowARcXwM;
            iArr2[i3] = SJowARcXwM2;
        }
        return new MlltFrame(OooOo0O, OooOOoo, OooOOoo2, iArr, iArr2);
    }

    public static UrlLinkFrame OoooO(int i, String str, C4643OooOoo0 oooOoo0) {
        byte[] bArr = new byte[i];
        oooOoo0.OyIbF7L6XB(bArr, 0, i);
        return new UrlLinkFrame(str, (String) null, new String(bArr, 0, OoooOoO(bArr, 0), "ISO-8859-1"));
    }

    public static TextInformationFrame OoooO0(int i, String str, C4643OooOoo0 oooOoo0) {
        if (i < 1) {
            return null;
        }
        int OooOOOo = oooOoo0.OooOOOo();
        String OoooOOO = OoooOOO(OooOOOo);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        oooOoo0.OyIbF7L6XB(bArr, 0, i2);
        return new TextInformationFrame(str, (String) null, new String(bArr, 0, OoooOo0(bArr, 0, OooOOOo), OoooOOO));
    }

    public static String OoooO00(byte[] bArr, int i, int i2, String str) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, str);
    }

    public static TextInformationFrame OoooO0O(int i, C4643OooOoo0 oooOoo0) {
        if (i < 1) {
            return null;
        }
        int OooOOOo = oooOoo0.OooOOOo();
        String OoooOOO = OoooOOO(OooOOOo);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        oooOoo0.OyIbF7L6XB(bArr, 0, i2);
        int OoooOo0 = OoooOo0(bArr, 0, OooOOOo);
        String str = new String(bArr, 0, OoooOo0, OoooOOO);
        int o000oOoO = o000oOoO(OooOOOo) + OoooOo0;
        return new TextInformationFrame("TXXX", str, OoooO00(bArr, o000oOoO, OoooOo0(bArr, o000oOoO, OooOOOo), OoooOOO));
    }

    public static UrlLinkFrame OoooOO0(int i, C4643OooOoo0 oooOoo0) {
        if (i < 1) {
            return null;
        }
        int OooOOOo = oooOoo0.OooOOOo();
        String OoooOOO = OoooOOO(OooOOOo);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        oooOoo0.OyIbF7L6XB(bArr, 0, i2);
        int OoooOo0 = OoooOo0(bArr, 0, OooOOOo);
        String str = new String(bArr, 0, OoooOo0, OoooOOO);
        int o000oOoO = o000oOoO(OooOOOo) + OoooOo0;
        return new UrlLinkFrame("WXXX", str, OoooO00(bArr, o000oOoO, OoooOoO(bArr, o000oOoO), "ISO-8859-1"));
    }

    public static String OoooOOO(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "ISO-8859-1" : C.UTF8_NAME : "UTF-16BE" : C.UTF16_NAME;
    }

    public static String OoooOOo(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}) : String.format(Locale.US, "%c%c%c%c", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)});
    }

    public static int OoooOo0(byte[] bArr, int i, int i2) {
        int OoooOoO = OoooOoO(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return OoooOoO;
        }
        while (OoooOoO < bArr.length - 1) {
            if ((OoooOoO - i) % 2 == 0 && bArr[OoooOoO + 1] == 0) {
                return OoooOoO;
            }
            OoooOoO = OoooOoO(bArr, OoooOoO + 1);
        }
        return bArr.length;
    }

    public static int OoooOoO(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static int OoooOoo(int i, C4643OooOoo0 oooOoo0) {
        byte[] DxDJysLV5r = oooOoo0.DxDJysLV5r();
        int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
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
    public static boolean Ooooo00(oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r18, int r19, int r20, boolean r21) {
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
            int r7 = r18.OooO00o()     // Catch:{ all -> 0x0022 }
            long r8 = r18.OooOOo()     // Catch:{ all -> 0x0022 }
            int r10 = r18.OooOo0O()     // Catch:{ all -> 0x0022 }
            goto L_0x002f
        L_0x0022:
            r0 = move-exception
            goto L_0x00b2
        L_0x0025:
            int r7 = r18.OooOOoo()     // Catch:{ all -> 0x0022 }
            int r8 = r18.OooOOoo()     // Catch:{ all -> 0x0022 }
            long r8 = (long) r8
            r10 = r6
        L_0x002f:
            r11 = 0
            if (r7 != 0) goto L_0x003d
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L_0x003d
            if (r10 != 0) goto L_0x003d
            r1.OooOoOO(r2)
            return r4
        L_0x003d:
            r7 = 4
            if (r0 != r7) goto L_0x006e
            if (r21 != 0) goto L_0x006e
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L_0x004e
            r1.OooOoOO(r2)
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
            r1.OooOoOO(r2)
            return r6
        L_0x009b:
            int r3 = r18.HISPj7KHQ7()     // Catch:{ all -> 0x0022 }
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto L_0x00a8
            r1.OooOoOO(r2)
            return r6
        L_0x00a8:
            int r3 = (int) r8
            r1.OooOoo0(r3)     // Catch:{ all -> 0x0022 }
            goto L_0x0008
        L_0x00ae:
            r1.OooOoOO(r2)
            return r4
        L_0x00b2:
            r1.OooOoOO(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOooo0.C4500eyd3OXAZgV.Ooooo00(oOOO0O0O.o0Oo0Oo.OooOoo0, int, int, boolean):boolean");
    }

    public static int o000oOoO(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public final Metadata OooO0O0(C4486DxDJysLV5r dxDJysLV5r, ByteBuffer byteBuffer) {
        return Oooo00o(byteBuffer.limit(), byteBuffer.array());
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x009b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x009c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.exoplayer2.metadata.Metadata Oooo00o(int r13, byte[] r14) {
        /*
            r12 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = new oOOO0O0O.o0Oo0Oo.OooOoo0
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
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r2, r13)
        L_0x001e:
            r10 = r6
            goto L_0x0099
        L_0x0021:
            int r13 = r1.OooOOoo()
            r8 = 4801587(0x494433, float:6.728456E-39)
            if (r13 == r8) goto L_0x0042
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r8 = "%06X"
            java.lang.String r13 = java.lang.String.format(r8, r13)
            java.lang.String r8 = "Unexpected first three bytes of ID3 tag header: 0x"
            java.lang.String r13 = r8.concat(r13)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r2, r13)
            goto L_0x001e
        L_0x0042:
            int r13 = r1.OooOOOo()
            r1.OooOoo0(r5)
            int r8 = r1.OooOOOo()
            int r9 = r1.OooOOOO()
            if (r13 != r14) goto L_0x005d
            r10 = r8 & 64
            if (r10 == 0) goto L_0x0084
            java.lang.String r13 = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r2, r13)
            goto L_0x001e
        L_0x005d:
            r10 = 3
            if (r13 != r10) goto L_0x006e
            r10 = r8 & 64
            if (r10 == 0) goto L_0x0084
            int r10 = r1.OooO00o()
            r1.OooOoo0(r10)
            int r10 = r10 + r7
            int r9 = r9 - r10
            goto L_0x0084
        L_0x006e:
            if (r13 != r7) goto L_0x0093
            r10 = r8 & 64
            if (r10 == 0) goto L_0x007e
            int r10 = r1.OooOOOO()
            int r11 = r10 + -4
            r1.OooOoo0(r11)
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
            oOOO0O0O.o0OOooo0.Wja3o2vx62 r10 = new oOOO0O0O.o0OOooo0.Wja3o2vx62
            r10.<init>(r13, r8, r9)
            goto L_0x0099
        L_0x0093:
            java.lang.String r8 = "Skipped ID3 tag with unsupported majorVersion="
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r13, r8, r2)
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
            int r14 = OoooOoo(r14, r1)
        L_0x00b9:
            int r13 = r13 + r14
            r1.OooOoO(r13)
            int r13 = r10.majorVersion
            boolean r13 = Ooooo00(r1, r13, r3, r4)
            if (r13 != 0) goto L_0x00eb
            int r13 = r10.majorVersion
            if (r13 != r7) goto L_0x00d5
            boolean r13 = Ooooo00(r1, r7, r3, r5)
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
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r2, r13)
            return r6
        L_0x00eb:
            int r13 = r1.HISPj7KHQ7()
            if (r13 < r3) goto L_0x0101
            int r13 = r10.majorVersion
            oOOO0O0O.o0OOooo0.HISPj7KHQ7 r14 = r12.framePredicate
            com.google.android.exoplayer2.metadata.id3.Id3Frame r13 = Oooo0o(r13, r1, r4, r3, r14)
            if (r13 == 0) goto L_0x00eb
            r0.add(r13)
            goto L_0x00eb
        L_0x0101:
            com.google.android.exoplayer2.metadata.Metadata r13 = new com.google.android.exoplayer2.metadata.Metadata
            r13.<init>((java.util.List) r0)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOooo0.C4500eyd3OXAZgV.Oooo00o(int, byte[]):com.google.android.exoplayer2.metadata.Metadata");
    }
}
