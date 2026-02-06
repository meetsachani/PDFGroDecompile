package oOOO0O0O.oOo0000O;

import io.grpc.internal.DxDJysLV5r;
import java.io.IOException;
import java.util.Collections;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0O0O0Oo.OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7578OooOoOO;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o00000O;
import oOOO0O0O.oO00ooOo.o00000O0;
import oOOO0O0O.oO00ooOo.o0000OO0;

/* renamed from: oOOO0O0O.oOo0000O.OooooO0  reason: case insensitive filesystem */
public final class C9642OooooO0 implements Runnable {
    public final /* synthetic */ DxDJysLV5r o0000OO0;
    private final o00000O0 savedListener;

    public C9642OooooO0(DxDJysLV5r dxDJysLV5r, o00000O0 o00000o0) {
        this.o0000OO0 = dxDJysLV5r;
        C5505OooOOO0.OoooO0O(o00000o0, "savedListener");
        this.savedListener = o00000o0;
    }

    public final void run() {
        OooOOO0 oooOOO0;
        o0000OO0 o0000oo0;
        Logger R7N8DF4OVS = DxDJysLV5r.logger;
        Level level = Level.FINER;
        boolean isLoggable = R7N8DF4OVS.isLoggable(level);
        DxDJysLV5r dxDJysLV5r = this.o0000OO0;
        if (isLoggable) {
            DxDJysLV5r.logger.finer("Attempting DNS resolution of " + dxDJysLV5r.host);
        }
        boolean z = true;
        C9641Ooooo0o ooooo0o = null;
        try {
            C7578OooOoOO SJowARcXwM = DxDJysLV5r.SJowARcXwM(dxDJysLV5r);
            o00000O o00000o = new o00000O();
            if (SJowARcXwM != null) {
                if (DxDJysLV5r.logger.isLoggable(level)) {
                    DxDJysLV5r.logger.finer("Using proxy address " + SJowARcXwM);
                }
                o00000o.Wja3o2vx62(Collections.singletonList(SJowARcXwM));
            } else {
                ooooo0o = dxDJysLV5r.OooO0OO();
                if (ooooo0o.error != null) {
                    this.savedListener.HISPj7KHQ7(ooooo0o.error);
                    if (ooooo0o.error != null) {
                        z = false;
                    }
                    dxDJysLV5r.syncContext.execute(new OooOOO0(3, this, z));
                    return;
                }
                if (ooooo0o.addresses != null) {
                    o00000o.Wja3o2vx62(ooooo0o.addresses);
                }
                if (ooooo0o.config != null) {
                    o00000o.DxDJysLV5r(ooooo0o.config);
                }
            }
            this.savedListener.Wja3o2vx62(o00000o.HISPj7KHQ7());
            if (ooooo0o == null || ooooo0o.error != null) {
                z = false;
            }
            o0000oo0 = dxDJysLV5r.syncContext;
            oooOOO0 = new OooOOO0(3, this, z);
        } catch (IOException e) {
            this.savedListener.HISPj7KHQ7(C7622o0000oO.OooO00o.OooO0OO("Unable to resolve host " + dxDJysLV5r.host).OooO0O0(e));
            if (ooooo0o == null || ooooo0o.error != null) {
                z = false;
            }
            o0000oo0 = dxDJysLV5r.syncContext;
            oooOOO0 = new OooOOO0(3, this, z);
        } catch (Throwable th) {
            if (ooooo0o == null || ooooo0o.error != null) {
                z = false;
            }
            dxDJysLV5r.syncContext.execute(new OooOOO0(3, this, z));
            throw th;
        }
        o0000oo0.execute(oooOOO0);
    }
}
