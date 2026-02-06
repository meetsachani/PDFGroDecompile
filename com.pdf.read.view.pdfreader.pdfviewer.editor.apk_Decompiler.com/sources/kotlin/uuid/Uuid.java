package kotlin.uuid;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Serializable;
import java.util.Comparator;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0oOo0o0.C4839R7N8DF4OVS;
import oOOO0O0O.oO0oO00o.C8209OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo0O.C8339HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Uuid implements Serializable {
    @NotNull
    public static final C8339HISPj7KHQ7 Companion = new Object();
    /* access modifiers changed from: private */
    @NotNull
    public static final Comparator<Uuid> LEXICAL_ORDER = new C4839R7N8DF4OVS(10);
    /* access modifiers changed from: private */
    @NotNull
    public static final Uuid NIL = new Uuid(0, 0);
    public static final int SIZE_BITS = 128;
    public static final int SIZE_BYTES = 16;
    private final long leastSignificantBits;
    private final long mostSignificantBits;

    public Uuid(long j, long j2) {
        this.mostSignificantBits = j;
        this.leastSignificantBits = j2;
    }

    /* access modifiers changed from: private */
    public static final int LEXICAL_ORDER$lambda$0(Uuid uuid, Uuid uuid2) {
        C8255OooO0o0.OooOOO0(uuid, "a");
        C8255OooO0o0.OooOOO0(uuid2, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
        long j = uuid.mostSignificantBits;
        long j2 = uuid2.mostSignificantBits;
        return j != j2 ? Long.compareUnsigned(j, j2) : Long.compareUnsigned(uuid.leastSignificantBits, uuid2.leastSignificantBits);
    }

    public static /* synthetic */ void getLeastSignificantBits$annotations() {
    }

    public static /* synthetic */ void getMostSignificantBits$annotations() {
    }

    private final <T> T toLongs(Function2<? super Long, ? super Long, ? extends T> function2) {
        C8255OooO0o0.OooOOO0(function2, "action");
        return function2.invoke(Long.valueOf(getMostSignificantBits()), Long.valueOf(getLeastSignificantBits()));
    }

    private final <T> T toULongs(Function2<? super C8209OooOO0, ? super C8209OooOO0, ? extends T> function2) {
        C8255OooO0o0.OooOOO0(function2, "action");
        return function2.invoke(new C8209OooOO0(getMostSignificantBits()), new C8209OooOO0(getLeastSignificantBits()));
    }

    private final Object writeReplace() {
        return new UuidSerialized(getMostSignificantBits(), getLeastSignificantBits());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Uuid)) {
            return false;
        }
        Uuid uuid = (Uuid) obj;
        return this.mostSignificantBits == uuid.mostSignificantBits && this.leastSignificantBits == uuid.leastSignificantBits;
    }

    public final long getLeastSignificantBits() {
        return this.leastSignificantBits;
    }

    public final long getMostSignificantBits() {
        return this.mostSignificantBits;
    }

    public int hashCode() {
        long j = this.mostSignificantBits ^ this.leastSignificantBits;
        return ((int) j) ^ ((int) (j >> 32));
    }

    @NotNull
    public final byte[] toByteArray() {
        byte[] bArr = new byte[16];
        long j = this.mostSignificantBits;
        for (int i = 0; i < 8; i++) {
            bArr[i] = (byte) ((int) (j >>> ((7 - i) * 8)));
        }
        long j2 = this.leastSignificantBits;
        for (int i2 = 0; i2 < 8; i2++) {
            bArr[8 + i2] = (byte) ((int) (j2 >>> ((7 - i2) * 8)));
        }
        return bArr;
    }

    @NotNull
    public final String toHexString() {
        byte[] bArr = new byte[32];
        C8259OooOO0O.BsUTWEAMAI(this.leastSignificantBits, bArr, 16, 8);
        C8259OooOO0O.BsUTWEAMAI(this.mostSignificantBits, bArr, 0, 8);
        return C8337OooOOo0.o0OoOo0(bArr);
    }

    @NotNull
    public String toString() {
        byte[] bArr = new byte[36];
        C8259OooOO0O.BsUTWEAMAI(this.leastSignificantBits, bArr, 24, 6);
        bArr[23] = 45;
        C8259OooOO0O.BsUTWEAMAI(this.leastSignificantBits >>> 48, bArr, 19, 2);
        bArr[18] = 45;
        C8259OooOO0O.BsUTWEAMAI(this.mostSignificantBits, bArr, 14, 2);
        bArr[13] = 45;
        C8259OooOO0O.BsUTWEAMAI(this.mostSignificantBits >>> 16, bArr, 9, 2);
        bArr[8] = 45;
        C8259OooOO0O.BsUTWEAMAI(this.mostSignificantBits >>> 32, bArr, 0, 4);
        return C8337OooOOo0.o0OoOo0(bArr);
    }
}
