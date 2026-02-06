package oOOO0O0O.oO0oOoO0;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oOoO0.OooOO0o  reason: case insensitive filesystem */
public final class C8356OooOO0o {
    public final Throwable BsUTWEAMAI;
    public final Object DxDJysLV5r;
    public final Object HISPj7KHQ7;
    public final C8406OyIbF7L6XB Wja3o2vx62;
    public final Function1 eyd3OXAZgV;

    public C8356OooOO0o(Object obj, C8406OyIbF7L6XB oyIbF7L6XB, Function1 function1, Object obj2, Throwable th) {
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = oyIbF7L6XB;
        this.eyd3OXAZgV = function1;
        this.DxDJysLV5r = obj2;
        this.BsUTWEAMAI = th;
    }

    public static C8356OooOO0o HISPj7KHQ7(C8356OooOO0o oooOO0o, C8406OyIbF7L6XB oyIbF7L6XB, CancellationException cancellationException, int i) {
        Object obj = oooOO0o.HISPj7KHQ7;
        if ((i & 2) != 0) {
            oyIbF7L6XB = oooOO0o.Wja3o2vx62;
        }
        C8406OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
        Function1 function1 = oooOO0o.eyd3OXAZgV;
        Object obj2 = oooOO0o.DxDJysLV5r;
        Throwable th = cancellationException;
        if ((i & 16) != 0) {
            th = oooOO0o.BsUTWEAMAI;
        }
        oooOO0o.getClass();
        return new C8356OooOO0o(obj, oyIbF7L6XB2, function1, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8356OooOO0o)) {
            return false;
        }
        C8356OooOO0o oooOO0o = (C8356OooOO0o) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooOO0o.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, oooOO0o.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, oooOO0o.eyd3OXAZgV) && C8255OooO0o0.OooO0o(this.DxDJysLV5r, oooOO0o.DxDJysLV5r) && C8255OooO0o0.OooO0o(this.BsUTWEAMAI, oooOO0o.BsUTWEAMAI);
    }

    public final int hashCode() {
        int i = 0;
        Object obj = this.HISPj7KHQ7;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        C8406OyIbF7L6XB oyIbF7L6XB = this.Wja3o2vx62;
        int hashCode2 = (hashCode + (oyIbF7L6XB == null ? 0 : oyIbF7L6XB.hashCode())) * 31;
        Function1 function1 = this.eyd3OXAZgV;
        int hashCode3 = (hashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Object obj2 = this.DxDJysLV5r;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.BsUTWEAMAI;
        if (th != null) {
            i = th.hashCode();
        }
        return hashCode4 + i;
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.HISPj7KHQ7 + ", cancelHandler=" + this.Wja3o2vx62 + ", onCancellation=" + this.eyd3OXAZgV + ", idempotentResume=" + this.DxDJysLV5r + ", cancelCause=" + this.BsUTWEAMAI + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8356OooOO0o(Object obj, C8406OyIbF7L6XB oyIbF7L6XB, Function1 function1, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : oyIbF7L6XB, (i & 4) != 0 ? null : function1, (Object) null, (Throwable) (i & 16) != 0 ? null : cancellationException);
    }
}
