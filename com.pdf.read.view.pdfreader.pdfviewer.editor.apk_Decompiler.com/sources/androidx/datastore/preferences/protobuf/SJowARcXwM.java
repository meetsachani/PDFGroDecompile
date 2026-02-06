package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import oOOO0O0O.o000oOoo.C1673OooO;
import oOOO0O0O.o000oOoo.C1681OooO0oo;
import oOOO0O0O.o000oOoo.C1686OooOOO0;
import oOOO0O0O.o000oOoo.C1688OooOOOo;
import oOOO0O0O.o000oOoo.C1695OooOo0O;
import oOOO0O0O.o000oOoo.C1697OooOoO;
import oOOO0O0O.o000oOoo.C1702OooOooO;
import oOOO0O0O.o000oOoo.C1703OooOooo;
import oOOO0O0O.o000oOoo.C1710Oooo0OO;
import oOOO0O0O.o000oOoo.C1726Ooooo0o;
import oOOO0O0O.o000oOoo.C1729OooooOo;
import oOOO0O0O.o000oOoo.C1731Oooooo0;
import oOOO0O0O.o000oOoo.C1738cWbN6pumKk;

public final class SJowARcXwM implements C1729OooooOo {
    private static final int FIXED32_MULTIPLE_MASK = 3;
    private static final int FIXED64_MULTIPLE_MASK = 7;
    private static final int NEXT_TAG_UNSET = 0;
    private int endGroupTag;
    private final C1681OooO0oo input;
    private int nextTag = 0;
    private int tag;

    public SJowARcXwM(C1681OooO0oo oooO0oo) {
        Charset charset = C1703OooOooo.HISPj7KHQ7;
        this.input = oooO0oo;
        oooO0oo.DxDJysLV5r = this;
    }

    public static void Oooo0O0(int i) {
        if ((i & 3) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    public static void Oooo0OO(int i) {
        if ((i & 7) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    public final boolean BsUTWEAMAI() {
        Oooo00o(0);
        return this.input.OyIbF7L6XB();
    }

    public final void DxDJysLV5r(Object obj, C1731Oooooo0 oooooo0, C1688OooOOOo oooOOOo) {
        int OooOOOo = this.input.OooOOOo();
        C1681OooO0oo oooO0oo = this.input;
        if (oooO0oo.HISPj7KHQ7 < oooO0oo.Wja3o2vx62) {
            int SJowARcXwM = oooO0oo.SJowARcXwM(OooOOOo);
            this.input.HISPj7KHQ7++;
            oooooo0.Wja3o2vx62(obj, this, oooOOOo);
            this.input.HISPj7KHQ7(0);
            C1681OooO0oo oooO0oo2 = this.input;
            oooO0oo2.HISPj7KHQ7--;
            oooO0oo2.cWbN6pumKk(SJowARcXwM);
            return;
        }
        throw InvalidProtocolBufferException.recursionLimitExceeded();
    }

    public final int HISPj7KHQ7() {
        int i = this.nextTag;
        if (i != 0) {
            this.tag = i;
            this.nextTag = 0;
        } else {
            this.tag = this.input.OooOOOO();
        }
        int i2 = this.tag;
        if (i2 == 0 || i2 == this.endGroupTag) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    public final float OooO() {
        Oooo00o(5);
        return this.input.OooO0o();
    }

    public final void OooO00o(C1702OooOooO oooOooO) {
        int OooOOOO;
        int OooOOOO2;
        if (oooOooO instanceof C1686OooOOO0) {
            C1686OooOOO0 oooOOO0 = (C1686OooOOO0) oooOooO;
            int i = this.tag & 7;
            if (i == 1) {
                do {
                    oooOOO0.addDouble(this.input.OooO0O0());
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO2 = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO2 == this.tag);
                this.nextTag = OooOOOO2;
            } else if (i == 2) {
                int OooOOOo = this.input.OooOOOo();
                Oooo0OO(OooOOOo);
                int DxDJysLV5r = this.input.DxDJysLV5r() + OooOOOo;
                do {
                    oooOOO0.addDouble(this.input.OooO0O0());
                } while (this.input.DxDJysLV5r() < DxDJysLV5r);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int i2 = this.tag & 7;
            if (i2 == 1) {
                do {
                    oooOooO.add(Double.valueOf(this.input.OooO0O0()));
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO == this.tag);
                this.nextTag = OooOOOO;
            } else if (i2 == 2) {
                int OooOOOo2 = this.input.OooOOOo();
                Oooo0OO(OooOOOo2);
                int DxDJysLV5r2 = this.input.DxDJysLV5r() + OooOOOo2;
                do {
                    oooOooO.add(Double.valueOf(this.input.OooO0O0()));
                } while (this.input.DxDJysLV5r() < DxDJysLV5r2);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public final int OooO0O0() {
        Oooo00o(0);
        return this.input.OooO0OO();
    }

    public final void OooO0OO(C1702OooOooO oooOooO) {
        int OooOOOO;
        int OooOOOO2;
        if (oooOooO instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) oooOooO;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    oooOoO.addInt(this.input.OooO0OO());
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO2 = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO2 == this.tag);
                this.nextTag = OooOOOO2;
            } else if (i == 2) {
                int DxDJysLV5r = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooOoO.addInt(this.input.OooO0OO());
                } while (this.input.DxDJysLV5r() < DxDJysLV5r);
                Oooo00O(DxDJysLV5r);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int i2 = this.tag & 7;
            if (i2 == 0) {
                do {
                    oooOooO.add(Integer.valueOf(this.input.OooO0OO()));
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO == this.tag);
                this.nextTag = OooOOOO;
            } else if (i2 == 2) {
                int DxDJysLV5r2 = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooOooO.add(Integer.valueOf(this.input.OooO0OO()));
                } while (this.input.DxDJysLV5r() < DxDJysLV5r2);
                Oooo00O(DxDJysLV5r2);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public final Object OooO0Oo(WireFormat$FieldType wireFormat$FieldType, Class cls, C1688OooOOOo oooOOOo) {
        switch (C1673OooO.HISPj7KHQ7[wireFormat$FieldType.ordinal()]) {
            case 1:
                return Boolean.valueOf(BsUTWEAMAI());
            case 2:
                return cWbN6pumKk();
            case 3:
                return Double.valueOf(OyIbF7L6XB());
            case 4:
                return Integer.valueOf(OooO0O0());
            case 5:
                return Integer.valueOf(OooO0o0());
            case 6:
                return Long.valueOf(OooO0oO());
            case 7:
                return Float.valueOf(OooO());
            case 8:
                return Integer.valueOf(OooOO0o());
            case 9:
                return Long.valueOf(OooOOO());
            case 10:
                Oooo00o(2);
                C1731Oooooo0 Wja3o2vx62 = C1726Ooooo0o.HISPj7KHQ7().Wja3o2vx62(cls);
                C0353OooO0Oo newInstance = Wja3o2vx62.newInstance();
                DxDJysLV5r(newInstance, Wja3o2vx62, oooOOOo);
                Wja3o2vx62.makeImmutable(newInstance);
                return newInstance;
            case 11:
                return Integer.valueOf(OooOOo());
            case 12:
                return Long.valueOf(OooOo00());
            case 13:
                return Integer.valueOf(OooOo0O());
            case 14:
                return Long.valueOf(OooOo());
            case 15:
                return OooOoo0();
            case 16:
                return Integer.valueOf(OooOoo());
            case 17:
                return Long.valueOf(OooOooo());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    public final void OooO0o(C1702OooOooO oooOooO) {
        int OooOOOO;
        int OooOOOO2;
        if (oooOooO instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) oooOooO;
            int i = this.tag & 7;
            if (i == 2) {
                int OooOOOo = this.input.OooOOOo();
                Oooo0O0(OooOOOo);
                int DxDJysLV5r = this.input.DxDJysLV5r() + OooOOOo;
                do {
                    oooOoO.addInt(this.input.OooO0Oo());
                } while (this.input.DxDJysLV5r() < DxDJysLV5r);
            } else if (i == 5) {
                do {
                    oooOoO.addInt(this.input.OooO0Oo());
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO2 = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO2 == this.tag);
                this.nextTag = OooOOOO2;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int i2 = this.tag & 7;
            if (i2 == 2) {
                int OooOOOo2 = this.input.OooOOOo();
                Oooo0O0(OooOOOo2);
                int DxDJysLV5r2 = this.input.DxDJysLV5r() + OooOOOo2;
                do {
                    oooOooO.add(Integer.valueOf(this.input.OooO0Oo()));
                } while (this.input.DxDJysLV5r() < DxDJysLV5r2);
            } else if (i2 == 5) {
                do {
                    oooOooO.add(Integer.valueOf(this.input.OooO0Oo()));
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO == this.tag);
                this.nextTag = OooOOOO;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public final int OooO0o0() {
        Oooo00o(5);
        return this.input.OooO0Oo();
    }

    public final long OooO0oO() {
        Oooo00o(1);
        return this.input.OooO0o0();
    }

    public final void OooO0oo(C1702OooOooO oooOooO) {
        int OooOOOO;
        int OooOOOO2;
        if (oooOooO instanceof C1710Oooo0OO) {
            C1710Oooo0OO oooo0OO = (C1710Oooo0OO) oooOooO;
            int i = this.tag & 7;
            if (i == 1) {
                do {
                    oooo0OO.addLong(this.input.OooO0o0());
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO2 = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO2 == this.tag);
                this.nextTag = OooOOOO2;
            } else if (i == 2) {
                int OooOOOo = this.input.OooOOOo();
                Oooo0OO(OooOOOo);
                int DxDJysLV5r = this.input.DxDJysLV5r() + OooOOOo;
                do {
                    oooo0OO.addLong(this.input.OooO0o0());
                } while (this.input.DxDJysLV5r() < DxDJysLV5r);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int i2 = this.tag & 7;
            if (i2 == 1) {
                do {
                    oooOooO.add(Long.valueOf(this.input.OooO0o0()));
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO == this.tag);
                this.nextTag = OooOOOO;
            } else if (i2 == 2) {
                int OooOOOo2 = this.input.OooOOOo();
                Oooo0OO(OooOOOo2);
                int DxDJysLV5r2 = this.input.DxDJysLV5r() + OooOOOo2;
                do {
                    oooOooO.add(Long.valueOf(this.input.OooO0o0()));
                } while (this.input.DxDJysLV5r() < DxDJysLV5r2);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public final void OooOO0(C1702OooOooO oooOooO) {
        int OooOOOO;
        int OooOOOO2;
        if (oooOooO instanceof C1695OooOo0O) {
            C1695OooOo0O oooOo0O = (C1695OooOo0O) oooOooO;
            int i = this.tag & 7;
            if (i == 2) {
                int OooOOOo = this.input.OooOOOo();
                Oooo0O0(OooOOOo);
                int DxDJysLV5r = this.input.DxDJysLV5r() + OooOOOo;
                do {
                    oooOo0O.addFloat(this.input.OooO0o());
                } while (this.input.DxDJysLV5r() < DxDJysLV5r);
            } else if (i == 5) {
                do {
                    oooOo0O.addFloat(this.input.OooO0o());
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO2 = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO2 == this.tag);
                this.nextTag = OooOOOO2;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int i2 = this.tag & 7;
            if (i2 == 2) {
                int OooOOOo2 = this.input.OooOOOo();
                Oooo0O0(OooOOOo2);
                int DxDJysLV5r2 = this.input.DxDJysLV5r() + OooOOOo2;
                do {
                    oooOooO.add(Float.valueOf(this.input.OooO0o()));
                } while (this.input.DxDJysLV5r() < DxDJysLV5r2);
            } else if (i2 == 5) {
                do {
                    oooOooO.add(Float.valueOf(this.input.OooO0o()));
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO == this.tag);
                this.nextTag = OooOOOO;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public final void OooOO0O(C1702OooOooO oooOooO, C1731Oooooo0 oooooo0, C1688OooOOOo oooOOOo) {
        int OooOOOO;
        int i = this.tag;
        if ((i & 7) == 3) {
            do {
                C0353OooO0Oo newInstance = oooooo0.newInstance();
                eyd3OXAZgV(newInstance, oooooo0, oooOOOo);
                oooooo0.makeImmutable(newInstance);
                oooOooO.add(newInstance);
                if (!this.input.BsUTWEAMAI() && this.nextTag == 0) {
                    OooOOOO = this.input.OooOOOO();
                } else {
                    return;
                }
            } while (OooOOOO == i);
            this.nextTag = OooOOOO;
            return;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    public final int OooOO0o() {
        Oooo00o(0);
        return this.input.OooO0oO();
    }

    public final long OooOOO() {
        Oooo00o(0);
        return this.input.OooO0oo();
    }

    public final void OooOOO0(C1702OooOooO oooOooO) {
        int OooOOOO;
        int OooOOOO2;
        if (oooOooO instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) oooOooO;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    oooOoO.addInt(this.input.OooO0oO());
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO2 = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO2 == this.tag);
                this.nextTag = OooOOOO2;
            } else if (i == 2) {
                int DxDJysLV5r = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooOoO.addInt(this.input.OooO0oO());
                } while (this.input.DxDJysLV5r() < DxDJysLV5r);
                Oooo00O(DxDJysLV5r);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int i2 = this.tag & 7;
            if (i2 == 0) {
                do {
                    oooOooO.add(Integer.valueOf(this.input.OooO0oO()));
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO == this.tag);
                this.nextTag = OooOOOO;
            } else if (i2 == 2) {
                int DxDJysLV5r2 = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooOooO.add(Integer.valueOf(this.input.OooO0oO()));
                } while (this.input.DxDJysLV5r() < DxDJysLV5r2);
                Oooo00O(DxDJysLV5r2);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public final void OooOOOO(C1702OooOooO oooOooO) {
        int OooOOOO;
        int OooOOOO2;
        if (oooOooO instanceof C1710Oooo0OO) {
            C1710Oooo0OO oooo0OO = (C1710Oooo0OO) oooOooO;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    oooo0OO.addLong(this.input.OooO0oo());
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO2 = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO2 == this.tag);
                this.nextTag = OooOOOO2;
            } else if (i == 2) {
                int DxDJysLV5r = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooo0OO.addLong(this.input.OooO0oo());
                } while (this.input.DxDJysLV5r() < DxDJysLV5r);
                Oooo00O(DxDJysLV5r);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int i2 = this.tag & 7;
            if (i2 == 0) {
                do {
                    oooOooO.add(Long.valueOf(this.input.OooO0oo()));
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO == this.tag);
                this.nextTag = OooOOOO;
            } else if (i2 == 2) {
                int DxDJysLV5r2 = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooOooO.add(Long.valueOf(this.input.OooO0oo()));
                } while (this.input.DxDJysLV5r() < DxDJysLV5r2);
                Oooo00O(DxDJysLV5r2);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0054, code lost:
        if (Oooo0() != false) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005c, code lost:
        throw new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException(r7);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0050 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOOo(androidx.datastore.preferences.protobuf.MapFieldLite r9, oOOO0O0O.o000oOoo.C1704Oooo r10, oOOO0O0O.o000oOoo.C1688OooOOOo r11) {
        /*
            r8 = this;
            r0 = 2
            r8.Oooo00o(r0)
            oOOO0O0O.o000oOoo.OooO0oo r1 = r8.input
            int r1 = r1.OooOOOo()
            oOOO0O0O.o000oOoo.OooO0oo r2 = r8.input
            int r1 = r2.SJowARcXwM(r1)
            java.lang.Object r2 = r10.Wja3o2vx62
            java.lang.Object r3 = r10.DxDJysLV5r
            r4 = r3
        L_0x0015:
            int r5 = r8.HISPj7KHQ7()     // Catch:{ all -> 0x003b }
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L_0x005d
            oOOO0O0O.o000oOoo.OooO0oo r6 = r8.input     // Catch:{ all -> 0x003b }
            boolean r6 = r6.BsUTWEAMAI()     // Catch:{ all -> 0x003b }
            if (r6 == 0) goto L_0x0027
            goto L_0x005d
        L_0x0027:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L_0x0048
            if (r5 == r0) goto L_0x003d
            boolean r5 = r8.Oooo0()     // Catch:{ InvalidWireTypeException -> 0x0050 }
            if (r5 == 0) goto L_0x0035
            goto L_0x0015
        L_0x0035:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r5 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch:{ InvalidWireTypeException -> 0x0050 }
            r5.<init>((java.lang.String) r7)     // Catch:{ InvalidWireTypeException -> 0x0050 }
            throw r5     // Catch:{ InvalidWireTypeException -> 0x0050 }
        L_0x003b:
            r9 = move-exception
            goto L_0x0066
        L_0x003d:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r5 = r10.eyd3OXAZgV     // Catch:{ InvalidWireTypeException -> 0x0050 }
            java.lang.Class r6 = r3.getClass()     // Catch:{ InvalidWireTypeException -> 0x0050 }
            java.lang.Object r4 = r8.OooO0Oo(r5, r6, r11)     // Catch:{ InvalidWireTypeException -> 0x0050 }
            goto L_0x0015
        L_0x0048:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r5 = r10.HISPj7KHQ7     // Catch:{ InvalidWireTypeException -> 0x0050 }
            r6 = 0
            java.lang.Object r2 = r8.OooO0Oo(r5, r6, r6)     // Catch:{ InvalidWireTypeException -> 0x0050 }
            goto L_0x0015
        L_0x0050:
            boolean r5 = r8.Oooo0()     // Catch:{ all -> 0x003b }
            if (r5 == 0) goto L_0x0057
            goto L_0x0015
        L_0x0057:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r9 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch:{ all -> 0x003b }
            r9.<init>((java.lang.String) r7)     // Catch:{ all -> 0x003b }
            throw r9     // Catch:{ all -> 0x003b }
        L_0x005d:
            r9.put(r2, r4)     // Catch:{ all -> 0x003b }
            oOOO0O0O.o000oOoo.OooO0oo r9 = r8.input
            r9.cWbN6pumKk(r1)
            return
        L_0x0066:
            oOOO0O0O.o000oOoo.OooO0oo r10 = r8.input
            r10.cWbN6pumKk(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.SJowARcXwM.OooOOOo(androidx.datastore.preferences.protobuf.MapFieldLite, oOOO0O0O.o000oOoo.Oooo, oOOO0O0O.o000oOoo.OooOOOo):void");
    }

    public final int OooOOo() {
        Oooo00o(5);
        return this.input.OooO();
    }

    public final void OooOOo0(C1702OooOooO oooOooO, C1731Oooooo0 oooooo0, C1688OooOOOo oooOOOo) {
        int OooOOOO;
        int i = this.tag;
        if ((i & 7) == 2) {
            do {
                C0353OooO0Oo newInstance = oooooo0.newInstance();
                DxDJysLV5r(newInstance, oooooo0, oooOOOo);
                oooooo0.makeImmutable(newInstance);
                oooOooO.add(newInstance);
                if (!this.input.BsUTWEAMAI() && this.nextTag == 0) {
                    OooOOOO = this.input.OooOOOO();
                } else {
                    return;
                }
            } while (OooOOOO == i);
            this.nextTag = OooOOOO;
            return;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    public final void OooOOoo(C1702OooOooO oooOooO) {
        int OooOOOO;
        int OooOOOO2;
        if (oooOooO instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) oooOooO;
            int i = this.tag & 7;
            if (i == 2) {
                int OooOOOo = this.input.OooOOOo();
                Oooo0O0(OooOOOo);
                int DxDJysLV5r = this.input.DxDJysLV5r() + OooOOOo;
                do {
                    oooOoO.addInt(this.input.OooO());
                } while (this.input.DxDJysLV5r() < DxDJysLV5r);
            } else if (i == 5) {
                do {
                    oooOoO.addInt(this.input.OooO());
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO2 = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO2 == this.tag);
                this.nextTag = OooOOOO2;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int i2 = this.tag & 7;
            if (i2 == 2) {
                int OooOOOo2 = this.input.OooOOOo();
                Oooo0O0(OooOOOo2);
                int DxDJysLV5r2 = this.input.DxDJysLV5r() + OooOOOo2;
                do {
                    oooOooO.add(Integer.valueOf(this.input.OooO()));
                } while (this.input.DxDJysLV5r() < DxDJysLV5r2);
            } else if (i2 == 5) {
                do {
                    oooOooO.add(Integer.valueOf(this.input.OooO()));
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO == this.tag);
                this.nextTag = OooOOOO;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public final long OooOo() {
        Oooo00o(0);
        return this.input.OooOO0o();
    }

    public final void OooOo0(C1702OooOooO oooOooO) {
        int OooOOOO;
        int OooOOOO2;
        if (oooOooO instanceof C1710Oooo0OO) {
            C1710Oooo0OO oooo0OO = (C1710Oooo0OO) oooOooO;
            int i = this.tag & 7;
            if (i == 1) {
                do {
                    oooo0OO.addLong(this.input.OooOO0());
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO2 = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO2 == this.tag);
                this.nextTag = OooOOOO2;
            } else if (i == 2) {
                int OooOOOo = this.input.OooOOOo();
                Oooo0OO(OooOOOo);
                int DxDJysLV5r = this.input.DxDJysLV5r() + OooOOOo;
                do {
                    oooo0OO.addLong(this.input.OooOO0());
                } while (this.input.DxDJysLV5r() < DxDJysLV5r);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int i2 = this.tag & 7;
            if (i2 == 1) {
                do {
                    oooOooO.add(Long.valueOf(this.input.OooOO0()));
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO == this.tag);
                this.nextTag = OooOOOO;
            } else if (i2 == 2) {
                int OooOOOo2 = this.input.OooOOOo();
                Oooo0OO(OooOOOo2);
                int DxDJysLV5r2 = this.input.DxDJysLV5r() + OooOOOo2;
                do {
                    oooOooO.add(Long.valueOf(this.input.OooOO0()));
                } while (this.input.DxDJysLV5r() < DxDJysLV5r2);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public final long OooOo00() {
        Oooo00o(1);
        return this.input.OooOO0();
    }

    public final int OooOo0O() {
        Oooo00o(0);
        return this.input.OooOO0O();
    }

    public final void OooOo0o(C1702OooOooO oooOooO) {
        int OooOOOO;
        int OooOOOO2;
        if (oooOooO instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) oooOooO;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    oooOoO.addInt(this.input.OooOO0O());
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO2 = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO2 == this.tag);
                this.nextTag = OooOOOO2;
            } else if (i == 2) {
                int DxDJysLV5r = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooOoO.addInt(this.input.OooOO0O());
                } while (this.input.DxDJysLV5r() < DxDJysLV5r);
                Oooo00O(DxDJysLV5r);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int i2 = this.tag & 7;
            if (i2 == 0) {
                do {
                    oooOooO.add(Integer.valueOf(this.input.OooOO0O()));
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO == this.tag);
                this.nextTag = OooOOOO;
            } else if (i2 == 2) {
                int DxDJysLV5r2 = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooOooO.add(Integer.valueOf(this.input.OooOO0O()));
                } while (this.input.DxDJysLV5r() < DxDJysLV5r2);
                Oooo00O(DxDJysLV5r2);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public final String OooOoO() {
        Oooo00o(2);
        return this.input.OooOOO0();
    }

    public final void OooOoO0(C1702OooOooO oooOooO) {
        int OooOOOO;
        int OooOOOO2;
        if (oooOooO instanceof C1710Oooo0OO) {
            C1710Oooo0OO oooo0OO = (C1710Oooo0OO) oooOooO;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    oooo0OO.addLong(this.input.OooOO0o());
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO2 = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO2 == this.tag);
                this.nextTag = OooOOOO2;
            } else if (i == 2) {
                int DxDJysLV5r = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooo0OO.addLong(this.input.OooOO0o());
                } while (this.input.DxDJysLV5r() < DxDJysLV5r);
                Oooo00O(DxDJysLV5r);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int i2 = this.tag & 7;
            if (i2 == 0) {
                do {
                    oooOooO.add(Long.valueOf(this.input.OooOO0o()));
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO == this.tag);
                this.nextTag = OooOOOO;
            } else if (i2 == 2) {
                int DxDJysLV5r2 = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooOooO.add(Long.valueOf(this.input.OooOO0o()));
                } while (this.input.DxDJysLV5r() < DxDJysLV5r2);
                Oooo00O(DxDJysLV5r2);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public final void OooOoOO(C1702OooOooO oooOooO, boolean z) {
        int OooOOOO;
        if ((this.tag & 7) == 2) {
            do {
                oooOooO.add(z ? OooOoo0() : OooOoO());
                if (!this.input.BsUTWEAMAI()) {
                    OooOOOO = this.input.OooOOOO();
                } else {
                    return;
                }
            } while (OooOOOO == this.tag);
            this.nextTag = OooOOOO;
            return;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    public final int OooOoo() {
        Oooo00o(0);
        return this.input.OooOOOo();
    }

    public final String OooOoo0() {
        Oooo00o(2);
        return this.input.OooOOO();
    }

    public final void OooOooO(C1702OooOooO oooOooO) {
        int OooOOOO;
        int OooOOOO2;
        if (oooOooO instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) oooOooO;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    oooOoO.addInt(this.input.OooOOOo());
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO2 = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO2 == this.tag);
                this.nextTag = OooOOOO2;
            } else if (i == 2) {
                int DxDJysLV5r = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooOoO.addInt(this.input.OooOOOo());
                } while (this.input.DxDJysLV5r() < DxDJysLV5r);
                Oooo00O(DxDJysLV5r);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int i2 = this.tag & 7;
            if (i2 == 0) {
                do {
                    oooOooO.add(Integer.valueOf(this.input.OooOOOo()));
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO == this.tag);
                this.nextTag = OooOOOO;
            } else if (i2 == 2) {
                int DxDJysLV5r2 = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooOooO.add(Integer.valueOf(this.input.OooOOOo()));
                } while (this.input.DxDJysLV5r() < DxDJysLV5r2);
                Oooo00O(DxDJysLV5r2);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public final long OooOooo() {
        Oooo00o(0);
        return this.input.OooOOo0();
    }

    public final boolean Oooo0() {
        int i;
        if (this.input.BsUTWEAMAI() || (i = this.tag) == this.endGroupTag) {
            return false;
        }
        return this.input.OooOOo(i);
    }

    public final void Oooo000(C1702OooOooO oooOooO) {
        int OooOOOO;
        int OooOOOO2;
        if (oooOooO instanceof C1710Oooo0OO) {
            C1710Oooo0OO oooo0OO = (C1710Oooo0OO) oooOooO;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    oooo0OO.addLong(this.input.OooOOo0());
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO2 = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO2 == this.tag);
                this.nextTag = OooOOOO2;
            } else if (i == 2) {
                int DxDJysLV5r = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooo0OO.addLong(this.input.OooOOo0());
                } while (this.input.DxDJysLV5r() < DxDJysLV5r);
                Oooo00O(DxDJysLV5r);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int i2 = this.tag & 7;
            if (i2 == 0) {
                do {
                    oooOooO.add(Long.valueOf(this.input.OooOOo0()));
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO == this.tag);
                this.nextTag = OooOOOO;
            } else if (i2 == 2) {
                int DxDJysLV5r2 = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooOooO.add(Long.valueOf(this.input.OooOOo0()));
                } while (this.input.DxDJysLV5r() < DxDJysLV5r2);
                Oooo00O(DxDJysLV5r2);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public final void Oooo00O(int i) {
        if (this.input.DxDJysLV5r() != i) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public final void Oooo00o(int i) {
        if ((this.tag & 7) != i) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    public final double OyIbF7L6XB() {
        Oooo00o(1);
        return this.input.OooO0O0();
    }

    public final void R7N8DF4OVS(C1702OooOooO oooOooO) {
        int OooOOOO;
        int OooOOOO2;
        if (oooOooO instanceof C1738cWbN6pumKk) {
            C1738cWbN6pumKk cwbn6pumkk = (C1738cWbN6pumKk) oooOooO;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    cwbn6pumkk.addBoolean(this.input.OyIbF7L6XB());
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO2 = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO2 == this.tag);
                this.nextTag = OooOOOO2;
            } else if (i == 2) {
                int DxDJysLV5r = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    cwbn6pumkk.addBoolean(this.input.OyIbF7L6XB());
                } while (this.input.DxDJysLV5r() < DxDJysLV5r);
                Oooo00O(DxDJysLV5r);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int i2 = this.tag & 7;
            if (i2 == 0) {
                do {
                    oooOooO.add(Boolean.valueOf(this.input.OyIbF7L6XB()));
                    if (!this.input.BsUTWEAMAI()) {
                        OooOOOO = this.input.OooOOOO();
                    } else {
                        return;
                    }
                } while (OooOOOO == this.tag);
                this.nextTag = OooOOOO;
            } else if (i2 == 2) {
                int DxDJysLV5r2 = this.input.DxDJysLV5r() + this.input.OooOOOo();
                do {
                    oooOooO.add(Boolean.valueOf(this.input.OyIbF7L6XB()));
                } while (this.input.DxDJysLV5r() < DxDJysLV5r2);
                Oooo00O(DxDJysLV5r2);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public final void SJowARcXwM(C1702OooOooO oooOooO) {
        int OooOOOO;
        if ((this.tag & 7) == 2) {
            do {
                oooOooO.add(cWbN6pumKk());
                if (!this.input.BsUTWEAMAI()) {
                    OooOOOO = this.input.OooOOOO();
                } else {
                    return;
                }
            } while (OooOOOO == this.tag);
            this.nextTag = OooOOOO;
            return;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    public final int Wja3o2vx62() {
        return this.tag;
    }

    public final ByteString cWbN6pumKk() {
        Oooo00o(2);
        return this.input.OooO00o();
    }

    public final void eyd3OXAZgV(Object obj, C1731Oooooo0 oooooo0, C1688OooOOOo oooOOOo) {
        int i = this.endGroupTag;
        this.endGroupTag = ((this.tag >>> 3) << 3) | 4;
        try {
            oooooo0.Wja3o2vx62(obj, this, oooOOOo);
            if (this.tag != this.endGroupTag) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } finally {
            this.endGroupTag = i;
        }
    }
}
