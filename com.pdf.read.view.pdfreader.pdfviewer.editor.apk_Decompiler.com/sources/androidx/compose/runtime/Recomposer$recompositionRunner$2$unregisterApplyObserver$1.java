package androidx.compose.runtime;

import androidx.collection.Wja3o2vx62;
import androidx.compose.runtime.collection.HISPj7KHQ7;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.o000000.C1075OooOOoo;
import oOOO0O0O.o000000.SJowARcXwM;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;

public final class Recomposer$recompositionRunner$2$unregisterApplyObserver$1 extends Lambda implements Function2<Set<? extends Object>, SJowARcXwM, Unit> {
    final /* synthetic */ C0347OooO0o0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Recomposer$recompositionRunner$2$unregisterApplyObserver$1(C0347OooO0o0 oooO0o0) {
        super(2);
        this.this$0 = oooO0o0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Set<? extends Object>) (Set) obj, (SJowARcXwM) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(Set<? extends Object> set, SJowARcXwM sJowARcXwM) {
        C8346OooO00o oooO00o;
        Set<? extends Object> set2 = set;
        Object OooOo0o = this.this$0.stateLock;
        C0347OooO0o0 oooO0o0 = this.this$0;
        synchronized (OooOo0o) {
            try {
                if (((Recomposer$State) ((C7031OooOo0o) oooO0o0._state).getValue()).compareTo(Recomposer$State.Idle) >= 0) {
                    C0781OooOO0O OooOo0O = oooO0o0.snapshotInvalidations;
                    if (set2 instanceof HISPj7KHQ7) {
                        Wja3o2vx62 HISPj7KHQ7 = ((HISPj7KHQ7) set2).HISPj7KHQ7();
                        Object[] objArr = HISPj7KHQ7.Wja3o2vx62;
                        long[] jArr = HISPj7KHQ7.HISPj7KHQ7;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            Object obj = objArr[(i << 3) + i3];
                                            if (!(obj instanceof C1075OooOOoo) || ((C1075OooOOoo) obj).eyd3OXAZgV(1)) {
                                                OooOo0O.DxDJysLV5r(obj);
                                            }
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 != 8) {
                                        break;
                                    }
                                }
                                if (i == length) {
                                    break;
                                }
                                i++;
                            }
                        }
                    } else {
                        for (Object next : set2) {
                            if (!(next instanceof C1075OooOOoo) || ((C1075OooOOoo) next).eyd3OXAZgV(1)) {
                                OooOo0O.DxDJysLV5r(next);
                            }
                        }
                    }
                    oooO00o = oooO0o0.Oooo();
                } else {
                    oooO00o = null;
                }
            } finally {
            }
        }
        if (oooO00o != null) {
            oooO00o.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
        }
    }
}
