package oOOO0O0O.o00OOO;

import android.util.SparseArray;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O0OoO.C2178OooO0oo;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;

/* renamed from: oOOO0O0O.o00OOO.OooOoO  reason: case insensitive filesystem */
public final class C2308OooOoO implements C2185OooOOOo {
    private static final long MAX_SEARCH_LENGTH = 1048576;
    private static final long MAX_SEARCH_LENGTH_AFTER_AUDIO_AND_VIDEO_FOUND = 8192;
    private static final int MAX_STREAM_ID_PLUS_ONE = 256;
    private final OooOo durationReader = new OooOo();
    private boolean foundAllTracks;
    private boolean foundAudioTrack;
    private boolean foundVideoTrack;
    private boolean hasOutputSeekMap;
    private long lastTrackPosition;
    private C2186OooOOo output;
    private C2307OooOo0o psBinarySearchSeeker;
    private final C1913OooOOOo psPacketBuffer = new C1913OooOOOo(4096);
    private final SparseArray<C2309OooOoO0> psPayloadReaders = new SparseArray<>();
    private final C1918OooOo0O timestampAdjuster = new C1918OooOo0O(0);

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        byte[] bArr = new byte[14];
        C2178OooO0oo oooO0oo = (C2178OooO0oo) oooOOo0;
        oooO0oo.peekFully(bArr, 0, 14, false);
        if (442 != (((bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        oooO0oo.advancePeekPosition(bArr[13] & 7, false);
        oooO0oo.peekFully(bArr, 0, 3, false);
        return 1 == ((((bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v0, resolved type: oOOO0O0O.o00O0OoO.OooO0Oo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v11, resolved type: oOOO0O0O.o00OOO.OooOo0o} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int Wja3o2vx62(oOOO0O0O.o00O0OoO.C2187OooOOo0 r26, oOOO0O0O.o00O0OoO.C2201Oooo00o r27) {
        /*
            r25 = this;
            r0 = r25
            r1 = r26
            r2 = r27
            oOOO0O0O.o00O0OoO.OooOOo r3 = r0.output
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r3)
            long r18 = r26.getLength()
            r20 = -1
            int r3 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r3 == 0) goto L_0x0024
            oOOO0O0O.o00OOO.OooOo r4 = r0.durationReader
            boolean r4 = r4.DxDJysLV5r()
            if (r4 != 0) goto L_0x0024
            oOOO0O0O.o00OOO.OooOo r3 = r0.durationReader
            int r1 = r3.R7N8DF4OVS(r1, r2)
            return r1
        L_0x0024:
            boolean r4 = r0.hasOutputSeekMap
            r15 = 1
            if (r4 != 0) goto L_0x0083
            r0.hasOutputSeekMap = r15
            oOOO0O0O.o00OOO.OooOo r4 = r0.durationReader
            long r4 = r4.Wja3o2vx62()
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L_0x0073
            oOOO0O0O.o00OOO.OooOo0o r13 = new oOOO0O0O.o00OOO.OooOo0o
            oOOO0O0O.o00OOO.OooOo r4 = r0.durationReader
            oOOO0O0O.o00O00O.OooOo0O r4 = r4.eyd3OXAZgV()
            oOOO0O0O.o00OOO.OooOo r5 = r0.durationReader
            long r7 = r5.Wja3o2vx62()
            oOOO0O0O.o0000o0O.OooOO0o r5 = new oOOO0O0O.o0000o0O.OooOO0o
            r6 = 26
            r5.<init>(r6)
            oOOO0O0O.o00OOO.OooOo0O r6 = new oOOO0O0O.o00OOO.OooOo0O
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
            oOOO0O0O.o00O0OoO.OooOOo r5 = r0.output
            oOOO0O0O.o00O0OoO.SJowARcXwM r4 = r4.HISPj7KHQ7
            r5.SJowARcXwM(r4)
            goto L_0x0083
        L_0x0073:
            oOOO0O0O.o00O0OoO.OooOOo r4 = r0.output
            oOOO0O0O.o00O0OoO.Oooo0O0 r5 = new oOOO0O0O.o00O0OoO.Oooo0O0
            oOOO0O0O.o00OOO.OooOo r6 = r0.durationReader
            long r6 = r6.Wja3o2vx62()
            r5.<init>(r6)
            r4.SJowARcXwM(r5)
        L_0x0083:
            oOOO0O0O.o00OOO.OooOo0o r4 = r0.psBinarySearchSeeker
            if (r4 == 0) goto L_0x0090
            oOOO0O0O.o00O0OoO.OyIbF7L6XB r5 = r4.eyd3OXAZgV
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
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.psPacketBuffer
            byte[] r2 = r2.DxDJysLV5r()
            r4 = 0
            r5 = 4
            r6 = 1
            boolean r2 = r1.peekFully(r2, r4, r5, r6)
            if (r2 != 0) goto L_0x00ba
            return r3
        L_0x00ba:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.psPacketBuffer
            r2.OooOooO(r4)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.psPacketBuffer
            int r2 = r2.OooO0OO()
            r5 = 441(0x1b9, float:6.18E-43)
            if (r2 != r5) goto L_0x00ca
            return r3
        L_0x00ca:
            r3 = 442(0x1ba, float:6.2E-43)
            if (r2 != r3) goto L_0x00ee
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.psPacketBuffer
            byte[] r2 = r2.DxDJysLV5r()
            r3 = 10
            r1.peekFully(r2, r4, r3)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.psPacketBuffer
            r3 = 9
            r2.OooOooO(r3)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.psPacketBuffer
            int r2 = r2.OooOOo()
            r2 = r2 & 7
            int r2 = r2 + 14
            r1.skipFully(r2)
            return r4
        L_0x00ee:
            r3 = 443(0x1bb, float:6.21E-43)
            r5 = 2
            r7 = 6
            if (r2 != r3) goto L_0x010d
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.psPacketBuffer
            byte[] r2 = r2.DxDJysLV5r()
            r1.peekFully(r2, r4, r5)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.psPacketBuffer
            r2.OooOooO(r4)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.psPacketBuffer
            int r2 = r2.OooOo()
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
            android.util.SparseArray<oOOO0O0O.o00OOO.OooOoO0> r8 = r0.psPayloadReaders
            java.lang.Object r8 = r8.get(r3)
            oOOO0O0O.o00OOO.OooOoO0 r8 = (oOOO0O0O.o00OOO.C2309OooOoO0) r8
            boolean r9 = r0.foundAllTracks
            if (r9 != 0) goto L_0x019d
            if (r8 != 0) goto L_0x017d
            r9 = 189(0xbd, float:2.65E-43)
            if (r3 != r9) goto L_0x0139
            oOOO0O0O.o00OOO.Wja3o2vx62 r2 = new oOOO0O0O.o00OOO.Wja3o2vx62
            r2.<init>()
            r0.foundAudioTrack = r6
            long r9 = r26.getPosition()
            r0.lastTrackPosition = r9
            goto L_0x0163
        L_0x0139:
            r9 = r2 & 224(0xe0, float:3.14E-43)
            r10 = 192(0xc0, float:2.69E-43)
            r11 = 0
            if (r9 != r10) goto L_0x014e
            oOOO0O0O.o00OOO.OooOOOO r2 = new oOOO0O0O.o00OOO.OooOOOO
            r2.<init>(r11, r4)
            r0.foundAudioTrack = r6
            long r9 = r26.getPosition()
            r0.lastTrackPosition = r9
            goto L_0x0163
        L_0x014e:
            r2 = r2 & 240(0xf0, float:3.36E-43)
            r9 = 224(0xe0, float:3.14E-43)
            if (r2 != r9) goto L_0x0162
            oOOO0O0O.o00OOO.OooO0Oo r2 = new oOOO0O0O.o00OOO.OooO0Oo
            r2.<init>(r11)
            r0.foundVideoTrack = r6
            long r9 = r26.getPosition()
            r0.lastTrackPosition = r9
            goto L_0x0163
        L_0x0162:
            r2 = r11
        L_0x0163:
            if (r2 == 0) goto L_0x017d
            oOOO0O0O.o00OOO.Oooo0o r8 = new oOOO0O0O.o00OOO.Oooo0o
            r9 = 256(0x100, float:3.59E-43)
            r8.<init>(r3, r9)
            oOOO0O0O.o00O0OoO.OooOOo r9 = r0.output
            r2.BsUTWEAMAI(r9, r8)
            oOOO0O0O.o00OOO.OooOoO0 r8 = new oOOO0O0O.o00OOO.OooOoO0
            oOOO0O0O.o00O00O.OooOo0O r9 = r0.timestampAdjuster
            r8.<init>(r2, r9)
            android.util.SparseArray<oOOO0O0O.o00OOO.OooOoO0> r2 = r0.psPayloadReaders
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
            oOOO0O0O.o00O0OoO.OooOOo r2 = r0.output
            r2.endTracks()
        L_0x019d:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.psPacketBuffer
            byte[] r2 = r2.DxDJysLV5r()
            r1.peekFully(r2, r4, r5)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.psPacketBuffer
            r2.OooOooO(r4)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.psPacketBuffer
            int r2 = r2.OooOo()
            int r2 = r2 + r7
            if (r8 != 0) goto L_0x01b8
            r1.skipFully(r2)
            goto L_0x01d9
        L_0x01b8:
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.psPacketBuffer
            r3.OooOoOO(r2)
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.psPacketBuffer
            byte[] r3 = r3.DxDJysLV5r()
            r1.readFully(r3, r4, r2)
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.psPacketBuffer
            r1.OooOooO(r7)
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.psPacketBuffer
            r8.HISPj7KHQ7(r1)
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.psPacketBuffer
            int r2 = r1.Wja3o2vx62()
            r1.OooOoo(r2)
        L_0x01d9:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO.C2308OooOoO.Wja3o2vx62(oOOO0O0O.o00O0OoO.OooOOo0, oOOO0O0O.o00O0OoO.Oooo00o):int");
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        this.output = oooOOo;
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        boolean z = true;
        boolean z2 = this.timestampAdjuster.R7N8DF4OVS() == C.TIME_UNSET;
        if (!z2) {
            long DxDJysLV5r = this.timestampAdjuster.DxDJysLV5r();
            if (DxDJysLV5r == C.TIME_UNSET || DxDJysLV5r == 0 || DxDJysLV5r == j2) {
                z = false;
            }
            z2 = z;
        }
        if (z2) {
            this.timestampAdjuster.SJowARcXwM(j2);
        }
        C2307OooOo0o oooOo0o = this.psBinarySearchSeeker;
        if (oooOo0o != null) {
            oooOo0o.eyd3OXAZgV(j2);
        }
        for (int i = 0; i < this.psPayloadReaders.size(); i++) {
            this.psPayloadReaders.valueAt(i).Wja3o2vx62();
        }
    }
}
