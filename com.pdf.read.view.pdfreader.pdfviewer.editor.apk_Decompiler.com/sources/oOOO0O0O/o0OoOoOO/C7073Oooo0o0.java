package oOOO0O0O.o0oooOoO;

import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ThemeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.Oooo0o0  reason: case insensitive filesystem */
public final /* synthetic */ class C7073Oooo0o0 implements Function1 {
    public final /* synthetic */ ThemeActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7073Oooo0o0(ThemeActivity themeActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = themeActivity;
    }

    public final Object invoke(Object obj) {
        ThemeActivity themeActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = ThemeActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((OooOo00) obj, "$this$addCallback");
                Oooo000 oooo000 = new Oooo000(themeActivity, 14);
                themeActivity.getClass();
                int i2 = HISPj7KHQ7.HISPj7KHQ7;
                HISPj7KHQ7.OooO0oO(themeActivity, R.string.screen_theme, true, oooo000);
                return Unit.INSTANCE;
            case 1:
                int i3 = ThemeActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                themeActivity.getOnBackPressedDispatcher().OyIbF7L6XB();
                return Unit.INSTANCE;
            case 2:
                int i4 = ThemeActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                themeActivity.OooO0o(1);
                return Unit.INSTANCE;
            case 3:
                int i5 = ThemeActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                themeActivity.OooO0o(2);
                return Unit.INSTANCE;
            case 4:
                int i6 = ThemeActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                themeActivity.OooO0o(-1);
                return Unit.INSTANCE;
            default:
                return ThemeActivity.OooO0o0(themeActivity, (View) obj);
        }
    }
}
