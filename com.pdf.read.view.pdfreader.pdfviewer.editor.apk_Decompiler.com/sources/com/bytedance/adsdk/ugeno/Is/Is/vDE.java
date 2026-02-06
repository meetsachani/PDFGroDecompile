package com.bytedance.adsdk.ugeno.Is.Is;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.bTR.Is;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public class vDE extends Is {
    private int EM;
    private int Eq;
    private int eV;
    private Paint rJU;

    public vDE(Eq eq, JSONObject jSONObject) {
        super(eq, jSONObject);
        Paint paint = new Paint();
        this.rJU = paint;
        paint.setAntiAlias(true);
    }

    private void Eq(Canvas canvas) {
        try {
            if (this.vDE.OD() > 0.0f) {
                this.rJU.setColor(this.Eq);
                this.rJU.setAlpha((int) ((1.0f - this.vDE.OD()) * 255.0f));
                ((ViewGroup) this.vDE.PLq().getParent()).setClipChildren(true);
                int i = this.EM;
                int i2 = this.eV;
                canvas.drawCircle((float) i, (float) i2, ((float) (Math.min(i, i2) * 2)) * this.vDE.OD(), this.rJU);
            }
        } catch (Throwable th) {
            Log.d("BaseEffectWrapper", "ripple animation error " + th.getMessage());
        }
    }

    public void Is(Canvas canvas) {
        Eq(canvas);
    }

    public void vDE() {
        this.Eq = Is.Is(this.Is.optString(TtmlNode.ATTR_TTS_BACKGROUND_COLOR), -1);
    }

    public void Is(int i, int i2) {
        this.EM = i / 2;
        this.eV = i2 / 2;
    }

    public void vDE(Canvas canvas) {
        Eq(canvas);
    }

    public List<PropertyValuesHolder> Eq() {
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat(EM(), new float[]{0.0f, 1.0f});
        ArrayList arrayList = new ArrayList();
        arrayList.add(ofFloat);
        return arrayList;
    }
}
