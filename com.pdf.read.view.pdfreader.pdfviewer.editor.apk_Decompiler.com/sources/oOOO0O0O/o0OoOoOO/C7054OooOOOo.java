package oOOO0O0O.o0oooOoO;

import android.os.Bundle;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ObFullScreenAdSession02Activity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OooOOOo  reason: case insensitive filesystem */
public final /* synthetic */ class C7054OooOOOo implements Function1 {
    public final /* synthetic */ ObFullScreenAdSession02Activity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7054OooOOOo(ObFullScreenAdSession02Activity obFullScreenAdSession02Activity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obFullScreenAdSession02Activity;
    }

    public final Object invoke(Object obj) {
        ObFullScreenAdSession02Activity obFullScreenAdSession02Activity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = ObFullScreenAdSession02Activity.o0000OOO;
                C8255OooO0o0.OooOOO0((OooOo00) obj, "$this$addCallback");
                HISPj7KHQ7.OooO0o0(obFullScreenAdSession02Activity, R.string.screen_ob_full_screen_02_ad_back, (Bundle) null);
                obFullScreenAdSession02Activity.setResult(0);
                obFullScreenAdSession02Activity.finish();
                return Unit.INSTANCE;
            default:
                int i2 = ObFullScreenAdSession02Activity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                HISPj7KHQ7.OooO0o0(obFullScreenAdSession02Activity, R.string.screen_ob_full_screen_02_ad_continue, (Bundle) null);
                obFullScreenAdSession02Activity.setResult(-1);
                obFullScreenAdSession02Activity.finish();
                return Unit.INSTANCE;
        }
    }
}
