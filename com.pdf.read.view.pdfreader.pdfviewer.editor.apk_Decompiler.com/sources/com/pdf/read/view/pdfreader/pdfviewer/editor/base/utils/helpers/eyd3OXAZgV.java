package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers;

import android.app.Activity;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.Nullable;

public final class eyd3OXAZgV {
    public static final C7678HISPj7KHQ7 HISPj7KHQ7 = new C7678HISPj7KHQ7(13);
    /* access modifiers changed from: private */
    @Nullable
    public static volatile eyd3OXAZgV instance;
    /* access modifiers changed from: private */
    @Nullable
    public C8395OoooOoO currentJob;

    public final void DxDJysLV5r(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        if (this.currentJob == null) {
            this.currentJob = HISPj7KHQ7.SJowARcXwM(HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new InAppRedirectorManager$checkInAppRedirectionInBackground$1(this, activity, (C9872eyd3OXAZgV<? super InAppRedirectorManager$checkInAppRedirectionInBackground$1>) null), 3);
        }
    }
}
