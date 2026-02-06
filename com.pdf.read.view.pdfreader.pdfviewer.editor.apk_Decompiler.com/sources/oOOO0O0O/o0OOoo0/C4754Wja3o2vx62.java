package oOOO0O0O.o0OooO0;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: oOOO0O0O.o0OooO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4754Wja3o2vx62 extends C4751DxDJysLV5r implements SurfaceHolder.Callback, C4755cWbN6pumKk {
    private static final ArrayList<C4750BsUTWEAMAI> Eq = new ArrayList<>();
    private C4753R7N8DF4OVS EM;
    private WeakReference<C4756eyd3OXAZgV> Is;
    private C4750BsUTWEAMAI vDE;

    public C4754Wja3o2vx62(Context context) {
        super(context);
        C4750BsUTWEAMAI bsUTWEAMAI = new C4750BsUTWEAMAI(this);
        this.vDE = bsUTWEAMAI;
        Eq.add(bsUTWEAMAI);
    }

    public final void HISPj7KHQ7(C4756eyd3OXAZgV eyd3oxazgv) {
        this.Is = new WeakReference<>(eyd3oxazgv);
        SurfaceHolder holder = getHolder();
        holder.setFormat(-3);
        Iterator<C4750BsUTWEAMAI> it2 = Eq.iterator();
        while (it2.hasNext()) {
            C4750BsUTWEAMAI next = it2.next();
            if (next != null && next.HISPj7KHQ7() == null) {
                holder.removeCallback(next);
                it2.remove();
            }
        }
        holder.addCallback(this.vDE);
    }

    public final void Is(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }

    public View getView() {
        return this;
    }

    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setWindowVisibilityChangedListener(C4753R7N8DF4OVS r7n8df4ovs) {
    }

    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        WeakReference<C4756eyd3OXAZgV> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get().Is(surfaceHolder, i, i2, i3);
        }
    }

    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        WeakReference<C4756eyd3OXAZgV> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get().Is(surfaceHolder);
        }
    }

    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        WeakReference<C4756eyd3OXAZgV> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get().vDE(surfaceHolder);
        }
    }
}
