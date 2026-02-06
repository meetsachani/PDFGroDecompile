package nl.dionsegijn.konfetti.core;

import android.content.res.Resources;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO.C8616HISPj7KHQ7;
import oOOO0O0O.oO0ooO.C8617Wja3o2vx62;
import oOOO0O0O.oO0ooOO0.C8758BsUTWEAMAI;
import oOOO0O0O.oO0ooOO0.C8760HISPj7KHQ7;
import oOOO0O0O.oO0ooOO0.C8761Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 {
    @NotNull
    private final List<C8761Wja3o2vx62> activeParticles;
    private final long createdAt;
    @NotNull
    private C8760HISPj7KHQ7 emitter;
    private boolean enabled = true;
    @NotNull
    private final C8617Wja3o2vx62 party;

    public HISPj7KHQ7(C8617Wja3o2vx62 wja3o2vx62) {
        long currentTimeMillis = System.currentTimeMillis();
        float f = Resources.getSystem().getDisplayMetrics().density;
        this.party = wja3o2vx62;
        this.createdAt = currentTimeMillis;
        this.emitter = new C8758BsUTWEAMAI(wja3o2vx62.BsUTWEAMAI(), f);
        this.activeParticles = new ArrayList();
    }

    public final ArrayList DxDJysLV5r(float f, Rect rect) {
        C8255OooO0o0.OooOOO0(rect, "drawArea");
        if (this.enabled) {
            this.activeParticles.addAll(this.emitter.HISPj7KHQ7(f, this.party, rect));
        }
        for (C8761Wja3o2vx62 OooO00o : this.activeParticles) {
            OooO00o.OooO00o(f, rect);
        }
        C8182OooOOOo.oo0o0Oo(PartySystem$render$2.INSTANCE, this.activeParticles);
        ArrayList arrayList = new ArrayList();
        for (Object next : this.activeParticles) {
            if (((C8761Wja3o2vx62) next).eyd3OXAZgV()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C8761Wja3o2vx62 wja3o2vx62 = (C8761Wja3o2vx62) it2.next();
            C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
            arrayList2.add(new C8616HISPj7KHQ7(wja3o2vx62.DxDJysLV5r().eyd3OXAZgV(), wja3o2vx62.DxDJysLV5r().DxDJysLV5r(), wja3o2vx62.SJowARcXwM(), wja3o2vx62.SJowARcXwM(), wja3o2vx62.Wja3o2vx62(), wja3o2vx62.BsUTWEAMAI(), wja3o2vx62.R7N8DF4OVS(), wja3o2vx62.cWbN6pumKk(), wja3o2vx62.HISPj7KHQ7()));
        }
        return arrayList2;
    }

    public final long HISPj7KHQ7() {
        return this.createdAt;
    }

    public final C8617Wja3o2vx62 Wja3o2vx62() {
        return this.party;
    }

    public final boolean eyd3OXAZgV() {
        return (this.emitter.Wja3o2vx62() && this.activeParticles.size() == 0) || (!this.enabled && this.activeParticles.size() == 0);
    }
}
