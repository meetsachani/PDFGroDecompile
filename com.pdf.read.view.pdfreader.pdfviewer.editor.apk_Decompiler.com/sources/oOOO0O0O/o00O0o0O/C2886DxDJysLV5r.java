package oOOO0O0O.o00o0o0o;

import androidx.work.NetworkType;
import androidx.work.impl.model.WorkSpec;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0o0O.C2882HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0o0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2886DxDJysLV5r extends C2889eyd3OXAZgV {
    private static final String TAG;

    static {
        String OyIbF7L6XB = C2830OooO0oo.OyIbF7L6XB("NetworkMeteredCtrlr");
        C8255OooO0o0.OooOO0o(OyIbF7L6XB, "tagWithPrefix(\"NetworkMeteredCtrlr\")");
        TAG = OyIbF7L6XB;
    }

    public final boolean HISPj7KHQ7(WorkSpec workSpec) {
        C8255OooO0o0.OooOOO0(workSpec, "workSpec");
        return workSpec.OooO00o.DxDJysLV5r() == NetworkType.METERED;
    }

    public final boolean Wja3o2vx62(Object obj) {
        C2882HISPj7KHQ7 hISPj7KHQ7 = (C2882HISPj7KHQ7) obj;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "value");
        return !hISPj7KHQ7.HISPj7KHQ7() || !hISPj7KHQ7.Wja3o2vx62();
    }
}
