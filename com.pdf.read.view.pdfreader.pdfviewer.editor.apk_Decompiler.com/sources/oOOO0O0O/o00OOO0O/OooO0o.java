package oOOO0O0O.o00oOo0O;

import android.graphics.Bitmap;
import coil.request.CachePolicy;
import coil.size.Scale;
import oOOO0O0O.o00oOo0o.C3152Wja3o2vx62;
import oOOO0O0O.o00oOo0o.C3153cWbN6pumKk;
import oOOO0O0O.o00oOo0o.C3154eyd3OXAZgV;
import oOOO0O0O.o00oOoOO.C3159DxDJysLV5r;
import oOOO0O0O.o00oOoOO.C3160HISPj7KHQ7;
import oOOO0O0O.o00oOoOO.C3165OooO0o0;
import oOOO0O0O.o00oOoOO.C3166OyIbF7L6XB;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.o0oOOo.cWbN6pumKk;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0o {
    private final C3166OyIbF7L6XB hardwareBitmapService = C3160HISPj7KHQ7.HISPj7KHQ7();
    private final cWbN6pumKk imageLoader;
    private final C3165OooO0o0 systemCallbacks;

    public OooO0o(cWbN6pumKk cwbn6pumkk, C3165OooO0o0 oooO0o0) {
        this.imageLoader = cwbn6pumkk;
        this.systemCallbacks = oooO0o0;
    }

    public final boolean HISPj7KHQ7(OooO0OO oooO0OO) {
        return oooO0OO.BsUTWEAMAI() != Bitmap.Config.HARDWARE || this.hardwareBitmapService.Wja3o2vx62();
    }

    public final OooO0OO Wja3o2vx62(C3139OyIbF7L6XB oyIbF7L6XB, C3153cWbN6pumKk cwbn6pumkk) {
        Bitmap.Config config;
        if ((oyIbF7L6XB.Oooo000().isEmpty() || C8179OooO0oO.Ooooo00(C3167R7N8DF4OVS.DxDJysLV5r(), oyIbF7L6XB.OooO00o())) && (oyIbF7L6XB.OooO00o() != Bitmap.Config.HARDWARE || oyIbF7L6XB.SJowARcXwM())) {
            if (this.hardwareBitmapService.HISPj7KHQ7(cwbn6pumkk)) {
                config = oyIbF7L6XB.OooO00o();
            }
            config = Bitmap.Config.ARGB_8888;
        } else {
            C3153cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap.Config config2 = config;
        CachePolicy OooOo0 = this.systemCallbacks.HISPj7KHQ7() ? oyIbF7L6XB.OooOo0() : CachePolicy.DISABLED;
        boolean z = oyIbF7L6XB.OyIbF7L6XB() && oyIbF7L6XB.Oooo000().isEmpty() && config2 != Bitmap.Config.ALPHA_8;
        C3154eyd3OXAZgV Wja3o2vx62 = cwbn6pumkk.Wja3o2vx62();
        C3152Wja3o2vx62 wja3o2vx62 = C3152Wja3o2vx62.HISPj7KHQ7;
        return new OooO0OO(oyIbF7L6XB.OooO0OO(), config2, oyIbF7L6XB.OooO0O0(), cwbn6pumkk, (C8255OooO0o0.OooO0o(Wja3o2vx62, wja3o2vx62) || C8255OooO0o0.OooO0o(cwbn6pumkk.HISPj7KHQ7(), wja3o2vx62)) ? Scale.FIT : oyIbF7L6XB.OooOoOO(), C3159DxDJysLV5r.HISPj7KHQ7(oyIbF7L6XB), z, oyIbF7L6XB.OooOoO(), oyIbF7L6XB.OooO(), oyIbF7L6XB.OooOOOO(), oyIbF7L6XB.OooOoo(), oyIbF7L6XB.OooOo0O(), oyIbF7L6XB.OooOo00(), oyIbF7L6XB.OooOO0(), OooOo0);
    }
}
