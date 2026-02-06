package oOOO0O0O.OooOooO;

import android.content.res.TypedArray;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O000.C1890Oooo0o;
import oOOO0O0O.o00O000.C1894OoooO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oo0Oo.C3272OooO0Oo;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOo0O.C4209o0ooOO0;
import oOOO0O0O.o0OOo0O.o0000Ooo;
import oOOO0O0O.o0o0OOO.C6283Wja3o2vx62;
import oOOO0O0O.oO0OOoO0.C7882Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.o000oOoO;

/* renamed from: oOOO0O0O.OooOooO.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C0501eyd3OXAZgV implements C1890Oooo0o, C3272OooO0Oo, C4209o0ooOO0 {
    public Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0501eyd3OXAZgV(int i, boolean z) {
        this.o0000OO0 = i;
    }

    public boolean BsUTWEAMAI() {
        List list = (List) this.o0000OO;
        if (!list.isEmpty()) {
            return list.size() == 1 && ((C3312HISPj7KHQ7) list.get(0)).cWbN6pumKk();
        }
        return true;
    }

    public List DxDJysLV5r() {
        return (List) this.o0000OO;
    }

    public abstract C0501eyd3OXAZgV OooO();

    public void OooO00o(C8825OooOOO0 oooOOO0) {
        if (!((Class) this.o0000OO).isInstance(oooOOO0)) {
            throw new IllegalStateException("unexpected object: ".concat(oooOOO0.getClass().getName()));
        }
    }

    public C0501eyd3OXAZgV OooO0O0(TypedArray typedArray) {
        boolean hasValue = typedArray.hasValue(3);
        C6283Wja3o2vx62 wja3o2vx62 = (C6283Wja3o2vx62) this.o0000OO;
        if (hasValue) {
            wja3o2vx62.OooO0o0 = typedArray.getBoolean(3, wja3o2vx62.OooO0o0);
        }
        if (typedArray.hasValue(0)) {
            wja3o2vx62.OooO0o = typedArray.getBoolean(0, wja3o2vx62.OooO0o);
        }
        if (typedArray.hasValue(1)) {
            wja3o2vx62.BsUTWEAMAI = (((int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(1, 0.3f))) * 255.0f)) << 24) | (wja3o2vx62.BsUTWEAMAI & 16777215);
        }
        if (typedArray.hasValue(11)) {
            wja3o2vx62.DxDJysLV5r = (((int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(11, 1.0f))) * 255.0f)) << 24) | (wja3o2vx62.DxDJysLV5r & 16777215);
        }
        if (typedArray.hasValue(7)) {
            long j = (long) typedArray.getInt(7, (int) wja3o2vx62.OooOO0);
            if (j >= 0) {
                wja3o2vx62.OooOO0 = j;
            } else {
                throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "Given a negative duration: "));
            }
        }
        if (typedArray.hasValue(14)) {
            wja3o2vx62.OooO0oo = typedArray.getInt(14, wja3o2vx62.OooO0oo);
        }
        if (typedArray.hasValue(15)) {
            long j2 = (long) typedArray.getInt(15, (int) wja3o2vx62.OooOO0O);
            if (j2 >= 0) {
                wja3o2vx62.OooOO0O = j2;
            } else {
                throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j2, "Given a negative repeat delay: "));
            }
        }
        if (typedArray.hasValue(16)) {
            wja3o2vx62.OooO = typedArray.getInt(16, wja3o2vx62.OooO);
        }
        if (typedArray.hasValue(18)) {
            long j3 = (long) typedArray.getInt(18, (int) wja3o2vx62.OooOO0o);
            if (j3 >= 0) {
                wja3o2vx62.OooOO0o = j3;
            } else {
                throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j3, "Given a negative start delay: "));
            }
        }
        if (typedArray.hasValue(5)) {
            int i = typedArray.getInt(5, wja3o2vx62.eyd3OXAZgV);
            if (i == 1) {
                wja3o2vx62.eyd3OXAZgV = 1;
            } else if (i == 2) {
                wja3o2vx62.eyd3OXAZgV = 2;
            } else if (i != 3) {
                wja3o2vx62.eyd3OXAZgV = 0;
            } else {
                wja3o2vx62.eyd3OXAZgV = 3;
            }
        }
        if (typedArray.hasValue(17)) {
            if (typedArray.getInt(17, wja3o2vx62.R7N8DF4OVS) != 1) {
                wja3o2vx62.R7N8DF4OVS = 0;
            } else {
                wja3o2vx62.R7N8DF4OVS = 1;
            }
        }
        if (typedArray.hasValue(6)) {
            float f = typedArray.getFloat(6, wja3o2vx62.OooO0OO);
            if (f >= 0.0f) {
                wja3o2vx62.OooO0OO = f;
            } else {
                throw new IllegalArgumentException("Given invalid dropoff value: " + f);
            }
        }
        if (typedArray.hasValue(9)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(9, wja3o2vx62.cWbN6pumKk);
            if (dimensionPixelSize >= 0) {
                wja3o2vx62.cWbN6pumKk = dimensionPixelSize;
            } else {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(dimensionPixelSize, "Given invalid width: "));
            }
        }
        if (typedArray.hasValue(8)) {
            int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, wja3o2vx62.SJowARcXwM);
            if (dimensionPixelSize2 >= 0) {
                wja3o2vx62.SJowARcXwM = dimensionPixelSize2;
            } else {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(dimensionPixelSize2, "Given invalid height: "));
            }
        }
        if (typedArray.hasValue(13)) {
            float f2 = typedArray.getFloat(13, wja3o2vx62.OooO0O0);
            if (f2 >= 0.0f) {
                wja3o2vx62.OooO0O0 = f2;
            } else {
                throw new IllegalArgumentException("Given invalid intensity value: " + f2);
            }
        }
        if (typedArray.hasValue(20)) {
            float f3 = typedArray.getFloat(20, wja3o2vx62.OyIbF7L6XB);
            if (f3 >= 0.0f) {
                wja3o2vx62.OyIbF7L6XB = f3;
            } else {
                throw new IllegalArgumentException("Given invalid width ratio: " + f3);
            }
        }
        if (typedArray.hasValue(10)) {
            float f4 = typedArray.getFloat(10, wja3o2vx62.OooO00o);
            if (f4 >= 0.0f) {
                wja3o2vx62.OooO00o = f4;
            } else {
                throw new IllegalArgumentException("Given invalid height ratio: " + f4);
            }
        }
        if (typedArray.hasValue(19)) {
            wja3o2vx62.OooO0Oo = typedArray.getFloat(19, wja3o2vx62.OooO0Oo);
        }
        return OooO();
    }

    public C0501eyd3OXAZgV OooO0OO(TypedArray typedArray) {
        boolean hasValue = typedArray.hasValue(3);
        C7882Wja3o2vx62 wja3o2vx62 = (C7882Wja3o2vx62) this.o0000OO;
        if (hasValue) {
            wja3o2vx62.OooO0o0 = typedArray.getBoolean(3, wja3o2vx62.OooO0o0);
        }
        if (typedArray.hasValue(0)) {
            wja3o2vx62.OooO0o = typedArray.getBoolean(0, wja3o2vx62.OooO0o);
        }
        if (typedArray.hasValue(1)) {
            wja3o2vx62.BsUTWEAMAI = (((int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(1, 0.5f))) * 255.0f)) << 24) | (wja3o2vx62.BsUTWEAMAI & 16777215);
        }
        if (typedArray.hasValue(11)) {
            wja3o2vx62.DxDJysLV5r = (((int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(11, 1.0f))) * 255.0f)) << 24) | (wja3o2vx62.DxDJysLV5r & 16777215);
        }
        if (typedArray.hasValue(7)) {
            long j = (long) typedArray.getInt(7, (int) wja3o2vx62.OooOO0);
            if (j >= 0) {
                wja3o2vx62.OooOO0 = j;
            } else {
                throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "Given a negative duration: "));
            }
        }
        if (typedArray.hasValue(14)) {
            wja3o2vx62.OooO0oo = typedArray.getInt(14, wja3o2vx62.OooO0oo);
        }
        if (typedArray.hasValue(15)) {
            long j2 = (long) typedArray.getInt(15, (int) wja3o2vx62.OooOO0O);
            if (j2 >= 0) {
                wja3o2vx62.OooOO0O = j2;
            } else {
                throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j2, "Given a negative repeat delay: "));
            }
        }
        if (typedArray.hasValue(16)) {
            wja3o2vx62.OooO = typedArray.getInt(16, wja3o2vx62.OooO);
        }
        if (typedArray.hasValue(18)) {
            long j3 = (long) typedArray.getInt(18, (int) wja3o2vx62.OooOO0o);
            if (j3 >= 0) {
                wja3o2vx62.OooOO0o = j3;
            } else {
                throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j3, "Given a negative start delay: "));
            }
        }
        if (typedArray.hasValue(5)) {
            int i = typedArray.getInt(5, wja3o2vx62.eyd3OXAZgV);
            if (i == 1) {
                wja3o2vx62.eyd3OXAZgV = 1;
            } else if (i == 2) {
                wja3o2vx62.eyd3OXAZgV = 2;
            } else if (i != 3) {
                wja3o2vx62.eyd3OXAZgV = 0;
            } else {
                wja3o2vx62.eyd3OXAZgV = 3;
            }
        }
        if (typedArray.hasValue(17)) {
            if (typedArray.getInt(17, wja3o2vx62.R7N8DF4OVS) != 1) {
                wja3o2vx62.R7N8DF4OVS = 0;
            } else {
                wja3o2vx62.R7N8DF4OVS = 1;
            }
        }
        if (typedArray.hasValue(6)) {
            float f = typedArray.getFloat(6, wja3o2vx62.OooO0OO);
            if (f >= 0.0f) {
                wja3o2vx62.OooO0OO = f;
            } else {
                throw new IllegalArgumentException("Given invalid dropoff value: " + f);
            }
        }
        if (typedArray.hasValue(9)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(9, wja3o2vx62.cWbN6pumKk);
            if (dimensionPixelSize >= 0) {
                wja3o2vx62.cWbN6pumKk = dimensionPixelSize;
            } else {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(dimensionPixelSize, "Given invalid width: "));
            }
        }
        if (typedArray.hasValue(8)) {
            int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, wja3o2vx62.SJowARcXwM);
            if (dimensionPixelSize2 >= 0) {
                wja3o2vx62.SJowARcXwM = dimensionPixelSize2;
            } else {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(dimensionPixelSize2, "Given invalid height: "));
            }
        }
        if (typedArray.hasValue(13)) {
            float f2 = typedArray.getFloat(13, wja3o2vx62.OooO0O0);
            if (f2 >= 0.0f) {
                wja3o2vx62.OooO0O0 = f2;
            } else {
                throw new IllegalArgumentException("Given invalid intensity value: " + f2);
            }
        }
        if (typedArray.hasValue(20)) {
            float f3 = typedArray.getFloat(20, wja3o2vx62.OyIbF7L6XB);
            if (f3 >= 0.0f) {
                wja3o2vx62.OyIbF7L6XB = f3;
            } else {
                throw new IllegalArgumentException("Given invalid width ratio: " + f3);
            }
        }
        if (typedArray.hasValue(10)) {
            float f4 = typedArray.getFloat(10, wja3o2vx62.OooO00o);
            if (f4 >= 0.0f) {
                wja3o2vx62.OooO00o = f4;
            } else {
                throw new IllegalArgumentException("Given invalid height ratio: " + f4);
            }
        }
        if (typedArray.hasValue(19)) {
            wja3o2vx62.OooO0Oo = typedArray.getFloat(19, wja3o2vx62.OooO0Oo);
        }
        return OooOO0();
    }

    public C8825OooOOO0 OooO0Oo(byte[] bArr) {
        C8825OooOOO0 OooO0oo = C8825OooOOO0.OooO0oo(bArr);
        OooO00o(OooO0oo);
        return OooO0oo;
    }

    public C8825OooOOO0 OooO0o(o000oOoO o000oooo) {
        throw new IllegalStateException("unexpected implicit primitive encoding");
    }

    public C8825OooOOO0 OooO0o0(C8827OooOOOo oooOOOo) {
        throw new IllegalStateException("unexpected implicit constructed encoding");
    }

    public abstract String OooO0oO();

    public C8825OooOOO0 OooO0oo(C8833OooOo00 oooOo00, boolean z) {
        if (128 == oooOo00.o0000OO) {
            C8825OooOOO0 OooOO0o = oooOo00.OooOO0o(z, this);
            OooO00o(OooOO0o);
            return OooOO0o;
        }
        throw new IllegalStateException("this method only valid for CONTEXT_SPECIFIC tags");
    }

    public abstract C0501eyd3OXAZgV OooOO0();

    public boolean OooOO0O(int i) {
        return ((C4159OooOo0o) this).OoooOOo().Wja3o2vx62(i);
    }

    public boolean OooOO0o() {
        C4159OooOo0o oooOo0o = (C4159OooOo0o) this;
        C4204o00000oO Oooooo = oooOo0o.Oooooo();
        return !Oooooo.OooO0oo() && Oooooo.OooO0o0(oooOo0o.OooooO0(), (o0000Ooo) this.o0000OO, 0).o0000o0O;
    }

    public boolean OooOOO() {
        C4159OooOo0o oooOo0o = (C4159OooOo0o) this;
        C4204o00000oO Oooooo = oooOo0o.Oooooo();
        return !Oooooo.OooO0oo() && Oooooo.OooO0o0(oooOo0o.OooooO0(), (o0000Ooo) this.o0000OO, 0).o0000o0;
    }

    public boolean OooOOO0() {
        C4159OooOo0o oooOo0o = (C4159OooOo0o) this;
        C4204o00000oO Oooooo = oooOo0o.Oooooo();
        return !Oooooo.OooO0oo() && Oooooo.OooO0o0(oooOo0o.OooooO0(), (o0000Ooo) this.o0000OO, 0).Wja3o2vx62();
    }

    public abstract void OooOOOO(int i, long j);

    public void OooOOOo() {
        int i;
        int i2;
        C4159OooOo0o oooOo0o = (C4159OooOo0o) this;
        if (!oooOo0o.Oooooo().OooO0oo() && !oooOo0o.oo0o0Oo()) {
            C4204o00000oO Oooooo = oooOo0o.Oooooo();
            if (Oooooo.OooO0oo()) {
                i = -1;
            } else {
                int OooooO0 = oooOo0o.OooooO0();
                int oo000o = oooOo0o.oo000o();
                if (oo000o == 1) {
                    oo000o = 0;
                }
                i = Oooooo.BsUTWEAMAI(OooooO0, oo000o, oooOo0o.o0ooOOo());
            }
            if (i != -1) {
                C4204o00000oO Oooooo2 = oooOo0o.Oooooo();
                if (Oooooo2.OooO0oo()) {
                    i2 = -1;
                } else {
                    int OooooO02 = oooOo0o.OooooO0();
                    int oo000o2 = oooOo0o.oo000o();
                    if (oo000o2 == 1) {
                        oo000o2 = 0;
                    }
                    i2 = Oooooo2.BsUTWEAMAI(OooooO02, oo000o2, oooOo0o.o0ooOOo());
                }
                if (i2 != -1) {
                    if (i2 == oooOo0o.OooooO0()) {
                        oooOo0o.o0000Oo();
                        oooOo0o.o00000O(C.TIME_UNSET, oooOo0o.OooooO0(), true);
                        return;
                    }
                    oooOo0o.o0000Oo();
                    oooOo0o.o00000O(C.TIME_UNSET, i2, false);
                }
            } else if (OooOOO0() && OooOO0o()) {
                int OooooO03 = oooOo0o.OooooO0();
                oooOo0o.o0000Oo();
                oooOo0o.o00000O(C.TIME_UNSET, OooooO03, false);
            }
        }
    }

    public void OooOOo() {
        int i;
        int i2;
        int i3;
        C4159OooOo0o oooOo0o = (C4159OooOo0o) this;
        if (!oooOo0o.Oooooo().OooO0oo() && !oooOo0o.oo0o0Oo()) {
            C4204o00000oO Oooooo = oooOo0o.Oooooo();
            if (Oooooo.OooO0oo()) {
                i = -1;
            } else {
                int OooooO0 = oooOo0o.OooooO0();
                int oo000o = oooOo0o.oo000o();
                if (oo000o == 1) {
                    oo000o = 0;
                }
                i = Oooooo.OooO0OO(OooooO0, oo000o, oooOo0o.o0ooOOo());
            }
            boolean z = i != -1;
            if (!OooOOO0() || OooOOO()) {
                if (z) {
                    long OooooOo = oooOo0o.OooooOo();
                    oooOo0o.o0000Oo();
                    if (OooooOo <= 3000) {
                        C4204o00000oO Oooooo2 = oooOo0o.Oooooo();
                        if (Oooooo2.OooO0oo()) {
                            i2 = -1;
                        } else {
                            int OooooO02 = oooOo0o.OooooO0();
                            int oo000o2 = oooOo0o.oo000o();
                            if (oo000o2 == 1) {
                                oo000o2 = 0;
                            }
                            i2 = Oooooo2.OooO0OO(OooooO02, oo000o2, oooOo0o.o0ooOOo());
                        }
                        if (i2 != -1) {
                            if (i2 == oooOo0o.OooooO0()) {
                                oooOo0o.o0000Oo();
                                oooOo0o.o00000O(C.TIME_UNSET, oooOo0o.OooooO0(), true);
                                return;
                            }
                            oooOo0o.o0000Oo();
                            oooOo0o.o00000O(C.TIME_UNSET, i2, false);
                            return;
                        }
                        return;
                    }
                }
                int OooooO03 = oooOo0o.OooooO0();
                oooOo0o.o0000Oo();
                oooOo0o.o00000O(0, OooooO03, false);
            } else if (z) {
                C4204o00000oO Oooooo3 = oooOo0o.Oooooo();
                if (Oooooo3.OooO0oo()) {
                    i3 = -1;
                } else {
                    int OooooO04 = oooOo0o.OooooO0();
                    int oo000o3 = oooOo0o.oo000o();
                    if (oo000o3 == 1) {
                        oo000o3 = 0;
                    }
                    i3 = Oooooo3.OooO0OO(OooooO04, oo000o3, oooOo0o.o0ooOOo());
                }
                if (i3 != -1) {
                    if (i3 == oooOo0o.OooooO0()) {
                        oooOo0o.o0000Oo();
                        oooOo0o.o00000O(C.TIME_UNSET, oooOo0o.OooooO0(), true);
                        return;
                    }
                    oooOo0o.o0000Oo();
                    oooOo0o.o00000O(C.TIME_UNSET, i3, false);
                }
            }
        }
    }

    public void OooOOo0(long j) {
        C4159OooOo0o oooOo0o = (C4159OooOo0o) this;
        long OooooOo = oooOo0o.OooooOo() + j;
        long o0OoOo0 = oooOo0o.o0OoOo0();
        if (o0OoOo0 != C.TIME_UNSET) {
            OooooOo = Math.min(OooooOo, o0OoOo0);
        }
        long max = Math.max(OooooOo, 0);
        int OooooO0 = oooOo0o.OooooO0();
        oooOo0o.o0000Oo();
        oooOo0o.o00000O(max, OooooO0, false);
    }

    public C7882Wja3o2vx62 OyIbF7L6XB() {
        C7882Wja3o2vx62 wja3o2vx62 = (C7882Wja3o2vx62) this.o0000OO;
        int i = wja3o2vx62.R7N8DF4OVS;
        int[] iArr = wja3o2vx62.Wja3o2vx62;
        if (i != 1) {
            int i2 = wja3o2vx62.BsUTWEAMAI;
            iArr[0] = i2;
            int i3 = wja3o2vx62.DxDJysLV5r;
            iArr[1] = i3;
            iArr[2] = i3;
            iArr[3] = i2;
        } else {
            int i4 = wja3o2vx62.DxDJysLV5r;
            iArr[0] = i4;
            iArr[1] = i4;
            int i5 = wja3o2vx62.BsUTWEAMAI;
            iArr[2] = i5;
            iArr[3] = i5;
        }
        float[] fArr = wja3o2vx62.HISPj7KHQ7;
        if (i != 1) {
            fArr[0] = Math.max(((1.0f - wja3o2vx62.OooO0O0) - wja3o2vx62.OooO0OO) / 2.0f, 0.0f);
            fArr[1] = Math.max(((1.0f - wja3o2vx62.OooO0O0) - 0.001f) / 2.0f, 0.0f);
            fArr[2] = Math.min(((wja3o2vx62.OooO0O0 + 1.0f) + 0.001f) / 2.0f, 1.0f);
            fArr[3] = Math.min(((wja3o2vx62.OooO0O0 + 1.0f) + wja3o2vx62.OooO0OO) / 2.0f, 1.0f);
        } else {
            fArr[0] = 0.0f;
            fArr[1] = Math.min(wja3o2vx62.OooO0O0, 1.0f);
            fArr[2] = Math.min(wja3o2vx62.OooO0O0 + wja3o2vx62.OooO0OO, 1.0f);
            fArr[3] = 1.0f;
        }
        return wja3o2vx62;
    }

    public void R7N8DF4OVS(Bundle bundle) {
        bundle.putString(NotificationCompat.EXTRA_COMPAT_TEMPLATE, OooO0oO());
    }

    public C6283Wja3o2vx62 SJowARcXwM() {
        C6283Wja3o2vx62 wja3o2vx62 = (C6283Wja3o2vx62) this.o0000OO;
        int i = wja3o2vx62.R7N8DF4OVS;
        int[] iArr = wja3o2vx62.Wja3o2vx62;
        if (i != 1) {
            int i2 = wja3o2vx62.BsUTWEAMAI;
            iArr[0] = i2;
            int i3 = wja3o2vx62.DxDJysLV5r;
            iArr[1] = i3;
            iArr[2] = i3;
            iArr[3] = i2;
        } else {
            int i4 = wja3o2vx62.DxDJysLV5r;
            iArr[0] = i4;
            iArr[1] = i4;
            int i5 = wja3o2vx62.BsUTWEAMAI;
            iArr[2] = i5;
            iArr[3] = i5;
        }
        float[] fArr = wja3o2vx62.HISPj7KHQ7;
        if (i != 1) {
            fArr[0] = Math.max(((1.0f - wja3o2vx62.OooO0O0) - wja3o2vx62.OooO0OO) / 2.0f, 0.0f);
            fArr[1] = Math.max(((1.0f - wja3o2vx62.OooO0O0) - 0.001f) / 2.0f, 0.0f);
            fArr[2] = Math.min(((wja3o2vx62.OooO0O0 + 1.0f) + 0.001f) / 2.0f, 1.0f);
            fArr[3] = Math.min(((wja3o2vx62.OooO0O0 + 1.0f) + wja3o2vx62.OooO0OO) / 2.0f, 1.0f);
        } else {
            fArr[0] = 0.0f;
            fArr[1] = Math.min(wja3o2vx62.OooO0O0, 1.0f);
            fArr[2] = Math.min(wja3o2vx62.OooO0O0 + wja3o2vx62.OooO0OO, 1.0f);
            fArr[3] = 1.0f;
        }
        return wja3o2vx62;
    }

    public abstract void cWbN6pumKk(oOOO0O0O.o000OOO.OooOOO0 oooOOO0);

    public boolean equals(Object obj) {
        switch (this.o0000OO0) {
            case 9:
                return this == obj;
            default:
                return super.equals(obj);
        }
    }

    public String toString() {
        switch (this.o0000OO0) {
            case 4:
                StringBuilder sb = new StringBuilder();
                List list = (List) this.o0000OO;
                if (!list.isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(list.toArray()));
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C0501eyd3OXAZgV(Object obj) {
        this.o0000OO0 = 0;
        if (obj != null) {
            this.o0000OO = obj;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    public /* synthetic */ C0501eyd3OXAZgV(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public C0501eyd3OXAZgV(int i) {
        this.o0000OO0 = i;
        switch (i) {
            case 5:
                this.o0000OO = new o0000Ooo();
                return;
            case 7:
                this.o0000OO = new C6283Wja3o2vx62();
                return;
            case 8:
                this.o0000OO = new C7882Wja3o2vx62();
                return;
            default:
                this.o0000OO = new C1894OoooO();
                return;
        }
    }
}
