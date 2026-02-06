package oOOO0O0O.o0o00Ooo;

import com.google.firebase.remoteconfig.ConfigUpdate;
import com.google.firebase.remoteconfig.RemoteConfigKt$configUpdates$1$registration$1;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;

/* renamed from: oOOO0O0O.o0o00Ooo.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C4795DxDJysLV5r implements Runnable {
    public final /* synthetic */ C8524OooO0o0 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ ConfigUpdate o0000OOO;

    public /* synthetic */ C4795DxDJysLV5r(C8524OooO0o0 oooO0o0, ConfigUpdate configUpdate, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooO0o0;
        this.o0000OOO = configUpdate;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                RemoteConfigKt$configUpdates$1$registration$1.onUpdate$lambda$0(this.o0000OO, this.o0000OOO);
                return;
            default:
                com.google.firebase.remoteconfig.ktx.RemoteConfigKt$configUpdates$1$registration$1.onUpdate$lambda$0(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
