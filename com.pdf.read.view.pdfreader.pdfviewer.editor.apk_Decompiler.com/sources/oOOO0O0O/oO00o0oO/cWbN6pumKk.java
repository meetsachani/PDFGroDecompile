package oOOO0O0O.oO00o0oO;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.Oooo0;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class cWbN6pumKk {
    @NotNull
    public static final C7433R7N8DF4OVS Companion = new C7433R7N8DF4OVS((C8263OyIbF7L6XB) null);
    @Nullable
    private Map<String, String> _customData;
    @Nullable
    private volatile C7427DxDJysLV5r _demographic;
    @Nullable
    private volatile OooO0O0 _location;
    @Nullable
    private volatile C7431OooO0oO _revenue;
    @Nullable
    private volatile OooOO0 _sessionContext;

    public cWbN6pumKk() {
    }

    private static /* synthetic */ void get_customData$annotations() {
    }

    private static /* synthetic */ void get_demographic$annotations() {
    }

    private static /* synthetic */ void get_location$annotations() {
    }

    private static /* synthetic */ void get_revenue$annotations() {
    }

    private static /* synthetic */ void get_sessionContext$annotations() {
    }

    public static final void write$Self(@NotNull cWbN6pumKk cwbn6pumkk, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || cwbn6pumkk._sessionContext != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, C7432OooO0oo.INSTANCE, cwbn6pumkk._sessionContext);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || cwbn6pumkk._demographic != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, C7434Wja3o2vx62.INSTANCE, cwbn6pumkk._demographic);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || cwbn6pumkk._location != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, OyIbF7L6XB.INSTANCE, cwbn6pumkk._location);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || cwbn6pumkk._revenue != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 3, C7430OooO0o0.INSTANCE, cwbn6pumkk._revenue);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || cwbn6pumkk._customData != null) {
            o00O0O o00o0o = o00O0O.HISPj7KHQ7;
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 4, new Oooo0(o00o0o, o00o0o), cwbn6pumkk._customData);
        }
    }

    public final synchronized void clearAll() {
        try {
            this._sessionContext = null;
            this._demographic = null;
            this._location = null;
            this._revenue = null;
            Map<String, String> map = this._customData;
            if (map != null) {
                map.clear();
            }
            this._customData = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    public final synchronized Map<String, String> getCustomData() {
        Map<String, String> map;
        map = this._customData;
        if (map == null) {
            map = new ConcurrentHashMap<>();
            this._customData = map;
        }
        return map;
    }

    @NotNull
    public final synchronized C7427DxDJysLV5r getDemographic() {
        C7427DxDJysLV5r dxDJysLV5r;
        dxDJysLV5r = this._demographic;
        if (dxDJysLV5r == null) {
            dxDJysLV5r = new C7427DxDJysLV5r();
            this._demographic = dxDJysLV5r;
        }
        return dxDJysLV5r;
    }

    @NotNull
    public final synchronized OooO0O0 getLocation() {
        OooO0O0 oooO0O0;
        oooO0O0 = this._location;
        if (oooO0O0 == null) {
            oooO0O0 = new OooO0O0();
            this._location = oooO0O0;
        }
        return oooO0O0;
    }

    @NotNull
    public final synchronized C7431OooO0oO getRevenue() {
        C7431OooO0oO oooO0oO;
        oooO0oO = this._revenue;
        if (oooO0oO == null) {
            oooO0oO = new C7431OooO0oO();
            this._revenue = oooO0oO;
        }
        return oooO0oO;
    }

    @NotNull
    public final synchronized OooOO0 getSessionContext() {
        OooOO0 oooOO0;
        oooOO0 = this._sessionContext;
        if (oooOO0 == null) {
            oooOO0 = new OooOO0();
            this._sessionContext = oooOO0;
        }
        return oooOO0;
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ cWbN6pumKk(int i, OooOO0 oooOO0, C7427DxDJysLV5r dxDJysLV5r, OooO0O0 oooO0O0, C7431OooO0oO oooO0oO, Map map, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this._sessionContext = null;
        } else {
            this._sessionContext = oooOO0;
        }
        if ((i & 2) == 0) {
            this._demographic = null;
        } else {
            this._demographic = dxDJysLV5r;
        }
        if ((i & 4) == 0) {
            this._location = null;
        } else {
            this._location = oooO0O0;
        }
        if ((i & 8) == 0) {
            this._revenue = null;
        } else {
            this._revenue = oooO0oO;
        }
        if ((i & 16) == 0) {
            this._customData = null;
        } else {
            this._customData = map;
        }
    }
}
