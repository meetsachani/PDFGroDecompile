package com.moloco.sdk.internal.services.bidtoken.providers;

import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.C6899OooO0o0;
import com.moloco.sdk.internal.services.OooO0OO;
import com.moloco.sdk.internal.services.h0;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0o implements OooO00o {
    public final C6899OooO0o0 HISPj7KHQ7;
    public final OooO0OO Wja3o2vx62;
    public C6908OooO0o0 eyd3OXAZgV = HISPj7KHQ7();

    public OooO0o(C6899OooO0o0 oooO0o0, OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(oooO0o0, "deviceInfoService");
        C8255OooO0o0.OooOOO0(oooO0OO, "screenInfoService");
        this.HISPj7KHQ7 = oooO0o0;
        this.Wja3o2vx62 = oooO0OO;
    }

    public final C6908OooO0o0 HISPj7KHQ7() {
        C6899OooO0o0 oooO0o0 = this.HISPj7KHQ7;
        try {
            int i = this.Wja3o2vx62.HISPj7KHQ7.getResources().getConfiguration().orientation;
            h0 h0Var = i != 1 ? i != 2 ? h0.UNKNOWN : h0.LANDSCAPE : h0.PORTRAIT;
            oooO0o0.getClass();
            String language = Locale.getDefault().getLanguage();
            C8255OooO0o0.OooOO0o(language, "getDefault().language");
            Object systemService = oooO0o0.HISPj7KHQ7.getSystemService("input_method");
            C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodSubtype currentInputMethodSubtype = ((InputMethodManager) systemService).getCurrentInputMethodSubtype();
            return new C6908OooO0o0(h0Var, language, currentInputMethodSubtype != null ? currentInputMethodSubtype.getLocale() : null);
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "DSignalProvider", "[CBT] DSP Error", e, false, 8, (Object) null);
            return new C6908OooO0o0((h0) null, (String) null, (String) null);
        }
    }

    public final void a() {
        this.eyd3OXAZgV = HISPj7KHQ7();
    }

    public final boolean b() {
        C6908OooO0o0 HISPj7KHQ72 = HISPj7KHQ7();
        boolean z = !HISPj7KHQ72.equals(this.eyd3OXAZgV);
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "DSignalProvider", "[CBT] DSP needsRefresh: " + z + ", with current: " + HISPj7KHQ72 + ", cached: " + this.eyd3OXAZgV, false, 4, (Object) null);
        return z;
    }

    public final String c() {
        return "DSignalProvider";
    }
}
