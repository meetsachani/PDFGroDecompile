package oOOO0O0O.o0OOoOo;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0oO.C4312OooO00o;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4649Oooo0OO;

/* renamed from: oOOO0O0O.o0OOoOo.OooOo0o  reason: case insensitive filesystem */
public final class C4433OooOo0o implements C4316OooO0o {
    private static final long MAX_SEARCH_LENGTH = 1048576;
    private static final long MAX_SEARCH_LENGTH_AFTER_AUDIO_AND_VIDEO_FOUND = 8192;
    private static final int MAX_STREAM_ID_PLUS_ONE = 256;
    private final C4431OooOo00 durationReader = new C4431OooOo00();
    private boolean foundAllTracks;
    private boolean foundAudioTrack;
    private boolean foundVideoTrack;
    private boolean hasOutputSeekMap;
    private long lastTrackPosition;
    private C4319OooO0oo output;
    @Nullable
    private C4428OooOOoo psBinarySearchSeeker;
    private final C4643OooOoo0 psPacketBuffer = new C4643OooOoo0(4096);
    private final SparseArray<C4432OooOo0O> psPayloadReaders = new SparseArray<>();
    private final C4649Oooo0OO timestampAdjuster = new C4649Oooo0OO(0);

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        byte[] bArr = new byte[14];
        C4312OooO00o oooO00o = (C4312OooO00o) oooO0oO;
        oooO00o.peekFully(bArr, 0, 14, false);
        if (442 != (((bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        oooO00o.advancePeekPosition(bArr[13] & 7, false);
        oooO00o.peekFully(bArr, 0, 3, false);
        return 1 == ((((bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        this.output = oooO0oo;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v0, resolved type: oOOO0O0O.o0OOo0oO.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v11, resolved type: oOOO0O0O.o0OOoOo.OooOOoo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0165  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int eyd3OXAZgV(oOOO0O0O.o0OOo0oO.C4318OooO0oO r26, oOOO0O0O.o0OOo0oO.C4329OooOOoo r27) {
        /*
            r25 = this;
            r0 = r25
            r1 = r26
            r2 = r27
            oOOO0O0O.o0OOo0oO.OooO0oo r3 = r0.output
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r3)
            long r18 = r26.getLength()
            r20 = -1
            int r3 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r3 == 0) goto L_0x0024
            oOOO0O0O.o0OOoOo.OooOo00 r4 = r0.durationReader
            boolean r4 = r4.DxDJysLV5r()
            if (r4 != 0) goto L_0x0024
            oOOO0O0O.o0OOoOo.OooOo00 r3 = r0.durationReader
            int r1 = r3.R7N8DF4OVS(r1, r2)
            return r1
        L_0x0024:
            boolean r4 = r0.hasOutputSeekMap
            r15 = 1
            if (r4 != 0) goto L_0x0083
            r0.hasOutputSeekMap = r15
            oOOO0O0O.o0OOoOo.OooOo00 r4 = r0.durationReader
            long r4 = r4.Wja3o2vx62()
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L_0x0073
            oOOO0O0O.o0OOoOo.OooOOoo r13 = new oOOO0O0O.o0OOoOo.OooOOoo
            oOOO0O0O.o0OOoOo.OooOo00 r4 = r0.durationReader
            oOOO0O0O.o0Oo0Oo.Oooo0OO r4 = r4.eyd3OXAZgV()
            oOOO0O0O.o0OOoOo.OooOo00 r5 = r0.durationReader
            long r7 = r5.Wja3o2vx62()
            oOOO0O0O.o0O00Ooo.cWbN6pumKk r5 = new oOOO0O0O.o0O00Ooo.cWbN6pumKk
            r6 = 27
            r5.<init>(r6)
            oOOO0O0O.o0OOoOo.OooOOo r6 = new oOOO0O0O.o0OOoOo.OooOOo
            r6.<init>(r4)
            r9 = 1
            long r9 = r9 + r7
            r17 = 1000(0x3e8, float:1.401E-42)
            r11 = 0
            r22 = 188(0xbc, double:9.3E-322)
            r4 = r13
            r24 = r13
            r13 = r18
            r15 = r22
            r4.<init>(r5, r6, r7, r9, r11, r13, r15, r17)
            r4 = r24
            r0.psBinarySearchSeeker = r4
            oOOO0O0O.o0OOo0oO.OooO0oo r5 = r0.output
            oOOO0O0O.o0OOo0oO.HISPj7KHQ7 r4 = r4.HISPj7KHQ7
            r5.BsUTWEAMAI(r4)
            goto L_0x0083
        L_0x0073:
            oOOO0O0O.o0OOo0oO.OooO0oo r4 = r0.output
            oOOO0O0O.o0OOo0oO.OooOo0 r5 = new oOOO0O0O.o0OOo0oO.OooOo0
            oOOO0O0O.o0OOoOo.OooOo00 r6 = r0.durationReader
            long r6 = r6.Wja3o2vx62()
            r5.<init>(r6)
            r4.BsUTWEAMAI(r5)
        L_0x0083:
            oOOO0O0O.o0OOoOo.OooOOoo r4 = r0.psBinarySearchSeeker
            if (r4 == 0) goto L_0x0090
            oOOO0O0O.o0OOo0oO.Wja3o2vx62 r5 = r4.eyd3OXAZgV
            if (r5 == 0) goto L_0x0090
            int r1 = r4.HISPj7KHQ7(r1, r2)
            return r1
        L_0x0090:
            r26.resetPeekPosition()
            if (r3 == 0) goto L_0x009c
            long r2 = r26.getPeekPosition()
            long r18 = r18 - r2
            goto L_0x009e
        L_0x009c:
            r18 = r20
        L_0x009e:
            int r2 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            r3 = -1
            if (r2 == 0) goto L_0x00aa
            r4 = 4
            int r2 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r2 >= 0) goto L_0x00aa
            return r3
        L_0x00aa:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.psPacketBuffer
            byte[] r2 = r2.DxDJysLV5r()
            r4 = 0
            r5 = 4
            r6 = 1
            boolean r2 = r1.peekFully(r2, r4, r5, r6)
            if (r2 != 0) goto L_0x00ba
            return r3
        L_0x00ba:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.psPacketBuffer
            r2.OooOoOO(r4)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.psPacketBuffer
            int r2 = r2.OooO00o()
            r5 = 441(0x1b9, float:6.18E-43)
            if (r2 != r5) goto L_0x00ca
            return r3
        L_0x00ca:
            r3 = 442(0x1ba, float:6.2E-43)
            if (r2 != r3) goto L_0x00ee
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.psPacketBuffer
            byte[] r2 = r2.DxDJysLV5r()
            r3 = 10
            r1.peekFully(r2, r4, r3)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.psPacketBuffer
            r3 = 9
            r2.OooOoOO(r3)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.psPacketBuffer
            int r2 = r2.OooOOOo()
            r2 = r2 & 7
            int r2 = r2 + 14
            r1.skipFully(r2)
            return r4
        L_0x00ee:
            r3 = 443(0x1bb, float:6.21E-43)
            r5 = 2
            r7 = 6
            if (r2 != r3) goto L_0x010d
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.psPacketBuffer
            byte[] r2 = r2.DxDJysLV5r()
            r1.peekFully(r2, r4, r5)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.psPacketBuffer
            r2.OooOoOO(r4)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.psPacketBuffer
            int r2 = r2.OooOo0O()
            int r2 = r2 + r7
            r1.skipFully(r2)
            return r4
        L_0x010d:
            r3 = r2 & -256(0xffffffffffffff00, float:NaN)
            int r3 = r3 >> 8
            if (r3 == r6) goto L_0x0117
            r1.skipFully(r6)
            return r4
        L_0x0117:
            r3 = r2 & 255(0xff, float:3.57E-43)
            android.util.SparseArray<oOOO0O0O.o0OOoOo.OooOo0O> r8 = r0.psPayloadReaders
            java.lang.Object r8 = r8.get(r3)
            oOOO0O0O.o0OOoOo.OooOo0O r8 = (oOOO0O0O.o0OOoOo.C4432OooOo0O) r8
            boolean r9 = r0.foundAllTracks
            if (r9 != 0) goto L_0x019d
            if (r8 != 0) goto L_0x017d
            r9 = 189(0xbd, float:2.65E-43)
            r10 = 0
            if (r3 != r9) goto L_0x013b
            oOOO0O0O.o0OOoOo.Wja3o2vx62 r2 = new oOOO0O0O.o0OOoOo.Wja3o2vx62
            r2.<init>(r10)
            r0.foundAudioTrack = r6
            long r9 = r26.getPosition()
            r0.lastTrackPosition = r9
        L_0x0139:
            r10 = r2
            goto L_0x0163
        L_0x013b:
            r9 = r2 & 224(0xe0, float:3.14E-43)
            r11 = 192(0xc0, float:2.69E-43)
            if (r9 != r11) goto L_0x014f
            oOOO0O0O.o0OOoOo.OooOOO r2 = new oOOO0O0O.o0OOoOo.OooOOO
            r2.<init>(r10)
            r0.foundAudioTrack = r6
            long r9 = r26.getPosition()
            r0.lastTrackPosition = r9
            goto L_0x0139
        L_0x014f:
            r2 = r2 & 240(0xf0, float:3.36E-43)
            r9 = 224(0xe0, float:3.14E-43)
            if (r2 != r9) goto L_0x0163
            oOOO0O0O.o0OOoOo.OooO0OO r2 = new oOOO0O0O.o0OOoOo.OooO0OO
            r2.<init>(r10)
            r0.foundVideoTrack = r6
            long r9 = r26.getPosition()
            r0.lastTrackPosition = r9
            goto L_0x0139
        L_0x0163:
            if (r10 == 0) goto L_0x017d
            oOOO0O0O.o0OOoOo.Oooo0 r2 = new oOOO0O0O.o0OOoOo.Oooo0
            r8 = 256(0x100, float:3.59E-43)
            r2.<init>(r3, r8)
            oOOO0O0O.o0OOo0oO.OooO0oo r8 = r0.output
            r10.Wja3o2vx62(r8, r2)
            oOOO0O0O.o0OOoOo.OooOo0O r8 = new oOOO0O0O.o0OOoOo.OooOo0O
            oOOO0O0O.o0Oo0Oo.Oooo0OO r2 = r0.timestampAdjuster
            r8.<init>(r10, r2)
            android.util.SparseArray<oOOO0O0O.o0OOoOo.OooOo0O> r2 = r0.psPayloadReaders
            r2.put(r3, r8)
        L_0x017d:
            boolean r2 = r0.foundAudioTrack
            if (r2 == 0) goto L_0x018b
            boolean r2 = r0.foundVideoTrack
            if (r2 == 0) goto L_0x018b
            long r2 = r0.lastTrackPosition
            r9 = 8192(0x2000, double:4.0474E-320)
            long r2 = r2 + r9
            goto L_0x018e
        L_0x018b:
            r2 = 1048576(0x100000, double:5.180654E-318)
        L_0x018e:
            long r9 = r26.getPosition()
            int r2 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x019d
            r0.foundAllTracks = r6
            oOOO0O0O.o0OOo0oO.OooO0oo r2 = r0.output
            r2.endTracks()
        L_0x019d:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.psPacketBuffer
            byte[] r2 = r2.DxDJysLV5r()
            r1.peekFully(r2, r4, r5)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.psPacketBuffer
            r2.OooOoOO(r4)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.psPacketBuffer
            int r2 = r2.OooOo0O()
            int r2 = r2 + r7
            if (r8 != 0) goto L_0x01b8
            r1.skipFully(r2)
            goto L_0x01d9
        L_0x01b8:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.psPacketBuffer
            r3.OooOo(r2)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.psPacketBuffer
            byte[] r3 = r3.DxDJysLV5r()
            r1.readFully(r3, r4, r2)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.psPacketBuffer
            r1.OooOoOO(r7)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.psPacketBuffer
            r8.HISPj7KHQ7(r1)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.psPacketBuffer
            int r2 = r1.Wja3o2vx62()
            r1.OooOoO(r2)
        L_0x01d9:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo.C4433OooOo0o.eyd3OXAZgV(oOOO0O0O.o0OOo0oO.OooO0oO, oOOO0O0O.o0OOo0oO.OooOOoo):int");
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        boolean z = true;
        boolean z2 = this.timestampAdjuster.BsUTWEAMAI() == C.TIME_UNSET;
        if (!z2) {
            long eyd3OXAZgV = this.timestampAdjuster.eyd3OXAZgV();
            if (eyd3OXAZgV == C.TIME_UNSET || eyd3OXAZgV == 0 || eyd3OXAZgV == j2) {
                z = false;
            }
            z2 = z;
        }
        if (z2) {
            this.timestampAdjuster.R7N8DF4OVS(j2);
        }
        C4428OooOOoo oooOOoo = this.psBinarySearchSeeker;
        if (oooOOoo != null) {
            oooOOoo.eyd3OXAZgV(j2);
        }
        for (int i = 0; i < this.psPayloadReaders.size(); i++) {
            this.psPayloadReaders.valueAt(i).Wja3o2vx62();
        }
    }
}
