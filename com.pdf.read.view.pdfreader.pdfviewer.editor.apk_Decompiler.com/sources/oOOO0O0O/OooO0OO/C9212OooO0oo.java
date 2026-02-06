package oOOO0O0O.oOOO0OO;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: oOOO0O0O.oOOO0OO.OooO0oo  reason: case insensitive filesystem */
public final class C9212OooO0oo {
    public Class BsUTWEAMAI;
    public final StringBuilder DxDJysLV5r = new StringBuilder(128);
    public final ArrayList HISPj7KHQ7 = new ArrayList();
    public boolean R7N8DF4OVS;
    public final HashMap Wja3o2vx62 = new HashMap();
    public final HashMap eyd3OXAZgV = new HashMap();

    public final boolean HISPj7KHQ7(Class cls, Method method) {
        StringBuilder sb = this.DxDJysLV5r;
        sb.setLength(0);
        sb.append(method.getName());
        sb.append('>');
        sb.append(cls.getName());
        String sb2 = sb.toString();
        Class<?> declaringClass = method.getDeclaringClass();
        HashMap hashMap = this.eyd3OXAZgV;
        Class cls2 = (Class) hashMap.put(sb2, declaringClass);
        if (cls2 == null || cls2.isAssignableFrom(declaringClass)) {
            return true;
        }
        hashMap.put(sb2, cls2);
        return false;
    }

    public final void Wja3o2vx62() {
        if (this.R7N8DF4OVS) {
            this.BsUTWEAMAI = null;
            return;
        }
        Class superclass = this.BsUTWEAMAI.getSuperclass();
        this.BsUTWEAMAI = superclass;
        String name = superclass.getName();
        if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
            this.BsUTWEAMAI = null;
        }
    }
}
