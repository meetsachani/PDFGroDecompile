package oOOO0O0O.o0o000OO;

import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;

/* renamed from: oOOO0O0O.o0o000OO.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4764HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ CrashlyticsCore o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ SettingsProvider o0000OOO;

    public /* synthetic */ C4764HISPj7KHQ7(CrashlyticsCore crashlyticsCore, SettingsProvider settingsProvider, int i) {
        this.o0000OO0 = i;
        this.o0000OO = crashlyticsCore;
        this.o0000OOO = settingsProvider;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.lambda$doBackgroundInitializationAsync$0(this.o0000OOO);
                return;
            default:
                this.o0000OO.lambda$finishInitSynchronously$9(this.o0000OOO);
                return;
        }
    }
}
