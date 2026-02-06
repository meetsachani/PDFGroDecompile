package oOOO0O0O.oO0ooO00;

import kotlin.jvm.functions.Function2;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooOo00 {
    @NotNull
    private static final C8663OooOOoo Companion = new Object();
    @NotNull
    private static final long[] EMPTY_HIGH_MARKS = new long[0];
    @NotNull
    private final SerialDescriptor descriptor;
    @NotNull
    private final long[] highMarksArray;
    private long lowerMarks;
    @NotNull
    private final Function2<SerialDescriptor, Integer, Boolean> readIfAbsent;

    public OooOo00(SerialDescriptor serialDescriptor, Function2 function2) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        this.descriptor = serialDescriptor;
        this.readIfAbsent = function2;
        int DxDJysLV5r = serialDescriptor.DxDJysLV5r();
        long j = 0;
        if (DxDJysLV5r <= 64) {
            this.lowerMarks = DxDJysLV5r != 64 ? -1 << DxDJysLV5r : j;
            this.highMarksArray = EMPTY_HIGH_MARKS;
            return;
        }
        this.lowerMarks = 0;
        int i = (DxDJysLV5r - 1) >>> 6;
        long[] jArr = new long[i];
        if ((DxDJysLV5r & 63) != 0) {
            jArr[i - 1] = -1 << DxDJysLV5r;
        }
        this.highMarksArray = jArr;
    }

    public final void HISPj7KHQ7(int i) {
        if (i < 64) {
            this.lowerMarks = (1 << i) | this.lowerMarks;
            return;
        }
        int i2 = (i >>> 6) - 1;
        long[] jArr = this.highMarksArray;
        jArr[i2] = (1 << (i & 63)) | jArr[i2];
    }

    public final int Wja3o2vx62() {
        int numberOfTrailingZeros;
        int DxDJysLV5r = this.descriptor.DxDJysLV5r();
        do {
            long j = this.lowerMarks;
            if (j != -1) {
                numberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
                this.lowerMarks |= 1 << numberOfTrailingZeros;
            } else if (DxDJysLV5r <= 64) {
                return -1;
            } else {
                int length = this.highMarksArray.length;
                int i = 0;
                while (i < length) {
                    int i2 = i + 1;
                    int i3 = i2 * 64;
                    long j2 = this.highMarksArray[i];
                    while (j2 != -1) {
                        int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j2);
                        j2 |= 1 << numberOfTrailingZeros2;
                        int i4 = numberOfTrailingZeros2 + i3;
                        if (this.readIfAbsent.invoke(this.descriptor, Integer.valueOf(i4)).booleanValue()) {
                            this.highMarksArray[i] = j2;
                            return i4;
                        }
                    }
                    this.highMarksArray[i] = j2;
                    i = i2;
                }
                return -1;
            }
        } while (!this.readIfAbsent.invoke(this.descriptor, Integer.valueOf(numberOfTrailingZeros)).booleanValue());
        return numberOfTrailingZeros;
    }
}
