package com.bytedance.sdk.openadsdk.Eq;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class Is extends Da {
    private int EM;
    private boolean Eq;
    private Paint Is;
    private float vDE;

    public Is(Context context) {
        super(context);
        Is();
    }

    private void Is() {
        this.vDE = Ayh.Is(getContext(), 8.0f);
        this.Is = new Paint();
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Is(getText().toString(), getWidth());
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.EM = getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, this.EM);
        } else {
            layoutParams.height = this.EM;
        }
        setLayoutParams(layoutParams);
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        int i = this.EM;
        if (i != 0 && layoutParams != null) {
            layoutParams.height = i;
        }
    }

    public void setMinTextSize(float f) {
        if (f > 0.0f) {
            this.vDE = f;
        }
    }

    private void Is(String str, int i) {
        if (!this.Eq && i > 0) {
            float textSize = getTextSize();
            this.Is.set(getPaint());
            int paddingLeft = (i - getPaddingLeft()) - getPaddingRight();
            float Is2 = Is(textSize, str);
            while (Is2 > ((float) paddingLeft)) {
                textSize -= 1.0f;
                this.Is.setTextSize(textSize);
                if (textSize <= this.vDE) {
                    break;
                }
                Is2 = Is(textSize, str);
            }
            setTextSize(0, textSize);
            this.Eq = true;
        }
    }

    private float Is(float f, String str) {
        this.Is.setTextSize(f);
        return this.Is.measureText(str);
    }
}
