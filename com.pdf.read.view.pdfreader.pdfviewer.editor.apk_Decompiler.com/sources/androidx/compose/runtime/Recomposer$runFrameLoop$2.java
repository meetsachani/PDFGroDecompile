package androidx.compose.runtime;

import android.os.Trace;
import androidx.compose.runtime.snapshots.HISPj7KHQ7;
import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.o00oO0o.C3005OooO0oO;
import oOOO0O0O.o00oO0o.C3013OooOOOo;
import oOOO0O0O.o00oO0o.o000oOoO;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;

final class Recomposer$runFrameLoop$2 extends Lambda implements Function1<Long, C8346OooO00o> {
    final /* synthetic */ o000oOoO $frameSignal;
    final /* synthetic */ List<C3013OooOOOo> $toApply;
    final /* synthetic */ List<C3013OooOOOo> $toRecompose;
    final /* synthetic */ C0347OooO0o0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Recomposer$runFrameLoop$2(C0347OooO0o0 oooO0o0, List<C3013OooOOOo> list, List<C3013OooOOOo> list2, o000oOoO o000oooo) {
        super(1);
        this.this$0 = oooO0o0;
        this.$toRecompose = list;
        this.$toApply = list2;
        this.$frameSignal = o000oooo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).longValue());
    }

    public final C8346OooO00o invoke(long j) {
        C8346OooO00o Oooo;
        boolean z;
        if (C0347OooO0o0.OooOOo0(this.this$0)) {
            C0347OooO0o0 oooO0o0 = this.this$0;
            Trace.beginSection("Recomposer:animation");
            try {
                oooO0o0.broadcastFrameClock.R7N8DF4OVS(j);
                synchronized (eyd3OXAZgV.OooOOO()) {
                    C0781OooOO0O OooOo0 = ((HISPj7KHQ7) eyd3OXAZgV.currentGlobalSnapshot.get()).OooOo0();
                    z = OooOo0 != null && OooOo0.eyd3OXAZgV();
                }
                if (z) {
                    eyd3OXAZgV.HISPj7KHQ7();
                }
                Unit unit = Unit.INSTANCE;
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        C0347OooO0o0 oooO0o02 = this.this$0;
        List<C3013OooOOOo> list = this.$toRecompose;
        List<C3013OooOOOo> list2 = this.$toApply;
        o000oOoO o000oooo = this.$frameSignal;
        Trace.beginSection("Recomposer:recompose");
        try {
            C0347OooO0o0.OooOoo(oooO0o02);
            synchronized (oooO0o02.stateLock) {
                List OooOOOO = oooO0o02.compositionsAwaitingApply;
                int size = OooOOOO.size();
                for (int i = 0; i < size; i++) {
                    list2.add((C3013OooOOOo) OooOOOO.get(i));
                }
                oooO0o02.compositionsAwaitingApply.clear();
                BsUTWEAMAI OooOOO0 = oooO0o02.compositionInvalidations;
                int OooO0Oo = OooOOO0.OooO0Oo();
                if (OooO0Oo > 0) {
                    Object[] OooO0OO = OooOOO0.OooO0OO();
                    int i2 = 0;
                    do {
                        list.add((C3013OooOOOo) OooO0OO[i2]);
                        i2++;
                    } while (i2 < OooO0Oo);
                }
                oooO0o02.compositionInvalidations.SJowARcXwM();
                o000oooo.eyd3OXAZgV();
                Unit unit2 = Unit.INSTANCE;
            }
            C0781OooOO0O oooOO0O = new C0781OooOO0O();
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                C3005OooO0oO OooOoo0 = C0347OooO0o0.OooOoo0(oooO0o02, list.get(i3), oooOO0O);
                if (OooOoo0 != null) {
                    list2.add(OooOoo0);
                }
            }
            list.clear();
            if (!list2.isEmpty()) {
                oooO0o02.changeCount = oooO0o02.OoooO00() + 1;
            }
            int size3 = list2.size();
            for (int i4 = 0; i4 < size3; i4++) {
                ((C3005OooO0oO) list2.get(i4)).OyIbF7L6XB();
            }
            list2.clear();
            synchronized (oooO0o02.stateLock) {
                Oooo = oooO0o02.Oooo();
            }
            Trace.endSection();
            return Oooo;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }
}
