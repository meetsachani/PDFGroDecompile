package oOOO0O0O.o0oooo;

import android.app.Activity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0o0O.C6211OooO0o;

/* renamed from: oOOO0O0O.o0oooo.OooOOo0  reason: case insensitive filesystem */
public final class C7094OooOOo0 implements C6211OooO0o {
    public final /* synthetic */ Activity o0000OO;
    public final /* synthetic */ Function1 o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ boolean o0000OOo;

    public C7094OooOOo0(Activity activity, String str, Function1 function1, boolean z) {
        this.o0000OO0 = function1;
        this.o0000OO = activity;
        this.o0000OOO = str;
        this.o0000OOo = z;
    }

    public final void onAdClick() {
    }

    public final void onAdDisable() {
        this.o0000OO0.invoke(1);
    }

    public final void onAdDismissed() {
        this.o0000OO0.invoke(1);
        eyd3OXAZgV eyd3oxazgv = eyd3OXAZgV.HISPj7KHQ7;
        Activity activity = this.o0000OO;
        eyd3oxazgv.OooO0OO(activity, this.o0000OOO, activity.getResources().getString(R.string.ADLIB_CONST_APP), this.o0000OOo);
    }

    public final void onAdException() {
    }

    public final void onAdFailToShow() {
        this.o0000OO0.invoke(2);
    }

    public final void onAdFree() {
        this.o0000OO0.invoke(1);
    }

    public final void onAdImpression() {
    }

    public final void onAdNoInternet() {
        this.o0000OO0.invoke(3);
    }

    public final void onAdShow() {
    }
}
