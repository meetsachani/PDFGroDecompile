package oOOO0O0O.o0oooo;

import android.content.Context;
import com.grow.common.utilities.ads.AdModuleController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o0oooo.SJowARcXwM  reason: case insensitive filesystem */
public final /* synthetic */ class C7097SJowARcXwM implements Function0 {
    public final /* synthetic */ Context o0000OO;
    public final /* synthetic */ String o0000OO0 = EventKeys.homeList;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ boolean o0000OOo;

    public /* synthetic */ C7097SJowARcXwM(Context context, String str, boolean z) {
        this.o0000OO = context;
        this.o0000OOO = str;
        this.o0000OOo = z;
    }

    public final Object invoke() {
        AdModuleController with = AdModuleController.Companion.with();
        String str = this.o0000OO0;
        if (with.getNativeAdLoadedItem(str) == null) {
            PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
            Context context = this.o0000OO;
            boolean isSubscribed = preferenceHolder.isSubscribed(context);
            eyd3OXAZgV.OooO0O0(context, this.o0000OOO, str, this.o0000OOo, isSubscribed, false, 96);
        }
        return Unit.INSTANCE;
    }
}
