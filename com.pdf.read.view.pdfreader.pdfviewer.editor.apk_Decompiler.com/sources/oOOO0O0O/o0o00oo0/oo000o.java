package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.C5706OooOooo;
import com.google.protobuf.C5709Oooo00o;
import com.google.protobuf.Oooo0;

public final class oo000o implements o0000O00 {
    private static final o0OO00O EMPTY_FACTORY = new o00Ooo();
    private final o0OO00O messageInfoFactory;

    public oo000o() {
        this(getDefaultMessageInfoFactory());
    }

    private static boolean allowExtensions(o0Oo0oo o0oo0oo) {
        return C6185o00o0O.$SwitchMap$com$google$protobuf$ProtoSyntax[o0oo0oo.getSyntax().ordinal()] != 1;
    }

    private static o0OO00O getDefaultMessageInfoFactory() {
        return new C6187o00ooo(Oooo0.getInstance(), getDescriptorMessageInfoFactory());
    }

    private static o0OO00O getDescriptorMessageInfoFactory() {
        try {
            return (o0OO00O) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", (Class[]) null).invoke((Object) null, (Object[]) null);
        } catch (Exception unused) {
            return EMPTY_FACTORY;
        }
    }

    private static <T> o0000 newSchema(Class<T> cls, o0Oo0oo o0oo0oo) {
        if (C5705OooOooO.class.isAssignableFrom(cls)) {
            if (allowExtensions(o0oo0oo)) {
                return C5709Oooo00o.newSchema(cls, o0oo0oo, C6164o000000o.lite(), o00O0O.lite(), C6182o0000oo.unknownFieldSetLiteSchema(), C6125OooOoO.lite(), o0OOO0o.lite());
            }
            return C5709Oooo00o.newSchema(cls, o0oo0oo, C6164o000000o.lite(), o00O0O.lite(), C6182o0000oo.unknownFieldSetLiteSchema(), (C6126OooOoO0) null, o0OOO0o.lite());
        } else if (allowExtensions(o0oo0oo)) {
            return C5709Oooo00o.newSchema(cls, o0oo0oo, C6164o000000o.full(), o00O0O.full(), C6182o0000oo.unknownFieldSetFullSchema(), C6125OooOoO.full(), o0OOO0o.full());
        } else {
            return C5709Oooo00o.newSchema(cls, o0oo0oo, C6164o000000o.full(), o00O0O.full(), C6182o0000oo.unknownFieldSetFullSchema(), (C6126OooOoO0) null, o0OOO0o.full());
        }
    }

    public <T> o0000 createSchema(Class<T> cls) {
        C6182o0000oo.requireGeneratedMessage(cls);
        o0Oo0oo messageInfoFor = this.messageInfoFactory.messageInfoFor(cls);
        return messageInfoFor.isMessageSetWireFormat() ? C5705OooOooO.class.isAssignableFrom(cls) ? Oooo0.newSchema(C6182o0000oo.unknownFieldSetLiteSchema(), C6125OooOoO.lite(), messageInfoFor.getDefaultInstance()) : Oooo0.newSchema(C6182o0000oo.unknownFieldSetFullSchema(), C6125OooOoO.full(), messageInfoFor.getDefaultInstance()) : newSchema(cls, messageInfoFor);
    }

    private oo000o(o0OO00O o0oo00o) {
        this.messageInfoFactory = (o0OO00O) C5706OooOooo.checkNotNull(o0oo00o, "messageInfoFactory");
    }
}
