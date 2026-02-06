package oOOO0O0O.o00OOO;

import androidx.media3.common.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00O0OoO.C2177OooO0oO;
import oOOO0O0O.o00O0OoO.C2178OooO0oo;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;
import oOOO0O0O.o00O0OoO.C2202Oooo0O0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class R7N8DF4OVS implements C2185OooOOOo {
    private static final int MAX_PACKET_SIZE = 2048;
    private static final int MAX_SNIFF_BYTES = 8192;
    private static final int NUM_FRAMES_FOR_AVERAGE_FRAME_SIZE = 1000;
    private int averageFrameSize;
    private C2186OooOOo extractorOutput;
    private long firstFramePosition;
    private long firstSampleTimestampUs;
    private final int flags;
    private boolean hasCalculatedAverageFrameSize;
    private boolean hasOutputSeekMap;
    private final C1913OooOOOo packetBuffer;
    private final cWbN6pumKk reader;
    private final C1913OooOOOo scratch;
    private final OooOOOO scratchBits;
    private boolean startedPacket;

    public R7N8DF4OVS(int i) {
        this.flags = (i & 2) != 0 ? i | 1 : i;
        this.reader = new cWbN6pumKk(0, (String) null, true);
        this.packetBuffer = new C1913OooOOOo(2048);
        this.averageFrameSize = -1;
        this.firstFramePosition = -1;
        C1913OooOOOo oooOOOo = new C1913OooOOOo(10);
        this.scratch = oooOOOo;
        byte[] DxDJysLV5r = oooOOOo.DxDJysLV5r();
        this.scratchBits = new OooOOOO(DxDJysLV5r, DxDJysLV5r.length);
    }

    public final int HISPj7KHQ7(C2187OooOOo0 oooOOo0) {
        int i = 0;
        while (true) {
            oooOOo0.peekFully(this.scratch.DxDJysLV5r(), 0, 10);
            this.scratch.OooOooO(0);
            if (this.scratch.OooOo0() != 4801587) {
                break;
            }
            this.scratch.OooOooo(3);
            int OooOOo0 = this.scratch.OooOOo0();
            i += OooOOo0 + 10;
            oooOOo0.advancePeekPosition(OooOOo0);
        }
        oooOOo0.resetPeekPosition();
        oooOOo0.advancePeekPosition(i);
        if (this.firstFramePosition == -1) {
            this.firstFramePosition = (long) i;
        }
        return i;
    }

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        int HISPj7KHQ7 = HISPj7KHQ7(oooOOo0);
        int i = HISPj7KHQ7;
        int i2 = 0;
        int i3 = 0;
        do {
            C2178OooO0oo oooO0oo = (C2178OooO0oo) oooOOo0;
            oooO0oo.peekFully(this.scratch.DxDJysLV5r(), 0, 2, false);
            this.scratch.OooOooO(0);
            if ((this.scratch.OooOo() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                oooO0oo.peekFully(this.scratch.DxDJysLV5r(), 0, 4, false);
                this.scratchBits.OooO0o0(14);
                int SJowARcXwM = this.scratchBits.SJowARcXwM(13);
                if (SJowARcXwM <= 6) {
                    i++;
                    oooO0oo.resetPeekPosition();
                    oooO0oo.advancePeekPosition(i, false);
                } else {
                    oooO0oo.advancePeekPosition(SJowARcXwM - 6, false);
                    i3 += SJowARcXwM;
                }
            } else {
                i++;
                oooO0oo.resetPeekPosition();
                oooO0oo.advancePeekPosition(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - HISPj7KHQ7 < 8192);
        return false;
    }

    public final int Wja3o2vx62(C2187OooOOo0 oooOOo0, C2201Oooo00o oooo00o) {
        C2187OooOOo0 oooOOo02 = oooOOo0;
        C8253OooO0Oo.OooOOOO(this.extractorOutput);
        long length = oooOOo0.getLength();
        int i = this.flags;
        if (!((i & 2) == 0 && ((i & 1) == 0 || length == -1)) && !this.hasCalculatedAverageFrameSize) {
            this.averageFrameSize = -1;
            oooOOo0.resetPeekPosition();
            long j = 0;
            if (oooOOo0.getPosition() == 0) {
                HISPj7KHQ7(oooOOo0);
            }
            int i2 = 0;
            while (true) {
                try {
                    if (!oooOOo02.peekFully(this.scratch.DxDJysLV5r(), 0, 2, true)) {
                        break;
                    }
                    this.scratch.OooOooO(0);
                    if ((this.scratch.OooOo() & 65526) != 65520) {
                        i2 = 0;
                        break;
                    } else if (!oooOOo02.peekFully(this.scratch.DxDJysLV5r(), 0, 4, true)) {
                        break;
                    } else {
                        this.scratchBits.OooO0o0(14);
                        int SJowARcXwM = this.scratchBits.SJowARcXwM(13);
                        if (SJowARcXwM > 6) {
                            j += (long) SJowARcXwM;
                            i2++;
                            if (i2 != 1000) {
                                if (!oooOOo02.advancePeekPosition(SJowARcXwM - 6, true)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            this.hasCalculatedAverageFrameSize = true;
                            throw ParserException.createForMalformedContainer("Malformed ADTS stream", (Throwable) null);
                        }
                    }
                } catch (EOFException unused) {
                }
            }
            oooOOo0.resetPeekPosition();
            if (i2 > 0) {
                this.averageFrameSize = (int) (j / ((long) i2));
            } else {
                this.averageFrameSize = -1;
            }
            this.hasCalculatedAverageFrameSize = true;
        }
        int read = oooOOo02.read(this.packetBuffer.DxDJysLV5r(), 0, 2048);
        boolean z = read == -1;
        if (!this.hasOutputSeekMap) {
            boolean z2 = (this.flags & 1) != 0 && this.averageFrameSize > 0;
            if (!z2 || this.reader.HISPj7KHQ7() != C.TIME_UNSET || z) {
                if (!z2 || this.reader.HISPj7KHQ7() == C.TIME_UNSET) {
                    this.extractorOutput.SJowARcXwM(new C2202Oooo0O0(C.TIME_UNSET));
                } else {
                    C2186OooOOo oooOOo = this.extractorOutput;
                    C2177OooO0oO oooO0oO = r3;
                    C2177OooO0oO oooO0oO2 = new C2177OooO0oO(length, this.firstFramePosition, (int) ((((long) this.averageFrameSize) * 8000000) / this.reader.HISPj7KHQ7()), this.averageFrameSize, (this.flags & 2) != 0);
                    oooOOo.SJowARcXwM(oooO0oO);
                }
                this.hasOutputSeekMap = true;
            }
        }
        if (z) {
            return -1;
        }
        this.packetBuffer.OooOooO(0);
        this.packetBuffer.OooOoo(read);
        if (!this.startedPacket) {
            this.reader.eyd3OXAZgV(4, this.firstSampleTimestampUs);
            this.startedPacket = true;
        }
        this.reader.Wja3o2vx62(this.packetBuffer);
        return 0;
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        this.extractorOutput = oooOOo;
        this.reader.BsUTWEAMAI(oooOOo, new C2319Oooo0o(0, 1));
        oooOOo.endTracks();
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        this.startedPacket = false;
        this.reader.seek();
        this.firstSampleTimestampUs = j2;
    }
}
