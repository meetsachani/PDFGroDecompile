package oOOO0O0O.OooO;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;

public final class OooO0o extends Property {
    private Rect a = new Rect();

    public OooO0o() {
        super(PointF.class, "boundsOrigin");
    }

    public final Object get(Object obj) {
        ((Drawable) obj).copyBounds(this.a);
        Rect rect = this.a;
        return new PointF((float) rect.left, (float) rect.top);
    }

    public final void set(Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj;
        PointF pointF = (PointF) obj2;
        drawable.copyBounds(this.a);
        this.a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
        drawable.setBounds(this.a);
    }
}
