package oOOO0O0O.o00O0o0O;

import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import com.facebook.gamingservices.Wja3o2vx62;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00O0OoO.C2174OooO0Oo;
import oOOO0O0O.o00O0OoO.C2178OooO0oo;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2189OooOo0;
import oOOO0O0O.o00O0OoO.C2190OooOo0O;
import oOOO0O0O.o00O0OoO.C2195OooOoo;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;
import oOOO0O0O.o00O0OoO.C2202Oooo0O0;
import oOOO0O0O.o00O0OoO.C2203Oooo0OO;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.o00O0OoO.C2213OoooOOO;
import oOOO0O0O.o00O0OoO.OooOo;
import oOOO0O0O.o00O0OoO.OooOo00;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class eyd3OXAZgV implements C2185OooOOOo {
    private static final int BUFFER_LENGTH = 32768;
    private static final int SAMPLE_NUMBER_UNKNOWN = -1;
    private static final int STATE_GET_FRAME_START_MARKER = 4;
    private static final int STATE_GET_STREAM_MARKER_AND_INFO_BLOCK_BYTES = 1;
    private static final int STATE_READ_FRAMES = 5;
    private static final int STATE_READ_ID3_METADATA = 0;
    private static final int STATE_READ_METADATA_BLOCKS = 3;
    private static final int STATE_READ_STREAM_MARKER = 2;
    private Wja3o2vx62 binarySearchSeeker;
    private final C1913OooOOOo buffer = new C1913OooOOOo(new byte[32768], 0);
    private int currentFrameBytesWritten;
    private long currentFrameFirstSampleNumber;
    private C2186OooOOo extractorOutput;
    private OooOo flacStreamMetadata;
    private int frameStartMarker;
    private Metadata id3Metadata;
    private final boolean id3MetadataDisabled;
    private int minFrameSize;
    private final OooOo00 sampleNumberHolder;
    private int state;
    private final byte[] streamMarkerAndInfoBlock = new byte[42];
    private C2210OoooO00 trackOutput;

    /* JADX WARNING: type inference failed for: r4v2, types: [oOOO0O0O.o00O0OoO.OooOo00, java.lang.Object] */
    public eyd3OXAZgV(int i) {
        this.id3MetadataDisabled = (i & 1) == 0 ? false : true;
        this.sampleNumberHolder = new Object();
        this.state = 0;
    }

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        Metadata HISPj7KHQ7 = new C2195OooOoo().HISPj7KHQ7(oooOOo0, oOOO0O0O.o00O.eyd3OXAZgV.HISPj7KHQ7);
        if (HISPj7KHQ7 != null) {
            int cWbN6pumKk = HISPj7KHQ7.cWbN6pumKk();
        }
        C1913OooOOOo oooOOOo = new C1913OooOOOo(4);
        ((C2178OooO0oo) oooOOo0).peekFully(oooOOOo.DxDJysLV5r(), 0, 4, false);
        return oooOOOo.OooOo00() == 1716281667;
    }

    public final int Wja3o2vx62(C2187OooOOo0 oooOOo0, C2201Oooo00o oooo00o) {
        OooOo oooOo;
        C2203Oooo0OO oooo0OO;
        long j;
        long j2;
        boolean z;
        long j3;
        boolean z2;
        C2187OooOOo0 oooOOo02 = oooOOo0;
        boolean z3 = true;
        int i = this.state;
        Metadata metadata = null;
        if (i == 0) {
            boolean z4 = !this.id3MetadataDisabled;
            oooOOo0.resetPeekPosition();
            long peekPosition = oooOOo0.getPeekPosition();
            Metadata HISPj7KHQ7 = new C2195OooOoo().HISPj7KHQ7(oooOOo02, z4 ? null : oOOO0O0O.o00O.eyd3OXAZgV.HISPj7KHQ7);
            if (!(HISPj7KHQ7 == null || HISPj7KHQ7.cWbN6pumKk() == 0)) {
                metadata = HISPj7KHQ7;
            }
            oooOOo02.skipFully((int) (oooOOo0.getPeekPosition() - peekPosition));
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
                        oooOOo0.resetPeekPosition();
                        C1913OooOOOo oooOOOo = new C1913OooOOOo(2);
                        oooOOo02.peekFully(oooOOOo.DxDJysLV5r(), 0, 2);
                        int OooOo = oooOOOo.OooOo();
                        if ((OooOo >> 2) == 16382) {
                            oooOOo0.resetPeekPosition();
                            this.frameStartMarker = OooOo;
                            C2186OooOOo oooOOo = this.extractorOutput;
                            int i5 = C1919OooOo0o.HISPj7KHQ7;
                            long position = oooOOo0.getPosition();
                            long length = oooOOo0.getLength();
                            this.flacStreamMetadata.getClass();
                            OooOo oooOo2 = this.flacStreamMetadata;
                            if (oooOo2.OooO0O0 != null) {
                                oooo0OO = new C2190OooOo0O(oooOo2, position);
                            } else if (length == -1 || oooOo2.OooO00o <= 0) {
                                oooo0OO = new C2202Oooo0O0(oooOo2.eyd3OXAZgV());
                            } else {
                                int i6 = this.frameStartMarker;
                                Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(oooOo2, 18);
                                HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(oooOo2, i6);
                                long eyd3OXAZgV = oooOo2.eyd3OXAZgV();
                                int i7 = oooOo2.eyd3OXAZgV;
                                int i8 = oooOo2.DxDJysLV5r;
                                if (i8 > 0) {
                                    j = (((long) i8) + ((long) i7)) / 2;
                                    j2 = 1;
                                } else {
                                    int i9 = oooOo2.Wja3o2vx62;
                                    int i10 = oooOo2.HISPj7KHQ7;
                                    j = ((((i10 != i9 || i10 <= 0) ? 4096 : (long) i10) * ((long) oooOo2.cWbN6pumKk)) * ((long) oooOo2.SJowARcXwM)) / 8;
                                    j2 = 64;
                                }
                                C2174OooO0Oo oooO0Oo = new C2174OooO0Oo(wja3o2vx62, hISPj7KHQ7, eyd3OXAZgV, oooOo2.OooO00o, position, length, j + j2, Math.max(6, i7));
                                this.binarySearchSeeker = oooO0Oo;
                                oooo0OO = oooO0Oo.HISPj7KHQ7;
                            }
                            oooOOo.SJowARcXwM(oooo0OO);
                            this.state = 5;
                            return 0;
                        }
                        oooOOo0.resetPeekPosition();
                        throw ParserException.createForMalformedContainer("First frame does not start with sync code.", (Throwable) null);
                    } else if (i == 5) {
                        this.trackOutput.getClass();
                        this.flacStreamMetadata.getClass();
                        Wja3o2vx62 wja3o2vx622 = this.binarySearchSeeker;
                        if (wja3o2vx622 != null && wja3o2vx622.eyd3OXAZgV != null) {
                            return wja3o2vx622.HISPj7KHQ7(oooOOo02, oooo00o);
                        }
                        if (this.currentFrameFirstSampleNumber == -1) {
                            OooOo oooOo3 = this.flacStreamMetadata;
                            oooOOo0.resetPeekPosition();
                            oooOOo02.advancePeekPosition(1);
                            byte[] bArr = new byte[1];
                            oooOOo02.peekFully(bArr, 0, 1);
                            boolean z5 = (bArr[0] & 1) == 1;
                            oooOOo02.advancePeekPosition(2);
                            if (!z5) {
                                i4 = 6;
                            }
                            C1913OooOOOo oooOOOo2 = new C1913OooOOOo(i4);
                            byte[] DxDJysLV5r = oooOOOo2.DxDJysLV5r();
                            int i11 = 0;
                            while (i11 < i4) {
                                int HISPj7KHQ72 = oooOOo02.HISPj7KHQ7(i11, i4 - i11, DxDJysLV5r);
                                if (HISPj7KHQ72 == -1) {
                                    break;
                                }
                                i11 += HISPj7KHQ72;
                            }
                            oooOOOo2.OooOoo(i11);
                            oooOOo0.resetPeekPosition();
                            try {
                                long OooOoO0 = oooOOOo2.OooOoO0();
                                if (!z5) {
                                    OooOoO0 *= (long) oooOo3.Wja3o2vx62;
                                }
                                j4 = OooOoO0;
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
                            int read = oooOOo02.read(this.buffer.DxDJysLV5r(), R7N8DF4OVS, 32768 - R7N8DF4OVS);
                            z = read == -1;
                            if (!z) {
                                this.buffer.OooOoo(R7N8DF4OVS + read);
                            } else if (this.buffer.HISPj7KHQ7() == 0) {
                                OooOo oooOo4 = this.flacStreamMetadata;
                                int i12 = C1919OooOo0o.HISPj7KHQ7;
                                this.trackOutput.HISPj7KHQ7((this.currentFrameFirstSampleNumber * 1000000) / ((long) oooOo4.BsUTWEAMAI), 1, this.currentFrameBytesWritten, 0, (C2199Oooo) null);
                                return -1;
                            }
                        } else {
                            z = false;
                        }
                        int BsUTWEAMAI = this.buffer.BsUTWEAMAI();
                        int i13 = this.currentFrameBytesWritten;
                        int i14 = this.minFrameSize;
                        if (i13 < i14) {
                            C1913OooOOOo oooOOOo3 = this.buffer;
                            oooOOOo3.OooOooo(Math.min(i14 - i13, oooOOOo3.HISPj7KHQ7()));
                        }
                        C1913OooOOOo oooOOOo4 = this.buffer;
                        this.flacStreamMetadata.getClass();
                        int BsUTWEAMAI2 = oooOOOo4.BsUTWEAMAI();
                        while (true) {
                            if (BsUTWEAMAI2 <= oooOOOo4.R7N8DF4OVS() - 16) {
                                oooOOOo4.OooOooO(BsUTWEAMAI2);
                                if (C8368OooOo0o.OooOOO(oooOOOo4, this.flacStreamMetadata, this.frameStartMarker, this.sampleNumberHolder)) {
                                    oooOOOo4.OooOooO(BsUTWEAMAI2);
                                    j3 = this.sampleNumberHolder.HISPj7KHQ7;
                                    break;
                                }
                                BsUTWEAMAI2++;
                            } else {
                                if (z) {
                                    while (BsUTWEAMAI2 <= oooOOOo4.R7N8DF4OVS() - this.minFrameSize) {
                                        oooOOOo4.OooOooO(BsUTWEAMAI2);
                                        try {
                                            z2 = C8368OooOo0o.OooOOO(oooOOOo4, this.flacStreamMetadata, this.frameStartMarker, this.sampleNumberHolder);
                                        } catch (IndexOutOfBoundsException unused2) {
                                            z2 = false;
                                        }
                                        if (oooOOOo4.BsUTWEAMAI() > oooOOOo4.R7N8DF4OVS()) {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            oooOOOo4.OooOooO(BsUTWEAMAI2);
                                            j3 = this.sampleNumberHolder.HISPj7KHQ7;
                                            break;
                                        }
                                        BsUTWEAMAI2++;
                                    }
                                    oooOOOo4.OooOooO(oooOOOo4.R7N8DF4OVS());
                                } else {
                                    oooOOOo4.OooOooO(BsUTWEAMAI2);
                                }
                                j3 = -1;
                            }
                        }
                        int BsUTWEAMAI3 = this.buffer.BsUTWEAMAI() - BsUTWEAMAI;
                        this.buffer.OooOooO(BsUTWEAMAI);
                        this.trackOutput.eyd3OXAZgV(this.buffer, BsUTWEAMAI3, 0);
                        int i15 = this.currentFrameBytesWritten + BsUTWEAMAI3;
                        this.currentFrameBytesWritten = i15;
                        if (j3 != -1) {
                            OooOo oooOo5 = this.flacStreamMetadata;
                            int i16 = C1919OooOo0o.HISPj7KHQ7;
                            this.trackOutput.HISPj7KHQ7((this.currentFrameFirstSampleNumber * 1000000) / ((long) oooOo5.BsUTWEAMAI), 1, i15, 0, (C2199Oooo) null);
                            this.currentFrameBytesWritten = 0;
                            this.currentFrameFirstSampleNumber = j3;
                        }
                        if (this.buffer.HISPj7KHQ7() >= 16) {
                            return 0;
                        }
                        int HISPj7KHQ73 = this.buffer.HISPj7KHQ7();
                        System.arraycopy(this.buffer.DxDJysLV5r(), this.buffer.BsUTWEAMAI(), this.buffer.DxDJysLV5r(), 0, HISPj7KHQ73);
                        this.buffer.OooOooO(0);
                        this.buffer.OooOoo(HISPj7KHQ73);
                        return 0;
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    OooOo oooOo6 = this.flacStreamMetadata;
                    boolean z6 = false;
                    while (!z6) {
                        oooOOo0.resetPeekPosition();
                        byte[] bArr2 = new byte[i2];
                        OooOOOO oooOOOO = new OooOOOO(bArr2, i2);
                        oooOOo02.peekFully(bArr2, 0, i2);
                        boolean cWbN6pumKk = oooOOOO.cWbN6pumKk();
                        int SJowARcXwM = oooOOOO.SJowARcXwM(i4);
                        int SJowARcXwM2 = oooOOOO.SJowARcXwM(24) + i2;
                        if (SJowARcXwM == 0) {
                            byte[] bArr3 = new byte[38];
                            oooOOo02.readFully(bArr3, 0, 38);
                            oooOo6 = new OooOo(bArr3, i2);
                        } else if (oooOo6 == null) {
                            throw new IllegalArgumentException();
                        } else if (SJowARcXwM == i3) {
                            C1913OooOOOo oooOOOo5 = new C1913OooOOOo(SJowARcXwM2);
                            oooOOo02.readFully(oooOOOo5.DxDJysLV5r(), 0, SJowARcXwM2);
                            oooOo6 = oooOo6.HISPj7KHQ7(C2189OooOo0.HISPj7KHQ7(oooOOOo5));
                        } else {
                            if (SJowARcXwM == i2) {
                                C1913OooOOOo oooOOOo6 = new C1913OooOOOo(SJowARcXwM2);
                                oooOOo02.readFully(oooOOOo6.DxDJysLV5r(), 0, SJowARcXwM2);
                                oooOOOo6.OooOooo(i2);
                                oooOo = new OooOo(oooOo6.HISPj7KHQ7, oooOo6.Wja3o2vx62, oooOo6.eyd3OXAZgV, oooOo6.DxDJysLV5r, oooOo6.BsUTWEAMAI, oooOo6.cWbN6pumKk, oooOo6.SJowARcXwM, oooOo6.OooO00o, oooOo6.OooO0O0, oooOo6.BsUTWEAMAI(C2213OoooOOO.Wja3o2vx62(Arrays.asList(C2213OoooOOO.eyd3OXAZgV(oooOOOo6, false, false).HISPj7KHQ7))));
                            } else if (SJowARcXwM == 6) {
                                C1913OooOOOo oooOOOo7 = new C1913OooOOOo(SJowARcXwM2);
                                oooOOo02.readFully(oooOOOo7.DxDJysLV5r(), 0, SJowARcXwM2);
                                oooOOOo7.OooOooo(4);
                                oooOo = new OooOo(oooOo6.HISPj7KHQ7, oooOo6.Wja3o2vx62, oooOo6.eyd3OXAZgV, oooOo6.DxDJysLV5r, oooOo6.BsUTWEAMAI, oooOo6.cWbN6pumKk, oooOo6.SJowARcXwM, oooOo6.OooO00o, oooOo6.OooO0O0, oooOo6.BsUTWEAMAI(new Metadata((List) ImmutableList.of(PictureFrame.HISPj7KHQ7(oooOOOo7)))));
                            } else {
                                oooOOo02.skipFully(SJowARcXwM2);
                            }
                            oooOo6 = oooOo;
                        }
                        int i17 = C1919OooOo0o.HISPj7KHQ7;
                        this.flacStreamMetadata = oooOo6;
                        z6 = cWbN6pumKk;
                        i2 = 4;
                        i3 = 3;
                        i4 = 7;
                    }
                    this.flacStreamMetadata.getClass();
                    this.minFrameSize = Math.max(this.flacStreamMetadata.eyd3OXAZgV, 6);
                    C2210OoooO00 ooooO00 = this.trackOutput;
                    int i18 = C1919OooOo0o.HISPj7KHQ7;
                    ooooO00.Wja3o2vx62(this.flacStreamMetadata.DxDJysLV5r(this.streamMarkerAndInfoBlock, this.id3Metadata));
                    this.state = 4;
                    return 0;
                }
            } else {
                C1913OooOOOo oooOOOo8 = new C1913OooOOOo(4);
                oooOOo02.readFully(oooOOOo8.DxDJysLV5r(), 0, 4);
                if (oooOOOo8.OooOo00() == 1716281667) {
                    this.state = 3;
                    return 0;
                }
                throw ParserException.createForMalformedContainer("Failed to read FLAC stream marker.", (Throwable) null);
            }
        } else {
            byte[] bArr4 = this.streamMarkerAndInfoBlock;
            oooOOo02.peekFully(bArr4, 0, bArr4.length);
            oooOOo0.resetPeekPosition();
            this.state = 2;
            return 0;
        }
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        this.extractorOutput = oooOOo;
        this.trackOutput = oooOOo.track(0, 1);
        oooOOo.endTracks();
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        long j3 = 0;
        if (j == 0) {
            this.state = 0;
        } else {
            Wja3o2vx62 wja3o2vx62 = this.binarySearchSeeker;
            if (wja3o2vx62 != null) {
                wja3o2vx62.eyd3OXAZgV(j2);
            }
        }
        if (j2 != 0) {
            j3 = -1;
        }
        this.currentFrameFirstSampleNumber = j3;
        this.currentFrameBytesWritten = 0;
        this.buffer.OooOoOO(0);
    }
}
