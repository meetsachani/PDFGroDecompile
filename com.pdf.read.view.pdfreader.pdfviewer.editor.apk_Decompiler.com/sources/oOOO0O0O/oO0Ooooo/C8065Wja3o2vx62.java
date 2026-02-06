package oOOO0O0O.oO0Ooooo;

import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0Ooooo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C8065Wja3o2vx62 {
    private static final VibrationEffect EFFECT_CLICK = (DeviceExtKt.DxDJysLV5r() ? VibrationEffect.createPredefined(0) : VibrationEffect.createOneShot(40, -1));
    private static final VibrationEffect EFFECT_WRONG_PASSWORD = (DeviceExtKt.DxDJysLV5r() ? VibrationEffect.createPredefined(1) : VibrationEffect.createWaveform(new long[]{0, 40, 100, 40}, -1));
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    public static final boolean DxDJysLV5r(View view) {
        view.getContext();
        int i = DeviceExtKt.HISPj7KHQ7;
        if (!view.isAttachedToWindow()) {
            return false;
        }
        if (view.isHapticFeedbackEnabled()) {
            return true;
        }
        view.getContext();
        return false;
    }

    public static final void HISPj7KHQ7(View view) {
        C8255OooO0o0.OooOOO0(view, "<this>");
        DxDJysLV5r(view);
    }

    public static final void Wja3o2vx62(View view) {
        C8255OooO0o0.OooOOO0(view, "<this>");
        DxDJysLV5r(view);
    }

    public static final void eyd3OXAZgV(View view) {
        Object systemService = view.getContext().getSystemService(Vibrator.class);
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        Vibrator vibrator = (Vibrator) systemService;
        if (vibrator.hasVibrator()) {
            vibrator.vibrate(EFFECT_WRONG_PASSWORD);
        }
    }
}
