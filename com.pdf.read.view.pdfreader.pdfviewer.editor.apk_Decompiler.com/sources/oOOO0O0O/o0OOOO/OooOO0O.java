package oOOO0O0O.o0oooo;

import android.app.Activity;
import android.widget.FrameLayout;
import com.grow.common.utilities.ads.NativeAdListener;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import kotlin.jvm.functions.Function0;

public final class OooOO0O implements NativeAdListener {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ Function0 o0000OO0;
    public final /* synthetic */ Function0 o0000OOO;
    public final /* synthetic */ Activity o0000OOo;
    public final /* synthetic */ String o0000Oo;
    public final /* synthetic */ String o0000Oo0;
    public final /* synthetic */ boolean o0000OoO;
    public final /* synthetic */ Function0 o0000o;
    public final /* synthetic */ FrameLayout o0000o0;
    public final /* synthetic */ Function0 o0000o0O;
    public final /* synthetic */ boolean o0000o0o;
    public final /* synthetic */ Function0 o0000oO0;

    public OooOO0O(Function0 function0, boolean z, C7081DxDJysLV5r dxDJysLV5r, Activity activity, String str, String str2, boolean z2, FrameLayout frameLayout, Function0 function02, boolean z3, Function0 function03, Function0 function04) {
        this.o0000OO0 = function0;
        this.o0000OO = z;
        this.o0000OOO = dxDJysLV5r;
        this.o0000OOo = activity;
        this.o0000Oo0 = str;
        this.o0000Oo = str2;
        this.o0000OoO = z2;
        this.o0000o0 = frameLayout;
        this.o0000o0O = function02;
        this.o0000o0o = z3;
        this.o0000o = function03;
        this.o0000oO0 = function04;
    }

    public final void onAdClick() {
        Function0 function0 = this.o0000o;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void onAdClosed() {
        Function0 function0 = this.o0000oO0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void onAdDisable() {
        this.o0000o0.setVisibility(8);
    }

    public final void onAdException() {
        this.o0000o0.setVisibility(8);
        this.o0000o0O.invoke();
    }

    public final void onAdFailToLoad() {
        if (this.o0000OO) {
            this.o0000OOO.invoke();
            eyd3OXAZgV.HISPj7KHQ7.OooO00o(this.o0000OOo, this.o0000Oo0, this.o0000Oo, true, this.o0000OoO, false, new C7098Wja3o2vx62(7));
            return;
        }
        this.o0000o0.setVisibility(8);
        this.o0000o0O.invoke();
    }

    public final void onAdFree() {
        this.o0000o0.setVisibility(8);
    }

    public final void onAdImpression(Boolean bool) {
        if (bool == null || this.o0000o0o) {
            eyd3OXAZgV.HISPj7KHQ7.OooO00o(this.o0000OOo, this.o0000Oo0, this.o0000Oo, true, this.o0000OoO, true, new C7098Wja3o2vx62(8));
        }
    }

    public final void onAdLoad() {
        this.o0000OO0.invoke();
    }

    public final void onAdNoIDFound() {
    }

    public final void onAdNoInternet() {
        this.o0000o0.setVisibility(8);
    }

    public final void onAdOpened() {
    }
}
