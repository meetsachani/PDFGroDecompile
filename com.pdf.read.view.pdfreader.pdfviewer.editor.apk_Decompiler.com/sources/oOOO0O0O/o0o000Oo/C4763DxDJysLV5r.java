package oOOO0O0O.o0o000OO;

import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;

/* renamed from: oOOO0O0O.o0o000OO.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C4763DxDJysLV5r implements Runnable {
    public final /* synthetic */ CrashlyticsCore o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ long o0000OOO;
    public final /* synthetic */ String o0000OOo;

    public /* synthetic */ C4763DxDJysLV5r(CrashlyticsCore crashlyticsCore, long j, String str, int i) {
        this.o0000OO0 = i;
        this.o0000OO = crashlyticsCore;
        this.o0000OOO = j;
        this.o0000OOo = str;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.lambda$log$2(this.o0000OOO, this.o0000OOo);
                return;
            default:
                this.o0000OO.lambda$log$3(this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
