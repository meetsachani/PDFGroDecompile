package oOOO0O0O.o000Oooo;

import android.os.Build;
import android.view.View;

/* renamed from: oOOO0O0O.o000Oooo.Oooo0oO  reason: case insensitive filesystem */
public abstract class C1541Oooo0oO {
    private final int mContentChangeType;
    private final int mFrameworkMinimumSdk;
    private final int mTagKey;
    private final Class<Object> mType;

    public C1541Oooo0oO(int i, Class cls, int i2, int i3) {
        this.mTagKey = i;
        this.mType = cls;
        this.mContentChangeType = i2;
        this.mFrameworkMinimumSdk = i3;
    }

    public abstract boolean BsUTWEAMAI(Object obj, Object obj2);

    public final void DxDJysLV5r(View view, Object obj) {
        if (Build.VERSION.SDK_INT >= this.mFrameworkMinimumSdk) {
            Wja3o2vx62(view, obj);
        } else if (BsUTWEAMAI(eyd3OXAZgV(view), obj)) {
            View.AccessibilityDelegate DxDJysLV5r = C1550OoooOo0.DxDJysLV5r(view);
            C1565Wja3o2vx62 wja3o2vx62 = DxDJysLV5r == null ? null : DxDJysLV5r instanceof C1509HISPj7KHQ7 ? ((C1509HISPj7KHQ7) DxDJysLV5r).HISPj7KHQ7 : new C1565Wja3o2vx62(DxDJysLV5r);
            if (wja3o2vx62 == null) {
                wja3o2vx62 = new C1565Wja3o2vx62();
            }
            C1550OoooOo0.OooO0o0(view, wja3o2vx62);
            view.setTag(this.mTagKey, obj);
            C1550OoooOo0.SJowARcXwM(this.mContentChangeType, view);
        }
    }

    public abstract Object HISPj7KHQ7(View view);

    public abstract void Wja3o2vx62(View view, Object obj);

    public final Object eyd3OXAZgV(View view) {
        if (Build.VERSION.SDK_INT >= this.mFrameworkMinimumSdk) {
            return HISPj7KHQ7(view);
        }
        Object tag = view.getTag(this.mTagKey);
        if (this.mType.isInstance(tag)) {
            return tag;
        }
        return null;
    }
}
