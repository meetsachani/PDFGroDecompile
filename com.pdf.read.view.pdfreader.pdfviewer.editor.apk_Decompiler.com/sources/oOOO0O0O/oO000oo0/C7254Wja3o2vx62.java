package oOOO0O0O.oO000oo0;

import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.oO000oo0.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C7254Wja3o2vx62 implements Function0 {
    public final /* synthetic */ AppLanguageActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7254Wja3o2vx62(AppLanguageActivity appLanguageActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = appLanguageActivity;
    }

    public final Object invoke() {
        AppLanguageActivity appLanguageActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = AppLanguageActivity.o0000OOO;
                appLanguageActivity.OooOO0(false);
                return Unit.INSTANCE;
            default:
                int i2 = AppLanguageActivity.o0000OOO;
                appLanguageActivity.finish();
                return Unit.INSTANCE;
        }
    }
}
