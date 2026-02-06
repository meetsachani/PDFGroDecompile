package oOOO0O0O.o0oooo;

import android.content.Context;
import com.grow.common.utilities.ads.NativeAdListener;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOO implements NativeAdListener {
    public final /* synthetic */ Context o0000OO;
    public final /* synthetic */ Function1 o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ boolean o0000Oo;
    public final /* synthetic */ boolean o0000Oo0;

    public OooOOO(Function1 function1, Context context, String str, String str2, boolean z, boolean z2) {
        this.o0000OO0 = function1;
        this.o0000OO = context;
        this.o0000OOO = str;
        this.o0000OOo = str2;
        this.o0000Oo0 = z;
        this.o0000Oo = z2;
    }

    public final void onAdClick() {
    }

    public final void onAdClosed() {
    }

    public final void onAdDisable() {
        this.o0000OO0.invoke(2);
    }

    public final void onAdException() {
        this.o0000OO0.invoke(2);
    }

    public final void onAdFailToLoad() {
        this.o0000OO0.invoke(2);
    }

    public final void onAdFree() {
        this.o0000OO0.invoke(2);
    }

    public final void onAdImpression(Boolean bool) {
        if (C8255OooO0o0.OooO0o(bool, Boolean.TRUE)) {
            eyd3OXAZgV.OooO0O0(this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo, true, 64);
        }
    }

    public final void onAdLoad() {
        this.o0000OO0.invoke(1);
    }

    public final void onAdNoIDFound() {
        this.o0000OO0.invoke(2);
    }

    public final void onAdNoInternet() {
        this.o0000OO0.invoke(2);
    }

    public final void onAdOpened() {
    }
}
