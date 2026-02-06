package androidx.compose.runtime.saveable;

import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o000000.C1068OooO0o0;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.o000OOo.C1442R7N8DF4OVS;
import oOOO0O0O.o000OOo.C1443Wja3o2vx62;
import oOOO0O0O.o000OOo.C1444eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3055OoooooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class eyd3OXAZgV implements C1442R7N8DF4OVS, C3055OoooooO {
    private C1443Wja3o2vx62 entry;
    private Object[] inputs;
    private String key;
    private C1444eyd3OXAZgV registry;
    /* access modifiers changed from: private */
    public C1439BsUTWEAMAI saver;
    /* access modifiers changed from: private */
    public Object value;
    private final Function0<Object> valueProvider = new SaveableHolder$valueProvider$1(this);

    public eyd3OXAZgV(C1439BsUTWEAMAI bsUTWEAMAI, C1444eyd3OXAZgV eyd3oxazgv, String str, Object obj, Object[] objArr) {
        this.saver = bsUTWEAMAI;
        this.registry = eyd3oxazgv;
        this.key = str;
        this.value = obj;
        this.inputs = objArr;
    }

    public final void DxDJysLV5r() {
        C1443Wja3o2vx62 wja3o2vx62 = this.entry;
        if (wja3o2vx62 != null) {
            ((R7N8DF4OVS) wja3o2vx62).OooO0Oo();
        }
    }

    public final void HISPj7KHQ7() {
        SJowARcXwM();
    }

    public final void OyIbF7L6XB(C1439BsUTWEAMAI bsUTWEAMAI, C1444eyd3OXAZgV eyd3oxazgv, String str, Object obj, Object[] objArr) {
        boolean z;
        boolean z2 = true;
        if (this.registry != eyd3oxazgv) {
            this.registry = eyd3oxazgv;
            z = true;
        } else {
            z = false;
        }
        if (!C8255OooO0o0.OooO0o(this.key, str)) {
            this.key = str;
        } else {
            z2 = z;
        }
        this.saver = bsUTWEAMAI;
        this.value = obj;
        this.inputs = objArr;
        C1443Wja3o2vx62 wja3o2vx62 = this.entry;
        if (wja3o2vx62 != null && z2) {
            ((R7N8DF4OVS) wja3o2vx62).OooO0Oo();
            this.entry = null;
            SJowARcXwM();
        }
    }

    public final boolean R7N8DF4OVS(Object obj) {
        C1444eyd3OXAZgV eyd3oxazgv = this.registry;
        return eyd3oxazgv == null || eyd3oxazgv.Wja3o2vx62(obj);
    }

    public final void SJowARcXwM() {
        String str;
        C1444eyd3OXAZgV eyd3oxazgv = this.registry;
        if (this.entry != null) {
            throw new IllegalArgumentException(("entry(" + this.entry + ") is not null").toString());
        } else if (eyd3oxazgv != null) {
            Object invoke = this.valueProvider.invoke();
            if (invoke == null || eyd3oxazgv.Wja3o2vx62(invoke)) {
                this.entry = eyd3oxazgv.HISPj7KHQ7(this.key, this.valueProvider);
                return;
            }
            if (invoke instanceof C1068OooO0o0) {
                C1068OooO0o0 oooO0o0 = (C1068OooO0o0) invoke;
                if (oooO0o0.SJowARcXwM() == C3031Oooo00o.o0000OOO || oooO0o0.SJowARcXwM() == C3031Oooo00o.o0000Oo || oooO0o0.SJowARcXwM() == C3031Oooo00o.o0000OOo) {
                    str = "MutableState containing " + oooO0o0.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    str = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                str = Wja3o2vx62.HISPj7KHQ7(invoke);
            }
            throw new IllegalArgumentException(str);
        }
    }

    public final void Wja3o2vx62() {
        C1443Wja3o2vx62 wja3o2vx62 = this.entry;
        if (wja3o2vx62 != null) {
            ((R7N8DF4OVS) wja3o2vx62).OooO0Oo();
        }
    }

    public final Object cWbN6pumKk(Object[] objArr) {
        if (Arrays.equals(objArr, this.inputs)) {
            return this.value;
        }
        return null;
    }
}
