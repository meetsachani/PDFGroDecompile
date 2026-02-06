package io.grpc.internal;

import java.io.Closeable;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import java.util.zip.ZipException;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooo0.OooO;
import oOOO0O0O.oOo0000O.C9625Oooo0OO;
import oOOO0O0O.oOo0000O.C9726o00oO0o;
import okhttp3.internal.http2.Settings;

public final class R7N8DF4OVS implements Closeable {
    private static final int GZIP_HEADER_MIN_SIZE = 10;
    private static final int GZIP_MAGIC = 35615;
    private static final int GZIP_TRAILER_SIZE = 8;
    private static final int HEADER_COMMENT_FLAG = 16;
    private static final int HEADER_CRC_FLAG = 2;
    private static final int HEADER_EXTRA_FLAG = 4;
    private static final int HEADER_NAME_FLAG = 8;
    private static final int INFLATE_BUFFER_SIZE = 512;
    private static final int UNSIGNED_SHORT_SIZE = 2;
    private int bytesConsumed = 0;
    private boolean closed = false;
    /* access modifiers changed from: private */
    public final CRC32 crc = new CRC32();
    private int deflatedBytesConsumed = 0;
    private long expectedGzipTrailerIsize;
    private int gzipHeaderFlag;
    private final C9726o00oO0o gzipMetadataReader = new C9726o00oO0o(this);
    /* access modifiers changed from: private */
    public final C9625Oooo0OO gzippedData = new C9625Oooo0OO();
    private int headerExtraToRead;
    private Inflater inflater;
    /* access modifiers changed from: private */
    public final byte[] inflaterInput = new byte[512];
    /* access modifiers changed from: private */
    public int inflaterInputEnd;
    /* access modifiers changed from: private */
    public int inflaterInputStart;
    private boolean isStalled = true;
    private GzipInflatingBuffer$State state = GzipInflatingBuffer$State.HEADER;

    public static /* synthetic */ void DxDJysLV5r(R7N8DF4OVS r7n8df4ovs, int i) {
        r7n8df4ovs.inflaterInputStart += i;
    }

    public static /* synthetic */ void OooOOO(R7N8DF4OVS r7n8df4ovs, int i) {
        r7n8df4ovs.bytesConsumed += i;
    }

    public final void OooOOOo(OooO oooO) {
        C5505OooOOO0.OoooOoO(!this.closed, "GzipInflatingBuffer is closed");
        this.gzippedData.eyd3OXAZgV(oooO);
        this.isStalled = false;
    }

    public final int OooOOoo() {
        int i = this.bytesConsumed;
        this.bytesConsumed = 0;
        return i;
    }

    public final int OooOo0o() {
        int i = this.deflatedBytesConsumed;
        this.deflatedBytesConsumed = 0;
        return i;
    }

    public final boolean OooOoOO() {
        C5505OooOOO0.OoooOoO(!this.closed, "GzipInflatingBuffer is closed");
        return (this.gzipMetadataReader.DxDJysLV5r() == 0 && this.state == GzipInflatingBuffer$State.HEADER) ? false : true;
    }

    public final int Oooo000(int i, int i2, byte[] bArr) {
        boolean z;
        int i3;
        boolean z2 = true;
        C5505OooOOO0.OoooOoO(!this.closed, "GzipInflatingBuffer is closed");
        int i4 = 0;
        while (true) {
            z = true;
            while (z && (i3 = i2 - i4) > 0) {
                switch (BsUTWEAMAI.HISPj7KHQ7[this.state.ordinal()]) {
                    case 1:
                        if (this.gzipMetadataReader.DxDJysLV5r() >= 10) {
                            if (this.gzipMetadataReader.eyd3OXAZgV() != GZIP_MAGIC) {
                                throw new ZipException("Not in GZIP format");
                            } else if (this.gzipMetadataReader.Wja3o2vx62() == 8) {
                                this.gzipHeaderFlag = this.gzipMetadataReader.Wja3o2vx62();
                                C9726o00oO0o.HISPj7KHQ7(this.gzipMetadataReader, 6);
                                this.state = GzipInflatingBuffer$State.HEADER_EXTRA_LEN;
                                continue;
                            } else {
                                throw new ZipException("Unsupported compression method");
                            }
                        }
                        break;
                    case 2:
                        if ((this.gzipHeaderFlag & 4) == 4) {
                            if (this.gzipMetadataReader.DxDJysLV5r() >= 2) {
                                this.headerExtraToRead = this.gzipMetadataReader.eyd3OXAZgV();
                                this.state = GzipInflatingBuffer$State.HEADER_EXTRA;
                                break;
                            }
                        } else {
                            this.state = GzipInflatingBuffer$State.HEADER_NAME;
                            continue;
                        }
                        break;
                    case 3:
                        int DxDJysLV5r = this.gzipMetadataReader.DxDJysLV5r();
                        int i5 = this.headerExtraToRead;
                        if (DxDJysLV5r >= i5) {
                            C9726o00oO0o.HISPj7KHQ7(this.gzipMetadataReader, i5);
                            this.state = GzipInflatingBuffer$State.HEADER_NAME;
                            continue;
                        }
                        break;
                    case 4:
                        if ((this.gzipHeaderFlag & 8) == 8) {
                            C9726o00oO0o o00oo0o = this.gzipMetadataReader;
                            while (o00oo0o.DxDJysLV5r() > 0) {
                                if (o00oo0o.Wja3o2vx62() == 0) {
                                    this.state = GzipInflatingBuffer$State.HEADER_COMMENT;
                                    break;
                                }
                            }
                            break;
                        } else {
                            this.state = GzipInflatingBuffer$State.HEADER_COMMENT;
                            continue;
                        }
                    case 5:
                        if ((this.gzipHeaderFlag & 16) == 16) {
                            C9726o00oO0o o00oo0o2 = this.gzipMetadataReader;
                            while (o00oo0o2.DxDJysLV5r() > 0) {
                                if (o00oo0o2.Wja3o2vx62() == 0) {
                                    this.state = GzipInflatingBuffer$State.HEADER_CRC;
                                    break;
                                }
                            }
                            break;
                        } else {
                            this.state = GzipInflatingBuffer$State.HEADER_CRC;
                            continue;
                        }
                    case 6:
                        if ((this.gzipHeaderFlag & 2) != 2) {
                            this.state = GzipInflatingBuffer$State.INITIALIZE_INFLATER;
                            continue;
                        } else if (this.gzipMetadataReader.DxDJysLV5r() >= 2) {
                            if ((((int) this.crc.getValue()) & Settings.DEFAULT_INITIAL_WINDOW_SIZE) == this.gzipMetadataReader.eyd3OXAZgV()) {
                                this.state = GzipInflatingBuffer$State.INITIALIZE_INFLATER;
                                break;
                            } else {
                                throw new ZipException("Corrupt GZIP header");
                            }
                        }
                        break;
                    case 7:
                        Inflater inflater2 = this.inflater;
                        if (inflater2 == null) {
                            this.inflater = new Inflater(true);
                        } else {
                            inflater2.reset();
                        }
                        this.crc.reset();
                        int i6 = this.inflaterInputEnd;
                        int i7 = this.inflaterInputStart;
                        int i8 = i6 - i7;
                        if (i8 <= 0) {
                            this.state = GzipInflatingBuffer$State.INFLATER_NEEDS_INPUT;
                            break;
                        } else {
                            this.inflater.setInput(this.inflaterInput, i7, i8);
                            this.state = GzipInflatingBuffer$State.INFLATING;
                            continue;
                        }
                    case 8:
                        int i9 = i + i4;
                        C5505OooOOO0.OoooOoO(this.inflater != null, "inflater is null");
                        try {
                            int totalIn = this.inflater.getTotalIn();
                            int inflate = this.inflater.inflate(bArr, i9, i3);
                            int totalIn2 = this.inflater.getTotalIn() - totalIn;
                            this.bytesConsumed += totalIn2;
                            this.deflatedBytesConsumed += totalIn2;
                            this.inflaterInputStart += totalIn2;
                            this.crc.update(bArr, i9, inflate);
                            if (this.inflater.finished()) {
                                this.expectedGzipTrailerIsize = this.inflater.getBytesWritten() & 4294967295L;
                                this.state = GzipInflatingBuffer$State.TRAILER;
                            } else if (this.inflater.needsInput()) {
                                this.state = GzipInflatingBuffer$State.INFLATER_NEEDS_INPUT;
                            }
                            i4 += inflate;
                            if (this.state == GzipInflatingBuffer$State.TRAILER) {
                                z = Oooo0o0();
                                break;
                            } else {
                                continue;
                            }
                        } catch (DataFormatException e) {
                            throw new DataFormatException("Inflater data format exception: " + e.getMessage());
                        }
                    case 9:
                        C5505OooOOO0.OoooOoO(this.inflater != null, "inflater is null");
                        C5505OooOOO0.OoooOoO(this.inflaterInputStart == this.inflaterInputEnd, "inflaterInput has unconsumed bytes");
                        int min = Math.min(this.gzippedData.OooO0OO(), 512);
                        if (min != 0) {
                            this.inflaterInputStart = 0;
                            this.inflaterInputEnd = min;
                            this.gzippedData.o00oO0O(this.inflaterInput, 0, min);
                            this.inflater.setInput(this.inflaterInput, this.inflaterInputStart, min);
                            this.state = GzipInflatingBuffer$State.INFLATING;
                            continue;
                        }
                        break;
                    case 10:
                        z = Oooo0o0();
                        break;
                    default:
                        throw new AssertionError("Invalid state: " + this.state);
                }
                z = false;
            }
        }
        if (z && (this.state != GzipInflatingBuffer$State.HEADER || this.gzipMetadataReader.DxDJysLV5r() >= 10)) {
            z2 = false;
        }
        this.isStalled = z2;
        return i4;
    }

    public final boolean Oooo00O() {
        C5505OooOOO0.OoooOoO(!this.closed, "GzipInflatingBuffer is closed");
        return this.isStalled;
    }

    public final boolean Oooo0o0() {
        if (this.inflater != null && this.gzipMetadataReader.DxDJysLV5r() <= 18) {
            this.inflater.end();
            this.inflater = null;
        }
        if (this.gzipMetadataReader.DxDJysLV5r() < 8) {
            return false;
        }
        long value = this.crc.getValue();
        C9726o00oO0o o00oo0o = this.gzipMetadataReader;
        if (value == (((long) o00oo0o.eyd3OXAZgV()) | (((long) o00oo0o.eyd3OXAZgV()) << 16))) {
            long j = this.expectedGzipTrailerIsize;
            C9726o00oO0o o00oo0o2 = this.gzipMetadataReader;
            if (j == ((((long) o00oo0o2.eyd3OXAZgV()) << 16) | ((long) o00oo0o2.eyd3OXAZgV()))) {
                this.crc.reset();
                this.state = GzipInflatingBuffer$State.HEADER;
                return true;
            }
        }
        throw new ZipException("Corrupt GZIP trailer");
    }

    public final void close() {
        if (!this.closed) {
            this.closed = true;
            this.gzippedData.close();
            Inflater inflater2 = this.inflater;
            if (inflater2 != null) {
                inflater2.end();
                this.inflater = null;
            }
        }
    }
}
