package oOOO0O0O.OooO;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import com.balysv.materialripple.MaterialRippleLayout;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;
import oOOO0O0O.o00o0000.BsUTWEAMAI;
import oOOO0O0O.o00o0000.C2678OooOoO;
import oOOO0O0O.o0OoOo.C5092OooO0oo;
import oOOO0O0O.o0OoOo.C5093OyIbF7L6XB;
import oOOO0O0O.o0OoOo.OooO0o;

public final class Wja3o2vx62 extends Property {
    public final /* synthetic */ int HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Wja3o2vx62(String str, int i, Class cls) {
        super(cls, str);
        this.HISPj7KHQ7 = i;
    }

    public final Object get(Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return Float.valueOf(eyd3OXAZgV.cWbN6pumKk((View) obj));
            case 1:
                int i = C0456R7N8DF4OVS.HISPj7KHQ7;
                return ((View) obj).getClipBounds();
            case 2:
                OooOO0 oooOO0 = (OooOO0) obj;
                return null;
            case 3:
                OooOO0 oooOO02 = (OooOO0) obj;
                return null;
            case 4:
                View view = (View) obj;
                return null;
            case 5:
                View view2 = (View) obj;
                return null;
            case 6:
                View view3 = (View) obj;
                return null;
            case 7:
                return Float.valueOf(((SwitchCompat) obj).o0000OO0);
            case 8:
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
                return null;
            case 9:
                BsUTWEAMAI bsUTWEAMAI2 = (BsUTWEAMAI) obj;
                return null;
            case 10:
                View view4 = (View) obj;
                return null;
            case 11:
                View view5 = (View) obj;
                return null;
            case 12:
                View view6 = (View) obj;
                return null;
            case 13:
                return Float.valueOf(C2678OooOoO.Wja3o2vx62((View) obj));
            case 14:
                return ((View) obj).getClipBounds();
            case 15:
                return Float.valueOf(((MaterialRippleLayout) obj).getRadius());
            case 16:
                return Integer.valueOf(((MaterialRippleLayout) obj).getRippleAlpha());
            case 17:
                return Float.valueOf(((C5093OyIbF7L6XB) obj).DxDJysLV5r());
            case 18:
                return Float.valueOf(OooO0o.OooO0O0((OooO0o) obj));
            default:
                return Float.valueOf(C5092OooO0oo.OooO0O0((C5092OooO0oo) obj));
        }
    }

    public final void set(Object obj, Object obj2) {
        switch (this.HISPj7KHQ7) {
            case 0:
                eyd3OXAZgV.HISPj7KHQ7((View) obj, ((Float) obj2).floatValue());
                return;
            case 1:
                int i = C0456R7N8DF4OVS.HISPj7KHQ7;
                ((View) obj).setClipBounds((Rect) obj2);
                return;
            case 2:
                ((OooOO0) obj).HISPj7KHQ7((PointF) obj2);
                return;
            case 3:
                ((OooOO0) obj).Wja3o2vx62((PointF) obj2);
                return;
            case 4:
                View view = (View) obj;
                PointF pointF = (PointF) obj2;
                eyd3OXAZgV.eyd3OXAZgV(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
                return;
            case 5:
                View view2 = (View) obj;
                PointF pointF2 = (PointF) obj2;
                eyd3OXAZgV.eyd3OXAZgV(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
                return;
            case 6:
                View view3 = (View) obj;
                PointF pointF3 = (PointF) obj2;
                int round = Math.round(pointF3.x);
                int round2 = Math.round(pointF3.y);
                eyd3OXAZgV.eyd3OXAZgV(view3, round, round2, view3.getWidth() + round, view3.getHeight() + round2);
                return;
            case 7:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                return;
            case 8:
                ((BsUTWEAMAI) obj).Wja3o2vx62((PointF) obj2);
                return;
            case 9:
                ((BsUTWEAMAI) obj).HISPj7KHQ7((PointF) obj2);
                return;
            case 10:
                View view4 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                C2678OooOoO.DxDJysLV5r(view4, view4.getLeft(), view4.getTop(), Math.round(pointF4.x), Math.round(pointF4.y));
                return;
            case 11:
                View view5 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                C2678OooOoO.DxDJysLV5r(view5, Math.round(pointF5.x), Math.round(pointF5.y), view5.getRight(), view5.getBottom());
                return;
            case 12:
                View view6 = (View) obj;
                PointF pointF6 = (PointF) obj2;
                int round3 = Math.round(pointF6.x);
                int round4 = Math.round(pointF6.y);
                C2678OooOoO.DxDJysLV5r(view6, round3, round4, view6.getWidth() + round3, view6.getHeight() + round4);
                return;
            case 13:
                C2678OooOoO.BsUTWEAMAI((View) obj, ((Float) obj2).floatValue());
                return;
            case 14:
                ((View) obj).setClipBounds((Rect) obj2);
                return;
            case 15:
                ((MaterialRippleLayout) obj).setRadius(((Float) obj2).floatValue());
                return;
            case 16:
                ((MaterialRippleLayout) obj).setRippleAlpha((Integer) obj2);
                return;
            case 17:
                ((C5093OyIbF7L6XB) obj).SJowARcXwM(((Float) obj2).floatValue());
                return;
            case 18:
                ((OooO0o) obj).OooO0Oo(((Float) obj2).floatValue());
                return;
            default:
                ((C5092OooO0oo) obj).OooO0Oo(((Float) obj2).floatValue());
                return;
        }
    }
}
