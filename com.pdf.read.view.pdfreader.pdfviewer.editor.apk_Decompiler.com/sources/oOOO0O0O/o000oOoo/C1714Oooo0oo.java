package oOOO0O0O.o000oOoo;

import androidx.datastore.preferences.protobuf.C0353OooO0Oo;
import androidx.datastore.preferences.protobuf.C0355OooO0oO;
import androidx.datastore.preferences.protobuf.C0357OooOO0o;
import androidx.datastore.preferences.protobuf.OooO0o;
import java.nio.charset.Charset;

/* renamed from: oOOO0O0O.o000oOoo.Oooo0oo  reason: case insensitive filesystem */
public final class C1714Oooo0oo implements C1730Oooooo {
    private static final C1719OoooOO0 EMPTY_FACTORY = new Object();
    private final C1719OoooOO0 messageInfoFactory;

    public C1714Oooo0oo() {
        C1719OoooOO0 ooooOO0;
        C1696OooOo0o HISPj7KHQ7 = C1696OooOo0o.HISPj7KHQ7();
        int i = C1726Ooooo0o.HISPj7KHQ7;
        try {
            ooooOO0 = (C1719OoooOO0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", (Class[]) null).invoke((Object) null, (Object[]) null);
        } catch (Exception unused) {
            ooooOO0 = EMPTY_FACTORY;
        }
        C1713Oooo0oO oooo0oO = new C1713Oooo0oO(HISPj7KHQ7, ooooOO0);
        Charset charset = C1703OooOooo.HISPj7KHQ7;
        this.messageInfoFactory = oooo0oO;
    }

    public final C1731Oooooo0 HISPj7KHQ7(Class cls) {
        C0357OooOO0o.OooOOoo(cls);
        C1728OooooOO messageInfoFor = this.messageInfoFactory.messageInfoFor(cls);
        Class<C0353OooO0Oo> cls2 = C0353OooO0Oo.class;
        if (messageInfoFor.BsUTWEAMAI()) {
            int i = C1726Ooooo0o.HISPj7KHQ7;
            return cls2.isAssignableFrom(cls) ? new C0355OooO0oO(C0357OooOO0o.OooOo0o(), C1691OooOOoo.Wja3o2vx62(), messageInfoFor.HISPj7KHQ7()) : new C0355OooO0oO(C0357OooOO0o.OooOo0O(), C1691OooOOoo.HISPj7KHQ7(), messageInfoFor.HISPj7KHQ7());
        }
        int i2 = C1726Ooooo0o.HISPj7KHQ7;
        if (cls2.isAssignableFrom(cls)) {
            return OooO0o.OooOOO0(messageInfoFor, C1723OoooOoO.Wja3o2vx62(), C1709Oooo0O0.Wja3o2vx62(), C0357OooOO0o.OooOo0o(), C1711Oooo0o.HISPj7KHQ7[messageInfoFor.DxDJysLV5r().ordinal()] != 1 ? C1691OooOOoo.Wja3o2vx62() : null, C1715OoooO.Wja3o2vx62());
        }
        return OooO0o.OooOOO0(messageInfoFor, C1723OoooOoO.HISPj7KHQ7(), C1709Oooo0O0.HISPj7KHQ7(), C0357OooOO0o.OooOo0O(), C1711Oooo0o.HISPj7KHQ7[messageInfoFor.DxDJysLV5r().ordinal()] != 1 ? C1691OooOOoo.HISPj7KHQ7() : null, C1715OoooO.HISPj7KHQ7());
    }
}
