package oOOO0O0O.o0OOoOo;

import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4312OooO00o;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4329OooOOoo;
import oOOO0O0O.o0OOo0oO.C4331OooOo0;
import oOOO0O0O.o0OOo0oO.C4341OyIbF7L6XB;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4407BsUTWEAMAI implements C4316OooO0o {
    private static final int MAX_PACKET_SIZE = 2048;
    private static final int MAX_SNIFF_BYTES = 8192;
    private static final int NUM_FRAMES_FOR_AVERAGE_FRAME_SIZE = 1000;
    private int averageFrameSize;
    private C4319OooO0oo extractorOutput;
    private long firstFramePosition;
    private long firstSampleTimestampUs;
    private final int flags;
    private boolean hasCalculatedAverageFrameSize;
    private boolean hasOutputSeekMap;
    private final C4643OooOoo0 packetBuffer;
    private final C4447R7N8DF4OVS reader;
    private final C4643OooOoo0 scratch;
    private final C4641OooOoOO scratchBits;
    private boolean startedPacket;

    public C4407BsUTWEAMAI(int i) {
        this.flags = (i & 2) != 0 ? i | 1 : i;
        this.reader = new C4447R7N8DF4OVS(true, (String) null);
        this.packetBuffer = new C4643OooOoo0(2048);
        this.averageFrameSize = -1;
        this.firstFramePosition = -1;
        C4643OooOoo0 oooOoo0 = new C4643OooOoo0(10);
        this.scratch = oooOoo0;
        byte[] DxDJysLV5r = oooOoo0.DxDJysLV5r();
        this.scratchBits = new C4641OooOoOO(DxDJysLV5r, DxDJysLV5r.length);
    }

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        int HISPj7KHQ7 = HISPj7KHQ7(oooO0oO);
        int i = HISPj7KHQ7;
        int i2 = 0;
        int i3 = 0;
        do {
            C4312OooO00o oooO00o = (C4312OooO00o) oooO0oO;
            oooO00o.peekFully(this.scratch.DxDJysLV5r(), 0, 2, false);
            this.scratch.OooOoOO(0);
            if ((this.scratch.OooOo0O() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                oooO00o.peekFully(this.scratch.DxDJysLV5r(), 0, 4, false);
                this.scratchBits.OooO0OO(14);
                int SJowARcXwM = this.scratchBits.SJowARcXwM(13);
                if (SJowARcXwM <= 6) {
                    i++;
                    oooO00o.resetPeekPosition();
                    oooO00o.advancePeekPosition(i, false);
                } else {
                    oooO00o.advancePeekPosition(SJowARcXwM - 6, false);
                    i3 += SJowARcXwM;
                }
            } else {
                i++;
                oooO00o.resetPeekPosition();
                oooO00o.advancePeekPosition(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - HISPj7KHQ7 < 8192);
        return false;
    }

    public final int HISPj7KHQ7(C4318OooO0oO oooO0oO) {
        int i = 0;
        while (true) {
            oooO0oO.peekFully(this.scratch.DxDJysLV5r(), 0, 10);
            this.scratch.OooOoOO(0);
            if (this.scratch.OooOOoo() != 4801587) {
                break;
            }
            this.scratch.OooOoo0(3);
            int OooOOOO = this.scratch.OooOOOO();
            i += OooOOOO + 10;
            oooO0oO.advancePeekPosition(OooOOOO);
        }
        oooO0oO.resetPeekPosition();
        oooO0oO.advancePeekPosition(i);
        if (this.firstFramePosition == -1) {
            this.firstFramePosition = (long) i;
        }
        return i;
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        this.extractorOutput = oooO0oo;
        this.reader.Wja3o2vx62(oooO0oo, new Oooo0(0, 1));
        oooO0oo.endTracks();
    }

    public final int eyd3OXAZgV(C4318OooO0oO oooO0oO, C4329OooOOoo oooOOoo) {
        C4318OooO0oO oooO0oO2 = oooO0oO;
        C3607eyd3OXAZgV.OooO0o0(this.extractorOutput);
        long length = oooO0oO.getLength();
        int i = this.flags;
        if (!((i & 2) == 0 && ((i & 1) == 0 || length == -1)) && !this.hasCalculatedAverageFrameSize) {
            this.averageFrameSize = -1;
            oooO0oO.resetPeekPosition();
            long j = 0;
            if (oooO0oO.getPosition() == 0) {
                HISPj7KHQ7(oooO0oO);
            }
            int i2 = 0;
            while (true) {
                try {
                    if (!oooO0oO2.peekFully(this.scratch.DxDJysLV5r(), 0, 2, true)) {
                        break;
                    }
                    this.scratch.OooOoOO(0);
                    if ((this.scratch.OooOo0O() & 65526) != 65520) {
                        i2 = 0;
                        break;
                    } else if (!oooO0oO2.peekFully(this.scratch.DxDJysLV5r(), 0, 4, true)) {
                        break;
                    } else {
                        this.scratchBits.OooO0OO(14);
                        int SJowARcXwM = this.scratchBits.SJowARcXwM(13);
                        if (SJowARcXwM > 6) {
                            j += (long) SJowARcXwM;
                            i2++;
                            if (i2 != 1000) {
                                if (!oooO0oO2.advancePeekPosition(SJowARcXwM - 6, true)) {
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
            oooO0oO.resetPeekPosition();
            if (i2 > 0) {
                this.averageFrameSize = (int) (j / ((long) i2));
            } else {
                this.averageFrameSize = -1;
            }
            this.hasCalculatedAverageFrameSize = true;
        }
        int read = oooO0oO2.read(this.packetBuffer.DxDJysLV5r(), 0, 2048);
        boolean z = read == -1;
        if (!this.hasOutputSeekMap) {
            boolean z2 = (this.flags & 1) != 0 && this.averageFrameSize > 0;
            if (!z2 || this.reader.DxDJysLV5r() != C.TIME_UNSET || z) {
                if (!z2 || this.reader.DxDJysLV5r() == C.TIME_UNSET) {
                    this.extractorOutput.BsUTWEAMAI(new C4331OooOo0(C.TIME_UNSET));
                } else {
                    C4319OooO0oo oooO0oo = this.extractorOutput;
                    C4341OyIbF7L6XB oyIbF7L6XB = r3;
                    C4341OyIbF7L6XB oyIbF7L6XB2 = new C4341OyIbF7L6XB(length, this.firstFramePosition, (int) ((((long) this.averageFrameSize) * 8000000) / this.reader.DxDJysLV5r()), this.averageFrameSize, (this.flags & 2) != 0);
                    oooO0oo.BsUTWEAMAI(oyIbF7L6XB);
                }
                this.hasOutputSeekMap = true;
            }
        }
        if (z) {
            return -1;
        }
        this.packetBuffer.OooOoOO(0);
        this.packetBuffer.OooOoO(read);
        if (!this.startedPacket) {
            this.reader.eyd3OXAZgV(4, this.firstSampleTimestampUs);
            this.startedPacket = true;
        }
        this.reader.HISPj7KHQ7(this.packetBuffer);
        return 0;
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        this.startedPacket = false;
        this.reader.seek();
        this.firstSampleTimestampUs = j2;
    }
}
