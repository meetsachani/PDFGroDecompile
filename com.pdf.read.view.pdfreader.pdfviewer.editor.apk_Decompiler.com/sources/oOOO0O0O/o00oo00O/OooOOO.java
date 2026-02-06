package oOOO0O0O.o00oo00O;

import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3219HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3234OyIbF7L6XB;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00oo0o0.OooO;

public final class OooOOO implements C3245DxDJysLV5r, C3219HISPj7KHQ7 {
    private final C3217BsUTWEAMAI endAnimation;
    private final boolean hidden;
    private final List<C3219HISPj7KHQ7> listeners = new ArrayList();
    private final String name;
    private final C3217BsUTWEAMAI offsetAnimation;
    private final C3217BsUTWEAMAI startAnimation;
    private final ShapeTrimPath$Type type;

    public OooOOO(C3292eyd3OXAZgV eyd3oxazgv, OooO oooO) {
        this.name = oooO.eyd3OXAZgV();
        this.hidden = oooO.cWbN6pumKk();
        this.type = oooO.R7N8DF4OVS();
        C3234OyIbF7L6XB OooOOoo = oooO.BsUTWEAMAI().eyd3OXAZgV();
        this.startAnimation = OooOOoo;
        C3234OyIbF7L6XB OooOOoo2 = oooO.Wja3o2vx62().eyd3OXAZgV();
        this.endAnimation = OooOOoo2;
        C3234OyIbF7L6XB OooOOoo3 = oooO.DxDJysLV5r().eyd3OXAZgV();
        this.offsetAnimation = OooOOoo3;
        eyd3oxazgv.SJowARcXwM(OooOOoo);
        eyd3oxazgv.SJowARcXwM(OooOOoo2);
        eyd3oxazgv.SJowARcXwM(OooOOoo3);
        OooOOoo.HISPj7KHQ7(this);
        OooOOoo2.HISPj7KHQ7(this);
        OooOOoo3.HISPj7KHQ7(this);
    }

    public final C3217BsUTWEAMAI DxDJysLV5r() {
        return this.endAnimation;
    }

    public final void HISPj7KHQ7() {
        for (int i = 0; i < this.listeners.size(); i++) {
            this.listeners.get(i).HISPj7KHQ7();
        }
    }

    public final boolean OooO00o() {
        return this.hidden;
    }

    public final ShapeTrimPath$Type OyIbF7L6XB() {
        return this.type;
    }

    public final C3217BsUTWEAMAI R7N8DF4OVS() {
        return this.offsetAnimation;
    }

    public final C3217BsUTWEAMAI SJowARcXwM() {
        return this.startAnimation;
    }

    public final void Wja3o2vx62(List list, List list2) {
    }

    public final void eyd3OXAZgV(C3219HISPj7KHQ7 hISPj7KHQ7) {
        this.listeners.add(hISPj7KHQ7);
    }
}
