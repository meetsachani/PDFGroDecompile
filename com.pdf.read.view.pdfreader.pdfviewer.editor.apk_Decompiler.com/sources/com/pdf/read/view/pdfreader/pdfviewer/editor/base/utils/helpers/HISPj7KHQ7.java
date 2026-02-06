package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers;

import android.content.Context;
import com.google.gson.Gson;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.Wja3o2vx62;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o0000oOo.C1340OooO0OO;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8361OooOOo;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public abstract class HISPj7KHQ7 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static boolean IS_TRIGGERED_AUTO_INTERSTITIAL_REQUEST;
    @NotNull
    private static final C8361OooOOo backgroundCoroutineExceptionHandler;
    @NotNull
    private static final C8365OooOo0 backgroundScope;
    @NotNull
    private static final C8361OooOOo defaultCoroutineExceptionHandler;
    @NotNull
    private static final C8365OooOo0 defaultScope;
    @NotNull
    private static final Gson gson = new Gson();
    private static boolean isNativeAdRequestedFirstTime;
    @NotNull
    private static final C8361OooOOo mainCoroutineExceptionHandler;
    @NotNull
    private static final C8365OooOo0 mainScope;

    static {
        C8362OooOOo0 oooOOo0 = C8362OooOOo0.o0000OO0;
        backgroundCoroutineExceptionHandler = new C1340OooO0OO(oooOOo0, 2);
        backgroundScope = C6887OooO0oo.HISPj7KHQ7(oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo0o(C8374OooOooO.Wja3o2vx62(), OooO0O0.HISPj7KHQ7()).plus(new C1340OooO0OO(oooOOo0, 3)));
        C1340OooO0OO oooO0OO = new C1340OooO0OO(oooOOo0, 4);
        defaultCoroutineExceptionHandler = oooO0OO;
        defaultScope = C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.HISPj7KHQ7().plus(oooO0OO));
        C1340OooO0OO oooO0OO2 = new C1340OooO0OO(oooOOo0, 5);
        mainCoroutineExceptionHandler = oooO0OO2;
        mainScope = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7.OooO0O0().plus(OooO0O0.HISPj7KHQ7()).plus(oooO0OO2));
    }

    public static final C8365OooOo0 BsUTWEAMAI() {
        return backgroundScope;
    }

    public static final void DxDJysLV5r(Function0 function0) {
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(mainScope, (C9869SJowARcXwM) null, (CoroutineStart) null, new BaseConstantsKt$ensureMainThread$1(function0, (C9872eyd3OXAZgV<? super BaseConstantsKt$ensureMainThread$1>) null), 3);
    }

    public static final void HISPj7KHQ7(Function0 function0) {
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(backgroundScope, (C9869SJowARcXwM) null, (CoroutineStart) null, new BaseConstantsKt$ensureBackgroundThread$1(function0, (C9872eyd3OXAZgV<? super BaseConstantsKt$ensureBackgroundThread$1>) null), 3);
    }

    public static final void OooO00o(boolean z) {
        IS_TRIGGERED_AUTO_INTERSTITIAL_REQUEST = z;
    }

    public static final void OooO0O0(boolean z) {
        isNativeAdRequestedFirstTime = z;
    }

    public static final void OooO0OO(int i, Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        OooO0Oo(context, C3607eyd3OXAZgV.OooOo0o(i, context));
    }

    public static final void OooO0Oo(Context context, CharSequence charSequence) {
        C8255OooO0o0.OooOOO0(charSequence, "message");
        if (context != null) {
            try {
                DxDJysLV5r(new oOOO0O0O.o0O00000.HISPj7KHQ7(9, context, charSequence));
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static final boolean OyIbF7L6XB() {
        return isNativeAdRequestedFirstTime;
    }

    public static final Gson R7N8DF4OVS() {
        return gson;
    }

    public static final C8365OooOo0 SJowARcXwM() {
        return mainScope;
    }

    public static final void Wja3o2vx62(com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.HISPj7KHQ7 hISPj7KHQ7) {
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(backgroundScope, (C9869SJowARcXwM) null, (CoroutineStart) null, new BaseConstantsKt$ensureIsOnBackgroundThread$1(hISPj7KHQ7, (C9872eyd3OXAZgV<? super BaseConstantsKt$ensureIsOnBackgroundThread$1>) null), 3);
    }

    public static final boolean cWbN6pumKk() {
        return IS_TRIGGERED_AUTO_INTERSTITIAL_REQUEST;
    }

    public static final void eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(mainScope, (C9869SJowARcXwM) null, (CoroutineStart) null, new BaseConstantsKt$ensureIsOnMainThread$1(wja3o2vx62, (C9872eyd3OXAZgV<? super BaseConstantsKt$ensureIsOnMainThread$1>) null), 3);
    }
}
