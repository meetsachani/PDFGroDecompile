package oOOO0O0O.oO000oo0;

import android.view.View;
import android.widget.TextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageActivity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooooo.C7165OooOOOO;
import oOOO0O0O.o0oooooo.C7170OooOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO000oo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C7252HISPj7KHQ7 implements Function1 {
    public final /* synthetic */ AppLanguageActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7252HISPj7KHQ7(AppLanguageActivity appLanguageActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = appLanguageActivity;
    }

    public final Object invoke(Object obj) {
        AppLanguageActivity appLanguageActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                C2695HISPj7KHQ7 hISPj7KHQ7 = (C2695HISPj7KHQ7) obj;
                int i = AppLanguageActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "vb");
                if (hISPj7KHQ7 instanceof C7165OooOOOO) {
                    TextView textView = ((C7165OooOOOO) hISPj7KHQ7).Wja3o2vx62;
                    textView.getBackground().setTint(C3607eyd3OXAZgV.OooOo0(R.color.color_big_native_btn2, appLanguageActivity));
                    textView.setTextColor(C3607eyd3OXAZgV.OooOo0(R.color.color_app_black, appLanguageActivity));
                } else if (hISPj7KHQ7 instanceof C7170OooOo) {
                    C7170OooOo oooOo = (C7170OooOo) hISPj7KHQ7;
                    TextView textView2 = oooOo.eyd3OXAZgV;
                    textView2.getBackground().setTint(appLanguageActivity.getColor(R.color.color_big_native_btn2));
                    textView2.setTextColor(Wja3o2vx62.getColor(appLanguageActivity, R.color.color_app_black));
                    oooOo.R7N8DF4OVS.setBackground(C3607eyd3OXAZgV.OooOo0O(R.drawable.ad_medium_native_bg, appLanguageActivity));
                    oooOo.BsUTWEAMAI.getLayoutParams().height = (int) appLanguageActivity.getResources().getDimension(R.dimen._110sdp);
                    TextView textView3 = oooOo.DxDJysLV5r;
                    textView3.setTextAppearance(R.style.SemiBoldBodyXMedium);
                    TextView textView4 = oooOo.HISPj7KHQ7;
                    textView4.setTextAppearance(R.style.SemiBoldBodyXXXSmall);
                    textView4.getBackground().setTint(appLanguageActivity.getColor(R.color.caller_text_color_dark));
                    textView3.setMaxLines(2);
                    textView4.setTextColor(Wja3o2vx62.getColor(appLanguageActivity, R.color.black));
                }
                return Unit.INSTANCE;
            case 1:
                int i2 = AppLanguageActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((OooOo00) obj, "$this$addCallback");
                if (appLanguageActivity.OooOOO0()) {
                    appLanguageActivity.OooOO0(true);
                } else {
                    C7254Wja3o2vx62 wja3o2vx62 = new C7254Wja3o2vx62(appLanguageActivity, 1);
                    int i3 = HISPj7KHQ7.HISPj7KHQ7;
                    HISPj7KHQ7.OooO0oO(appLanguageActivity, R.string.screen_app_lang, true, wja3o2vx62);
                }
                return Unit.INSTANCE;
            case 2:
                int i4 = AppLanguageActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                appLanguageActivity.getOnBackPressedDispatcher().OyIbF7L6XB();
                return Unit.INSTANCE;
            case 3:
                int i5 = AppLanguageActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                appLanguageActivity.OooOOOo(new C7254Wja3o2vx62(appLanguageActivity, 0));
                return Unit.INSTANCE;
            case 4:
                return AppLanguageActivity.OooO0o0(appLanguageActivity, (ArrayList) obj);
            default:
                return AppLanguageActivity.OooO0oo(appLanguageActivity, (String) obj);
        }
    }
}
