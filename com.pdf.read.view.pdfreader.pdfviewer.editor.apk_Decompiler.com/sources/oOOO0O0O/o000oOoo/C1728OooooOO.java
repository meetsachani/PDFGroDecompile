package oOOO0O0O.o000oOoo;

import androidx.datastore.preferences.protobuf.ProtoSyntax;

/* renamed from: oOOO0O0O.o000oOoo.OooooOO  reason: case insensitive filesystem */
public final class C1728OooooOO {
    private static final int IS_EDITION_BIT = 4;
    private static final int IS_PROTO2_BIT = 1;
    private final C1740o000oOoO defaultInstance;
    private final int flags;
    private final String info;
    private final Object[] objects;

    public C1728OooooOO(C1740o000oOoO o000oooo, String str, Object[] objArr) {
        this.defaultInstance = o000oooo;
        this.info = str;
        this.objects = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.flags = charAt;
            return;
        }
        char c = charAt & 8191;
        int i = 1;
        int i2 = 13;
        while (true) {
            int i3 = i + 1;
            char charAt2 = str.charAt(i);
            if (charAt2 >= 55296) {
                c |= (charAt2 & 8191) << i2;
                i2 += 13;
                i = i3;
            } else {
                this.flags = c | (charAt2 << i2);
                return;
            }
        }
    }

    public final boolean BsUTWEAMAI() {
        return (this.flags & 2) == 2;
    }

    public final ProtoSyntax DxDJysLV5r() {
        int i = this.flags;
        return (i & 1) != 0 ? ProtoSyntax.PROTO2 : (i & 4) == 4 ? ProtoSyntax.EDITIONS : ProtoSyntax.PROTO3;
    }

    public final C1740o000oOoO HISPj7KHQ7() {
        return this.defaultInstance;
    }

    public final Object[] Wja3o2vx62() {
        return this.objects;
    }

    public final String eyd3OXAZgV() {
        return this.info;
    }
}
