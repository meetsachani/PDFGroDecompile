package oOOO0O0O.o0OOoO0o;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4312OooO00o;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4331OooOo0;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0OOoOOO.C4393OooO0oO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoO0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4372HISPj7KHQ7 implements C4316OooO0o {
    private static final long EXIF_HEADER = 1165519206;
    private static final int EXIF_ID_CODE_LENGTH = 6;
    private static final String HEADER_XMP_APP1 = "http://ns.adobe.com/xap/1.0/";
    private static final int IMAGE_TRACK_ID = 1024;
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
    private C4319OooO0oo extractorOutput;
    private C4318OooO0oO lastExtractorInput;
    private int marker;
    @Nullable
    private MotionPhotoMetadata motionPhotoMetadata;
    @Nullable
    private C4393OooO0oO mp4Extractor;
    private C4374eyd3OXAZgV mp4ExtractorStartOffsetExtractorInput;
    private long mp4StartPosition = -1;
    private final C4643OooOoo0 scratch = new C4643OooOoo0(6);
    private int segmentLength;
    private int state;

    public final void BsUTWEAMAI(Metadata.Entry... entryArr) {
        C4319OooO0oo oooO0oo = this.extractorOutput;
        oooO0oo.getClass();
        C4336OooOoO0 track = oooO0oo.track(1024, 4);
        C4166OooOooo oooOooo = new C4166OooOooo();
        oooOooo.OooOoOO("image/jpeg");
        oooOooo.Oooo0oO(new Metadata(entryArr));
        track.Wja3o2vx62(new Oooo000(oooOooo));
    }

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        C4312OooO00o oooO00o = (C4312OooO00o) oooO0oO;
        if (R7N8DF4OVS(oooO00o) != MARKER_SOI) {
            return false;
        }
        int R7N8DF4OVS = R7N8DF4OVS(oooO00o);
        this.marker = R7N8DF4OVS;
        if (R7N8DF4OVS == MARKER_APP0) {
            this.scratch.OooOo(2);
            oooO00o.peekFully(this.scratch.DxDJysLV5r(), 0, 2, false);
            oooO00o.advancePeekPosition(this.scratch.OooOo0O() - 2, false);
            this.marker = R7N8DF4OVS(oooO00o);
        }
        if (this.marker != MARKER_APP1) {
            return false;
        }
        oooO00o.advancePeekPosition(2, false);
        this.scratch.OooOo(6);
        oooO00o.peekFully(this.scratch.DxDJysLV5r(), 0, 6, false);
        return this.scratch.OooOOo() == EXIF_HEADER && this.scratch.OooOo0O() == 0;
    }

    public final void HISPj7KHQ7() {
        BsUTWEAMAI(new Metadata.Entry[0]);
        C4319OooO0oo oooO0oo = this.extractorOutput;
        oooO0oo.getClass();
        oooO0oo.endTracks();
        this.extractorOutput.BsUTWEAMAI(new C4331OooOo0(C.TIME_UNSET));
        this.state = 6;
    }

    public final int R7N8DF4OVS(C4312OooO00o oooO00o) {
        this.scratch.OooOo(2);
        oooO00o.peekFully(this.scratch.DxDJysLV5r(), 0, 2, false);
        return this.scratch.OooOo0O();
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        this.extractorOutput = oooO0oo;
    }

    /* JADX WARNING: Removed duplicated region for block: B:79:0x0161  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int eyd3OXAZgV(oOOO0O0O.o0OOo0oO.C4318OooO0oO r27, oOOO0O0O.o0OOo0oO.C4329OooOOoo r28) {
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
            if (r6 == 0) goto L_0x0188
            if (r6 == r5) goto L_0x016e
            if (r6 == r10) goto L_0x00ac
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
            oOOO0O0O.o0OOoO0o.eyd3OXAZgV r3 = r0.mp4ExtractorStartOffsetExtractorInput
            if (r3 == 0) goto L_0x002c
            oOOO0O0O.o0OOo0oO.OooO0oO r3 = r0.lastExtractorInput
            if (r1 == r3) goto L_0x0037
        L_0x002c:
            r0.lastExtractorInput = r1
            oOOO0O0O.o0OOoO0o.eyd3OXAZgV r3 = new oOOO0O0O.o0OOoO0o.eyd3OXAZgV
            long r6 = r0.mp4StartPosition
            r3.<init>(r1, r6)
            r0.mp4ExtractorStartOffsetExtractorInput = r3
        L_0x0037:
            oOOO0O0O.o0OOoOOO.OooO0oO r1 = r0.mp4Extractor
            r1.getClass()
            oOOO0O0O.o0OOoO0o.eyd3OXAZgV r3 = r0.mp4ExtractorStartOffsetExtractorInput
            int r1 = r1.eyd3OXAZgV(r3, r2)
            if (r1 != r5) goto L_0x004b
            long r3 = r2.HISPj7KHQ7
            long r5 = r0.mp4StartPosition
            long r3 = r3 + r5
            r2.HISPj7KHQ7 = r3
        L_0x004b:
            return r1
        L_0x004c:
            long r8 = r27.getPosition()
            long r10 = r0.mp4StartPosition
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r3 == 0) goto L_0x0059
            r2.HISPj7KHQ7 = r10
            return r5
        L_0x0059:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            byte[] r2 = r2.DxDJysLV5r()
            boolean r2 = r1.peekFully(r2, r4, r5, r5)
            if (r2 != 0) goto L_0x0069
            r26.HISPj7KHQ7()
            goto L_0x00ab
        L_0x0069:
            r27.resetPeekPosition()
            oOOO0O0O.o0OOoOOO.OooO0oO r2 = r0.mp4Extractor
            if (r2 != 0) goto L_0x0077
            oOOO0O0O.o0OOoOOO.OooO0oO r2 = new oOOO0O0O.o0OOoOOO.OooO0oO
            r2.<init>(r4)
            r0.mp4Extractor = r2
        L_0x0077:
            oOOO0O0O.o0OOoO0o.eyd3OXAZgV r2 = new oOOO0O0O.o0OOoO0o.eyd3OXAZgV
            long r8 = r0.mp4StartPosition
            r2.<init>(r1, r8)
            r0.mp4ExtractorStartOffsetExtractorInput = r2
            oOOO0O0O.o0OOoOOO.OooO0oO r1 = r0.mp4Extractor
            boolean r1 = r1.DxDJysLV5r(r2)
            if (r1 == 0) goto L_0x00a8
            oOOO0O0O.o0OOoOOO.OooO0oO r1 = r0.mp4Extractor
            oOOO0O0O.o0OOoO0o.BsUTWEAMAI r2 = new oOOO0O0O.o0OOoO0o.BsUTWEAMAI
            long r8 = r0.mp4StartPosition
            oOOO0O0O.o0OOo0oO.OooO0oo r3 = r0.extractorOutput
            r3.getClass()
            r2.<init>(r8, r3)
            r1.Wja3o2vx62(r2)
            com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata r1 = r0.motionPhotoMetadata
            r1.getClass()
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r5]
            r2[r4] = r1
            r0.BsUTWEAMAI(r2)
            r0.state = r7
            goto L_0x00ab
        L_0x00a8:
            r26.HISPj7KHQ7()
        L_0x00ab:
            return r4
        L_0x00ac:
            int r2 = r0.marker
            r6 = 65505(0xffe1, float:9.1792E-41)
            if (r2 != r6) goto L_0x0166
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            int r6 = r0.segmentLength
            r2.<init>((int) r6)
            byte[] r6 = r2.DxDJysLV5r()
            int r9 = r0.segmentLength
            r1.readFully(r6, r4, r9)
            com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata r6 = r0.motionPhotoMetadata
            if (r6 != 0) goto L_0x016b
            java.lang.String r6 = "http://ns.adobe.com/xap/1.0/"
            java.lang.String r9 = r2.OooOO0O()
            boolean r6 = r6.equals(r9)
            if (r6 == 0) goto L_0x016b
            java.lang.String r2 = r2.OooOO0O()
            if (r2 == 0) goto L_0x016b
            long r11 = r27.getLength()
            int r1 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r1 != 0) goto L_0x00e4
        L_0x00e1:
            r6 = 0
            goto L_0x015d
        L_0x00e4:
            oOOO0O0O.o00O0oO.DxDJysLV5r r1 = oOOO0O0O.o0OOoO0o.R7N8DF4OVS.HISPj7KHQ7(r2)     // Catch:{ ParserException | NumberFormatException | XmlPullParserException -> 0x00e9 }
            goto L_0x00f1
        L_0x00e9:
            java.lang.String r1 = "MotionPhotoXmpParser"
            java.lang.String r2 = "Ignoring unexpected XMP metadata"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r1, r2)
            r1 = 0
        L_0x00f1:
            if (r1 != 0) goto L_0x00f4
            goto L_0x00e1
        L_0x00f4:
            java.util.List r2 = r1.Wja3o2vx62
            int r9 = r2.size()
            if (r9 >= r10) goto L_0x00fd
            goto L_0x00e1
        L_0x00fd:
            int r9 = r2.size()
            int r9 = r9 - r5
            r5 = r4
            r14 = r7
            r16 = r14
            r20 = r16
            r22 = r20
        L_0x010a:
            if (r9 < 0) goto L_0x0141
            java.lang.Object r10 = r2.get(r9)
            oOOO0O0O.o0OOoO0o.Wja3o2vx62 r10 = (oOOO0O0O.o0OOoO0o.C4373Wja3o2vx62) r10
            java.lang.String r13 = r10.HISPj7KHQ7
            java.lang.String r6 = "video/mp4"
            boolean r6 = r6.equals(r13)
            r5 = r5 | r6
            if (r9 != 0) goto L_0x0128
            long r7 = r10.eyd3OXAZgV
            long r11 = r11 - r7
            r6 = 0
        L_0x0122:
            r24 = r6
            r6 = r11
            r11 = r24
            goto L_0x012d
        L_0x0128:
            long r6 = r10.Wja3o2vx62
            long r6 = r11 - r6
            goto L_0x0122
        L_0x012d:
            if (r5 == 0) goto L_0x0138
            int r8 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r8 == 0) goto L_0x0138
            long r22 = r6 - r11
            r5 = r4
            r20 = r11
        L_0x0138:
            if (r9 != 0) goto L_0x013d
            r16 = r6
            r14 = r11
        L_0x013d:
            int r9 = r9 + r3
            r7 = -1
            goto L_0x010a
        L_0x0141:
            r5 = r7
            int r2 = (r20 > r5 ? 1 : (r20 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x00e1
            int r2 = (r22 > r5 ? 1 : (r22 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x00e1
            int r2 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x00e1
            int r2 = (r16 > r5 ? 1 : (r16 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0153
            goto L_0x00e1
        L_0x0153:
            com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata r6 = new com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata
            long r1 = r1.HISPj7KHQ7
            r13 = r6
            r18 = r1
            r13.<init>(r14, r16, r18, r20, r22)
        L_0x015d:
            r0.motionPhotoMetadata = r6
            if (r6 == 0) goto L_0x016b
            long r1 = r6.o0000OOo
            r0.mp4StartPosition = r1
            goto L_0x016b
        L_0x0166:
            int r2 = r0.segmentLength
            r1.skipFully(r2)
        L_0x016b:
            r0.state = r4
            return r4
        L_0x016e:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            r2.OooOo(r10)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            byte[] r2 = r2.DxDJysLV5r()
            r1.readFully(r2, r4, r10)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.scratch
            int r1 = r1.OooOo0O()
            int r1 = r1 - r10
            r0.segmentLength = r1
            r0.state = r10
            return r4
        L_0x0188:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            r2.OooOo(r10)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            byte[] r2 = r2.DxDJysLV5r()
            r1.readFully(r2, r4, r10)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.scratch
            int r1 = r1.OooOo0O()
            r0.marker = r1
            r2 = 65498(0xffda, float:9.1782E-41)
            if (r1 != r2) goto L_0x01b2
            long r1 = r0.mp4StartPosition
            r5 = -1
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 == 0) goto L_0x01ae
            r0.state = r9
            goto L_0x01c3
        L_0x01ae:
            r26.HISPj7KHQ7()
            goto L_0x01c3
        L_0x01b2:
            r2 = 65488(0xffd0, float:9.1768E-41)
            if (r1 < r2) goto L_0x01bc
            r2 = 65497(0xffd9, float:9.1781E-41)
            if (r1 <= r2) goto L_0x01c3
        L_0x01bc:
            r2 = 65281(0xff01, float:9.1478E-41)
            if (r1 == r2) goto L_0x01c3
            r0.state = r5
        L_0x01c3:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoO0o.C4372HISPj7KHQ7.eyd3OXAZgV(oOOO0O0O.o0OOo0oO.OooO0oO, oOOO0O0O.o0OOo0oO.OooOOoo):int");
    }

    public final void release() {
        C4393OooO0oO oooO0oO = this.mp4Extractor;
        if (oooO0oO != null) {
            oooO0oO.getClass();
        }
    }

    public final void seek(long j, long j2) {
        if (j == 0) {
            this.state = 0;
            this.mp4Extractor = null;
        } else if (this.state == 5) {
            C4393OooO0oO oooO0oO = this.mp4Extractor;
            oooO0oO.getClass();
            oooO0oO.seek(j, j2);
        }
    }
}
