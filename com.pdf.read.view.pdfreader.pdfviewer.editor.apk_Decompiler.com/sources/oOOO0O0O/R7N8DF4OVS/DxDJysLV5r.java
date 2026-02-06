package oOOO0O0O.R7N8DF4OVS;

import android.archv1.lifecycle.c$a;
import android.archv1.lifecycle.c$b;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import oOOO0O0O.BsUTWEAMAI.HISPj7KHQ7;

public final class DxDJysLV5r {
    private HISPj7KHQ7 a = new HISPj7KHQ7();

    /* renamed from: b  reason: collision with root package name */
    private c$b f3633b;
    private final WeakReference<Wja3o2vx62> c;
    private int d = 0;
    private boolean e = false;
    private boolean f = false;
    private ArrayList<c$b> g = new ArrayList<>();

    public DxDJysLV5r(Wja3o2vx62 wja3o2vx62) {
        this.c = new WeakReference<>(wja3o2vx62);
        this.f3633b = c$b.INITIALIZED;
    }

    public final c$b HISPj7KHQ7() {
        return this.f3633b;
    }

    public final void Wja3o2vx62(c$a c_a) {
        c$b c_b;
        switch (eyd3OXAZgV.HISPj7KHQ7[c_a.ordinal()]) {
            case 1:
            case 2:
                c_b = c$b.CREATED;
                break;
            case 3:
            case 4:
                c_b = c$b.STARTED;
                break;
            case 5:
                c_b = c$b.RESUMED;
                break;
            case 6:
                c_b = c$b.DESTROYED;
                break;
            default:
                throw new IllegalArgumentException("Unexpected event value " + c_a);
        }
        eyd3OXAZgV(c_b);
    }

    public final void eyd3OXAZgV(c$b c_b) {
        if (this.f3633b != c_b) {
            this.f3633b = c_b;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            if (this.c.get() == null) {
                Log.w("LifecycleRegistry", "LifecycleOwner is garbage collected, you shouldn't try dispatch new events from it.");
            } else if (this.a.HISPj7KHQ7() == 0) {
                this.f = false;
            } else {
                this.a.getClass();
                throw null;
            }
            this.e = false;
        }
    }
}
