package oOOO0O0O.o0o000OO;

import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;

/* renamed from: oOOO0O0O.o0o000OO.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C4766eyd3OXAZgV implements Runnable {
    public final /* synthetic */ CrashlyticsCore o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ String o0000OOo;

    public /* synthetic */ C4766eyd3OXAZgV(CrashlyticsCore crashlyticsCore, String str, String str2, int i) {
        this.o0000OO0 = i;
        this.o0000OO = crashlyticsCore;
        this.o0000OOO = str;
        this.o0000OOo = str2;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.lambda$setCustomKey$5(this.o0000OOO, this.o0000OOo);
                return;
            default:
                this.o0000OO.lambda$setInternalKey$7(this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
