package oOOO0O0O.oOOO0OO;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: oOOO0O0O.oOOO0OO.OooO0oO  reason: case insensitive filesystem */
public final class C9211OooO0oO {
    public final boolean BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final Method HISPj7KHQ7;
    public String R7N8DF4OVS;
    public final ThreadMode Wja3o2vx62;
    public final Class eyd3OXAZgV;

    public C9211OooO0oO(Method method, Class cls, ThreadMode threadMode, int i, boolean z) {
        this.HISPj7KHQ7 = method;
        this.Wja3o2vx62 = threadMode;
        this.eyd3OXAZgV = cls;
        this.DxDJysLV5r = i;
        this.BsUTWEAMAI = z;
    }

    public final synchronized void HISPj7KHQ7() {
        if (this.R7N8DF4OVS == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.HISPj7KHQ7.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.HISPj7KHQ7.getName());
            sb.append('(');
            sb.append(this.eyd3OXAZgV.getName());
            this.R7N8DF4OVS = sb.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9211OooO0oO)) {
            return false;
        }
        HISPj7KHQ7();
        C9211OooO0oO oooO0oO = (C9211OooO0oO) obj;
        oooO0oO.HISPj7KHQ7();
        return this.R7N8DF4OVS.equals(oooO0oO.R7N8DF4OVS);
    }

    public final int hashCode() {
        return this.HISPj7KHQ7.hashCode();
    }
}
