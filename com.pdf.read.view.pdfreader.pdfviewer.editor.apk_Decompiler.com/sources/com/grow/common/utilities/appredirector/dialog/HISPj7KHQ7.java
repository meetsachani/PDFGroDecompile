package com.grow.common.utilities.appredirector.dialog;

import android.app.Activity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.Wja3o2vx62;
import oOOO0O0O.o0o0OOoO.C6294Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class HISPj7KHQ7 {
    public static void HISPj7KHQ7(Activity activity, boolean z, boolean z2, String str, String str2, Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "appRedirectPackage");
        C8255OooO0o0.OooOOO0(str2, "appLanguage");
        C6294Wja3o2vx62 wja3o2vx622 = new C6294Wja3o2vx62(activity, z2, str, str2, new CheckAppIsLiveOrNot$openAppRedirectorDialog$redirectorDialog$1(wja3o2vx62));
        if (!z) {
            wja3o2vx622.show();
        }
    }
}
