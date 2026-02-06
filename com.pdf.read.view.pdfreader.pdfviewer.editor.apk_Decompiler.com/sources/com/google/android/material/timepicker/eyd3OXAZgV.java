package com.google.android.material.timepicker;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000o000.BsUTWEAMAI;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.oOOO0OO.C9206OooO00o;

public final class eyd3OXAZgV extends C1565Wja3o2vx62 {
    public final /* synthetic */ ClockFaceView HISPj7KHQ7;

    public eyd3OXAZgV(ClockFaceView clockFaceView) {
        this.HISPj7KHQ7 = clockFaceView;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, R7N8DF4OVS r7n8df4ovs) {
        super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
        int intValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (intValue > 0) {
            r7n8df4ovs.Ooooooo((View) this.HISPj7KHQ7.textViewPool.get(intValue - 1));
        }
        r7n8df4ovs.OooOooO(C9206OooO00o.HISPj7KHQ7(0, 1, intValue, 1, false, view.isSelected()));
        r7n8df4ovs.OooOoo0(true);
        r7n8df4ovs.Wja3o2vx62(BsUTWEAMAI.BsUTWEAMAI);
    }

    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        ClockFaceView clockFaceView = this.HISPj7KHQ7;
        view.getHitRect(clockFaceView.textViewRect);
        float centerY = (float) clockFaceView.textViewRect.centerY();
        long j = uptimeMillis;
        float centerX = (float) clockFaceView.textViewRect.centerX();
        float f = centerY;
        clockFaceView.clockHandView.onTouchEvent(MotionEvent.obtain(uptimeMillis, j, 0, centerX, f, 0));
        clockFaceView.clockHandView.onTouchEvent(MotionEvent.obtain(uptimeMillis, j, 1, centerX, f, 0));
        return true;
    }
}
