package oOOO0O0O.oO0ooO0;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.internal.WriteMode;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0O.C8716HISPj7KHQ7;
import oOOO0O0O.oO0ooO0O.C8722OooO0o;
import oOOO0O0O.oO0ooO0O.C8728OooOO0o;
import oOOO0O0O.oO0ooO0O.C8736OooOo0;
import oOOO0O0O.oO0ooO0O.C8738OooOo0o;
import oOOO0O0O.oO0ooO0O.C8741OooOoOO;
import oOOO0O0O.oO0ooO0o.C8749DxDJysLV5r;
import oOOO0O0O.oO0ooO0o.C8752eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C8639Wja3o2vx62 {
    public static final C8621HISPj7KHQ7 HISPj7KHQ7;
    @NotNull
    private final C8722OooO0o _schemaCache = new C8722OooO0o();
    @NotNull
    private final C8640cWbN6pumKk configuration;
    @NotNull
    private final C8752eyd3OXAZgV serializersModule;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0ooO0.HISPj7KHQ7, oOOO0O0O.oO0ooO0.Wja3o2vx62] */
    static {
        C8640cWbN6pumKk cwbn6pumkk = r1;
        C8640cWbN6pumKk cwbn6pumkk2 = new C8640cWbN6pumKk(false, false, false, false, false, true, "    ", false, false, "type", false, true, false, false, ClassDiscriminatorMode.POLYMORPHIC);
        HISPj7KHQ7 = new C8639Wja3o2vx62(cwbn6pumkk, C8749DxDJysLV5r.HISPj7KHQ7());
    }

    public C8639Wja3o2vx62(C8640cWbN6pumKk cwbn6pumkk, C8752eyd3OXAZgV eyd3oxazgv) {
        this.configuration = cwbn6pumkk;
        this.serializersModule = eyd3oxazgv;
    }

    public final C8722OooO0o BsUTWEAMAI() {
        return this._schemaCache;
    }

    public final C8752eyd3OXAZgV DxDJysLV5r() {
        return this.serializersModule;
    }

    public final Object HISPj7KHQ7(String str, KSerializer kSerializer) {
        C8255OooO0o0.OooOOO0(str, "string");
        C8741OooOoOO oooOoOO = new C8741OooOoOO(str);
        Object OooOOoo = new C8738OooOo0o(this, WriteMode.OBJ, oooOoOO, kSerializer.getDescriptor(), (C8736OooOo0) null).OooOOoo(kSerializer);
        if (oooOoOO.BsUTWEAMAI() == 10) {
            return OooOOoo;
        }
        C8716HISPj7KHQ7.OooO0oO(oooOoOO, "Expected EOF after parsing, but had " + oooOoOO.OooOO0().charAt(oooOoOO.HISPj7KHQ7 - 1) + " instead", 0, (String) null, 6);
        throw null;
    }

    public final String Wja3o2vx62(KSerializer kSerializer, Object obj) {
        C8255OooO0o0.OooOOO0(kSerializer, "serializer");
        C8728OooOO0o oooOO0o = new C8728OooOO0o();
        try {
            eyd3OXAZgV.OooO0oo(this, oooOO0o, kSerializer, obj);
            return oooOO0o.toString();
        } finally {
            oooOO0o.Wja3o2vx62();
        }
    }

    public final C8640cWbN6pumKk eyd3OXAZgV() {
        return this.configuration;
    }
}
