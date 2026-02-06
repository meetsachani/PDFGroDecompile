package oOOO0O0O.oO0OO0O;

import io.ktor.websocket.CloseReason$Codes;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class Wja3o2vx62 {
    private final short code;
    @NotNull
    private final String message;

    public Wja3o2vx62(short s, String str) {
        C8255OooO0o0.OooOOO0(str, "message");
        this.code = s;
        this.message = str;
    }

    public final short HISPj7KHQ7() {
        return this.code;
    }

    public final String Wja3o2vx62() {
        return this.message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Wja3o2vx62)) {
            return false;
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        return this.code == wja3o2vx62.code && C8255OooO0o0.OooO0o(this.message, wja3o2vx62.message);
    }

    public final int hashCode() {
        return this.message.hashCode() + (Short.hashCode(this.code) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CloseReason(reason=");
        HISPj7KHQ7 hISPj7KHQ7 = CloseReason$Codes.Companion;
        short s = this.code;
        hISPj7KHQ7.getClass();
        Object obj = (CloseReason$Codes) CloseReason$Codes.byCodeMap.get(Short.valueOf(s));
        if (obj == null) {
            obj = Short.valueOf(this.code);
        }
        sb.append(obj);
        sb.append(", message=");
        return OooOOO0.OooO0OO(sb, this.message, ')');
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public Wja3o2vx62(CloseReason$Codes closeReason$Codes, String str) {
        this(closeReason$Codes.getCode(), str);
        C8255OooO0o0.OooOOO0(closeReason$Codes, "code");
        C8255OooO0o0.OooOOO0(str, "message");
    }
}
