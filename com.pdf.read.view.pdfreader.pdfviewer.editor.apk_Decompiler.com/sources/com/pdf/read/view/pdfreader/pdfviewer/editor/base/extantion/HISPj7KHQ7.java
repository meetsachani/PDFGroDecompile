package com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion;

import android.app.Activity;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class HISPj7KHQ7 {
    public static final boolean DxDJysLV5r(Activity activity, String str) {
        C8255OooO0o0.OooOOO0(activity, "<this>");
        String[] stringArray = activity.getResources().getStringArray(R.array.gdpr_country_codes);
        C8255OooO0o0.OooOO0o(stringArray, "getStringArray(...)");
        if (str.length() > 0) {
            return C8179OooO0oO.Ooooo00(stringArray, str);
        }
        return true;
    }

    public static final void HISPj7KHQ7(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "<this>");
        int i = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.HISPj7KHQ7;
        if (C8255OooO0o0.OooO0o(Looper.myLooper(), Looper.getMainLooper())) {
            Wja3o2vx62(activity);
        } else {
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(Wja3o2vx62.eyd3OXAZgV(), (C9869SJowARcXwM) null, (CoroutineStart) null, new ActivityKt$hideKeyboardGlobal$1(activity, (C9872eyd3OXAZgV<? super ActivityKt$hideKeyboardGlobal$1>) null), 3);
        }
    }

    public static final void Wja3o2vx62(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "<this>");
        Object systemService = activity.getSystemService("input_method");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = new View(activity);
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        Window window = activity.getWindow();
        if (window != null) {
            window.setSoftInputMode(3);
        }
        View currentFocus2 = activity.getCurrentFocus();
        if (currentFocus2 != null) {
            currentFocus2.clearFocus();
        }
    }

    public static final boolean eyd3OXAZgV(Activity activity) {
        return activity != null && !activity.isFinishing() && !activity.isDestroyed();
    }
}
