package oOOO0O0O.o000oOoo;

import androidx.datastore.preferences.protobuf.C0353OooO0Oo;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke;

/* renamed from: oOOO0O0O.o000oOoo.OooOo0o  reason: case insensitive filesystem */
public final class C1696OooOo0o implements C1719OoooOO0 {
    private static final C1696OooOo0o instance = new Object();

    public static C1696OooOo0o HISPj7KHQ7() {
        return instance;
    }

    public final boolean isSupported(Class cls) {
        return C0353OooO0Oo.class.isAssignableFrom(cls);
    }

    public final C1728OooooOO messageInfoFor(Class cls) {
        Class<C0353OooO0Oo> cls2 = C0353OooO0Oo.class;
        if (cls2.isAssignableFrom(cls)) {
            try {
                return (C1728OooooOO) C0353OooO0Oo.BsUTWEAMAI(cls.asSubclass(cls2)).DxDJysLV5r(GeneratedMessageLite$MethodToInvoke.BUILD_MESSAGE_INFO);
            } catch (Exception e) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
            }
        } else {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
    }
}
