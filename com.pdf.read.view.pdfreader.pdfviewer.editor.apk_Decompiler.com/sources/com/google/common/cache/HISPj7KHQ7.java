package com.google.common.cache;

import com.google.common.base.DxDJysLV5r;
import com.google.common.base.R7N8DF4OVS;
import java.util.logging.Level;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.o0Ooo0oO.C5390OooOoo0;
import oOOO0O0O.o0Ooo0oo.C5397BsUTWEAMAI;
import oOOO0O0O.o0Ooo0oo.C5428OooOoo0;
import oOOO0O0O.o0Ooo0oo.C5429OooOooO;
import oOOO0O0O.o0Ooo0oo.C5431R7N8DF4OVS;
import oOOO0O0O.o0Ooo0oo.C5432SJowARcXwM;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class HISPj7KHQ7 {
    private static final int DEFAULT_CONCURRENCY_LEVEL = 4;
    private static final int DEFAULT_EXPIRATION_NANOS = 0;
    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    private static final int DEFAULT_REFRESH_NANOS = 0;
    public static final C5382OooOo OooO0o = R7N8DF4OVS.OyIbF7L6XB(new Object());
    public static final C5432SJowARcXwM OooO0oO = new C5432SJowARcXwM(0, 0, 0, 0, 0, 0);
    public static final C5397BsUTWEAMAI OooO0oo = new Object();
    public C5429OooOooO BsUTWEAMAI;
    public long DxDJysLV5r;
    public boolean HISPj7KHQ7;
    public DxDJysLV5r OooO00o;
    public DxDJysLV5r OooO0O0;
    public C5428OooOoo0 OooO0OO;
    public C5390OooOoo0 OooO0Oo;
    public C5382OooOo OooO0o0;
    public long OyIbF7L6XB;
    public LocalCache$Strength R7N8DF4OVS;
    public long SJowARcXwM;
    public int Wja3o2vx62;
    public LocalCache$Strength cWbN6pumKk;
    public long eyd3OXAZgV;

    public final void HISPj7KHQ7() {
        boolean z = false;
        if (this.BsUTWEAMAI == null) {
            if (this.DxDJysLV5r == -1) {
                z = true;
            }
            C5505OooOOO0.OoooOoO(z, "maximumWeight requires weigher");
        } else if (this.HISPj7KHQ7) {
            if (this.DxDJysLV5r != -1) {
                z = true;
            }
            C5505OooOOO0.OoooOoO(z, "weigher requires maximumWeight");
        } else if (this.DxDJysLV5r == -1) {
            C5431R7N8DF4OVS.HISPj7KHQ7.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        int i = this.Wja3o2vx62;
        if (i != -1) {
            o000oOoO.HISPj7KHQ7(i, "concurrencyLevel");
        }
        long j = this.eyd3OXAZgV;
        if (j != -1) {
            o000oOoO.Wja3o2vx62(j, "maximumSize");
        }
        long j2 = this.DxDJysLV5r;
        if (j2 != -1) {
            o000oOoO.Wja3o2vx62(j2, "maximumWeight");
        }
        if (this.SJowARcXwM != -1) {
            o000oOoO.eyd3OXAZgV(C2371HISPj7KHQ7.OooO0o(new StringBuilder(), this.SJowARcXwM, "ns"), "expireAfterWrite");
        }
        if (this.OyIbF7L6XB != -1) {
            o000oOoO.eyd3OXAZgV(C2371HISPj7KHQ7.OooO0o(new StringBuilder(), this.OyIbF7L6XB, "ns"), "expireAfterAccess");
        }
        LocalCache$Strength localCache$Strength = this.R7N8DF4OVS;
        if (localCache$Strength != null) {
            o000oOoO.eyd3OXAZgV(C5362HISPj7KHQ7.eyd3OXAZgV(localCache$Strength.toString()), "keyStrength");
        }
        LocalCache$Strength localCache$Strength2 = this.cWbN6pumKk;
        if (localCache$Strength2 != null) {
            o000oOoO.eyd3OXAZgV(C5362HISPj7KHQ7.eyd3OXAZgV(localCache$Strength2.toString()), "valueStrength");
        }
        if (this.OooO00o != null) {
            o000oOoO.R7N8DF4OVS().Wja3o2vx62 = "keyEquivalence";
        }
        if (this.OooO0O0 != null) {
            o000oOoO.R7N8DF4OVS().Wja3o2vx62 = "valueEquivalence";
        }
        if (this.OooO0OO != null) {
            o000oOoO.R7N8DF4OVS().Wja3o2vx62 = "removalListener";
        }
        return o000oOoO.toString();
    }
}
