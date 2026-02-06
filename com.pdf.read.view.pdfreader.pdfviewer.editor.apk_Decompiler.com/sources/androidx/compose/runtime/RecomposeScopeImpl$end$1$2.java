package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOo0.C0771OooO;
import oOOO0O0O.OoooOo0.C0778OooO0oO;
import oOOO0O0O.o00oO0o.C3001OooO0OO;
import oOOO0O0O.o00oO0o.C3005OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class RecomposeScopeImpl$end$1$2 extends Lambda implements Function1<C3001OooO0OO, Unit> {
    final /* synthetic */ C0778OooO0oO $instances;
    final /* synthetic */ int $token;
    final /* synthetic */ C0346OooO0Oo this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RecomposeScopeImpl$end$1$2(C0346OooO0Oo oooO0Oo, int i, C0778OooO0oO oooO0oO) {
        super(1);
        this.this$0 = oooO0Oo;
        this.$token = i;
        this.$instances = oooO0oO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C3001OooO0OO) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C3001OooO0OO oooO0OO) {
        int i;
        C3001OooO0OO oooO0OO2 = oooO0OO;
        if (this.this$0.currentToken == this.$token && C8255OooO0o0.OooO0o(this.$instances, this.this$0.trackedInstances) && (oooO0OO2 instanceof C3005OooO0oO)) {
            C0778OooO0oO oooO0oO = this.$instances;
            int i2 = this.$token;
            C0346OooO0Oo oooO0Oo = this.this$0;
            long[] jArr = oooO0oO.HISPj7KHQ7;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                        int i4 = 8;
                        int i5 = 8 - ((~(i3 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((255 & j) < 128) {
                                int i7 = (i3 << 3) + i6;
                                Object obj = oooO0oO.Wja3o2vx62[i7];
                                boolean z = oooO0oO.eyd3OXAZgV[i7] != i2;
                                if (z) {
                                    C3005OooO0oO oooO0oO2 = (C3005OooO0oO) oooO0OO2;
                                    oooO0oO2.OooOo(oooO0Oo, obj);
                                    if (obj instanceof SJowARcXwM) {
                                        oooO0oO2.OooOo0o((SJowARcXwM) obj);
                                        C0771OooO Wja3o2vx62 = oooO0Oo.trackedDependencies;
                                        if (Wja3o2vx62 != null) {
                                            Wja3o2vx62.cWbN6pumKk(obj);
                                        }
                                    }
                                }
                                if (z) {
                                    oooO0oO.BsUTWEAMAI(i7);
                                }
                                i = 8;
                            } else {
                                i = i4;
                            }
                            j >>= i;
                            i6++;
                            i4 = i;
                        }
                        if (i5 != i4) {
                            return;
                        }
                    }
                    if (i3 != length) {
                        i3++;
                    } else {
                        return;
                    }
                }
            }
        }
    }
}
