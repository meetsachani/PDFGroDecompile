package com.bytedance.adsdk.ugeno.Is.Is;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public class eV extends Is {
    private boolean Da = true;
    private float EM;
    private float Eq;
    private Path PLq;
    private boolean VH = true;
    private String bTR;
    private Path eAq;
    private Paint eV;
    private Path nO;
    private float rJU;
    private PorterDuffXfermode vZ;

    public eV(Eq eq, JSONObject jSONObject) {
        super(eq, jSONObject);
        Paint paint = new Paint();
        this.eV = paint;
        paint.setAntiAlias(true);
        this.vDE.PLq().setLayerType(2, (Paint) null);
        this.vZ = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.nO = new Path();
        this.PLq = new Path();
        this.eAq = new Path();
        this.eV.setXfermode(this.vZ);
    }

    private void Eq(Canvas canvas) {
        if (this.vDE.sO() > 0.0f) {
            int sO = (int) (this.vDE.sO() * this.Eq);
            int sO2 = (int) (this.vDE.sO() * this.EM);
            this.eV.setXfermode(this.vZ);
            String str = this.bTR;
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -1383228885:
                    if (str.equals("bottom")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1364013995:
                    if (str.equals(TtmlNode.CENTER)) {
                        c = 1;
                        break;
                    }
                    break;
                case 115029:
                    if (str.equals(ViewHierarchyConstants.DIMENSION_TOP_KEY)) {
                        c = 2;
                        break;
                    }
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        c = 3;
                        break;
                    }
                    break;
                case 108511772:
                    if (str.equals(TtmlNode.RIGHT)) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    canvas.drawRect(0.0f, (float) sO2, this.Eq, this.EM, this.eV);
                    return;
                case 1:
                    this.nO.reset();
                    this.PLq.reset();
                    this.eAq.reset();
                    Path.Direction direction = Path.Direction.CW;
                    this.nO.addCircle(this.Eq / 2.0f, this.EM / 2.0f, (float) sO, direction);
                    Path path = this.PLq;
                    float f = this.Eq;
                    path.addRect(f / 2.0f, 0.0f, f, this.EM, direction);
                    Path path2 = this.PLq;
                    Path path3 = this.nO;
                    Path.Op op = Path.Op.DIFFERENCE;
                    path2.op(path3, op);
                    this.eAq.addRect(0.0f, 0.0f, this.Eq / 2.0f, this.EM, direction);
                    this.eAq.op(this.nO, op);
                    canvas.drawPath(this.PLq, this.eV);
                    canvas.drawPath(this.eAq, this.eV);
                    return;
                case 2:
                    canvas.drawRect(0.0f, 0.0f, this.Eq, this.EM - ((float) sO2), this.eV);
                    return;
                case 3:
                    canvas.drawRect(0.0f, 0.0f, this.Eq - ((float) sO), this.EM, this.eV);
                    return;
                case 4:
                    canvas.drawRect((float) sO, 0.0f, this.Eq, this.EM, this.eV);
                    return;
                default:
                    return;
            }
        } else {
            this.eV.setXfermode(this.vZ);
            canvas.drawRect(0.0f, 0.0f, this.Eq, this.EM, this.eV);
        }
    }

    public void Is(Canvas canvas) {
        Eq(canvas);
    }

    public void vDE() {
        this.rJU = (float) this.Is.optDouble("start", 0.0d);
        this.bTR = this.Is.optString("direction", TtmlNode.CENTER);
    }

    public void Is(int i, int i2) {
        if (i > 0 && this.Da) {
            this.Eq = (float) i;
            this.Da = false;
        }
        if (i2 > 0 && this.VH) {
            this.EM = (float) i2;
            this.VH = false;
        }
    }

    public void vDE(Canvas canvas) {
        Eq(canvas);
    }

    public List<PropertyValuesHolder> Eq() {
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat(EM(), new float[]{this.rJU, 1.0f});
        ArrayList arrayList = new ArrayList();
        arrayList.add(ofFloat);
        return arrayList;
    }
}
