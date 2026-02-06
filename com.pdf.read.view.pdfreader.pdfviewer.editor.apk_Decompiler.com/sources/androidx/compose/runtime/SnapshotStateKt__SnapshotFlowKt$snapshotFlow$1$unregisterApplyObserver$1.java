package androidx.compose.runtime;

import androidx.collection.Wja3o2vx62;
import androidx.compose.runtime.collection.HISPj7KHQ7;
import java.util.Collection;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000.C1075OooOOoo;
import oOOO0O0O.o000000.SJowARcXwM;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;

public final class SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$unregisterApplyObserver$1 extends Lambda implements Function2<Set<? extends Object>, SJowARcXwM, Unit> {
    final /* synthetic */ C8515BsUTWEAMAI $appliedChanges;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$unregisterApplyObserver$1(C8515BsUTWEAMAI bsUTWEAMAI) {
        super(2);
        this.$appliedChanges = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Set<? extends Object>) (Set) obj, (SJowARcXwM) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(Set<? extends Object> set, SJowARcXwM sJowARcXwM) {
        Set<? extends Object> set2 = set;
        if (set2 instanceof HISPj7KHQ7) {
            Wja3o2vx62 HISPj7KHQ7 = ((HISPj7KHQ7) set2).HISPj7KHQ7();
            Object[] objArr = HISPj7KHQ7.Wja3o2vx62;
            long[] jArr = HISPj7KHQ7.HISPj7KHQ7;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                loop0:
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (!(obj instanceof C1075OooOOoo) || ((C1075OooOOoo) obj).eyd3OXAZgV(4)) {
                                    break loop0;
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
            return;
        }
        Iterable iterable = set2;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            for (Object next : iterable) {
                if (next instanceof C1075OooOOoo) {
                    if (((C1075OooOOoo) next).eyd3OXAZgV(4)) {
                    }
                }
            }
        }
        return;
        this.$appliedChanges.SJowARcXwM(set2);
    }
}
