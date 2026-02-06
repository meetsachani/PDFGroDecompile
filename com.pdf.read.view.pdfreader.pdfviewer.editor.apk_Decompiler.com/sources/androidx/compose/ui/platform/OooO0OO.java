package androidx.compose.ui.platform;

import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class OooO0OO {
    private static final AtomicBoolean started = new AtomicBoolean(false);

    public static void HISPj7KHQ7() {
        if (started.compareAndSet(false, true)) {
            HISPj7KHQ7 HISPj7KHQ7 = C4651Wja3o2vx62.HISPj7KHQ7(-1, 6, (BufferOverflow) null);
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7((C9869SJowARcXwM) cWbN6pumKk.Main$delegate.getValue()), (C9869SJowARcXwM) null, (CoroutineStart) null, new GlobalSnapshotManager$ensureStarted$1(HISPj7KHQ7, (C9872eyd3OXAZgV<? super GlobalSnapshotManager$ensureStarted$1>) null), 3);
            GlobalSnapshotManager$ensureStarted$2 globalSnapshotManager$ensureStarted$2 = new GlobalSnapshotManager$ensureStarted$2(HISPj7KHQ7);
            synchronized (eyd3OXAZgV.OooOOO()) {
                eyd3OXAZgV.globalWriteObservers = OooOO0.o0000Oo0(globalSnapshotManager$ensureStarted$2, eyd3OXAZgV.globalWriteObservers);
                Unit unit = Unit.INSTANCE;
            }
            eyd3OXAZgV.HISPj7KHQ7();
        }
    }
}
