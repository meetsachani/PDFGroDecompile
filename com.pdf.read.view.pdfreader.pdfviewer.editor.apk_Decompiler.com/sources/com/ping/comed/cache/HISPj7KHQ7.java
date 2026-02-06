package com.ping.comed.cache;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.base.DxDJysLV5r;
import com.ping.comed.base.R7N8DF4OVS;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00OOO.C7294OooOOo0;
import oOOO0O0O.oO00OOO.OooO;
import oOOO0O0O.oO00OOO.OooOOOO;
import oOOO0O0O.oO00OOOo.BsUTWEAMAI;
import oOOO0O0O.oO00OOOo.C7307OooOoO;
import oOOO0O0O.oO00OOOo.C7313OooOooo;
import oOOO0O0O.oO00OOOo.cWbN6pumKk;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class HISPj7KHQ7 {
    private static final int DEFAULT_CONCURRENCY_LEVEL = 4;
    private static final int DEFAULT_EXPIRATION_NANOS = 0;
    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    private static final int DEFAULT_REFRESH_NANOS = 0;
    public static final cWbN6pumKk OooO0o = new cWbN6pumKk(0, 0, 0, 0, 0, 0);
    public static final OooOOOO OooO0oO = R7N8DF4OVS.HISPj7KHQ7(new Object());
    public static final BsUTWEAMAI OooO0oo = new Object();
    private static final Logger logger = Logger.getLogger(HISPj7KHQ7.class.getName());
    public LocalCache$Strength BsUTWEAMAI;
    public DxDJysLV5r DxDJysLV5r;
    public int HISPj7KHQ7;
    public boolean OooO00o;
    public C7294OooOOo0 OooO0O0;
    public DxDJysLV5r OooO0OO;
    public LocalCache$Strength OooO0Oo;
    public C7313OooOooo OooO0o0;
    public OooOOOO OyIbF7L6XB;
    public long R7N8DF4OVS;
    public C7307OooOoO SJowARcXwM;
    public long Wja3o2vx62;
    public long cWbN6pumKk;
    public long eyd3OXAZgV;

    public final void HISPj7KHQ7() {
        String str;
        boolean z = true;
        if (this.OooO0o0 == null) {
            if (this.cWbN6pumKk != -1) {
                z = false;
            }
            str = "maximumWeight requires weigher";
        } else if (this.OooO00o) {
            if (this.cWbN6pumKk == -1) {
                z = false;
            }
            str = "weigher requires maximumWeight";
        } else if (this.cWbN6pumKk == -1) {
            logger.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
            return;
        } else {
            return;
        }
        C6887OooO0oo.OooOOo(z, str);
    }

    public final String toString() {
        OooO OoooO00 = C9591OooOO0o.OoooO00(this);
        int i = this.HISPj7KHQ7;
        if (i != -1) {
            OoooO00.Wja3o2vx62("concurrencyLevel", String.valueOf(i));
        }
        long j = this.R7N8DF4OVS;
        if (j != -1) {
            OoooO00.HISPj7KHQ7(j, "maximumSize");
        }
        long j2 = this.cWbN6pumKk;
        if (j2 != -1) {
            OoooO00.HISPj7KHQ7(j2, "maximumWeight");
        }
        if (this.eyd3OXAZgV != -1) {
            OoooO00.Wja3o2vx62("expireAfterWrite", C2371HISPj7KHQ7.OooO0o(new StringBuilder(), this.eyd3OXAZgV, "ns"));
        }
        if (this.Wja3o2vx62 != -1) {
            OoooO00.Wja3o2vx62("expireAfterAccess", C2371HISPj7KHQ7.OooO0o(new StringBuilder(), this.Wja3o2vx62, "ns"));
        }
        LocalCache$Strength localCache$Strength = this.BsUTWEAMAI;
        if (localCache$Strength != null) {
            OoooO00.Wja3o2vx62("keyStrength", Wja3o2vx62.OoooOO0(localCache$Strength.toString()));
        }
        LocalCache$Strength localCache$Strength2 = this.OooO0Oo;
        if (localCache$Strength2 != null) {
            OoooO00.Wja3o2vx62("valueStrength", Wja3o2vx62.OoooOO0(localCache$Strength2.toString()));
        }
        if (this.DxDJysLV5r != null) {
            OoooO00.eyd3OXAZgV("keyEquivalence");
        }
        if (this.OooO0OO != null) {
            OoooO00.eyd3OXAZgV("valueEquivalence");
        }
        if (this.SJowARcXwM != null) {
            OoooO00.eyd3OXAZgV("removalListener");
        }
        return OoooO00.toString();
    }
}
