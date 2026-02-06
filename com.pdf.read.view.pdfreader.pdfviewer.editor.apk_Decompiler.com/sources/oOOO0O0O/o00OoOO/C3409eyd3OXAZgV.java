package oOOO0O0O.o00ooOO;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import com.applovin.impl.b0;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.z;
import oOOO0O0O.o0OOOoOo.C4095OooO0o0;
import oOOO0O0O.o0OOOoOo.C4099OooOOOo;
import oOOO0O0O.o0OOo00.OooO00o;

/* renamed from: oOOO0O0O.o00ooOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C3409eyd3OXAZgV implements Runnable {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ C3409eyd3OXAZgV(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.o0000OO0 = i2;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
        this.o0000OO = i;
        this.o0000Oo0 = obj3;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                int i = this.o0000OO;
                ((b0) this.o0000OOO).a((SensorEventListener) this.o0000OOo, (Sensor) this.o0000Oo0, i);
                return;
            case 1:
                OooO00o.OyIbF7L6XB((OooO00o) this.o0000OOO, (C4095OooO0o0) ((C4099OooOOOo) this.o0000OOo), this.o0000OO, (Runnable) this.o0000Oo0);
                return;
            default:
                z.a((z) this.o0000OOO, (AdapterErrorType) this.o0000OOo, this.o0000OO, (String) this.o0000Oo0);
                return;
        }
    }

    public /* synthetic */ C3409eyd3OXAZgV(b0 b0Var, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        this.o0000OO0 = 0;
        this.o0000OOO = b0Var;
        this.o0000OOo = sensorEventListener;
        this.o0000Oo0 = sensor;
        this.o0000OO = i;
    }
}
