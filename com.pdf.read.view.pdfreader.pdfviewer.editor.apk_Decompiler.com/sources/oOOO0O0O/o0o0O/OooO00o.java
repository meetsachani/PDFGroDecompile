package oOOO0O0O.o0O0o;

import com.airbnb.lottie.parser.moshi.Wja3o2vx62;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo.C3214HISPj7KHQ7;
import oOOO0O0O.o00oo0Oo.C3268HISPj7KHQ7;
import oOOO0O0O.o00oo0Oo.C3276Wja3o2vx62;

public final class OooO00o {
    private static final C3214HISPj7KHQ7 DROP_SHADOW_EFFECT_NAMES = C3214HISPj7KHQ7.HISPj7KHQ7("ef");
    private static final C3214HISPj7KHQ7 INNER_EFFECT_NAMES = C3214HISPj7KHQ7.HISPj7KHQ7("nm", "v");
    private C3268HISPj7KHQ7 color;
    private C3276Wja3o2vx62 direction;
    private C3276Wja3o2vx62 distance;
    private C3276Wja3o2vx62 opacity;
    private C3276Wja3o2vx62 radius;

    public final OyIbF7L6XB HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C3203cWbN6pumKk cwbn6pumkk) {
        C3276Wja3o2vx62 wja3o2vx622;
        C3276Wja3o2vx62 wja3o2vx623;
        C3276Wja3o2vx62 wja3o2vx624;
        C3276Wja3o2vx62 wja3o2vx625;
        while (wja3o2vx62.OooO0oo()) {
            if (wja3o2vx62.Oooo00O(DROP_SHADOW_EFFECT_NAMES) != 0) {
                wja3o2vx62.Oooo0o0();
                wja3o2vx62.Oooo0o();
            } else {
                wja3o2vx62.eyd3OXAZgV();
                while (wja3o2vx62.OooO0oo()) {
                    wja3o2vx62.DxDJysLV5r();
                    String str = "";
                    while (wja3o2vx62.OooO0oo()) {
                        int Oooo00O = wja3o2vx62.Oooo00O(INNER_EFFECT_NAMES);
                        if (Oooo00O != 0) {
                            if (Oooo00O == 1) {
                                str.getClass();
                                char c = 65535;
                                switch (str.hashCode()) {
                                    case 353103893:
                                        if (str.equals("Distance")) {
                                            c = 0;
                                            break;
                                        }
                                        break;
                                    case 397447147:
                                        if (str.equals("Opacity")) {
                                            c = 1;
                                            break;
                                        }
                                        break;
                                    case 1041377119:
                                        if (str.equals("Direction")) {
                                            c = 2;
                                            break;
                                        }
                                        break;
                                    case 1379387491:
                                        if (str.equals("Shadow Color")) {
                                            c = 3;
                                            break;
                                        }
                                        break;
                                    case 1383710113:
                                        if (str.equals("Softness")) {
                                            c = 4;
                                            break;
                                        }
                                        break;
                                }
                                switch (c) {
                                    case 0:
                                        this.distance = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo0oO(wja3o2vx62, cwbn6pumkk, true);
                                        break;
                                    case 1:
                                        this.opacity = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo0oO(wja3o2vx62, cwbn6pumkk, false);
                                        break;
                                    case 2:
                                        this.direction = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo0oO(wja3o2vx62, cwbn6pumkk, false);
                                        break;
                                    case 3:
                                        this.color = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo0o(wja3o2vx62, cwbn6pumkk);
                                        break;
                                    case 4:
                                        this.radius = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo0oO(wja3o2vx62, cwbn6pumkk, true);
                                        break;
                                    default:
                                        wja3o2vx62.Oooo0o();
                                        break;
                                }
                            } else {
                                wja3o2vx62.Oooo0o0();
                                wja3o2vx62.Oooo0o();
                            }
                        } else {
                            str = wja3o2vx62.OooOo0o();
                        }
                    }
                    wja3o2vx62.OooO0O0();
                }
                wja3o2vx62.OyIbF7L6XB();
            }
        }
        C3268HISPj7KHQ7 hISPj7KHQ7 = this.color;
        if (hISPj7KHQ7 == null || (wja3o2vx622 = this.opacity) == null || (wja3o2vx623 = this.direction) == null || (wja3o2vx624 = this.distance) == null || (wja3o2vx625 = this.radius) == null) {
            return null;
        }
        return new OyIbF7L6XB(hISPj7KHQ7, wja3o2vx622, wja3o2vx623, wja3o2vx624, wja3o2vx625);
    }
}
