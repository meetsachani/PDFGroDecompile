package androidx.media;

import android.util.SparseIntArray;
import oOOO0O0O.o00o000O.C2694eyd3OXAZgV;

public class AudioAttributesCompat implements C2694eyd3OXAZgV {
    private static final int[] SDK_USAGES = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
    private static final int SUPPRESSIBLE_CALL = 2;
    private static final int SUPPRESSIBLE_NOTIFICATION = 1;
    private static final SparseIntArray SUPPRESSIBLE_USAGES;
    public static final /* synthetic */ int Wja3o2vx62 = 0;
    public AudioAttributesImpl HISPj7KHQ7;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        SUPPRESSIBLE_USAGES = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.HISPj7KHQ7;
        return audioAttributesImpl == null ? audioAttributesCompat.HISPj7KHQ7 == null : audioAttributesImpl.equals(audioAttributesCompat.HISPj7KHQ7);
    }

    public final int hashCode() {
        return this.HISPj7KHQ7.hashCode();
    }

    public final String toString() {
        return this.HISPj7KHQ7.toString();
    }
}
