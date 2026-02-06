package oOOO0O0O.o00o0o0o;

import android.os.Build;
import androidx.work.NetworkType;
import androidx.work.impl.model.WorkSpec;
import oOOO0O0O.o00o0o.C2873cWbN6pumKk;
import oOOO0O0O.o00o0o0O.C2882HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0o0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2887HISPj7KHQ7 extends C2889eyd3OXAZgV {
    public final /* synthetic */ int HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2887HISPj7KHQ7(C2873cWbN6pumKk cwbn6pumkk, int i) {
        super(cwbn6pumkk);
        this.HISPj7KHQ7 = i;
    }

    public final boolean HISPj7KHQ7(WorkSpec workSpec) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOOO0(workSpec, "workSpec");
                return workSpec.OooO00o.cWbN6pumKk();
            case 1:
                C8255OooO0o0.OooOOO0(workSpec, "workSpec");
                return workSpec.OooO00o.R7N8DF4OVS();
            case 2:
                C8255OooO0o0.OooOOO0(workSpec, "workSpec");
                return workSpec.OooO00o.DxDJysLV5r() == NetworkType.CONNECTED;
            case 3:
                C8255OooO0o0.OooOOO0(workSpec, "workSpec");
                NetworkType DxDJysLV5r = workSpec.OooO00o.DxDJysLV5r();
                return DxDJysLV5r == NetworkType.UNMETERED || (Build.VERSION.SDK_INT >= 30 && DxDJysLV5r == NetworkType.TEMPORARILY_UNMETERED);
            default:
                C8255OooO0o0.OooOOO0(workSpec, "workSpec");
                return workSpec.OooO00o.OyIbF7L6XB();
        }
    }

    public final boolean Wja3o2vx62(Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return !((Boolean) obj).booleanValue();
            case 1:
                return !((Boolean) obj).booleanValue();
            case 2:
                C2882HISPj7KHQ7 hISPj7KHQ7 = (C2882HISPj7KHQ7) obj;
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "value");
                return !hISPj7KHQ7.HISPj7KHQ7() || !hISPj7KHQ7.DxDJysLV5r();
            case 3:
                C2882HISPj7KHQ7 hISPj7KHQ72 = (C2882HISPj7KHQ7) obj;
                C8255OooO0o0.OooOOO0(hISPj7KHQ72, "value");
                return !hISPj7KHQ72.HISPj7KHQ7() || hISPj7KHQ72.Wja3o2vx62();
            default:
                return !((Boolean) obj).booleanValue();
        }
    }
}
