package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.pdf.MemoryLimitsAwareException;

/* renamed from: oOOO0O0O.o0ooO0OO.Oooo0O0  reason: case insensitive filesystem */
public final class C6730Oooo0O0 {
    private static final int SINGLE_DECOMPRESSED_PDF_STREAM_MIN_SIZE = 21474836;
    private static final int SINGLE_SCALE_COEFFICIENT = 100;
    private static final long SUM_OF_DECOMPRESSED_PDF_STREAMW_MIN_SIZE = 107374182;
    private static final int SUM_SCALE_COEFFICIENT = 500;
    public boolean HISPj7KHQ7;
    private long allMemoryUsedForDecompression;
    private long maxSizeOfDecompressedPdfStreamsSum;
    private int maxSizeOfSingleDecompressedPdfStream;
    private long memoryUsedForCurrentPdfStreamDecompression;

    public C6730Oooo0O0() {
        this.allMemoryUsedForDecompression = 0;
        this.memoryUsedForCurrentPdfStreamDecompression = 0;
        this.HISPj7KHQ7 = false;
        this.maxSizeOfSingleDecompressedPdfStream = SINGLE_DECOMPRESSED_PDF_STREAM_MIN_SIZE;
        this.maxSizeOfDecompressedPdfStreamsSum = SUM_OF_DECOMPRESSED_PDF_STREAMW_MIN_SIZE;
    }

    public final int BsUTWEAMAI() {
        return this.maxSizeOfSingleDecompressedPdfStream;
    }

    public final long DxDJysLV5r() {
        return this.allMemoryUsedForDecompression;
    }

    public final void HISPj7KHQ7() {
        this.memoryUsedForCurrentPdfStreamDecompression = 0;
        this.HISPj7KHQ7 = true;
    }

    public final void Wja3o2vx62(long j) {
        if (this.HISPj7KHQ7 && this.memoryUsedForCurrentPdfStreamDecompression < j) {
            this.memoryUsedForCurrentPdfStreamDecompression = j;
            if (j > ((long) this.maxSizeOfSingleDecompressedPdfStream)) {
                throw new MemoryLimitsAwareException(MemoryLimitsAwareException.DuringDecompressionSingleStreamOccupiedMoreMemoryThanAllowed);
            }
        }
    }

    public final void eyd3OXAZgV() {
        long j = this.allMemoryUsedForDecompression + this.memoryUsedForCurrentPdfStreamDecompression;
        this.allMemoryUsedForDecompression = j;
        if (j <= this.maxSizeOfDecompressedPdfStreamsSum) {
            this.memoryUsedForCurrentPdfStreamDecompression = 0;
            this.HISPj7KHQ7 = false;
            return;
        }
        throw new MemoryLimitsAwareException(MemoryLimitsAwareException.DuringDecompressionMultipleStreamsInSumOccupiedMoreMemoryThanAllowed);
    }

    public C6730Oooo0O0(long j) {
        this.allMemoryUsedForDecompression = 0;
        this.memoryUsedForCurrentPdfStreamDecompression = 0;
        this.HISPj7KHQ7 = false;
        long j2 = (long) 100;
        long j3 = j * j2;
        j3 = j3 < 21474836 ? 21474836 : j3;
        long j4 = 21474836 * j2;
        this.maxSizeOfSingleDecompressedPdfStream = (int) (j3 > j4 ? j4 : j3);
        long j5 = (long) 500;
        long j6 = j * j5;
        j6 = j6 < SUM_OF_DECOMPRESSED_PDF_STREAMW_MIN_SIZE ? 107374182 : j6;
        long j7 = SUM_OF_DECOMPRESSED_PDF_STREAMW_MIN_SIZE * j5;
        this.maxSizeOfDecompressedPdfStreamsSum = j6 > j7 ? j7 : j6;
    }
}
