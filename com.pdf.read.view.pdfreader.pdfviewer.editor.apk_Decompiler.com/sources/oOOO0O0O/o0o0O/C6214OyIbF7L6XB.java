package oOOO0O0O.o0o0O;

import android.app.Activity;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.FullScreenShowListener;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingAllSetActivity;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o0o0O.OyIbF7L6XB  reason: case insensitive filesystem */
public final /* synthetic */ class C6214OyIbF7L6XB implements Function0 {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ boolean o0000OOo;
    public final /* synthetic */ Object o0000Oo;
    public final /* synthetic */ Activity o0000Oo0;

    public /* synthetic */ C6214OyIbF7L6XB(Activity activity, String str, String str2, boolean z, FullScreenShowListener fullScreenShowListener) {
        this.o0000Oo0 = activity;
        this.o0000OO = str;
        this.o0000OOO = str2;
        this.o0000OOo = z;
        this.o0000Oo = fullScreenShowListener;
    }

    public final Object invoke() {
        switch (this.o0000OO0) {
            case 0:
                return AdModuleController.showInterstitialAdExcludeCache$lambda$25(this.o0000Oo0, this.o0000OO, this.o0000OOO, this.o0000OOo, (FullScreenShowListener) this.o0000Oo);
            default:
                boolean z = this.o0000OOo;
                return OnBoardingAllSetActivity.OooO0o((OnBoardingAllSetActivity) this.o0000Oo0, this.o0000OO, this.o0000OOO, (Integer) this.o0000Oo, z);
        }
    }

    public /* synthetic */ C6214OyIbF7L6XB(OnBoardingAllSetActivity onBoardingAllSetActivity, String str, String str2, Integer num, boolean z) {
        this.o0000Oo0 = onBoardingAllSetActivity;
        this.o0000OO = str;
        this.o0000OOO = str2;
        this.o0000Oo = num;
        this.o0000OOo = z;
    }
}
