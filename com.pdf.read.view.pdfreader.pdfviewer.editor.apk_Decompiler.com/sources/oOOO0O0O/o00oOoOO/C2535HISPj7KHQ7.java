package oOOO0O0O.o00OoOoo;

import com.google.firebase.messaging.Constants;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2535HISPj7KHQ7 implements Comparable {
    private final String from;
    private final int id;
    private final int sequence;
    private final String to;

    public C2535HISPj7KHQ7(int i, int i2, String str, String str2) {
        C8255OooO0o0.OooOOO0(str, Constants.MessagePayloadKeys.FROM);
        C8255OooO0o0.OooOOO0(str2, "to");
        this.id = i;
        this.sequence = i2;
        this.from = str;
        this.to = str2;
    }

    public final String HISPj7KHQ7() {
        return this.from;
    }

    public final int Wja3o2vx62() {
        return this.id;
    }

    public final int compareTo(Object obj) {
        C2535HISPj7KHQ7 hISPj7KHQ7 = (C2535HISPj7KHQ7) obj;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "other");
        int i = this.id - hISPj7KHQ7.id;
        return i == 0 ? this.sequence - hISPj7KHQ7.sequence : i;
    }

    public final String eyd3OXAZgV() {
        return this.to;
    }
}
