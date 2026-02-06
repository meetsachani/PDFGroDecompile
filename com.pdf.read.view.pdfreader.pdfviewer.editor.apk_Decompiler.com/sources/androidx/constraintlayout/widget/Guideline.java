package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import oOOO0O0O.o000O.R7N8DF4OVS;

public class Guideline extends View {
    private boolean mFilterRedundantCalls = true;

    public Guideline(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public final void draw(Canvas canvas) {
    }

    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.mFilterRedundantCalls = z;
    }

    public void setGuidelineBegin(int i) {
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) getLayoutParams();
        if (!this.mFilterRedundantCalls || r7n8df4ovs.HISPj7KHQ7 != i) {
            r7n8df4ovs.HISPj7KHQ7 = i;
            setLayoutParams(r7n8df4ovs);
        }
    }

    public void setGuidelineEnd(int i) {
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) getLayoutParams();
        if (!this.mFilterRedundantCalls || r7n8df4ovs.Wja3o2vx62 != i) {
            r7n8df4ovs.Wja3o2vx62 = i;
            setLayoutParams(r7n8df4ovs);
        }
    }

    public void setGuidelinePercent(float f) {
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) getLayoutParams();
        if (!this.mFilterRedundantCalls || r7n8df4ovs.eyd3OXAZgV != f) {
            r7n8df4ovs.eyd3OXAZgV = f;
            setLayoutParams(r7n8df4ovs);
        }
    }

    public void setVisibility(int i) {
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
