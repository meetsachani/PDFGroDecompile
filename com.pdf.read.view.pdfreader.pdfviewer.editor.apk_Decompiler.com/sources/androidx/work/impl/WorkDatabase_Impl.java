package androidx.work.impl;

import android.content.Context;
import com.moloco.sdk.acm.db.Wja3o2vx62;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00OoOO0.C2465DxDJysLV5r;
import oOOO0O0O.o00OoOO0.C2482OooOoo;
import oOOO0O0O.o00OoOo0.C2530Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2622DxDJysLV5r;
import oOOO0O0O.o00Ooo0o.C2629cWbN6pumKk;
import oOOO0O0O.o00o0Oo.C2805BsUTWEAMAI;
import oOOO0O0O.o00o0Oo.OooOO0O;
import oOOO0O0O.o00o0oO.C2890BsUTWEAMAI;
import oOOO0O0O.o00o0oO.C2891DxDJysLV5r;
import oOOO0O0O.o00o0oO.C2892HISPj7KHQ7;
import oOOO0O0O.o00o0oO.C2893OooO;
import oOOO0O0O.o00o0oO.C2894OooO00o;
import oOOO0O0O.o00o0oO.C2895OooO0O0;
import oOOO0O0O.o00o0oO.C2896OooO0OO;
import oOOO0O0O.o00o0oO.C2897OooO0Oo;
import oOOO0O0O.o00o0oO.C2898OooO0o;
import oOOO0O0O.o00o0oO.C2901OooO0oo;
import oOOO0O0O.o00o0oO.C2902OooOO0;
import oOOO0O0O.o00o0oO.C2905R7N8DF4OVS;
import oOOO0O0O.o00o0oO.C2906SJowARcXwM;
import oOOO0O0O.o00o0oO.C2908cWbN6pumKk;
import oOOO0O0O.o00o0oO.C2909eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class WorkDatabase_Impl extends WorkDatabase {
    private volatile C2892HISPj7KHQ7 _dependencyDao;
    private volatile C2891DxDJysLV5r _preferenceDao;
    private volatile C2905R7N8DF4OVS _rawWorkInfoDao;
    private volatile C2908cWbN6pumKk _systemIdInfoDao;
    private volatile C2894OooO00o _workNameDao;
    private volatile C2896OooO0OO _workProgressDao;
    private volatile C2898OooO0o _workSpecDao;
    private volatile C2893OooO _workTagDao;

    public final Map OooO() {
        HashMap hashMap = new HashMap();
        hashMap.put(C2898OooO0o.class, Collections.emptyList());
        hashMap.put(C2892HISPj7KHQ7.class, Collections.emptyList());
        hashMap.put(C2893OooO.class, Collections.emptyList());
        hashMap.put(C2908cWbN6pumKk.class, Collections.emptyList());
        hashMap.put(C2894OooO00o.class, Collections.emptyList());
        hashMap.put(C2896OooO0OO.class, Collections.emptyList());
        hashMap.put(C2891DxDJysLV5r.class, Collections.emptyList());
        hashMap.put(C2905R7N8DF4OVS.class, Collections.emptyList());
        return hashMap;
    }

    public final List OooO0O0(LinkedHashMap linkedHashMap) {
        return Arrays.asList(new C2530Wja3o2vx62[]{new C2805BsUTWEAMAI(13, 14, 9), new OooOO0O()});
    }

    public final Set OooO0oo() {
        return new HashSet();
    }

    public final C2891DxDJysLV5r OooOo() {
        C2891DxDJysLV5r dxDJysLV5r;
        if (this._preferenceDao != null) {
            return this._preferenceDao;
        }
        synchronized (this) {
            try {
                if (this._preferenceDao == null) {
                    this._preferenceDao = new C2890BsUTWEAMAI(this);
                }
                dxDJysLV5r = this._preferenceDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dxDJysLV5r;
    }

    public final C2892HISPj7KHQ7 OooOo0o() {
        C2892HISPj7KHQ7 hISPj7KHQ7;
        if (this._dependencyDao != null) {
            return this._dependencyDao;
        }
        synchronized (this) {
            try {
                if (this._dependencyDao == null) {
                    this._dependencyDao = new C2909eyd3OXAZgV(this);
                }
                hISPj7KHQ7 = this._dependencyDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hISPj7KHQ7;
    }

    public final C2894OooO00o OooOoO() {
        C2894OooO00o oooO00o;
        if (this._workNameDao != null) {
            return this._workNameDao;
        }
        synchronized (this) {
            try {
                if (this._workNameDao == null) {
                    this._workNameDao = new C2895OooO0O0(this);
                }
                oooO00o = this._workNameDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO00o;
    }

    public final C2908cWbN6pumKk OooOoO0() {
        C2908cWbN6pumKk cwbn6pumkk;
        if (this._systemIdInfoDao != null) {
            return this._systemIdInfoDao;
        }
        synchronized (this) {
            try {
                if (this._systemIdInfoDao == null) {
                    this._systemIdInfoDao = new C2906SJowARcXwM(this);
                }
                cwbn6pumkk = this._systemIdInfoDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cwbn6pumkk;
    }

    public final C2896OooO0OO OooOoOO() {
        C2896OooO0OO oooO0OO;
        if (this._workProgressDao != null) {
            return this._workProgressDao;
        }
        synchronized (this) {
            try {
                if (this._workProgressDao == null) {
                    this._workProgressDao = new C2897OooO0Oo(this);
                }
                oooO0OO = this._workProgressDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO0OO;
    }

    public final C2893OooO OooOoo() {
        C2893OooO oooO;
        if (this._workTagDao != null) {
            return this._workTagDao;
        }
        synchronized (this) {
            try {
                if (this._workTagDao == null) {
                    this._workTagDao = new C2902OooOO0(this);
                }
                oooO = this._workTagDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO;
    }

    public final C2898OooO0o OooOoo0() {
        C2898OooO0o oooO0o;
        if (this._workSpecDao != null) {
            return this._workSpecDao;
        }
        synchronized (this) {
            try {
                if (this._workSpecDao == null) {
                    this._workSpecDao = new C2901OooO0oo(this);
                }
                oooO0o = this._workSpecDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO0o;
    }

    public final C2629cWbN6pumKk OyIbF7L6XB(C2465DxDJysLV5r dxDJysLV5r) {
        C2482OooOoo oooOoo = new C2482OooOoo(dxDJysLV5r, new Wja3o2vx62(this), "5181942b9ebc31ce68dacb56c16fd79f", "ae2044fb577e65ee8bb576ca48a2f06e");
        Context context = dxDJysLV5r.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(context, "context");
        C2622DxDJysLV5r dxDJysLV5r2 = new C2622DxDJysLV5r(context);
        dxDJysLV5r2.DxDJysLV5r(dxDJysLV5r.Wja3o2vx62);
        dxDJysLV5r2.eyd3OXAZgV(oooOoo);
        return dxDJysLV5r.eyd3OXAZgV.OooOOOO(dxDJysLV5r2.Wja3o2vx62());
    }

    public final androidx.room.Wja3o2vx62 SJowARcXwM() {
        return new androidx.room.Wja3o2vx62(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }
}
