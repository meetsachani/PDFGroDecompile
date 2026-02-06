package oOOO0O0O.oOooo0o;

import androidx.navigation.OooO00o;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oOooo0o.OooOoO  reason: case insensitive filesystem */
public final class C3509OooOoO {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final Map<Class<?>, String> annotationNames = new LinkedHashMap();
    private final Map<String, OooO00o> _navigators = new LinkedHashMap();

    public final Map DxDJysLV5r() {
        return HISPj7KHQ7.OooO0Oo(this._navigators);
    }

    public final void Wja3o2vx62(OooO00o oooO00o) {
        String o00oO0o = C6676OooO0o.o00oO0o(oooO00o.getClass());
        if (o00oO0o.length() > 0) {
            OooO00o oooO00o2 = this._navigators.get(o00oO0o);
            if (!C8255OooO0o0.OooO0o(oooO00o2, oooO00o)) {
                boolean z = false;
                if (oooO00o2 != null && oooO00o2.eyd3OXAZgV()) {
                    z = true;
                }
                if (!(!z)) {
                    throw new IllegalStateException(("Navigator " + oooO00o + " is replacing an already attached " + oooO00o2).toString());
                } else if (!oooO00o.eyd3OXAZgV()) {
                    OooO00o put = this._navigators.put(o00oO0o, oooO00o);
                } else {
                    throw new IllegalStateException(("Navigator " + oooO00o + " is already attached to another NavController").toString());
                }
            }
        } else {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
    }

    public final OooO00o eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        if (str.length() > 0) {
            OooO00o oooO00o = this._navigators.get(str);
            if (oooO00o != null) {
                return oooO00o;
            }
            throw new IllegalStateException(OooOOO0.OooO00o("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
        }
        throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
    }
}
