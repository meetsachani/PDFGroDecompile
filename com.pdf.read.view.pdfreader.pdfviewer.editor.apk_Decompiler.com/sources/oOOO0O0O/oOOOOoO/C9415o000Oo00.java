package oOOO0O0O.oOOOOoo;

import java.util.Map;
import oOOO0O0O.oOo000Oo.C9738HISPj7KHQ7;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;

/* renamed from: oOOO0O0O.oOOOOoo.o000Oo00  reason: case insensitive filesystem */
public final class C9415o000Oo00 extends C9741cWbN6pumKk {
    public final /* synthetic */ Class DxDJysLV5r;
    public final /* synthetic */ C9416o000Oo0O HISPj7KHQ7;
    public final /* synthetic */ C9741cWbN6pumKk Wja3o2vx62;
    public final /* synthetic */ String eyd3OXAZgV;

    public C9415o000Oo00(C9416o000Oo0O o000oo0o, C9741cWbN6pumKk cwbn6pumkk, String str, Class cls) {
        this.HISPj7KHQ7 = o000oo0o;
        this.Wja3o2vx62 = cwbn6pumkk;
        this.eyd3OXAZgV = str;
        this.DxDJysLV5r = cls;
    }

    public final void HISPj7KHQ7(C9738HISPj7KHQ7 hISPj7KHQ7) {
        C9741cWbN6pumKk cwbn6pumkk = this.Wja3o2vx62;
        if (cwbn6pumkk != null) {
            C9416o000Oo0O o000oo0o = this.HISPj7KHQ7;
            if (((C9417o000Oo0o) o000oo0o.settingsStorage).DxDJysLV5r()) {
                cwbn6pumkk.Wja3o2vx62(new C9372Ooooo0o(((o00000OO) o000oo0o.coreSettingsStorage).Wja3o2vx62(), (C9371Ooooo00) ((C9417o000Oo0o) o000oo0o.settingsStorage).eyd3OXAZgV(this.DxDJysLV5r, this.eyd3OXAZgV)));
                return;
            }
            cwbn6pumkk.HISPj7KHQ7(hISPj7KHQ7);
        }
    }

    public final void Wja3o2vx62(Object obj) {
        Map map = (Map) obj;
        C9416o000Oo0O o000oo0o = this.HISPj7KHQ7;
        ((C9449o00o0O) o000oo0o.actionHandlerRegistry).DxDJysLV5r(map);
        ((C9417o000Oo0o) o000oo0o.settingsStorage).BsUTWEAMAI(map);
        C9741cWbN6pumKk cwbn6pumkk = this.Wja3o2vx62;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.Wja3o2vx62(new C9372Ooooo0o(o000oo0o.BsUTWEAMAI(map), (C9371Ooooo00) o000oo0o.serializer.HISPj7KHQ7(this.DxDJysLV5r, map.get(this.eyd3OXAZgV))));
        }
    }
}
