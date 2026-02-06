package oOOO0O0O.o0OOOoOo;

import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0OOOoOo.OooO0o0  reason: case insensitive filesystem */
public final class C4095OooO0o0 extends C4099OooOOOo {
    private final String backendName;
    private final byte[] extras;
    private final Priority priority;

    public C4095OooO0o0(String str, byte[] bArr, Priority priority2) {
        this.backendName = str;
        this.extras = bArr;
        this.priority = priority2;
    }

    public final Priority DxDJysLV5r() {
        return this.priority;
    }

    public final String Wja3o2vx62() {
        return this.backendName;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4099OooOOOo)) {
            return false;
        }
        C4099OooOOOo oooOOOo = (C4099OooOOOo) obj;
        if (this.backendName.equals(((C4095OooO0o0) oooOOOo).backendName)) {
            if (Arrays.equals(this.extras, oooOOOo instanceof C4095OooO0o0 ? ((C4095OooO0o0) oooOOOo).extras : ((C4095OooO0o0) oooOOOo).extras) && this.priority.equals(((C4095OooO0o0) oooOOOo).priority)) {
                return true;
            }
        }
        return false;
    }

    public final byte[] eyd3OXAZgV() {
        return this.extras;
    }

    public final int hashCode() {
        return ((((this.backendName.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.extras)) * 1000003) ^ this.priority.hashCode();
    }
}
