package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOo0.C0778OooO0oO;
import oOOO0O0O.o000000.C1073OooOOo;
import oOOO0O0O.o0O0O00.eyd3OXAZgV;

final class DerivedSnapshotState$currentRecord$result$1$1$result$1 extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ eyd3OXAZgV $calculationLevelRef;
    final /* synthetic */ int $nestedCalculationLevel;
    final /* synthetic */ C0778OooO0oO $newDependencies;
    final /* synthetic */ SJowARcXwM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DerivedSnapshotState$currentRecord$result$1$1$result$1(SJowARcXwM sJowARcXwM, eyd3OXAZgV eyd3oxazgv, C0778OooO0oO oooO0oO, int i) {
        super(1);
        this.this$0 = sJowARcXwM;
        this.$calculationLevelRef = eyd3oxazgv;
        this.$newDependencies = oooO0oO;
        this.$nestedCalculationLevel = i;
    }

    public final void invoke(Object obj) {
        if (obj == this.this$0) {
            throw new IllegalStateException("A derived state calculation cannot read itself".toString());
        } else if (obj instanceof C1073OooOOo) {
            int HISPj7KHQ7 = this.$calculationLevelRef.HISPj7KHQ7();
            C0778OooO0oO oooO0oO = this.$newDependencies;
            int i = HISPj7KHQ7 - this.$nestedCalculationLevel;
            int HISPj7KHQ72 = oooO0oO.HISPj7KHQ7(obj);
            int min = Math.min(i, HISPj7KHQ72 >= 0 ? oooO0oO.eyd3OXAZgV[HISPj7KHQ72] : Integer.MAX_VALUE);
            int eyd3OXAZgV = oooO0oO.eyd3OXAZgV(obj);
            if (eyd3OXAZgV < 0) {
                eyd3OXAZgV = ~eyd3OXAZgV;
            }
            oooO0oO.Wja3o2vx62[eyd3OXAZgV] = obj;
            oooO0oO.eyd3OXAZgV[eyd3OXAZgV] = min;
        }
    }
}
