package oOOO0O0O.o0O0000O;

import android.app.Activity;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import com.artifex.sonui.editor.NUIDocView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.service.CustomViewReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oooo0.C7103HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0O0000O.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C3577eyd3OXAZgV implements Function1 {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ KeyEvent.Callback o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ C3577eyd3OXAZgV(KeyEvent.Callback callback, Object obj, boolean z, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = callback;
        this.o0000OOo = obj;
        this.o0000OO = z;
    }

    public final Object invoke(Object obj) {
        Object obj2 = this.o0000OOo;
        KeyEvent.Callback callback = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                return ((NUIDocView) callback).lambda$saveIntoDatabase$2((String) obj2, this.o0000OO, obj);
            default:
                Function1 function1 = (Function1) obj;
                int i = CustomViewReceiver.HISPj7KHQ7;
                C8255OooO0o0.OooOOO0(function1, "callback");
                Activity activity = (Activity) callback;
                String string = activity.getResources().getString(R.string.screen_call_end);
                C8255OooO0o0.OooOO0o(string, "getString(...)");
                boolean isSubscribed = PreferenceHolder.INSTANCE.isSubscribed(activity);
                String string2 = activity.getResources().getString(R.string.ADLIB_CONST_SQUARE_BANNER);
                C8255OooO0o0.OooOO0o(string2, "getString(...)");
                FrameLayout frameLayout = (FrameLayout) obj2;
                eyd3OXAZgV.OooOo0(activity, string, string2, frameLayout, EventKeys.call_end, isSubscribed, this.o0000OO, new C7103HISPj7KHQ7(function1, 6), new C7103HISPj7KHQ7(function1, 7));
                return Unit.INSTANCE;
        }
    }
}
