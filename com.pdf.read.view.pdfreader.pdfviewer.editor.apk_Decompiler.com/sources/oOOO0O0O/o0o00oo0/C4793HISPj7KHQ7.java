package oOOO0O0O.o0o00Oo0;

import com.google.firebase.installations.FirebaseInstallations;

/* renamed from: oOOO0O0O.o0o00Oo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4793HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ FirebaseInstallations o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ boolean o0000OOO;

    public /* synthetic */ C4793HISPj7KHQ7(FirebaseInstallations firebaseInstallations, boolean z, int i) {
        this.o0000OO0 = i;
        this.o0000OO = firebaseInstallations;
        this.o0000OOO = z;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.lambda$doRegistrationOrRefresh$3(this.o0000OOO);
                return;
            default:
                this.o0000OO.lambda$getToken$2(this.o0000OOO);
                return;
        }
    }
}
