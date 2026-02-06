package oOOO0O0O.o0O0oo0o;

import java.util.ArrayList;
import java.util.List;

/* renamed from: oOOO0O0O.o0O0oo0o.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3949R7N8DF4OVS {
    private final List<C3946BsUTWEAMAI> transcoders = new ArrayList();

    public final synchronized C3947DxDJysLV5r HISPj7KHQ7(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C3951cWbN6pumKk.HISPj7KHQ7();
        }
        for (C3946BsUTWEAMAI next : this.transcoders) {
            if (next.HISPj7KHQ7.isAssignableFrom(cls) && cls2.isAssignableFrom(next.Wja3o2vx62)) {
                return next.eyd3OXAZgV;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public final synchronized ArrayList Wja3o2vx62(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (C3946BsUTWEAMAI next : this.transcoders) {
            if (next.HISPj7KHQ7.isAssignableFrom(cls) && cls2.isAssignableFrom(next.Wja3o2vx62) && !arrayList.contains(next.Wja3o2vx62)) {
                arrayList.add(next.Wja3o2vx62);
            }
        }
        return arrayList;
    }

    public final synchronized void eyd3OXAZgV(Class cls, Class cls2, C3947DxDJysLV5r dxDJysLV5r) {
        this.transcoders.add(new C3946BsUTWEAMAI(cls, cls2, dxDJysLV5r));
    }
}
