package oOOO0O0O.o0ooOOoo;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.Oooo000.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0ooOOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C5652HISPj7KHQ7 {
    private static final int CANCEL_DURATION_DEFAULT = 100;
    private static final int HIDE_DURATION_MAX_DEFAULT = 300;
    private static final int HIDE_DURATION_MIN_DEFAULT = 150;
    private static final String TAG = "MaterialBackHelper";
    public final int DxDJysLV5r;
    public final View HISPj7KHQ7;
    public final int Wja3o2vx62;
    @Nullable
    private Wja3o2vx62 backEvent;
    public final int eyd3OXAZgV;
    @NonNull
    private final TimeInterpolator progressInterpolator;

    public C5652HISPj7KHQ7(View view) {
        this.HISPj7KHQ7 = view;
        Context context = view.getContext();
        this.progressInterpolator = C5654OooO0O0.DxDJysLV5r(context, R.attr.motionEasingStandardDecelerateInterpolator, new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f));
        this.Wja3o2vx62 = C5654OooO0O0.eyd3OXAZgV(context, R.attr.motionDurationMedium2, 300);
        this.eyd3OXAZgV = C5654OooO0O0.eyd3OXAZgV(context, R.attr.motionDurationShort3, HIDE_DURATION_MIN_DEFAULT);
        this.DxDJysLV5r = C5654OooO0O0.eyd3OXAZgV(context, R.attr.motionDurationShort2, 100);
    }

    public final Wja3o2vx62 BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        if (this.backEvent == null) {
            Log.w(TAG, "Must call startBackProgress() before updateBackProgress()");
        }
        Wja3o2vx62 wja3o2vx622 = this.backEvent;
        this.backEvent = wja3o2vx62;
        return wja3o2vx622;
    }

    public final void DxDJysLV5r(Wja3o2vx62 wja3o2vx62) {
        this.backEvent = wja3o2vx62;
    }

    public final float HISPj7KHQ7(float f) {
        return this.progressInterpolator.getInterpolation(f);
    }

    public final Wja3o2vx62 Wja3o2vx62() {
        if (this.backEvent == null) {
            Log.w(TAG, "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        Wja3o2vx62 wja3o2vx62 = this.backEvent;
        this.backEvent = null;
        return wja3o2vx62;
    }

    public final Wja3o2vx62 eyd3OXAZgV() {
        Wja3o2vx62 wja3o2vx62 = this.backEvent;
        this.backEvent = null;
        return wja3o2vx62;
    }
}
