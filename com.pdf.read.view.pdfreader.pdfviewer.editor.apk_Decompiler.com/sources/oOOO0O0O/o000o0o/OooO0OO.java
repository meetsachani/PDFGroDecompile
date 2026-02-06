package oOOO0O0O.o000O0o;

import oOOO0O0O.o000Ooo.C1484OooO00o;
import oOOO0O0O.o000Ooo.C1485OooO0O0;

public final class OooO0OO {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final OooO0OO None = new OooO0OO(C1485OooO0O0.eyd3OXAZgV(0), C1485OooO0O0.eyd3OXAZgV(0));
    private final long firstLine;
    private final long restLine;

    public OooO0OO(long j, long j2) {
        this.firstLine = j;
        this.restLine = j2;
    }

    public final long Wja3o2vx62() {
        return this.firstLine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0OO)) {
            return false;
        }
        OooO0OO oooO0OO = (OooO0OO) obj;
        return C1484OooO00o.Wja3o2vx62(this.firstLine, oooO0OO.firstLine) && C1484OooO00o.Wja3o2vx62(this.restLine, oooO0OO.restLine);
    }

    public final long eyd3OXAZgV() {
        return this.restLine;
    }

    public final int hashCode() {
        long j = this.firstLine;
        int i = C1484OooO00o.HISPj7KHQ7;
        return Long.hashCode(this.restLine) + (Long.hashCode(j) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + C1484OooO00o.BsUTWEAMAI(this.firstLine) + ", restLine=" + C1484OooO00o.BsUTWEAMAI(this.restLine) + ')';
    }
}
