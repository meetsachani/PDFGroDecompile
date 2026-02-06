package oOOO0O0O.oOOOOooO;

import b.e;
import com.google.gson.Gson;
import com.zendesk.logger.Logger$Priority;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import oOOO0O0O.o00oo000.C3244eyd3OXAZgV;
import oOOO0O0O.o00oo000.OyIbF7L6XB;
import oOOO0O0O.o00oo000.R7N8DF4OVS;
import oOOO0O0O.o00oo000.cWbN6pumKk;
import oOOO0O0O.o0O0oOOO.BsUTWEAMAI;
import oOOO0O0O.o0O0oOOO.C3932Wja3o2vx62;
import oOOO0O0O.o0O0oOOO.DxDJysLV5r;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7547Wja3o2vx62;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class o0OOO0o {
    private final Gson gson;
    private final BsUTWEAMAI storage;

    public o0OOO0o(BsUTWEAMAI bsUTWEAMAI, Gson gson2) {
        this.storage = bsUTWEAMAI;
        this.gson = gson2;
    }

    public final Object HISPj7KHQ7(String str, Type type) {
        DxDJysLV5r DxDJysLV5r;
        Object obj;
        try {
            synchronized (this.storage) {
                try {
                    DxDJysLV5r = this.storage.DxDJysLV5r(C7547Wja3o2vx62.HISPj7KHQ7(str));
                    if (DxDJysLV5r != null) {
                        R7N8DF4OVS Wja3o2vx62 = cWbN6pumKk.Wja3o2vx62(DxDJysLV5r.Wja3o2vx62());
                        obj = this.gson.fromJson((Reader) Wja3o2vx62 instanceof e ? new InputStreamReader(((e) Wja3o2vx62).g()) : new InputStreamReader(new C3244eyd3OXAZgV(new OyIbF7L6XB(Wja3o2vx62), 1)), type);
                        C8275HISPj7KHQ7.OooOOO0(DxDJysLV5r);
                    }
                } catch (Exception e) {
                    int i = C7543eyd3OXAZgV.HISPj7KHQ7;
                    C7543eyd3OXAZgV.cWbN6pumKk(Logger$Priority.INFO, "Streams", "Error using stream", e, new Object[0]);
                    C8275HISPj7KHQ7.OooOOO0(DxDJysLV5r);
                } catch (Throwable th) {
                    throw th;
                }
                obj = null;
            }
            return obj;
        } catch (IOException unused) {
            C7543eyd3OXAZgV.OyIbF7L6XB("SupportUiStorage", "Unable to read from cache", new Object[0]);
            return null;
        }
    }

    public final void Wja3o2vx62(Object obj, String str) {
        C3932Wja3o2vx62 wja3o2vx62 = null;
        try {
            synchronized (this.storage) {
                wja3o2vx62 = this.storage.OooOOoo(C7547Wja3o2vx62.HISPj7KHQ7(str));
            }
            if (wja3o2vx62 != null) {
                C8275HISPj7KHQ7.o000oOoO(this.gson, cWbN6pumKk.HISPj7KHQ7(wja3o2vx62.HISPj7KHQ7()), obj);
                wja3o2vx62.eyd3OXAZgV();
            }
        } catch (IOException unused) {
            C7543eyd3OXAZgV.OyIbF7L6XB("SupportUiStorage", "Unable to cache data", new Object[0]);
            if (wja3o2vx62 != null) {
                try {
                    BsUTWEAMAI.OooOOOo(wja3o2vx62.HISPj7KHQ7, wja3o2vx62, false);
                } catch (IOException e) {
                    C7543eyd3OXAZgV.SJowARcXwM("SupportUiStorage", "Unable to abort write", e, new Object[0]);
                }
            }
        }
    }
}
