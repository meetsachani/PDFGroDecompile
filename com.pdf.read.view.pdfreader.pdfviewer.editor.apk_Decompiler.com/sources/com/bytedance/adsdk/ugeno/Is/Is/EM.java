package com.bytedance.adsdk.ugeno.Is.Is;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.bTR.Da;
import com.bytedance.adsdk.ugeno.bTR.Is;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public class EM extends Is {
    private static final float Bm;
    private static final float YWK;
    private static final float sWS;
    private static final float uQ;
    private int Da;
    private Paint EM;
    private int Eq;
    private float ID;
    private int PLq;
    private float VH;
    private int bTR;
    private boolean eAq = true;
    private Path eV;
    private int nO;
    private Is.C0037Is rJU;
    private Path vZ;

    static {
        float radians = (float) Math.toRadians(30.0d);
        Bm = radians;
        sWS = (float) Math.tan((double) radians);
        YWK = (float) Math.cos((double) radians);
        uQ = (float) Math.sin((double) radians);
    }

    public EM(Eq eq, JSONObject jSONObject) {
        super(eq, jSONObject);
        Paint paint = new Paint();
        this.EM = paint;
        paint.setAntiAlias(true);
        this.eV = new Path();
        this.VH = this.vDE.iEF();
        this.vZ = new Path();
    }

    private void Eq(Canvas canvas) {
        LinearGradient linearGradient;
        try {
            if (this.vDE.UYW() > 0.0f) {
                int i = this.nO;
                float f = sWS;
                float UYW = ((((float) i) * f) + ((float) i)) * this.vDE.UYW();
                this.vZ.reset();
                this.vZ.moveTo(UYW, 0.0f);
                int i2 = this.PLq;
                float f2 = UYW - (((float) i2) * f);
                this.vZ.lineTo(f2, (float) i2);
                this.vZ.lineTo(f2 + ((float) this.Eq), (float) this.PLq);
                this.vZ.lineTo(((float) this.Eq) + UYW, 0.0f);
                this.vZ.close();
                float f3 = this.ID;
                float f4 = YWK * f3;
                float f5 = f3 * uQ;
                if (!this.eAq || this.rJU == null) {
                    float f6 = UYW + f4;
                    int i3 = this.Da;
                    linearGradient = new LinearGradient(UYW, 0.0f, f6, f5, new int[]{i3, this.bTR, i3}, (float[]) null, Shader.TileMode.CLAMP);
                } else {
                    linearGradient = new LinearGradient(UYW, 0.0f, UYW + f4, f5, this.rJU.vDE, (float[]) null, Shader.TileMode.CLAMP);
                }
                this.EM.setShader(linearGradient);
                Path path = this.eV;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                canvas.drawPath(this.vZ, this.EM);
            }
        } catch (Throwable unused) {
        }
    }

    public void Is(Canvas canvas) {
        Eq(canvas);
    }

    public void vDE() {
        this.Eq = (int) Da.Is(this.vDE.PLq().getContext(), (float) this.Is.optInt("shineWidth", 30));
        String str = "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))";
        String optString = this.Is.optString(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, str);
        if (!TextUtils.isEmpty(optString)) {
            str = optString;
        }
        if (str.startsWith("linear")) {
            this.rJU = Is.vDE(str);
        } else {
            int Is = Is.Is(str);
            this.bTR = Is;
            this.Da = Is.Is(Is, 32);
            this.eAq = false;
        }
        this.ID = YWK * ((float) this.Eq);
    }

    public void Is(int i, int i2) {
        this.nO = i;
        this.PLq = i2;
        try {
            RectF rectF = new RectF(0.0f, 0.0f, (float) i, (float) i2);
            Path path = this.eV;
            float f = this.VH;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        } catch (Throwable unused) {
        }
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
