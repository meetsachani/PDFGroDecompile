package oOOO0O0O.o00o0o0o;

import androidx.work.NetworkType;
import androidx.work.impl.model.WorkSpec;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0o0O.C2882HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0o0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C2885BsUTWEAMAI extends C2889eyd3OXAZgV {
    private static final String TAG;

    static {
        String OyIbF7L6XB = C2830OooO0oo.OyIbF7L6XB("NetworkNotRoamingCtrlr");
        C8255OooO0o0.OooOO0o(OyIbF7L6XB, "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
        TAG = OyIbF7L6XB;
    }

    public final boolean HISPj7KHQ7(WorkSpec workSpec) {
        C8255OooO0o0.OooOOO0(workSpec, "workSpec");
        return workSpec.OooO00o.DxDJysLV5r() == NetworkType.NOT_ROAMING;
    }

    public final boolean Wja3o2vx62(Object obj) {
        C2882HISPj7KHQ7 hISPj7KHQ7 = (C2882HISPj7KHQ7) obj;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "value");
        return !hISPj7KHQ7.HISPj7KHQ7() || !hISPj7KHQ7.eyd3OXAZgV();
    }
}
