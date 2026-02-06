package oOOO0O0O.o00O0oO;

import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2178OooO0oo;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2202Oooo0O0;
import oOOO0O0O.o00OO0O.OooOO0O;

/* renamed from: oOOO0O0O.o00O0oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2237Wja3o2vx62 implements C2185OooOOOo {
    private static final long EXIF_HEADER = 1165519206;
    private static final int EXIF_ID_CODE_LENGTH = 6;
    private static final String HEADER_XMP_APP1 = "http://ns.adobe.com/xap/1.0/";
    private static final int MARKER_APP0 = 65504;
    private static final int MARKER_APP1 = 65505;
    private static final int MARKER_SOI = 65496;
    private static final int MARKER_SOS = 65498;
    private static final int STATE_ENDED = 6;
    private static final int STATE_READING_MARKER = 0;
    private static final int STATE_READING_MOTION_PHOTO_VIDEO = 5;
    private static final int STATE_READING_SEGMENT = 2;
    private static final int STATE_READING_SEGMENT_LENGTH = 1;
    private static final int STATE_SNIFFING_MOTION_PHOTO_VIDEO = 4;
    private C2186OooOOo extractorOutput;
    private C2187OooOOo0 lastExtractorInput;
    private int marker;
    private MotionPhotoMetadata motionPhotoMetadata;
    private OooOO0O mp4Extractor;
    private BsUTWEAMAI mp4ExtractorStartOffsetExtractorInput;
    private long mp4StartPosition = -1;
    private final C1913OooOOOo scratch = new C1913OooOOOo(6);
    private int segmentLength;
    private int state;

    public final void HISPj7KHQ7() {
        C2186OooOOo oooOOo = this.extractorOutput;
        oooOOo.getClass();
        oooOOo.endTracks();
        this.extractorOutput.SJowARcXwM(new C2202Oooo0O0(C.TIME_UNSET));
        this.state = 6;
    }

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        C2178OooO0oo oooO0oo = (C2178OooO0oo) oooOOo0;
        if (cWbN6pumKk(oooO0oo) != MARKER_SOI) {
            return false;
        }
        int cWbN6pumKk = cWbN6pumKk(oooO0oo);
        this.marker = cWbN6pumKk;
        if (cWbN6pumKk == MARKER_APP0) {
            this.scratch.OooOoOO(2);
            oooO0oo.peekFully(this.scratch.DxDJysLV5r(), 0, 2, false);
            oooO0oo.advancePeekPosition(this.scratch.OooOo() - 2, false);
            this.marker = cWbN6pumKk(oooO0oo);
        }
        if (this.marker != MARKER_APP1) {
            return false;
        }
        oooO0oo.advancePeekPosition(2, false);
        this.scratch.OooOoOO(6);
        oooO0oo.peekFully(this.scratch.DxDJysLV5r(), 0, 6, false);
        return this.scratch.OooOo00() == EXIF_HEADER && this.scratch.OooOo() == 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:79:0x0187  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int Wja3o2vx62(oOOO0O0O.o00O0OoO.C2187OooOOo0 r27, oOOO0O0O.o00O0OoO.C2201Oooo00o r28) {
        /*
            r26 = this;
            r0 = r26
            r1 = r27
            r2 = r28
            r3 = -1
            r4 = 0
            r5 = 1
            int r6 = r0.state
            r7 = -1
            r9 = 4
            r10 = 2
            if (r6 == 0) goto L_0x01ae
            if (r6 == r5) goto L_0x0194
            if (r6 == r10) goto L_0x00d2
            r7 = 5
            if (r6 == r9) goto L_0x004c
            if (r6 == r7) goto L_0x0024
            r1 = 6
            if (r6 != r1) goto L_0x001e
            return r3
        L_0x001e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x0024:
            oOOO0O0O.o00O0oO.BsUTWEAMAI r3 = r0.mp4ExtractorStartOffsetExtractorInput
            if (r3 == 0) goto L_0x002c
            oOOO0O0O.o00O0OoO.OooOOo0 r3 = r0.lastExtractorInput
            if (r1 == r3) goto L_0x0037
        L_0x002c:
            r0.lastExtractorInput = r1
            oOOO0O0O.o00O0oO.BsUTWEAMAI r3 = new oOOO0O0O.o00O0oO.BsUTWEAMAI
            long r6 = r0.mp4StartPosition
            r3.<init>(r1, r6)
            r0.mp4ExtractorStartOffsetExtractorInput = r3
        L_0x0037:
            oOOO0O0O.o00OO0O.OooOO0O r1 = r0.mp4Extractor
            r1.getClass()
            oOOO0O0O.o00O0oO.BsUTWEAMAI r3 = r0.mp4ExtractorStartOffsetExtractorInput
            int r1 = r1.Wja3o2vx62(r3, r2)
            if (r1 != r5) goto L_0x004b
            long r3 = r2.HISPj7KHQ7
            long r5 = r0.mp4StartPosition
            long r3 = r3 + r5
            r2.HISPj7KHQ7 = r3
        L_0x004b:
            return r1
        L_0x004c:
            long r10 = r27.getPosition()
            long r12 = r0.mp4StartPosition
            int r3 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r3 == 0) goto L_0x0059
            r2.HISPj7KHQ7 = r12
            return r5
        L_0x0059:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            byte[] r2 = r2.DxDJysLV5r()
            boolean r2 = r1.peekFully(r2, r4, r5, r5)
            if (r2 != 0) goto L_0x0069
            r26.HISPj7KHQ7()
            goto L_0x00d1
        L_0x0069:
            r27.resetPeekPosition()
            oOOO0O0O.o00OO0O.OooOO0O r2 = r0.mp4Extractor
            if (r2 != 0) goto L_0x007b
            oOOO0O0O.o00OO0O.OooOO0O r2 = new oOOO0O0O.o00OO0O.OooOO0O
            oOOO0O0O.o00OO0o.OooO0o0 r3 = oOOO0O0O.o00OO0o.C2263OooO0o.OooO0Oo
            r6 = 8
            r2.<init>(r6, r3)
            r0.mp4Extractor = r2
        L_0x007b:
            oOOO0O0O.o00O0oO.BsUTWEAMAI r2 = new oOOO0O0O.o00O0oO.BsUTWEAMAI
            long r10 = r0.mp4StartPosition
            r2.<init>(r1, r10)
            r0.mp4ExtractorStartOffsetExtractorInput = r2
            oOOO0O0O.o00OO0O.OooOO0O r1 = r0.mp4Extractor
            boolean r1 = r1.R7N8DF4OVS(r2)
            if (r1 == 0) goto L_0x00ce
            oOOO0O0O.o00OO0O.OooOO0O r1 = r0.mp4Extractor
            oOOO0O0O.o00O0oO.cWbN6pumKk r2 = new oOOO0O0O.o00O0oO.cWbN6pumKk
            long r10 = r0.mp4StartPosition
            oOOO0O0O.o00O0OoO.OooOOo r3 = r0.extractorOutput
            r3.getClass()
            r2.<init>(r10, r3)
            r1.eyd3OXAZgV(r2)
            androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata r1 = r0.motionPhotoMetadata
            r1.getClass()
            oOOO0O0O.o00O0OoO.OooOOo r2 = r0.extractorOutput
            r2.getClass()
            r3 = 1024(0x400, float:1.435E-42)
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r2.track(r3, r9)
            oOOO0O0O.o00O000.OooOO0O r3 = new oOOO0O0O.o00O000.OooOO0O
            r3.<init>()
            java.lang.String r6 = "image/jpeg"
            r3.Oooo00o(r6)
            androidx.media3.common.Metadata r6 = new androidx.media3.common.Metadata
            androidx.media3.common.Metadata$Entry[] r5 = new androidx.media3.common.Metadata.Entry[r5]
            r5[r4] = r1
            r6.<init>((androidx.media3.common.Metadata.Entry[]) r5)
            r3.OoooOo0(r6)
            androidx.media3.common.Wja3o2vx62 r1 = new androidx.media3.common.Wja3o2vx62
            r1.<init>(r3)
            r2.Wja3o2vx62(r1)
            r0.state = r7
            goto L_0x00d1
        L_0x00ce:
            r26.HISPj7KHQ7()
        L_0x00d1:
            return r4
        L_0x00d2:
            int r2 = r0.marker
            r6 = 65505(0xffe1, float:9.1792E-41)
            if (r2 != r6) goto L_0x018c
            oOOO0O0O.o00O00O.OooOOOo r2 = new oOOO0O0O.o00O00O.OooOOOo
            int r6 = r0.segmentLength
            r2.<init>((int) r6)
            byte[] r6 = r2.DxDJysLV5r()
            int r9 = r0.segmentLength
            r1.readFully(r6, r4, r9)
            androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata r6 = r0.motionPhotoMetadata
            if (r6 != 0) goto L_0x0191
            java.lang.String r6 = "http://ns.adobe.com/xap/1.0/"
            java.lang.String r9 = r2.OooOOO0()
            boolean r6 = r6.equals(r9)
            if (r6 == 0) goto L_0x0191
            java.lang.String r2 = r2.OooOOO0()
            if (r2 == 0) goto L_0x0191
            long r11 = r27.getLength()
            int r1 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r1 != 0) goto L_0x010a
        L_0x0107:
            r6 = 0
            goto L_0x0183
        L_0x010a:
            oOOO0O0O.o00O0oO.DxDJysLV5r r1 = oOOO0O0O.o00O0oO.SJowARcXwM.HISPj7KHQ7(r2)     // Catch:{ ParserException | NumberFormatException | XmlPullParserException -> 0x010f }
            goto L_0x0117
        L_0x010f:
            java.lang.String r1 = "MotionPhotoXmpParser"
            java.lang.String r2 = "Ignoring unexpected XMP metadata"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r1, r2)
            r1 = 0
        L_0x0117:
            if (r1 != 0) goto L_0x011a
            goto L_0x0107
        L_0x011a:
            java.util.List r2 = r1.Wja3o2vx62
            int r9 = r2.size()
            if (r9 >= r10) goto L_0x0123
            goto L_0x0107
        L_0x0123:
            int r9 = r2.size()
            int r9 = r9 - r5
            r5 = r4
            r14 = r7
            r16 = r14
            r20 = r16
            r22 = r20
        L_0x0130:
            if (r9 < 0) goto L_0x0167
            java.lang.Object r10 = r2.get(r9)
            oOOO0O0O.o00O0oO.eyd3OXAZgV r10 = (oOOO0O0O.o00O0oO.C2238eyd3OXAZgV) r10
            java.lang.String r13 = r10.HISPj7KHQ7
            java.lang.String r6 = "video/mp4"
            boolean r6 = r6.equals(r13)
            r5 = r5 | r6
            if (r9 != 0) goto L_0x014e
            long r7 = r10.eyd3OXAZgV
            long r11 = r11 - r7
            r6 = 0
        L_0x0148:
            r24 = r6
            r6 = r11
            r11 = r24
            goto L_0x0153
        L_0x014e:
            long r6 = r10.Wja3o2vx62
            long r6 = r11 - r6
            goto L_0x0148
        L_0x0153:
            if (r5 == 0) goto L_0x015e
            int r8 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r8 == 0) goto L_0x015e
            long r22 = r6 - r11
            r5 = r4
            r20 = r11
        L_0x015e:
            if (r9 != 0) goto L_0x0163
            r16 = r6
            r14 = r11
        L_0x0163:
            int r9 = r9 + r3
            r7 = -1
            goto L_0x0130
        L_0x0167:
            r5 = r7
            int r2 = (r20 > r5 ? 1 : (r20 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x0107
            int r2 = (r22 > r5 ? 1 : (r22 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x0107
            int r2 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x0107
            int r2 = (r16 > r5 ? 1 : (r16 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0179
            goto L_0x0107
        L_0x0179:
            androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata r6 = new androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata
            long r1 = r1.HISPj7KHQ7
            r13 = r6
            r18 = r1
            r13.<init>(r14, r16, r18, r20, r22)
        L_0x0183:
            r0.motionPhotoMetadata = r6
            if (r6 == 0) goto L_0x0191
            long r1 = r6.o0000OOo
            r0.mp4StartPosition = r1
            goto L_0x0191
        L_0x018c:
            int r2 = r0.segmentLength
            r1.skipFully(r2)
        L_0x0191:
            r0.state = r4
            return r4
        L_0x0194:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            r2.OooOoOO(r10)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            byte[] r2 = r2.DxDJysLV5r()
            r1.readFully(r2, r4, r10)
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.scratch
            int r1 = r1.OooOo()
            int r1 = r1 - r10
            r0.segmentLength = r1
            r0.state = r10
            return r4
        L_0x01ae:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            r2.OooOoOO(r10)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            byte[] r2 = r2.DxDJysLV5r()
            r1.readFully(r2, r4, r10)
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.scratch
            int r1 = r1.OooOo()
            r0.marker = r1
            r2 = 65498(0xffda, float:9.1782E-41)
            if (r1 != r2) goto L_0x01d8
            long r1 = r0.mp4StartPosition
            r5 = -1
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 == 0) goto L_0x01d4
            r0.state = r9
            goto L_0x01e9
        L_0x01d4:
            r26.HISPj7KHQ7()
            goto L_0x01e9
        L_0x01d8:
            r2 = 65488(0xffd0, float:9.1768E-41)
            if (r1 < r2) goto L_0x01e2
            r2 = 65497(0xffd9, float:9.1781E-41)
            if (r1 <= r2) goto L_0x01e9
        L_0x01e2:
            r2 = 65281(0xff01, float:9.1478E-41)
            if (r1 == r2) goto L_0x01e9
            r0.state = r5
        L_0x01e9:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0oO.C2237Wja3o2vx62.Wja3o2vx62(oOOO0O0O.o00O0OoO.OooOOo0, oOOO0O0O.o00O0OoO.Oooo00o):int");
    }

    public final int cWbN6pumKk(C2178OooO0oo oooO0oo) {
        this.scratch.OooOoOO(2);
        oooO0oo.peekFully(this.scratch.DxDJysLV5r(), 0, 2, false);
        return this.scratch.OooOo();
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        this.extractorOutput = oooOOo;
    }

    public final void release() {
        OooOO0O oooOO0O = this.mp4Extractor;
        if (oooOO0O != null) {
            oooOO0O.getClass();
        }
    }

    public final void seek(long j, long j2) {
        if (j == 0) {
            this.state = 0;
            this.mp4Extractor = null;
        } else if (this.state == 5) {
            OooOO0O oooOO0O = this.mp4Extractor;
            oooOO0O.getClass();
            oooOO0O.seek(j, j2);
        }
    }
}
