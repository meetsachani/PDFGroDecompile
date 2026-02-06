package oOOO0O0O.oO0ooO;

import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooOO.C8754DxDJysLV5r;
import oOOO0O0O.oO0ooOO.C8755HISPj7KHQ7;
import oOOO0O0O.oO0ooOO.C8756Wja3o2vx62;
import oOOO0O0O.oO0ooOO.C8757eyd3OXAZgV;
import oOOO0O0O.oO0ooOO0.C8759DxDJysLV5r;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8617Wja3o2vx62 {
    private final int angle = 0;
    @NotNull
    private final List<Integer> colors;
    private final float damping = 0.9f;
    private final int delay;
    @NotNull
    private final C8759DxDJysLV5r emitter;
    private final boolean fadeOutEnabled;
    private final float maxSpeed = 30.0f;
    @NotNull
    private final BsUTWEAMAI position;
    @NotNull
    private final R7N8DF4OVS rotation;
    @NotNull
    private final List<C8757eyd3OXAZgV> shapes;
    @NotNull
    private final List<C8754DxDJysLV5r> size;
    private final float speed = 0.0f;
    private final int spread = 360;
    private final long timeToLive;

    public C8617Wja3o2vx62(List list, C8615DxDJysLV5r dxDJysLV5r, C8759DxDJysLV5r dxDJysLV5r2) {
        List<C8754DxDJysLV5r> o00Ooo = OooOO0O.o00Ooo(C8754DxDJysLV5r.SMALL, C8754DxDJysLV5r.MEDIUM, C8754DxDJysLV5r.LARGE);
        List<C8757eyd3OXAZgV> o00Ooo2 = OooOO0O.o00Ooo(C8756Wja3o2vx62.HISPj7KHQ7, C8755HISPj7KHQ7.HISPj7KHQ7);
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS();
        C8255OooO0o0.OooOOO0(o00Ooo, "size");
        C8255OooO0o0.OooOOO0(list, "colors");
        C8255OooO0o0.OooOOO0(o00Ooo2, "shapes");
        this.size = o00Ooo;
        this.colors = list;
        this.shapes = o00Ooo2;
        this.timeToLive = 2000;
        this.fadeOutEnabled = true;
        this.position = dxDJysLV5r;
        this.delay = 0;
        this.rotation = r7n8df4ovs;
        this.emitter = dxDJysLV5r2;
    }

    public final C8759DxDJysLV5r BsUTWEAMAI() {
        return this.emitter;
    }

    public final int DxDJysLV5r() {
        return this.delay;
    }

    public final int HISPj7KHQ7() {
        return this.angle;
    }

    public final List OooO00o() {
        return this.shapes;
    }

    public final List OooO0O0() {
        return this.size;
    }

    public final float OooO0OO() {
        return this.speed;
    }

    public final int OooO0Oo() {
        return this.spread;
    }

    public final long OooO0o0() {
        return this.timeToLive;
    }

    public final R7N8DF4OVS OyIbF7L6XB() {
        return this.rotation;
    }

    public final boolean R7N8DF4OVS() {
        return this.fadeOutEnabled;
    }

    public final BsUTWEAMAI SJowARcXwM() {
        return this.position;
    }

    public final List Wja3o2vx62() {
        return this.colors;
    }

    public final float cWbN6pumKk() {
        return this.maxSpeed;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8617Wja3o2vx62)) {
            return false;
        }
        C8617Wja3o2vx62 wja3o2vx62 = (C8617Wja3o2vx62) obj;
        return this.angle == wja3o2vx62.angle && this.spread == wja3o2vx62.spread && Float.compare(this.speed, wja3o2vx62.speed) == 0 && Float.compare(this.maxSpeed, wja3o2vx62.maxSpeed) == 0 && Float.compare(this.damping, wja3o2vx62.damping) == 0 && C8255OooO0o0.OooO0o(this.size, wja3o2vx62.size) && C8255OooO0o0.OooO0o(this.colors, wja3o2vx62.colors) && C8255OooO0o0.OooO0o(this.shapes, wja3o2vx62.shapes) && this.timeToLive == wja3o2vx62.timeToLive && this.fadeOutEnabled == wja3o2vx62.fadeOutEnabled && C8255OooO0o0.OooO0o(this.position, wja3o2vx62.position) && this.delay == wja3o2vx62.delay && C8255OooO0o0.OooO0o(this.rotation, wja3o2vx62.rotation) && C8255OooO0o0.OooO0o(this.emitter, wja3o2vx62.emitter);
    }

    public final float eyd3OXAZgV() {
        return this.damping;
    }

    public final int hashCode() {
        int DxDJysLV5r = C0810OooO0o.DxDJysLV5r(C0810OooO0o.BsUTWEAMAI(C0810OooO0o.BsUTWEAMAI(C0810OooO0o.BsUTWEAMAI(C0810OooO0o.HISPj7KHQ7(this.damping, C0810OooO0o.HISPj7KHQ7(this.maxSpeed, C0810OooO0o.HISPj7KHQ7(this.speed, C0810OooO0o.Wja3o2vx62(this.spread, Integer.hashCode(this.angle) * 31, 31), 31), 31), 31), 31, this.size), 31, this.colors), 31, this.shapes), 31, this.timeToLive);
        boolean z = this.fadeOutEnabled;
        if (z) {
            z = true;
        }
        int hashCode = this.position.hashCode();
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.delay, (hashCode + ((DxDJysLV5r + (z ? 1 : 0)) * 31)) * 31, 31);
        return this.emitter.hashCode() + ((this.rotation.hashCode() + Wja3o2vx62) * 31);
    }

    public final String toString() {
        return "Party(angle=" + this.angle + ", spread=" + this.spread + ", speed=" + this.speed + ", maxSpeed=" + this.maxSpeed + ", damping=" + this.damping + ", size=" + this.size + ", colors=" + this.colors + ", shapes=" + this.shapes + ", timeToLive=" + this.timeToLive + ", fadeOutEnabled=" + this.fadeOutEnabled + ", position=" + this.position + ", delay=" + this.delay + ", rotation=" + this.rotation + ", emitter=" + this.emitter + ')';
    }
}
