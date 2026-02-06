package oOOO0O0O.o00O0O;

import android.view.KeyEvent;
import androidx.compose.foundation.text.KeyCommand;
import androidx.core.app.NotificationCompat;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.FullScreenLoadListener;
import com.grow.common.utilities.ads.NativeAdListener;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0000O0.HISPj7KHQ7;
import oOOO0O0O.o00ooO0O.C3336OooO0o0;
import oOOO0O0O.o00ooO0O.C3367R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 implements HISPj7KHQ7, C3367R7N8DF4OVS, FullScreenLoadListener, BannerAdListener, NativeAdListener {
    public final /* synthetic */ Function1 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ Wja3o2vx62(Function1 function1, int i) {
        this.o0000OO0 = i;
        this.o0000OO = function1;
    }

    private final void BsUTWEAMAI() {
    }

    private final void DxDJysLV5r() {
    }

    private final void HISPj7KHQ7() {
    }

    private final void R7N8DF4OVS() {
    }

    private final void Wja3o2vx62() {
    }

    private final void cWbN6pumKk() {
    }

    private final void eyd3OXAZgV() {
    }

    public KeyCommand OooO(KeyEvent keyEvent) {
        C8255OooO0o0.OooOOO0(keyEvent, NotificationCompat.CATEGORY_EVENT);
        oOOO0O0O.o0000O0.Wja3o2vx62 wja3o2vx62 = new oOOO0O0O.o0000O0.Wja3o2vx62(keyEvent);
        Function1 function1 = this.o0000OO;
        if (!((Boolean) function1.invoke(wja3o2vx62)).booleanValue() || !keyEvent.isShiftPressed()) {
            if (((Boolean) function1.invoke(new oOOO0O0O.o0000O0.Wja3o2vx62(keyEvent))).booleanValue()) {
                long OooO = DxDJysLV5r.OooO(keyEvent);
                if (HISPj7KHQ7.OooO0O0(OooO, cWbN6pumKk.DxDJysLV5r()) ? true : HISPj7KHQ7.OooO0O0(OooO, cWbN6pumKk.OooO0Oo())) {
                    return KeyCommand.COPY;
                }
                if (HISPj7KHQ7.OooO0O0(OooO, cWbN6pumKk.OooOO0O())) {
                    return KeyCommand.PASTE;
                }
                if (HISPj7KHQ7.OooO0O0(OooO, cWbN6pumKk.OooOO0o())) {
                    return KeyCommand.CUT;
                }
                if (HISPj7KHQ7.OooO0O0(OooO, cWbN6pumKk.HISPj7KHQ7())) {
                    return KeyCommand.SELECT_ALL;
                }
                if (HISPj7KHQ7.OooO0O0(OooO, cWbN6pumKk.OooOOO0())) {
                    return KeyCommand.UNDO;
                }
                return null;
            } else if (keyEvent.isCtrlPressed()) {
                return null;
            } else {
                if (keyEvent.isShiftPressed()) {
                    long OooO2 = DxDJysLV5r.OooO(keyEvent);
                    if (HISPj7KHQ7.OooO0O0(OooO2, cWbN6pumKk.SJowARcXwM())) {
                        return KeyCommand.SELECT_LEFT_CHAR;
                    }
                    if (HISPj7KHQ7.OooO0O0(OooO2, cWbN6pumKk.OyIbF7L6XB())) {
                        return KeyCommand.SELECT_RIGHT_CHAR;
                    }
                    if (HISPj7KHQ7.OooO0O0(OooO2, cWbN6pumKk.OooO00o())) {
                        return KeyCommand.SELECT_UP;
                    }
                    if (HISPj7KHQ7.OooO0O0(OooO2, cWbN6pumKk.cWbN6pumKk())) {
                        return KeyCommand.SELECT_DOWN;
                    }
                    if (HISPj7KHQ7.OooO0O0(OooO2, cWbN6pumKk.OooO0oo())) {
                        return KeyCommand.SELECT_PAGE_UP;
                    }
                    if (HISPj7KHQ7.OooO0O0(OooO2, cWbN6pumKk.OooO0oO())) {
                        return KeyCommand.SELECT_PAGE_DOWN;
                    }
                    if (HISPj7KHQ7.OooO0O0(OooO2, cWbN6pumKk.OooO0o())) {
                        return KeyCommand.SELECT_LINE_START;
                    }
                    if (HISPj7KHQ7.OooO0O0(OooO2, cWbN6pumKk.OooO0o0())) {
                        return KeyCommand.SELECT_LINE_END;
                    }
                    if (HISPj7KHQ7.OooO0O0(OooO2, cWbN6pumKk.OooO0Oo())) {
                        return KeyCommand.PASTE;
                    }
                    return null;
                }
                long OooO3 = DxDJysLV5r.OooO(keyEvent);
                if (HISPj7KHQ7.OooO0O0(OooO3, cWbN6pumKk.SJowARcXwM())) {
                    return KeyCommand.LEFT_CHAR;
                }
                if (HISPj7KHQ7.OooO0O0(OooO3, cWbN6pumKk.OyIbF7L6XB())) {
                    return KeyCommand.RIGHT_CHAR;
                }
                if (HISPj7KHQ7.OooO0O0(OooO3, cWbN6pumKk.OooO00o())) {
                    return KeyCommand.UP;
                }
                if (HISPj7KHQ7.OooO0O0(OooO3, cWbN6pumKk.cWbN6pumKk())) {
                    return KeyCommand.DOWN;
                }
                if (HISPj7KHQ7.OooO0O0(OooO3, cWbN6pumKk.OooO0oo())) {
                    return KeyCommand.PAGE_UP;
                }
                if (HISPj7KHQ7.OooO0O0(OooO3, cWbN6pumKk.OooO0oO())) {
                    return KeyCommand.PAGE_DOWN;
                }
                if (HISPj7KHQ7.OooO0O0(OooO3, cWbN6pumKk.OooO0o())) {
                    return KeyCommand.LINE_START;
                }
                if (HISPj7KHQ7.OooO0O0(OooO3, cWbN6pumKk.OooO0o0())) {
                    return KeyCommand.LINE_END;
                }
                if (HISPj7KHQ7.OooO0O0(OooO3, cWbN6pumKk.OooO0O0())) {
                    return KeyCommand.NEW_LINE;
                }
                if (HISPj7KHQ7.OooO0O0(OooO3, cWbN6pumKk.eyd3OXAZgV())) {
                    return KeyCommand.DELETE_PREV_CHAR;
                }
                if (HISPj7KHQ7.OooO0O0(OooO3, cWbN6pumKk.R7N8DF4OVS())) {
                    return KeyCommand.DELETE_NEXT_CHAR;
                }
                if (HISPj7KHQ7.OooO0O0(OooO3, cWbN6pumKk.OooO())) {
                    return KeyCommand.PASTE;
                }
                if (HISPj7KHQ7.OooO0O0(OooO3, cWbN6pumKk.BsUTWEAMAI())) {
                    return KeyCommand.CUT;
                }
                if (HISPj7KHQ7.OooO0O0(OooO3, cWbN6pumKk.OooOO0())) {
                    return KeyCommand.TAB;
                }
                return null;
            }
        } else if (HISPj7KHQ7.OooO0O0(DxDJysLV5r.OooO(keyEvent), cWbN6pumKk.OooOOO0())) {
            return KeyCommand.REDO;
        } else {
            return null;
        }
    }

    public void onAdClick() {
        int i = this.o0000OO0;
    }

    public void onAdClosed() {
        int i = this.o0000OO0;
    }

    public void onAdDisable() {
        switch (this.o0000OO0) {
            case 2:
                this.o0000OO.invoke(1);
                return;
            case 3:
                this.o0000OO.invoke(Boolean.FALSE);
                return;
            default:
                this.o0000OO.invoke(Boolean.FALSE);
                return;
        }
    }

    public void onAdException() {
        switch (this.o0000OO0) {
            case 2:
                this.o0000OO.invoke(2);
                return;
            case 3:
                this.o0000OO.invoke(Boolean.FALSE);
                return;
            default:
                this.o0000OO.invoke(Boolean.FALSE);
                return;
        }
    }

    public void onAdFailToLoad() {
        switch (this.o0000OO0) {
            case 2:
                this.o0000OO.invoke(2);
                return;
            case 3:
                this.o0000OO.invoke(Boolean.FALSE);
                return;
            default:
                this.o0000OO.invoke(Boolean.FALSE);
                return;
        }
    }

    public void onAdFree() {
        switch (this.o0000OO0) {
            case 2:
                this.o0000OO.invoke(1);
                return;
            case 3:
                return;
            default:
                this.o0000OO.invoke(Boolean.FALSE);
                return;
        }
    }

    public void onAdImpression(Boolean bool) {
        this.o0000OO.invoke(Boolean.TRUE);
    }

    public void onAdLoad() {
        switch (this.o0000OO0) {
            case 2:
                this.o0000OO.invoke(1);
                return;
            case 3:
                this.o0000OO.invoke(Boolean.TRUE);
                return;
            default:
                this.o0000OO.invoke(Boolean.TRUE);
                return;
        }
    }

    public void onAdNoIDFound() {
        switch (this.o0000OO0) {
            case 2:
                this.o0000OO.invoke(2);
                return;
            case 3:
                this.o0000OO.invoke(Boolean.FALSE);
                return;
            default:
                this.o0000OO.invoke(Boolean.FALSE);
                return;
        }
    }

    public void onAdNoInternet() {
        switch (this.o0000OO0) {
            case 2:
                this.o0000OO.invoke(3);
                return;
            case 3:
                this.o0000OO.invoke(Boolean.FALSE);
                return;
            default:
                this.o0000OO.invoke(Boolean.FALSE);
                return;
        }
    }

    public void onAdOpened() {
        int i = this.o0000OO0;
    }

    public void onBillingServiceDisconnected() {
        this.o0000OO.invoke(Boolean.FALSE);
    }

    public void onBillingSetupFinished(C3336OooO0o0 oooO0o0) {
        C8255OooO0o0.OooOOO0(oooO0o0, "billingResult");
        int Wja3o2vx62 = oooO0o0.Wja3o2vx62();
        Function1 function1 = this.o0000OO;
        if (Wja3o2vx62 == 0) {
            function1.invoke(Boolean.TRUE);
        } else {
            function1.invoke(Boolean.FALSE);
        }
    }

    public void onAdImpression() {
    }
}
