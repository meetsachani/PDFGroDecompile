package oOOO0O0O.oO0ooO0O;

import com.ironsource.d9;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.eyd3OXAZgV;
import kotlinx.serialization.json.internal.WriteMode;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0.C8624OooO0O0;
import oOOO0O0O.oO0ooO0.C8636OyIbF7L6XB;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oO0ooO0.C8640cWbN6pumKk;
import oOOO0O0O.oO0ooO0o.C8752eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0ooO0O.OooOoO0  reason: case insensitive filesystem */
public final class C8740OooOoO0 extends C6676OooO0o implements C8624OooO0O0 {
    @NotNull
    private final C8718OooO00o composer;
    @NotNull
    private final C8640cWbN6pumKk configuration;
    private boolean forceQuoting;
    @NotNull
    private final C8639Wja3o2vx62 json;
    @NotNull
    private final WriteMode mode;
    @Nullable
    private final C8624OooO0O0[] modeReuseCache;
    @Nullable
    private String polymorphicDiscriminator;
    @NotNull
    private final C8752eyd3OXAZgV serializersModule;

    public C8740OooOoO0(C8718OooO00o oooO00o, C8639Wja3o2vx62 wja3o2vx62, WriteMode writeMode, C8624OooO0O0[] oooO0O0Arr) {
        C8255OooO0o0.OooOOO0(oooO00o, "composer");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        C8255OooO0o0.OooOOO0(writeMode, d9.a.t);
        this.composer = oooO00o;
        this.json = wja3o2vx62;
        this.mode = writeMode;
        this.modeReuseCache = oooO0O0Arr;
        this.serializersModule = wja3o2vx62.DxDJysLV5r();
        this.configuration = wja3o2vx62.eyd3OXAZgV();
        int ordinal = writeMode.ordinal();
        if (oooO0O0Arr != null) {
            C8624OooO0O0 oooO0O0 = oooO0O0Arr[ordinal];
            if (oooO0O0 != null || oooO0O0 != this) {
                oooO0O0Arr[ordinal] = this;
            }
        }
    }

    public final C8639Wja3o2vx62 DxDJysLV5r() {
        return this.json;
    }

    public final C8752eyd3OXAZgV HISPj7KHQ7() {
        return this.serializersModule;
    }

    public final void OooO0O0(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "enumDescriptor");
        OooOo0o(serialDescriptor.BsUTWEAMAI(i));
    }

    public final Encoder OooO0OO(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        if (C8739OooOoO.HISPj7KHQ7(serialDescriptor)) {
            C8718OooO00o oooO00o = this.composer;
            if (!(oooO00o instanceof C8720OooO0OO)) {
                oooO00o = new C8720OooO0OO(oooO00o.HISPj7KHQ7, this.forceQuoting);
            }
            return new C8740OooOoO0(oooO00o, this.json, this.mode, (C8624OooO0O0[]) null);
        } else if (!serialDescriptor.isInline() || !serialDescriptor.equals(C8636OyIbF7L6XB.BsUTWEAMAI())) {
            return this;
        } else {
            C8718OooO00o oooO00o2 = this.composer;
            if (!(oooO00o2 instanceof C8719OooO0O0)) {
                oooO00o2 = new C8719OooO0O0(oooO00o2.HISPj7KHQ7, this.forceQuoting);
            }
            return new C8740OooOoO0(oooO00o2, this.json, this.mode, (C8624OooO0O0[]) null);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005a, code lost:
        if (oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, oOOO0O0O.oO0oo0oo.OooO0OO.DxDJysLV5r) == false) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0026, code lost:
        if (r3.json.eyd3OXAZgV().BsUTWEAMAI() != kotlinx.serialization.json.ClassDiscriminatorMode.NONE) goto L_0x005c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0Oo(kotlinx.serialization.KSerializer r4, java.lang.Object r5) {
        /*
            r3 = this;
            java.lang.String r0 = "serializer"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r0 = r3.json
            oOOO0O0O.oO0ooO0.cWbN6pumKk r0 = r0.eyd3OXAZgV()
            boolean r0 = r0.OooO0o0()
            if (r0 == 0) goto L_0x0016
            r4.serialize(r3, r5)
            goto L_0x00ad
        L_0x0016:
            boolean r0 = r4 instanceof oOOO0O0O.oO0ooO00.C8705Wja3o2vx62
            if (r0 == 0) goto L_0x0029
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r1 = r3.json
            oOOO0O0O.oO0ooO0.cWbN6pumKk r1 = r1.eyd3OXAZgV()
            kotlinx.serialization.json.ClassDiscriminatorMode r1 = r1.BsUTWEAMAI()
            kotlinx.serialization.json.ClassDiscriminatorMode r2 = kotlinx.serialization.json.ClassDiscriminatorMode.NONE
            if (r1 == r2) goto L_0x006d
            goto L_0x005c
        L_0x0029:
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r1 = r3.json
            oOOO0O0O.oO0ooO0.cWbN6pumKk r1 = r1.eyd3OXAZgV()
            kotlinx.serialization.json.ClassDiscriminatorMode r1 = r1.BsUTWEAMAI()
            int[] r2 = oOOO0O0O.oO0ooO0O.C8735OooOOoo.HISPj7KHQ7
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L_0x006d
            r2 = 2
            if (r1 == r2) goto L_0x006d
            r2 = 3
            if (r1 != r2) goto L_0x0067
            kotlinx.serialization.descriptors.SerialDescriptor r1 = r4.getDescriptor()
            oOOO0O0O.oO0oo0oo.OooO0O0 r1 = r1.getKind()
            oOOO0O0O.oO0oo0oo.OooO0OO r2 = oOOO0O0O.oO0oo0oo.OooO0OO.HISPj7KHQ7
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r2)
            if (r2 != 0) goto L_0x005c
            oOOO0O0O.oO0oo0oo.OooO0OO r2 = oOOO0O0O.oO0oo0oo.OooO0OO.DxDJysLV5r
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r2)
            if (r1 == 0) goto L_0x006d
        L_0x005c:
            kotlinx.serialization.descriptors.SerialDescriptor r1 = r4.getDescriptor()
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r2 = r3.json
            java.lang.String r1 = oOOO0O0O.o0000O0.DxDJysLV5r.OyIbF7L6XB(r1, r2)
            goto L_0x006e
        L_0x0067:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L_0x006d:
            r1 = 0
        L_0x006e:
            if (r0 == 0) goto L_0x00a6
            r0 = r4
            oOOO0O0O.oO0ooO00.Wja3o2vx62 r0 = (oOOO0O0O.oO0ooO00.C8705Wja3o2vx62) r0
            if (r5 == 0) goto L_0x0085
            kotlinx.serialization.KSerializer r4 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOoO(r0, r3, r5)
            kotlinx.serialization.descriptors.SerialDescriptor r0 = r4.getDescriptor()
            oOOO0O0O.oO0oo0oo.OooO0O0 r0 = r0.getKind()
            oOOO0O0O.o0000O0.DxDJysLV5r.SJowARcXwM(r0)
            goto L_0x00a6
        L_0x0085:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Value for serializer "
            r5.<init>(r0)
            kotlinx.serialization.descriptors.SerialDescriptor r4 = r4.getDescriptor()
            r5.append(r4)
            java.lang.String r4 = " should always be non-null. Please report issue to the kotlinx.serialization tracker."
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L_0x00a6:
            if (r1 == 0) goto L_0x00aa
            r3.polymorphicDiscriminator = r1
        L_0x00aa:
            r4.serialize(r3, r5)
        L_0x00ad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0ooO0O.C8740OooOoO0.OooO0Oo(kotlinx.serialization.KSerializer, java.lang.Object):void");
    }

    public final boolean OooO0o(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return this.configuration.SJowARcXwM();
    }

    public final void OooO0o0(long j) {
        if (this.forceQuoting) {
            OooOo0o(String.valueOf(j));
        } else {
            this.composer.SJowARcXwM(j);
        }
    }

    public final void OooO0oo() {
        this.composer.OyIbF7L6XB("null");
    }

    public final void OooOO0(short s) {
        if (this.forceQuoting) {
            OooOo0o(String.valueOf(s));
        } else {
            this.composer.OooO00o(s);
        }
    }

    public final void OooOO0O(boolean z) {
        if (this.forceQuoting) {
            OooOo0o(String.valueOf(z));
        } else {
            this.composer.HISPj7KHQ7.eyd3OXAZgV(String.valueOf(z));
        }
    }

    public final void OooOOO(float f) {
        if (this.forceQuoting) {
            OooOo0o(String.valueOf(f));
        } else {
            this.composer.HISPj7KHQ7.eyd3OXAZgV(String.valueOf(f));
        }
        if (this.configuration.HISPj7KHQ7()) {
            return;
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            throw Wja3o2vx62.HISPj7KHQ7(this.composer.HISPj7KHQ7.toString(), Float.valueOf(f));
        }
    }

    public final void OooOOOO(char c) {
        OooOo0o(String.valueOf(c));
    }

    public final void OooOOo(kotlinx.serialization.json.Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "element");
        OooO0Oo(eyd3OXAZgV.HISPj7KHQ7, wja3o2vx62);
    }

    public final void OooOOoo(int i) {
        if (this.forceQuoting) {
            OooOo0o(String.valueOf(i));
        } else {
            this.composer.cWbN6pumKk(i);
        }
    }

    public final void OooOo0o(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        this.composer.OooO0O0(str);
    }

    public final void OoooOoO(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        int i2 = OooOo.HISPj7KHQ7[this.mode.ordinal()];
        boolean z = true;
        if (i2 == 1) {
            if (!this.composer.HISPj7KHQ7()) {
                this.composer.R7N8DF4OVS(',');
            }
            this.composer.eyd3OXAZgV();
        } else if (i2 != 2) {
            if (i2 != 3) {
                if (!this.composer.HISPj7KHQ7()) {
                    this.composer.R7N8DF4OVS(',');
                }
                this.composer.eyd3OXAZgV();
                C8639Wja3o2vx62 wja3o2vx62 = this.json;
                C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
                kotlinx.serialization.json.internal.eyd3OXAZgV.R7N8DF4OVS(serialDescriptor, wja3o2vx62);
                OooOo0o(serialDescriptor.BsUTWEAMAI(i));
                this.composer.R7N8DF4OVS(':');
                this.composer.OooO0Oo();
                return;
            }
            if (i == 0) {
                this.forceQuoting = true;
            }
            if (i == 1) {
                this.composer.R7N8DF4OVS(',');
                this.composer.OooO0Oo();
                this.forceQuoting = false;
            }
        } else if (!this.composer.HISPj7KHQ7()) {
            if (i % 2 == 0) {
                this.composer.R7N8DF4OVS(',');
                this.composer.eyd3OXAZgV();
            } else {
                this.composer.R7N8DF4OVS(':');
                this.composer.OooO0Oo();
                z = false;
            }
            this.forceQuoting = z;
        } else {
            this.forceQuoting = true;
            this.composer.eyd3OXAZgV();
        }
    }

    public final void OyIbF7L6XB(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(kSerializer, "serializer");
        if (obj != null || this.configuration.OyIbF7L6XB()) {
            super.OyIbF7L6XB(serialDescriptor, i, kSerializer, obj);
        }
    }

    public final void R7N8DF4OVS(double d) {
        if (this.forceQuoting) {
            OooOo0o(String.valueOf(d));
        } else {
            this.composer.HISPj7KHQ7.eyd3OXAZgV(String.valueOf(d));
        }
        if (this.configuration.HISPj7KHQ7()) {
            return;
        }
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            throw Wja3o2vx62.HISPj7KHQ7(this.composer.HISPj7KHQ7.toString(), Double.valueOf(d));
        }
    }

    public final void SJowARcXwM(byte b2) {
        if (this.forceQuoting) {
            OooOo0o(String.valueOf(b2));
        } else {
            this.composer.BsUTWEAMAI(b2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0049, code lost:
        r5 = r5[r0.ordinal()];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO0oo.C8535Wja3o2vx62 Wja3o2vx62(kotlinx.serialization.descriptors.SerialDescriptor r5) {
        /*
            r4 = this;
            java.lang.String r0 = "descriptor"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r0 = r4.json
            kotlinx.serialization.json.internal.WriteMode r0 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOoO0(r5, r0)
            char r1 = r0.begin
            if (r1 == 0) goto L_0x0019
            oOOO0O0O.oO0ooO0O.OooO00o r2 = r4.composer
            r2.R7N8DF4OVS(r1)
            oOOO0O0O.oO0ooO0O.OooO00o r1 = r4.composer
            r1.Wja3o2vx62()
        L_0x0019:
            java.lang.String r1 = r4.polymorphicDiscriminator
            if (r1 == 0) goto L_0x0040
            oOOO0O0O.oO0ooO0O.OooO00o r1 = r4.composer
            r1.eyd3OXAZgV()
            java.lang.String r1 = r4.polymorphicDiscriminator
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            r4.OooOo0o(r1)
            oOOO0O0O.oO0ooO0O.OooO00o r1 = r4.composer
            r2 = 58
            r1.R7N8DF4OVS(r2)
            oOOO0O0O.oO0ooO0O.OooO00o r1 = r4.composer
            r1.OooO0Oo()
            java.lang.String r5 = r5.SJowARcXwM()
            r4.OooOo0o(r5)
            r5 = 0
            r4.polymorphicDiscriminator = r5
        L_0x0040:
            kotlinx.serialization.json.internal.WriteMode r5 = r4.mode
            if (r5 != r0) goto L_0x0045
            return r4
        L_0x0045:
            oOOO0O0O.oO0ooO0.OooO0O0[] r5 = r4.modeReuseCache
            if (r5 == 0) goto L_0x0052
            int r1 = r0.ordinal()
            r5 = r5[r1]
            if (r5 == 0) goto L_0x0052
            goto L_0x005d
        L_0x0052:
            oOOO0O0O.oO0ooO0O.OooOoO0 r5 = new oOOO0O0O.oO0ooO0O.OooOoO0
            oOOO0O0O.oO0ooO0O.OooO00o r1 = r4.composer
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r2 = r4.json
            oOOO0O0O.oO0ooO0.OooO0O0[] r3 = r4.modeReuseCache
            r5.<init>(r1, r2, r0, r3)
        L_0x005d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0ooO0O.C8740OooOoO0.Wja3o2vx62(kotlinx.serialization.descriptors.SerialDescriptor):oOOO0O0O.oO0oo.Wja3o2vx62");
    }

    public final void eyd3OXAZgV(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        if (this.mode.end != 0) {
            this.composer.OooO0o0();
            this.composer.DxDJysLV5r();
            this.composer.R7N8DF4OVS(this.mode.end);
        }
    }
}
