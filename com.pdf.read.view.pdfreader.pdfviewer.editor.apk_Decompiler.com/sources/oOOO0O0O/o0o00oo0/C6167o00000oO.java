package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ProtoSyntax;

/* renamed from: oOOO0O0O.o0o00oo0.o00000oO  reason: case insensitive filesystem */
public final class C6167o00000oO implements o0Oo0oo {
    private static final int IS_EDITION_BIT = 4;
    private static final int IS_PROTO2_BIT = 1;
    private final o0O0O00 defaultInstance;
    private final int flags;
    private final String info;
    private final Object[] objects;

    public C6167o00000oO(o0O0O00 o0o0o00, String str, Object[] objArr) {
        this.defaultInstance = o0o0o00;
        this.info = str;
        this.objects = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.flags = charAt;
            return;
        }
        char c = charAt & 8191;
        int i = 13;
        int i2 = 1;
        while (true) {
            int i3 = i2 + 1;
            char charAt2 = str.charAt(i2);
            if (charAt2 >= 55296) {
                c |= (charAt2 & 8191) << i;
                i += 13;
                i2 = i3;
            } else {
                this.flags = c | (charAt2 << i);
                return;
            }
        }
    }

    public o0O0O00 getDefaultInstance() {
        return this.defaultInstance;
    }

    public Object[] getObjects() {
        return this.objects;
    }

    public String getStringInfo() {
        return this.info;
    }

    public ProtoSyntax getSyntax() {
        int i = this.flags;
        return (i & 1) != 0 ? ProtoSyntax.PROTO2 : (i & 4) == 4 ? ProtoSyntax.EDITIONS : ProtoSyntax.PROTO3;
    }

    public boolean isMessageSetWireFormat() {
        return (this.flags & 2) == 2;
    }
}
