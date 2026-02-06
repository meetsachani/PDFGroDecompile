package oOOO0O0O.oOOOOoo;

import java.util.Locale;
import oOOO0O0O.oO00ooOO.C7547Wja3o2vx62;

/* renamed from: oOOO0O0O.oOOOOoo.o000OoOO  reason: case insensitive filesystem */
public final class C9419o000OoOO implements C9377Oooooo0 {
    private final C9357Oooo0o memoryCache;
    private final C9325OooO0o0 sdkDetailsStorage;
    private final C9370OoooOoo sessionStorage;
    private final C9374OooooOO settingsStorage;

    public C9419o000OoOO(C9370OoooOoo ooooOoo, C9374OooooOO oooooOO, C9325OooO0o0 oooO0o0, C9357Oooo0o oooo0o) {
        this.sessionStorage = ooooOoo;
        this.settingsStorage = oooooOO;
        this.sdkDetailsStorage = oooO0o0;
        this.memoryCache = oooo0o;
    }

    public static String Wja3o2vx62(C9321OooO0O0 oooO0O0) {
        Locale locale = Locale.US;
        String lowerCase = oooO0O0.eyd3OXAZgV().toLowerCase(locale);
        String lowerCase2 = oooO0O0.HISPj7KHQ7().toLowerCase(locale);
        String lowerCase3 = oooO0O0.Wja3o2vx62().toLowerCase(locale);
        return C7547Wja3o2vx62.HISPj7KHQ7(lowerCase + "_" + lowerCase2 + "_" + lowerCase3);
    }

    public final void BsUTWEAMAI(C9321OooO0O0 oooO0O0) {
        this.sdkDetailsStorage.HISPj7KHQ7("sdk_hash", Wja3o2vx62(oooO0O0));
    }

    public final boolean DxDJysLV5r(C9321OooO0O0 oooO0O0) {
        return !Wja3o2vx62(oooO0O0).equals(this.sdkDetailsStorage.eyd3OXAZgV("sdk_hash"));
    }

    public final void HISPj7KHQ7() {
        ((o000OOo0) this.sessionStorage).HISPj7KHQ7();
        ((C9417o000Oo0o) this.settingsStorage).Wja3o2vx62();
        ((o0000) this.memoryCache).HISPj7KHQ7.evictAll();
    }

    public final C9370OoooOoo eyd3OXAZgV() {
        return this.sessionStorage;
    }
}
