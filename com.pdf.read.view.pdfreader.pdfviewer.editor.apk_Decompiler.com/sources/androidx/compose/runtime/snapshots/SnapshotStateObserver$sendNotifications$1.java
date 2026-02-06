package androidx.compose.runtime.snapshots;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000.C1071OooOO0o;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;

final class SnapshotStateObserver$sendNotifications$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotStateObserver$sendNotifications$1(BsUTWEAMAI bsUTWEAMAI) {
        super(0);
        this.this$0 = bsUTWEAMAI;
    }

    public final void invoke() {
        do {
            BsUTWEAMAI DxDJysLV5r = this.this$0.observedScopeMaps;
            BsUTWEAMAI bsUTWEAMAI = this.this$0;
            synchronized (DxDJysLV5r) {
                try {
                    if (!bsUTWEAMAI.sendingNotifications) {
                        bsUTWEAMAI.sendingNotifications = true;
                        BsUTWEAMAI DxDJysLV5r2 = bsUTWEAMAI.observedScopeMaps;
                        int OooO0Oo = DxDJysLV5r2.OooO0Oo();
                        if (OooO0Oo > 0) {
                            Object[] OooO0OO = DxDJysLV5r2.OooO0OO();
                            int i = 0;
                            do {
                                ((C1071OooOO0o) OooO0OO[i]).cWbN6pumKk();
                                i++;
                            } while (i < OooO0Oo);
                        }
                        bsUTWEAMAI.sendingNotifications = false;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (BsUTWEAMAI.Wja3o2vx62(this.this$0));
    }
}
