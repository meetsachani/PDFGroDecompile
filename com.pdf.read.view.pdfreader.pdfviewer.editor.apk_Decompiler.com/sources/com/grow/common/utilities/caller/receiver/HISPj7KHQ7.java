package com.grow.common.utilities.caller.receiver;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0o0OoOO.C6320eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class HISPj7KHQ7 {
    @Nullable
    private static C6320eyd3OXAZgV binding;
    private static boolean isPopupVisible;
    @NotNull
    private static final C8365OooOo0 scope = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7.plus(OooO0O0.HISPj7KHQ7()));
    @Nullable
    private static WindowManager windowManager;
    @Nullable
    private static WindowManager.LayoutParams windowParams;

    static {
        int i = C8374OooOooO.HISPj7KHQ7;
    }

    public static boolean DxDJysLV5r() {
        return isPopupVisible;
    }

    public static final void HISPj7KHQ7(Context context) {
        ConstraintLayout HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(context, "context");
        if (!isPopupVisible) {
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(scope, C8374OooOooO.Wja3o2vx62(), (CoroutineStart) null, new CallPopup$logFirebaseEvent$1("callPopup", "callPopup", (C9872eyd3OXAZgV<? super CallPopup$logFirebaseEvent$1>) null), 2);
            try {
                View inflate = LayoutInflater.from(context).inflate(R.layout.call_id_popup, (ViewGroup) null, false);
                if (inflate != null) {
                    binding = new C6320eyd3OXAZgV((ConstraintLayout) inflate);
                    windowManager = (WindowManager) context.getSystemService("window");
                    windowParams = new WindowManager.LayoutParams(-1, -2, 2038, 524296, -3);
                    C6320eyd3OXAZgV eyd3oxazgv = binding;
                    if (eyd3oxazgv != null && (HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7()) != null) {
                        WindowManager windowManager2 = windowManager;
                        if (windowManager2 != null) {
                            windowManager2.addView(HISPj7KHQ7, windowParams);
                        }
                        isPopupVisible = true;
                        return;
                    }
                    return;
                }
                throw new NullPointerException("rootView");
            } catch (Exception unused) {
                Wja3o2vx62();
            }
        }
    }

    public static void Wja3o2vx62() {
        WindowManager windowManager2;
        C6320eyd3OXAZgV eyd3oxazgv = binding;
        ConstraintLayout HISPj7KHQ7 = eyd3oxazgv != null ? eyd3oxazgv.HISPj7KHQ7() : null;
        if (!(windowManager == null || HISPj7KHQ7 == null || HISPj7KHQ7.getWindowToken() == null || !HISPj7KHQ7.isAttachedToWindow() || (windowManager2 = windowManager) == null)) {
            windowManager2.removeViewImmediate(HISPj7KHQ7);
        }
        binding = null;
        windowManager = null;
        windowParams = null;
        isPopupVisible = false;
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(scope, C8374OooOooO.Wja3o2vx62(), (CoroutineStart) null, new CallPopup$logFirebaseEvent$1("callPopupEnd", "callPopupEnd", (C9872eyd3OXAZgV<? super CallPopup$logFirebaseEvent$1>) null), 2);
    }

    public static WindowManager eyd3OXAZgV() {
        return windowManager;
    }
}
