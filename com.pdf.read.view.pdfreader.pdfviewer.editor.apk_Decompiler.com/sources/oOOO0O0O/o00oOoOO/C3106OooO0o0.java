package oOOO0O0O.o00oOOOO;

import coil.decode.DataSource;
import oOOO0O0O.o00oOO.C3079OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOOOO.OooO0o0  reason: case insensitive filesystem */
public final class C3106OooO0o0 extends C3109SJowARcXwM {
    private final DataSource dataSource;
    private final String mimeType;
    private final C3079OooO0o source;

    public C3106OooO0o0(C3079OooO0o oooO0o, String str, DataSource dataSource2) {
        this.source = oooO0o;
        this.mimeType = str;
        this.dataSource = dataSource2;
    }

    public final DataSource HISPj7KHQ7() {
        return this.dataSource;
    }

    public final C3079OooO0o Wja3o2vx62() {
        return this.source;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3106OooO0o0) {
            C3106OooO0o0 oooO0o0 = (C3106OooO0o0) obj;
            return C8255OooO0o0.OooO0o(this.source, oooO0o0.source) && C8255OooO0o0.OooO0o(this.mimeType, oooO0o0.mimeType) && this.dataSource == oooO0o0.dataSource;
        }
    }

    public final int hashCode() {
        int hashCode = this.source.hashCode() * 31;
        String str = this.mimeType;
        return this.dataSource.hashCode() + ((hashCode + (str != null ? str.hashCode() : 0)) * 31);
    }
}
