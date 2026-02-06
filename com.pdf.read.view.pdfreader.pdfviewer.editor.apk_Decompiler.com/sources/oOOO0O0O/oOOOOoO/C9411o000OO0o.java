package oOOO0O0O.oOOOOoo;

import java.util.Locale;
import oOOO0O0O.oOO0OO0O.Wja3o2vx62;
import oOOO0O0O.oOo000Oo.C9736BsUTWEAMAI;
import oOOO0O0O.oOo000Oo.C9737DxDJysLV5r;

/* renamed from: oOOO0O0O.oOOOOoo.o000OO0o  reason: case insensitive filesystem */
public final class C9411o000OO0o implements C9361OoooO {
    private static final C9737DxDJysLV5r PUSH_RESPONSE_EXTRACTOR = new Wja3o2vx62(5);
    /* access modifiers changed from: private */
    public final C9324OooO0o blipsProvider;
    private final C9354Oooo00o identityManager;
    private final Locale locale;
    /* access modifiers changed from: private */
    public final C9364OoooO0O pushIdStorage;
    private final C9365OoooOO0 pushService;
    private final C9373OooooO0 settingsProvider;

    public C9411o000OO0o(C9365OoooOO0 ooooOO0, C9354Oooo00o oooo00o, C9373OooooO0 oooooO0, C9324OooO0o oooO0o, C9364OoooO0O ooooO0O, Locale locale2) {
        this.pushService = ooooOO0;
        this.identityManager = oooo00o;
        this.settingsProvider = oooooO0;
        this.blipsProvider = oooO0o;
        this.pushIdStorage = ooooO0O;
        this.locale = locale2;
    }

    public final void eyd3OXAZgV() {
        String HISPj7KHQ7 = ((o000OO00) this.pushIdStorage).HISPj7KHQ7();
        Long BsUTWEAMAI = ((C9388o00000o0) this.identityManager).BsUTWEAMAI();
        if (HISPj7KHQ7 != null) {
            this.pushService.HISPj7KHQ7(HISPj7KHQ7).Oooo000(new C9736BsUTWEAMAI(new C9454o0OoO0o(this, BsUTWEAMAI)));
        }
    }
}
