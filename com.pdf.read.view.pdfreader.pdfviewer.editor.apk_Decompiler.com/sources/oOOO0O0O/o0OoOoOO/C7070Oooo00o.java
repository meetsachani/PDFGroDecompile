package oOOO0O0O.o0oooOoO;

import android.content.Context;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.Oooo00o  reason: case insensitive filesystem */
public final /* synthetic */ class C7070Oooo00o implements Function1 {
    public final /* synthetic */ SplashActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7070Oooo00o(SplashActivity splashActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = splashActivity;
    }

    public final Object invoke(Object obj) {
        String classNameInShortForm;
        SplashActivity splashActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                Context context = (Context) obj;
                int i = SplashActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(context, "ctx");
                BaseApplication baseApplication = null;
                Context application = splashActivity != null ? splashActivity.getApplication() : null;
                if (application instanceof BaseApplication) {
                    baseApplication = (BaseApplication) application;
                }
                return (baseApplication == null || (classNameInShortForm = baseApplication.getClassNameInShortForm(context)) == null) ? "" : classNameInShortForm;
            default:
                ((Boolean) obj).getClass();
                return SplashActivity.OooO0oo(splashActivity);
        }
    }
}
