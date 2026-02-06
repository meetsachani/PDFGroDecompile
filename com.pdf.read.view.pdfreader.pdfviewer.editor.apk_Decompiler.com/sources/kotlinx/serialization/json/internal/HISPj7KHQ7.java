package kotlinx.serialization.json.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.Wja3o2vx62;
import kotlinx.serialization.json.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0oo.C8604DxDJysLV5r;
import oOOO0O0O.oO0oo0oo.C8606OooO00o;
import oOOO0O0O.oO0oo0oo.C8607OooO0O0;
import oOOO0O0O.oO0oo0oo.C8610R7N8DF4OVS;
import oOOO0O0O.oO0oo0oo.OooO0OO;
import oOOO0O0O.oO0ooO0.C8624OooO0O0;
import oOOO0O0O.oO0ooO0.C8636OyIbF7L6XB;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oO0ooO0.C8640cWbN6pumKk;
import oOOO0O0O.oO0ooO00.o00Oo0;
import oOOO0O0O.oO0ooO0O.C8714BsUTWEAMAI;
import oOOO0O0O.oO0ooO0O.C8715DxDJysLV5r;
import oOOO0O0O.oO0ooO0O.C8727OooOO0O;
import oOOO0O0O.oO0ooO0O.C8729OooOOO;
import oOOO0O0O.oO0ooO0O.C8732OooOOOo;
import oOOO0O0O.oO0ooO0O.C8733OooOOo;
import oOOO0O0O.oO0ooO0O.C8739OooOoO;
import oOOO0O0O.oO0ooO0o.C8752eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class HISPj7KHQ7 extends o00Oo0 implements C8624OooO0O0 {
    public final C8640cWbN6pumKk HISPj7KHQ7;
    @NotNull
    private final C8639Wja3o2vx62 json;
    @NotNull
    private final Function1<Wja3o2vx62, Unit> nodeConsumer;
    @Nullable
    private String polymorphicDiscriminator;

    public HISPj7KHQ7(C8639Wja3o2vx62 wja3o2vx62, Function1 function1) {
        this.json = wja3o2vx62;
        this.nodeConsumer = function1;
        this.HISPj7KHQ7 = wja3o2vx62.eyd3OXAZgV();
    }

    public final C8639Wja3o2vx62 DxDJysLV5r() {
        return this.json;
    }

    public final C8752eyd3OXAZgV HISPj7KHQ7() {
        return this.json.DxDJysLV5r();
    }

    public final Encoder OooO0OO(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOoo() != null ? OooOoO(OooOooo(), serialDescriptor) : new C8727OooOO0O(this.json, this.nodeConsumer).OooO0OO(serialDescriptor);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0058, code lost:
        if (r3.json.eyd3OXAZgV().BsUTWEAMAI() != kotlinx.serialization.json.ClassDiscriminatorMode.NONE) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x008c, code lost:
        if (oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, oOOO0O0O.oO0oo0oo.OooO0OO.DxDJysLV5r) == false) goto L_0x009f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00da  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0Oo(kotlinx.serialization.KSerializer r4, java.lang.Object r5) {
        /*
            r3 = this;
            java.lang.String r0 = "serializer"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.Object r0 = r3.OooOoo()
            if (r0 != 0) goto L_0x0037
            kotlinx.serialization.descriptors.SerialDescriptor r0 = r4.getDescriptor()
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r1 = r3.json
            oOOO0O0O.oO0ooO0o.eyd3OXAZgV r1 = r1.DxDJysLV5r()
            kotlinx.serialization.descriptors.SerialDescriptor r0 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooO(r0, r1)
            oOOO0O0O.oO0oo0oo.OooO0O0 r1 = r0.getKind()
            boolean r1 = r1 instanceof oOOO0O0O.oO0oo0oo.C8610R7N8DF4OVS
            if (r1 != 0) goto L_0x0029
            oOOO0O0O.oO0oo0oo.OooO0O0 r0 = r0.getKind()
            oOOO0O0O.oO0oo0oo.OooO00o r1 = oOOO0O0O.oO0oo0oo.C8606OooO00o.HISPj7KHQ7
            if (r0 != r1) goto L_0x0037
        L_0x0029:
            oOOO0O0O.oO0ooO0O.OooOO0O r0 = new oOOO0O0O.oO0ooO0O.OooOO0O
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r1 = r3.json
            kotlin.jvm.functions.Function1<kotlinx.serialization.json.Wja3o2vx62, kotlin.Unit> r2 = r3.nodeConsumer
            r0.<init>(r1, r2)
            r0.OooO0Oo(r4, r5)
            goto L_0x00df
        L_0x0037:
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r0 = r3.json
            oOOO0O0O.oO0ooO0.cWbN6pumKk r0 = r0.eyd3OXAZgV()
            boolean r0 = r0.OooO0o0()
            if (r0 == 0) goto L_0x0048
            r4.serialize(r3, r5)
            goto L_0x00df
        L_0x0048:
            boolean r0 = r4 instanceof oOOO0O0O.oO0ooO00.C8705Wja3o2vx62
            if (r0 == 0) goto L_0x005b
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r1 = r3.json
            oOOO0O0O.oO0ooO0.cWbN6pumKk r1 = r1.eyd3OXAZgV()
            kotlinx.serialization.json.ClassDiscriminatorMode r1 = r1.BsUTWEAMAI()
            kotlinx.serialization.json.ClassDiscriminatorMode r2 = kotlinx.serialization.json.ClassDiscriminatorMode.NONE
            if (r1 == r2) goto L_0x009f
            goto L_0x008e
        L_0x005b:
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r1 = r3.json
            oOOO0O0O.oO0ooO0.cWbN6pumKk r1 = r1.eyd3OXAZgV()
            kotlinx.serialization.json.ClassDiscriminatorMode r1 = r1.BsUTWEAMAI()
            int[] r2 = oOOO0O0O.oO0ooO0O.C8735OooOOoo.HISPj7KHQ7
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L_0x009f
            r2 = 2
            if (r1 == r2) goto L_0x009f
            r2 = 3
            if (r1 != r2) goto L_0x0099
            kotlinx.serialization.descriptors.SerialDescriptor r1 = r4.getDescriptor()
            oOOO0O0O.oO0oo0oo.OooO0O0 r1 = r1.getKind()
            oOOO0O0O.oO0oo0oo.OooO0OO r2 = oOOO0O0O.oO0oo0oo.OooO0OO.HISPj7KHQ7
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r2)
            if (r2 != 0) goto L_0x008e
            oOOO0O0O.oO0oo0oo.OooO0OO r2 = oOOO0O0O.oO0oo0oo.OooO0OO.DxDJysLV5r
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r2)
            if (r1 == 0) goto L_0x009f
        L_0x008e:
            kotlinx.serialization.descriptors.SerialDescriptor r1 = r4.getDescriptor()
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r2 = r3.json
            java.lang.String r1 = oOOO0O0O.o0000O0.DxDJysLV5r.OyIbF7L6XB(r1, r2)
            goto L_0x00a0
        L_0x0099:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L_0x009f:
            r1 = 0
        L_0x00a0:
            if (r0 == 0) goto L_0x00d8
            r0 = r4
            oOOO0O0O.oO0ooO00.Wja3o2vx62 r0 = (oOOO0O0O.oO0ooO00.C8705Wja3o2vx62) r0
            if (r5 == 0) goto L_0x00b7
            kotlinx.serialization.KSerializer r4 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOoO(r0, r3, r5)
            kotlinx.serialization.descriptors.SerialDescriptor r0 = r4.getDescriptor()
            oOOO0O0O.oO0oo0oo.OooO0O0 r0 = r0.getKind()
            oOOO0O0O.o0000O0.DxDJysLV5r.SJowARcXwM(r0)
            goto L_0x00d8
        L_0x00b7:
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
        L_0x00d8:
            if (r1 == 0) goto L_0x00dc
            r3.polymorphicDiscriminator = r1
        L_0x00dc:
            r4.serialize(r3, r5)
        L_0x00df:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.HISPj7KHQ7.OooO0Oo(kotlinx.serialization.KSerializer, java.lang.Object):void");
    }

    public final boolean OooO0o(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return this.HISPj7KHQ7.SJowARcXwM();
    }

    public final void OooO0oo() {
        String str = (String) OooOoo();
        if (str == null) {
            this.nodeConsumer.invoke(JsonNull.INSTANCE);
        } else {
            Oooo0O0(str, JsonNull.INSTANCE);
        }
    }

    public final void OooOOo(Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "element");
        OooO0Oo(eyd3OXAZgV.HISPj7KHQ7, wja3o2vx62);
    }

    public final void OooOo(Object obj, double d) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "tag");
        Oooo0O0(str, C8636OyIbF7L6XB.HISPj7KHQ7(Double.valueOf(d)));
        if (this.HISPj7KHQ7.HISPj7KHQ7()) {
            return;
        }
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            Double valueOf = Double.valueOf(d);
            String obj2 = Oooo00o().toString();
            C8255OooO0o0.OooOOO0(obj2, "output");
            throw new JsonEncodingException(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Ooooo00(str, valueOf, obj2));
        }
    }

    public final Encoder OooOoO(Object obj, SerialDescriptor serialDescriptor) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(serialDescriptor, "inlineDescriptor");
        if (C8739OooOoO.HISPj7KHQ7(serialDescriptor)) {
            return new C8714BsUTWEAMAI(this, str);
        }
        if (serialDescriptor.isInline() && serialDescriptor.equals(C8636OyIbF7L6XB.BsUTWEAMAI())) {
            return new C8715DxDJysLV5r(this, str, serialDescriptor);
        }
        Oooo000(str);
        return this;
    }

    public final void OooOoO0(Object obj, float f) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "tag");
        Oooo0O0(str, C8636OyIbF7L6XB.HISPj7KHQ7(Float.valueOf(f)));
        if (this.HISPj7KHQ7.HISPj7KHQ7()) {
            return;
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            Float valueOf = Float.valueOf(f);
            String obj2 = Oooo00o().toString();
            C8255OooO0o0.OooOOO0(obj2, "output");
            throw new JsonEncodingException(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Ooooo00(str, valueOf, obj2));
        }
    }

    public final void OooOoOO(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        this.nodeConsumer.invoke(Oooo00o());
    }

    public final String OooOooO(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "<this>");
        String Oooo00O = Oooo00O(serialDescriptor, i);
        C8255OooO0o0.OooOOO0(Oooo00O, "nestedName");
        String str = (String) OooOoo();
        return Oooo00O;
    }

    public final Function1 Oooo0() {
        return this.nodeConsumer;
    }

    public String Oooo00O(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8639Wja3o2vx62 wja3o2vx62 = this.json;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        eyd3OXAZgV.R7N8DF4OVS(serialDescriptor, wja3o2vx62);
        return serialDescriptor.BsUTWEAMAI(i);
    }

    public abstract Wja3o2vx62 Oooo00o();

    public abstract void Oooo0O0(String str, Wja3o2vx62 wja3o2vx62);

    public final C8535Wja3o2vx62 Wja3o2vx62(SerialDescriptor serialDescriptor) {
        HISPj7KHQ7 hISPj7KHQ7;
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        Function1 abstractJsonTreeEncoder$beginStructure$consumer$1 = OooOoo() == null ? this.nodeConsumer : new AbstractJsonTreeEncoder$beginStructure$consumer$1(this);
        C8607OooO0O0 kind = serialDescriptor.getKind();
        if (C8255OooO0o0.OooO0o(kind, OooO0OO.Wja3o2vx62) ? true : kind instanceof C8604DxDJysLV5r) {
            hISPj7KHQ7 = new C8732OooOOOo(this.json, abstractJsonTreeEncoder$beginStructure$consumer$1);
        } else if (C8255OooO0o0.OooO0o(kind, OooO0OO.eyd3OXAZgV)) {
            C8639Wja3o2vx62 wja3o2vx62 = this.json;
            SerialDescriptor OooO = oOOO0O0O.o00O00O.HISPj7KHQ7.OooO(serialDescriptor.cWbN6pumKk(0), wja3o2vx62.DxDJysLV5r());
            C8607OooO0O0 kind2 = OooO.getKind();
            if ((kind2 instanceof C8610R7N8DF4OVS) || C8255OooO0o0.OooO0o(kind2, C8606OooO00o.HISPj7KHQ7)) {
                hISPj7KHQ7 = new C8733OooOOo(this.json, abstractJsonTreeEncoder$beginStructure$consumer$1);
            } else if (wja3o2vx62.eyd3OXAZgV().Wja3o2vx62()) {
                hISPj7KHQ7 = new C8732OooOOOo(this.json, abstractJsonTreeEncoder$beginStructure$consumer$1);
            } else {
                throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Wja3o2vx62(OooO);
            }
        } else {
            hISPj7KHQ7 = new C8729OooOOO(this.json, abstractJsonTreeEncoder$beginStructure$consumer$1);
        }
        String str = this.polymorphicDiscriminator;
        if (str != null) {
            hISPj7KHQ7.Oooo0O0(str, C8636OyIbF7L6XB.Wja3o2vx62(serialDescriptor.SJowARcXwM()));
            this.polymorphicDiscriminator = null;
        }
        return hISPj7KHQ7;
    }
}
