package oOOO0O0O.o0oooo;

import android.app.Activity;
import android.widget.FrameLayout;
import com.grow.common.utilities.ads.AdModuleController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooo.OooO0o0  reason: case insensitive filesystem */
public final /* synthetic */ class C7089OooO0o0 implements Function0 {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ AdsCacheController o0000OO0;
    public final /* synthetic */ FrameLayout o0000OOO;
    public final /* synthetic */ Function0 o0000OOo;
    public final /* synthetic */ String o0000Oo;
    public final /* synthetic */ Activity o0000Oo0;
    public final /* synthetic */ boolean o0000OoO;
    public final /* synthetic */ Function0 o0000o;
    public final /* synthetic */ boolean o0000o0;
    public final /* synthetic */ boolean o0000o0O;
    public final /* synthetic */ boolean o0000o0o;
    public final /* synthetic */ boolean o0000oO0;
    public final /* synthetic */ Function0 o0000oOO;
    public final /* synthetic */ String o0000oOo;
    public final /* synthetic */ String o0000oo0;
    public final /* synthetic */ boolean o0000ooO;

    public /* synthetic */ C7089OooO0o0(AdsCacheController adsCacheController, String str, FrameLayout frameLayout, Function0 function0, Activity activity, String str2, boolean z, boolean z2, boolean z3, boolean z4, Function0 function02, boolean z5, C7081DxDJysLV5r dxDJysLV5r, String str3, String str4, boolean z6) {
        this.o0000OO0 = adsCacheController;
        this.o0000OO = str;
        this.o0000OOO = frameLayout;
        this.o0000OOo = function0;
        this.o0000Oo0 = activity;
        this.o0000Oo = str2;
        this.o0000OoO = z;
        this.o0000o0 = z2;
        this.o0000o0O = z3;
        this.o0000o0o = z4;
        this.o0000o = function02;
        this.o0000oO0 = z5;
        this.o0000oOO = dxDJysLV5r;
        this.o0000oOo = str3;
        this.o0000oo0 = str4;
        this.o0000ooO = z6;
    }

    public final Object invoke() {
        T t;
        AdsCacheController adsCacheController = this.o0000OO0;
        String str = this.o0000OO;
        Iterator<T> it2 = adsCacheController.getAdmobBackUpIDForBanner(str).iterator();
        while (true) {
            if (!it2.hasNext()) {
                t = null;
                break;
            }
            t = it2.next();
            String keyFrom = ((RCBackupAdAdIdDataModel) t).getKeyFrom();
            C8255OooO0o0.OooOOO0(keyFrom, "key");
            C8255OooO0o0.OooOOO0(str, "type");
            if (AdModuleController.Companion.with().isBannerAdLoaded(keyFrom, str)) {
                break;
            }
        }
        RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) t;
        Function0 function0 = this.o0000OOo;
        if (rCBackupAdAdIdDataModel != null) {
            FrameLayout frameLayout = this.o0000OOO;
            frameLayout.setVisibility(0);
            C7053OooOOOO oooOOOO = new C7053OooOOOO(28);
            boolean z = this.o0000ooO;
            eyd3OXAZgV.OooO0o(this.o0000Oo0, this.o0000Oo, str, this.o0000OoO, this.o0000o0, frameLayout, this.o0000o0O, this.o0000o0o, this.o0000o, this.o0000oO0, (C7081DxDJysLV5r) this.o0000oOO, this.o0000oOo, this.o0000oo0, z, function0, rCBackupAdAdIdDataModel, oooOOOO);
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
