package oOOO0O0O.o0OOoO0;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OOo0oO.C4312OooO00o;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4320OooOO0;
import oOOO0O0O.o0OOo0oO.C4321OooOO0O;
import oOOO0O0O.o0OOo0oO.C4322OooOO0o;
import oOOO0O0O.o0OOo0oO.C4323OooOOO;
import oOOO0O0O.o0OOo0oO.C4328OooOOo0;
import oOOO0O0O.o0OOo0oO.C4329OooOOoo;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4331OooOo0;
import oOOO0O0O.o0OOo0oO.C4333OooOo0O;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0OOo0oO.C4340OooOooO;
import oOOO0O0O.o0OOo0oO.C4342R7N8DF4OVS;
import oOOO0O0O.o0OOooo0.C4500eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4358eyd3OXAZgV implements C4316OooO0o {
    private static final int BUFFER_LENGTH = 32768;
    private static final int SAMPLE_NUMBER_UNKNOWN = -1;
    private static final int STATE_GET_FRAME_START_MARKER = 4;
    private static final int STATE_GET_STREAM_MARKER_AND_INFO_BLOCK_BYTES = 1;
    private static final int STATE_READ_FRAMES = 5;
    private static final int STATE_READ_ID3_METADATA = 0;
    private static final int STATE_READ_METADATA_BLOCKS = 3;
    private static final int STATE_READ_STREAM_MARKER = 2;
    private C4357Wja3o2vx62 binarySearchSeeker;
    private final C4643OooOoo0 buffer = new C4643OooOoo0(new byte[32768], 0);
    private int currentFrameBytesWritten;
    private long currentFrameFirstSampleNumber;
    private C4319OooO0oo extractorOutput;
    private C4323OooOOO flacStreamMetadata;
    private int frameStartMarker;
    @Nullable
    private Metadata id3Metadata;
    private final boolean id3MetadataDisabled;
    private int minFrameSize;
    private final C4320OooOO0 sampleNumberHolder;
    private int state;
    private final byte[] streamMarkerAndInfoBlock = new byte[42];
    private C4336OooOoO0 trackOutput;

    /* JADX WARNING: type inference failed for: r4v2, types: [oOOO0O0O.o0OOo0oO.OooOO0, java.lang.Object] */
    public C4358eyd3OXAZgV(int i) {
        this.id3MetadataDisabled = (i & 1) == 0 ? false : true;
        this.sampleNumberHolder = new Object();
        this.state = 0;
    }

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        Metadata HISPj7KHQ7 = new C4328OooOOo0().HISPj7KHQ7(oooO0oO, C4500eyd3OXAZgV.HISPj7KHQ7);
        if (HISPj7KHQ7 != null) {
            int cWbN6pumKk = HISPj7KHQ7.cWbN6pumKk();
        }
        C4643OooOoo0 oooOoo0 = new C4643OooOoo0(4);
        ((C4312OooO00o) oooO0oO).peekFully(oooOoo0.DxDJysLV5r(), 0, 4, false);
        return oooOoo0.OooOOo() == 1716281667;
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        this.extractorOutput = oooO0oo;
        this.trackOutput = oooO0oo.track(0, 1);
        oooO0oo.endTracks();
    }

    public final int eyd3OXAZgV(C4318OooO0oO oooO0oO, C4329OooOOoo oooOOoo) {
        C4323OooOOO oooOOO;
        C4333OooOo0O oooOo0O;
        long j;
        long j2;
        boolean z;
        long j3;
        boolean z2;
        C4318OooO0oO oooO0oO2 = oooO0oO;
        boolean z3 = true;
        int i = this.state;
        Metadata metadata = null;
        if (i == 0) {
            boolean z4 = !this.id3MetadataDisabled;
            oooO0oO.resetPeekPosition();
            long peekPosition = oooO0oO.getPeekPosition();
            Metadata HISPj7KHQ7 = new C4328OooOOo0().HISPj7KHQ7(oooO0oO2, z4 ? null : C4500eyd3OXAZgV.HISPj7KHQ7);
            if (!(HISPj7KHQ7 == null || HISPj7KHQ7.cWbN6pumKk() == 0)) {
                metadata = HISPj7KHQ7;
            }
            oooO0oO2.skipFully((int) (oooO0oO.getPeekPosition() - peekPosition));
            this.id3Metadata = metadata;
            this.state = 1;
            return 0;
        } else if (i != 1) {
            int i2 = 4;
            int i3 = 3;
            if (i != 2) {
                int i4 = 7;
                if (i != 3) {
                    long j4 = 0;
                    if (i == 4) {
                        oooO0oO.resetPeekPosition();
                        C4643OooOoo0 oooOoo0 = new C4643OooOoo0(2);
                        oooO0oO2.peekFully(oooOoo0.DxDJysLV5r(), 0, 2);
                        int OooOo0O = oooOoo0.OooOo0O();
                        if ((OooOo0O >> 2) == 16382) {
                            oooO0oO.resetPeekPosition();
                            this.frameStartMarker = OooOo0O;
                            C4319OooO0oo oooO0oo = this.extractorOutput;
                            int i5 = C4650Oooo0o0.HISPj7KHQ7;
                            long position = oooO0oO.getPosition();
                            long length = oooO0oO.getLength();
                            this.flacStreamMetadata.getClass();
                            C4323OooOOO oooOOO2 = this.flacStreamMetadata;
                            if (oooOOO2.OooO0O0 != null) {
                                oooOo0O = new C4322OooOO0o(oooOOO2, position);
                            } else if (length == -1 || oooOOO2.OooO00o <= 0) {
                                oooOo0O = new C4331OooOo0(oooOOO2.eyd3OXAZgV());
                            } else {
                                int i6 = this.frameStartMarker;
                                R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(oooOOO2, 23);
                                C4356HISPj7KHQ7 hISPj7KHQ7 = new C4356HISPj7KHQ7(oooOOO2, i6);
                                long eyd3OXAZgV = oooOOO2.eyd3OXAZgV();
                                int i7 = oooOOO2.eyd3OXAZgV;
                                int i8 = oooOOO2.DxDJysLV5r;
                                if (i8 > 0) {
                                    j = (((long) i8) + ((long) i7)) / 2;
                                    j2 = 1;
                                } else {
                                    int i9 = oooOOO2.Wja3o2vx62;
                                    int i10 = oooOOO2.HISPj7KHQ7;
                                    j = ((((i10 != i9 || i10 <= 0) ? 4096 : (long) i10) * ((long) oooOOO2.cWbN6pumKk)) * ((long) oooOOO2.SJowARcXwM)) / 8;
                                    j2 = 64;
                                }
                                C4342R7N8DF4OVS r7n8df4ovs2 = new C4342R7N8DF4OVS(r7n8df4ovs, hISPj7KHQ7, eyd3OXAZgV, oooOOO2.OooO00o, position, length, j + j2, Math.max(6, i7));
                                this.binarySearchSeeker = r7n8df4ovs2;
                                oooOo0O = r7n8df4ovs2.HISPj7KHQ7;
                            }
                            oooO0oo.BsUTWEAMAI(oooOo0O);
                            this.state = 5;
                            return 0;
                        }
                        oooO0oO.resetPeekPosition();
                        throw ParserException.createForMalformedContainer("First frame does not start with sync code.", (Throwable) null);
                    } else if (i == 5) {
                        this.trackOutput.getClass();
                        this.flacStreamMetadata.getClass();
                        C4357Wja3o2vx62 wja3o2vx62 = this.binarySearchSeeker;
                        if (wja3o2vx62 != null && wja3o2vx62.eyd3OXAZgV != null) {
                            return wja3o2vx62.HISPj7KHQ7(oooO0oO2, oooOOoo);
                        }
                        if (this.currentFrameFirstSampleNumber == -1) {
                            C4323OooOOO oooOOO3 = this.flacStreamMetadata;
                            oooO0oO.resetPeekPosition();
                            oooO0oO2.advancePeekPosition(1);
                            byte[] bArr = new byte[1];
                            oooO0oO2.peekFully(bArr, 0, 1);
                            boolean z5 = (bArr[0] & 1) == 1;
                            oooO0oO2.advancePeekPosition(2);
                            if (!z5) {
                                i4 = 6;
                            }
                            C4643OooOoo0 oooOoo02 = new C4643OooOoo0(i4);
                            byte[] DxDJysLV5r = oooOoo02.DxDJysLV5r();
                            int i11 = 0;
                            while (i11 < i4) {
                                int HISPj7KHQ72 = oooO0oO2.HISPj7KHQ7(i11, i4 - i11, DxDJysLV5r);
                                if (HISPj7KHQ72 == -1) {
                                    break;
                                }
                                i11 += HISPj7KHQ72;
                            }
                            oooOoo02.OooOoO(i11);
                            oooO0oO.resetPeekPosition();
                            try {
                                long OooOo0o = oooOoo02.OooOo0o();
                                if (!z5) {
                                    OooOo0o *= (long) oooOOO3.Wja3o2vx62;
                                }
                                j4 = OooOo0o;
                            } catch (NumberFormatException unused) {
                                z3 = false;
                            }
                            if (z3) {
                                this.currentFrameFirstSampleNumber = j4;
                                return 0;
                            }
                            throw ParserException.createForMalformedContainer((String) null, (Throwable) null);
                        }
                        int R7N8DF4OVS = this.buffer.R7N8DF4OVS();
                        if (R7N8DF4OVS < 32768) {
                            int read = oooO0oO2.read(this.buffer.DxDJysLV5r(), R7N8DF4OVS, 32768 - R7N8DF4OVS);
                            z = read == -1;
                            if (!z) {
                                this.buffer.OooOoO(R7N8DF4OVS + read);
                            } else if (this.buffer.HISPj7KHQ7() == 0) {
                                C4323OooOOO oooOOO4 = this.flacStreamMetadata;
                                int i12 = C4650Oooo0o0.HISPj7KHQ7;
                                this.trackOutput.HISPj7KHQ7((this.currentFrameFirstSampleNumber * 1000000) / ((long) oooOOO4.BsUTWEAMAI), 1, this.currentFrameBytesWritten, 0, (C4330OooOo) null);
                                return -1;
                            }
                        } else {
                            z = false;
                        }
                        int BsUTWEAMAI = this.buffer.BsUTWEAMAI();
                        int i13 = this.currentFrameBytesWritten;
                        int i14 = this.minFrameSize;
                        if (i13 < i14) {
                            C4643OooOoo0 oooOoo03 = this.buffer;
                            oooOoo03.OooOoo0(Math.min(i14 - i13, oooOoo03.HISPj7KHQ7()));
                        }
                        C4643OooOoo0 oooOoo04 = this.buffer;
                        this.flacStreamMetadata.getClass();
                        int BsUTWEAMAI2 = oooOoo04.BsUTWEAMAI();
                        while (true) {
                            if (BsUTWEAMAI2 <= oooOoo04.R7N8DF4OVS() - 16) {
                                oooOoo04.OooOoOO(BsUTWEAMAI2);
                                if (Wja3o2vx62.OooO(oooOoo04, this.flacStreamMetadata, this.frameStartMarker, this.sampleNumberHolder)) {
                                    oooOoo04.OooOoOO(BsUTWEAMAI2);
                                    j3 = this.sampleNumberHolder.HISPj7KHQ7;
                                    break;
                                }
                                BsUTWEAMAI2++;
                            } else {
                                if (z) {
                                    while (BsUTWEAMAI2 <= oooOoo04.R7N8DF4OVS() - this.minFrameSize) {
                                        oooOoo04.OooOoOO(BsUTWEAMAI2);
                                        try {
                                            z2 = Wja3o2vx62.OooO(oooOoo04, this.flacStreamMetadata, this.frameStartMarker, this.sampleNumberHolder);
                                        } catch (IndexOutOfBoundsException unused2) {
                                            z2 = false;
                                        }
                                        if (oooOoo04.BsUTWEAMAI() > oooOoo04.R7N8DF4OVS()) {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            oooOoo04.OooOoOO(BsUTWEAMAI2);
                                            j3 = this.sampleNumberHolder.HISPj7KHQ7;
                                            break;
                                        }
                                        BsUTWEAMAI2++;
                                    }
                                    oooOoo04.OooOoOO(oooOoo04.R7N8DF4OVS());
                                } else {
                                    oooOoo04.OooOoOO(BsUTWEAMAI2);
                                }
                                j3 = -1;
                            }
                        }
                        int BsUTWEAMAI3 = this.buffer.BsUTWEAMAI() - BsUTWEAMAI;
                        this.buffer.OooOoOO(BsUTWEAMAI);
                        this.trackOutput.DxDJysLV5r(BsUTWEAMAI3, this.buffer);
                        int i15 = this.currentFrameBytesWritten + BsUTWEAMAI3;
                        this.currentFrameBytesWritten = i15;
                        if (j3 != -1) {
                            C4323OooOOO oooOOO5 = this.flacStreamMetadata;
                            int i16 = C4650Oooo0o0.HISPj7KHQ7;
                            this.trackOutput.HISPj7KHQ7((this.currentFrameFirstSampleNumber * 1000000) / ((long) oooOOO5.BsUTWEAMAI), 1, i15, 0, (C4330OooOo) null);
                            this.currentFrameBytesWritten = 0;
                            this.currentFrameFirstSampleNumber = j3;
                        }
                        if (this.buffer.HISPj7KHQ7() >= 16) {
                            return 0;
                        }
                        int HISPj7KHQ73 = this.buffer.HISPj7KHQ7();
                        System.arraycopy(this.buffer.DxDJysLV5r(), this.buffer.BsUTWEAMAI(), this.buffer.DxDJysLV5r(), 0, HISPj7KHQ73);
                        this.buffer.OooOoOO(0);
                        this.buffer.OooOoO(HISPj7KHQ73);
                        return 0;
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    C4323OooOOO oooOOO6 = this.flacStreamMetadata;
                    boolean z6 = false;
                    while (!z6) {
                        oooO0oO.resetPeekPosition();
                        byte[] bArr2 = new byte[i2];
                        C4641OooOoOO oooOoOO = new C4641OooOoOO(bArr2, i2);
                        oooO0oO2.peekFully(bArr2, 0, i2);
                        boolean cWbN6pumKk = oooOoOO.cWbN6pumKk();
                        int SJowARcXwM = oooOoOO.SJowARcXwM(i4);
                        int SJowARcXwM2 = oooOoOO.SJowARcXwM(24) + i2;
                        if (SJowARcXwM == 0) {
                            byte[] bArr3 = new byte[38];
                            oooO0oO2.readFully(bArr3, 0, 38);
                            oooOOO6 = new C4323OooOOO(bArr3, i2);
                        } else if (oooOOO6 == null) {
                            throw new IllegalArgumentException();
                        } else if (SJowARcXwM == i3) {
                            C4643OooOoo0 oooOoo05 = new C4643OooOoo0(SJowARcXwM2);
                            oooO0oO2.readFully(oooOoo05.DxDJysLV5r(), 0, SJowARcXwM2);
                            oooOOO6 = oooOOO6.HISPj7KHQ7(C4321OooOO0O.HISPj7KHQ7(oooOoo05));
                        } else {
                            if (SJowARcXwM == i2) {
                                C4643OooOoo0 oooOoo06 = new C4643OooOoo0(SJowARcXwM2);
                                oooO0oO2.readFully(oooOoo06.DxDJysLV5r(), 0, SJowARcXwM2);
                                oooOoo06.OooOoo0(i2);
                                oooOOO = new C4323OooOOO(oooOOO6.HISPj7KHQ7, oooOOO6.Wja3o2vx62, oooOOO6.eyd3OXAZgV, oooOOO6.DxDJysLV5r, oooOOO6.BsUTWEAMAI, oooOOO6.cWbN6pumKk, oooOOO6.SJowARcXwM, oooOOO6.OooO00o, oooOOO6.OooO0O0, oooOOO6.BsUTWEAMAI(C4340OooOooO.Wja3o2vx62(Arrays.asList(C4340OooOooO.eyd3OXAZgV(oooOoo06, false, false).HISPj7KHQ7))));
                            } else if (SJowARcXwM == 6) {
                                C4643OooOoo0 oooOoo07 = new C4643OooOoo0(SJowARcXwM2);
                                oooO0oO2.readFully(oooOoo07.DxDJysLV5r(), 0, SJowARcXwM2);
                                oooOoo07.OooOoo0(4);
                                oooOOO = new C4323OooOOO(oooOOO6.HISPj7KHQ7, oooOOO6.Wja3o2vx62, oooOOO6.eyd3OXAZgV, oooOOO6.DxDJysLV5r, oooOOO6.BsUTWEAMAI, oooOOO6.cWbN6pumKk, oooOOO6.SJowARcXwM, oooOOO6.OooO00o, oooOOO6.OooO0O0, oooOOO6.BsUTWEAMAI(new Metadata((List) ImmutableList.of(PictureFrame.HISPj7KHQ7(oooOoo07)))));
                            } else {
                                oooO0oO2.skipFully(SJowARcXwM2);
                            }
                            oooOOO6 = oooOOO;
                        }
                        int i17 = C4650Oooo0o0.HISPj7KHQ7;
                        this.flacStreamMetadata = oooOOO6;
                        z6 = cWbN6pumKk;
                        i2 = 4;
                        i3 = 3;
                        i4 = 7;
                    }
                    this.flacStreamMetadata.getClass();
                    this.minFrameSize = Math.max(this.flacStreamMetadata.eyd3OXAZgV, 6);
                    C4336OooOoO0 oooOoO0 = this.trackOutput;
                    int i18 = C4650Oooo0o0.HISPj7KHQ7;
                    oooOoO0.Wja3o2vx62(this.flacStreamMetadata.DxDJysLV5r(this.streamMarkerAndInfoBlock, this.id3Metadata));
                    this.state = 4;
                    return 0;
                }
            } else {
                C4643OooOoo0 oooOoo08 = new C4643OooOoo0(4);
                oooO0oO2.readFully(oooOoo08.DxDJysLV5r(), 0, 4);
                if (oooOoo08.OooOOo() == 1716281667) {
                    this.state = 3;
                    return 0;
                }
                throw ParserException.createForMalformedContainer("Failed to read FLAC stream marker.", (Throwable) null);
            }
        } else {
            byte[] bArr4 = this.streamMarkerAndInfoBlock;
            oooO0oO2.peekFully(bArr4, 0, bArr4.length);
            oooO0oO.resetPeekPosition();
            this.state = 2;
            return 0;
        }
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        long j3 = 0;
        if (j == 0) {
            this.state = 0;
        } else {
            C4357Wja3o2vx62 wja3o2vx62 = this.binarySearchSeeker;
            if (wja3o2vx62 != null) {
                wja3o2vx62.eyd3OXAZgV(j2);
            }
        }
        if (j2 != 0) {
            j3 = -1;
        }
        this.currentFrameFirstSampleNumber = j3;
        this.currentFrameBytesWritten = 0;
        this.buffer.OooOo(0);
    }
}
