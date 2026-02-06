package oOOO0O0O.oO0ooO0O;

import com.inmobi.commons.core.configs.AdConfig;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.internal.HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0.C8628OooO0o0;
import oOOO0O0O.oO0ooO0o.C8752eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8714BsUTWEAMAI extends C6676OooO0o {
    public final /* synthetic */ HISPj7KHQ7 HISPj7KHQ7;
    public final /* synthetic */ String Wja3o2vx62;
    @NotNull
    private final C8752eyd3OXAZgV serializersModule;

    public C8714BsUTWEAMAI(HISPj7KHQ7 hISPj7KHQ7, String str) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.Wja3o2vx62 = str;
        this.serializersModule = hISPj7KHQ7.DxDJysLV5r().DxDJysLV5r();
    }

    public final C8752eyd3OXAZgV HISPj7KHQ7() {
        return this.serializersModule;
    }

    public final void OooO0o0(long j) {
        o0000O0(Long.toUnsignedString(j));
    }

    public final void OooOO0(short s) {
        o0000O0(String.valueOf(s & 65535));
    }

    public final void OooOOoo(int i) {
        o0000O0(Integer.toUnsignedString(i));
    }

    public final void SJowARcXwM(byte b2) {
        o0000O0(String.valueOf(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }

    public final void o0000O0(String str) {
        C8255OooO0o0.OooOOO0(str, "s");
        this.HISPj7KHQ7.Oooo0O0(this.Wja3o2vx62, new C8628OooO0o0(str, false, (SerialDescriptor) null));
    }
}
