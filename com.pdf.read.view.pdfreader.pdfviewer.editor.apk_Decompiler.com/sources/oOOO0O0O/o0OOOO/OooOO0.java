package oOOO0O0O.o0oooo;

import android.app.Activity;
import android.widget.FrameLayout;
import com.grow.common.utilities.ads.BannerAdListener;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOO0 implements BannerAdListener {
    public final /* synthetic */ RCBackupAdAdIdDataModel o0000OO;
    public final /* synthetic */ Function0 o0000OO0;
    public final /* synthetic */ Function0 o0000OOO;
    public final /* synthetic */ boolean o0000OOo;
    public final /* synthetic */ String o0000Oo;
    public final /* synthetic */ Function0 o0000Oo0;
    public final /* synthetic */ Activity o0000OoO;
    public final /* synthetic */ FrameLayout o0000o;
    public final /* synthetic */ String o0000o0;
    public final /* synthetic */ String o0000o0O;
    public final /* synthetic */ boolean o0000o0o;
    public final /* synthetic */ Function0 o0000oO0;

    public OooOO0(Function0 function0, RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel, Function0 function02, boolean z, C7081DxDJysLV5r dxDJysLV5r, String str, Activity activity, String str2, String str3, boolean z2, FrameLayout frameLayout, Function0 function03) {
        this.o0000OO0 = function0;
        this.o0000OO = rCBackupAdAdIdDataModel;
        this.o0000OOO = function02;
        this.o0000OOo = z;
        this.o0000Oo0 = dxDJysLV5r;
        this.o0000Oo = str;
        this.o0000OoO = activity;
        this.o0000o0 = str2;
        this.o0000o0O = str3;
        this.o0000o0o = z2;
        this.o0000o = frameLayout;
        this.o0000oO0 = function03;
    }

    public final void onAdClick() {
    }

    public final void onAdClosed() {
    }

    public final void onAdDisable() {
        this.o0000o.setVisibility(8);
    }

    public final void onAdException() {
        this.o0000o.setVisibility(8);
        this.o0000oO0.invoke();
    }

    public final void onAdFailToLoad() {
        if (!oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(this.o0000OO.getKeyFrom(), EventKeys.backUpID, false)) {
            this.o0000OOO.invoke();
        } else if (this.o0000OOo) {
            this.o0000Oo0.invoke();
            eyd3OXAZgV eyd3oxazgv = eyd3OXAZgV.HISPj7KHQ7;
            String str = this.o0000Oo;
            C8255OooO0o0.OooOOO0(str, "adType");
            if (str.equals("native")) {
                str = "small_native";
            } else if (str.equals("banner")) {
                str = "adaptive_banner";
            }
            String str2 = str;
            eyd3OXAZgV.cWbN6pumKk(64, this.o0000OoO, eyd3oxazgv, this.o0000o0, this.o0000o0O, str2, new C7098Wja3o2vx62(6), true, this.o0000o0o, false);
        } else {
            this.o0000o.setVisibility(8);
            this.o0000oO0.invoke();
        }
    }

    public final void onAdFree() {
        this.o0000o.setVisibility(8);
    }

    public final void onAdImpression() {
    }

    public final void onAdLoad() {
        this.o0000OO0.invoke();
    }

    public final void onAdNoIDFound() {
    }

    public final void onAdNoInternet() {
        this.o0000o.setVisibility(8);
    }

    public final void onAdOpened() {
    }
}
