package oOOO0O0O.o00ooOO;

import android.content.DialogInterface;
import com.applovin.impl.adview.a;
import com.applovin.impl.k;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.activity.GuideActivity;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import oOOO0O0O.oO000.OyIbF7L6XB;
import oOOO0O0O.oO000O0O.OooOO0;

/* renamed from: oOOO0O0O.o00ooOO.OooO0OO  reason: case insensitive filesystem */
public final /* synthetic */ class C3380OooO0OO implements DialogInterface.OnDismissListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3380OooO0OO(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        Object obj = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                ((k) obj).a(dialogInterface);
                return;
            case 1:
                ((a) obj).a(dialogInterface);
                return;
            case 2:
                OyIbF7L6XB.DxDJysLV5r((OyIbF7L6XB) obj);
                return;
            case 3:
                int i = GuideActivity.o0000OOO;
                ((GuideActivity) obj).finish();
                return;
            case 4:
                OooOO0.OooO((OooOO0) obj);
                return;
            default:
                NativeAdPresenter.m4376showGdpr$lambda9((NativeAdPresenter) obj, dialogInterface);
                return;
        }
    }
}
