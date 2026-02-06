package oOOO0O0O.o0ooooO0;

import android.app.Activity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o0ooooO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C7142eyd3OXAZgV implements Function0 {
    public final /* synthetic */ Activity o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;

    public /* synthetic */ C7142eyd3OXAZgV(Activity activity) {
        this.o0000OO0 = 2;
        this.o0000OO = activity;
        this.o0000OOO = EventKeys.home;
    }

    public final Object invoke() {
        String str = this.o0000OOO;
        Activity activity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return HISPj7KHQ7.R7N8DF4OVS(activity, str);
            case 1:
                return HISPj7KHQ7.cWbN6pumKk(activity, str);
            default:
                int i = HISPj7KHQ7.HISPj7KHQ7;
                HISPj7KHQ7.OooO0O0(activity, str);
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ C7142eyd3OXAZgV(Activity activity, String str, int i) {
        this.o0000OO0 = i;
        this.o0000OO = activity;
        this.o0000OOO = str;
    }
}
