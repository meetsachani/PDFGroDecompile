package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import androidx.core.os.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.OoooO0O.C0758HISPj7KHQ7;
import oOOO0O0O.o00Oo.C2348BsUTWEAMAI;
import oOOO0O0O.o00Oo.C2350HISPj7KHQ7;
import oOOO0O0O.o00Oo.C2351Wja3o2vx62;
import oOOO0O0O.o00Oo.R7N8DF4OVS;
import oOOO0O0O.o00Oo.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class MeasurementManagerImplCommon extends C2351Wja3o2vx62 {
    private final MeasurementManager mMeasurementManager;

    public MeasurementManagerImplCommon(MeasurementManager measurementManager) {
        C8255OooO0o0.OooOOO0(measurementManager, "mMeasurementManager");
        this.mMeasurementManager = measurementManager;
    }

    public static Object OooO00o(MeasurementManagerImplCommon measurementManagerImplCommon, Uri uri, InputEvent inputEvent, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        measurementManagerImplCommon.mMeasurementManager.registerSource(uri, inputEvent, new C0758HISPj7KHQ7(2), HISPj7KHQ7.HISPj7KHQ7(oooO0O0));
        Object OooO = oooO0O0.OooO();
        return OooO == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO : Unit.INSTANCE;
    }

    public static Object OooO0O0(MeasurementManagerImplCommon measurementManagerImplCommon, C2348BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        Object OooOo0O = C6887OooO0oo.OooOo0O(new MeasurementManagerImplCommon$registerSource$4(bsUTWEAMAI, measurementManagerImplCommon, (C9872eyd3OXAZgV<? super MeasurementManagerImplCommon$registerSource$4>) null), eyd3oxazgv);
        return OooOo0O == CoroutineSingletons.COROUTINE_SUSPENDED ? OooOo0O : Unit.INSTANCE;
    }

    public static Object OooO0OO(MeasurementManagerImplCommon measurementManagerImplCommon, Uri uri, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        measurementManagerImplCommon.mMeasurementManager.registerTrigger(uri, new C0758HISPj7KHQ7(2), HISPj7KHQ7.HISPj7KHQ7(oooO0O0));
        Object OooO = oooO0O0.OooO();
        return OooO == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO : Unit.INSTANCE;
    }

    public static Object OooO0Oo(MeasurementManagerImplCommon measurementManagerImplCommon, R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv)).OooOO0();
        MeasurementManager measurementManager = measurementManagerImplCommon.mMeasurementManager;
        throw null;
    }

    public static Object OooO0o0(MeasurementManagerImplCommon measurementManagerImplCommon, cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv)).OooOO0();
        MeasurementManager measurementManager = measurementManagerImplCommon.mMeasurementManager;
        throw null;
    }

    public static Object OyIbF7L6XB(MeasurementManagerImplCommon measurementManagerImplCommon, C9872eyd3OXAZgV<? super Integer> eyd3oxazgv) {
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        measurementManagerImplCommon.mMeasurementManager.getMeasurementApiStatus(new C0758HISPj7KHQ7(2), HISPj7KHQ7.HISPj7KHQ7(oooO0O0));
        Object OooO = oooO0O0.OooO();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return OooO;
    }

    public static Object SJowARcXwM(MeasurementManagerImplCommon measurementManagerImplCommon, C2350HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv)).OooOO0();
        MeasurementManager measurementManager = measurementManagerImplCommon.mMeasurementManager;
        throw null;
    }

    public Object BsUTWEAMAI(Uri uri, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return OooO0OO(this, uri, eyd3oxazgv);
    }

    public Object DxDJysLV5r(C2348BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return OooO0O0(this, bsUTWEAMAI, eyd3oxazgv);
    }

    public Object HISPj7KHQ7(C2350HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return SJowARcXwM(this, hISPj7KHQ7, eyd3oxazgv);
    }

    public Object R7N8DF4OVS(R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return OooO0Oo(this, r7n8df4ovs, eyd3oxazgv);
    }

    public Object Wja3o2vx62(C9872eyd3OXAZgV<? super Integer> eyd3oxazgv) {
        return OyIbF7L6XB(this, eyd3oxazgv);
    }

    public Object cWbN6pumKk(cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return OooO0o0(this, cwbn6pumkk, eyd3oxazgv);
    }

    public Object eyd3OXAZgV(Uri uri, InputEvent inputEvent, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return OooO00o(this, uri, inputEvent, eyd3oxazgv);
    }
}
