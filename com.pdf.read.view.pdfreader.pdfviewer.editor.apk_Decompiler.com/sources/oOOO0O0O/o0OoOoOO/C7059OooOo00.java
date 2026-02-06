package oOOO0O0O.o0oooOoO;

import android.view.View;
import android.widget.TextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingOneActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooooo.C7165OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OooOo00  reason: case insensitive filesystem */
public final /* synthetic */ class C7059OooOo00 implements Function1 {
    public final /* synthetic */ OnBoardingOneActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7059OooOo00(OnBoardingOneActivity onBoardingOneActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = onBoardingOneActivity;
    }

    public final Object invoke(Object obj) {
        OnBoardingOneActivity onBoardingOneActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = OnBoardingOneActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((OooOo00) obj, "$this$addCallback");
                onBoardingOneActivity.OooO0o0(R.string.event_key_ob_1_back);
                return Unit.INSTANCE;
            case 1:
                int i2 = OnBoardingOneActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                onBoardingOneActivity.OooO0o0(R.string.event_key_ob_1_container);
                return Unit.INSTANCE;
            case 2:
                int i3 = OnBoardingOneActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                onBoardingOneActivity.OooO0o0(R.string.event_key_ob_1_skip);
                return Unit.INSTANCE;
            case 3:
                int i4 = OnBoardingOneActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                onBoardingOneActivity.OooO0o0(R.string.event_key_ob_1_next);
                return Unit.INSTANCE;
            default:
                C2695HISPj7KHQ7 hISPj7KHQ7 = (C2695HISPj7KHQ7) obj;
                int i5 = OnBoardingOneActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "vb");
                if (hISPj7KHQ7 instanceof C7165OooOOOO) {
                    TextView textView = ((C7165OooOOOO) hISPj7KHQ7).Wja3o2vx62;
                    textView.getBackground().setTint(C3607eyd3OXAZgV.OooOo0(R.color.color_big_native_btn2, onBoardingOneActivity));
                    textView.setTextColor(C3607eyd3OXAZgV.OooOo0(R.color.color_app_black, onBoardingOneActivity));
                }
                return Unit.INSTANCE;
        }
    }
}
