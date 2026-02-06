package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.LifecycleOwnerKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final /* synthetic */ class cWbN6pumKk implements HISPj7KHQ7 {
    public final /* synthetic */ SettingActivity o0000OO0;

    public /* synthetic */ cWbN6pumKk(SettingActivity settingActivity) {
        this.o0000OO0 = settingActivity;
    }

    public final void HISPj7KHQ7(Object obj) {
        Uri data;
        ActivityResult activityResult = (ActivityResult) obj;
        int i = SettingActivity.o0000OOO;
        C8255OooO0o0.OooOOO0(activityResult, "result");
        if (activityResult.eyd3OXAZgV() == -1) {
            Intent HISPj7KHQ7 = activityResult.HISPj7KHQ7();
            SettingActivity settingActivity = this.o0000OO0;
            if (HISPj7KHQ7 == null || (data = HISPj7KHQ7.getData()) == null) {
                String string = settingActivity.getString(R.string.error_no_document_selected);
                C8255OooO0o0.OooOO0o(string, "getString(...)");
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0Oo(settingActivity, string);
                Unit unit = Unit.INSTANCE;
                return;
            }
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(settingActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new SettingActivity$pickDocument$1$1$1(settingActivity, data, (C9872eyd3OXAZgV<? super SettingActivity$pickDocument$1$1$1>) null), 3);
        }
    }
}
