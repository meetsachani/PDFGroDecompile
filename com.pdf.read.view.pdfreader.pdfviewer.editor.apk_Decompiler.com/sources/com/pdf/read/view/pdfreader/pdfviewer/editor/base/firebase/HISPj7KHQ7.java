package com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase;

import android.os.Bundle;
import com.google.firebase.Firebase;
import com.google.firebase.analytics.AnalyticsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 {
    public static final C6668Wja3o2vx62 HISPj7KHQ7 = new C6668Wja3o2vx62(20);
    /* access modifiers changed from: private */
    @Nullable
    public static HISPj7KHQ7 eventHandler;
    /* access modifiers changed from: private */
    @Nullable
    public FirebaseAnalytics firebaseAnalytics;

    public final void BsUTWEAMAI(Bundle bundle, String str) {
        C8255OooO0o0.OooOOO0(str, "eventName0");
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new AppEventManager$postFirebaseEvent$1(str, bundle, this, (C9872eyd3OXAZgV<? super AppEventManager$postFirebaseEvent$1>) null), 3);
    }

    public final void DxDJysLV5r(boolean z) {
        if (this.firebaseAnalytics == null || z) {
            this.firebaseAnalytics = AnalyticsKt.getAnalytics(Firebase.INSTANCE);
        }
    }
}
