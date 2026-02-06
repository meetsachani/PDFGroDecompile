package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class o0000OOO {
    @NotNull
    public static final o0000OO Companion = new o0000OO((C8263OyIbF7L6XB) null);
    @NotNull
    private final String eventId;
    @NotNull
    private String sessionId;

    @C8197BsUTWEAMAI
    public /* synthetic */ o0000OOO(int i, String str, String str2, C8698Oooooo oooooo) {
        if (1 == (i & 1)) {
            this.eventId = str;
            if ((i & 2) == 0) {
                this.sessionId = "";
            } else {
                this.sessionId = str2;
            }
        } else {
            C8691OoooOoO.BsUTWEAMAI(i, 1, o0000OO0.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public static /* synthetic */ o0000OOO copy$default(o0000OOO o0000ooo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = o0000ooo.eventId;
        }
        if ((i & 2) != 0) {
            str2 = o0000ooo.sessionId;
        }
        return o0000ooo.copy(str, str2);
    }

    public static /* synthetic */ void getEventId$annotations() {
    }

    public static /* synthetic */ void getSessionId$annotations() {
    }

    public static final void write$Self(@NotNull o0000OOO o0000ooo, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(o0000ooo, "self");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "output");
        C8255OooO0o0.OooOOO0(serialDescriptor, "serialDesc");
        wja3o2vx62.OooOOo0(serialDescriptor, 0, o0000ooo.eventId);
        if (wja3o2vx62.OooO0o(serialDescriptor) || !C8255OooO0o0.OooO0o(o0000ooo.sessionId, "")) {
            wja3o2vx62.OooOOo0(serialDescriptor, 1, o0000ooo.sessionId);
        }
    }

    @NotNull
    public final String component1() {
        return this.eventId;
    }

    @NotNull
    public final String component2() {
        return this.sessionId;
    }

    @NotNull
    public final o0000OOO copy(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "eventId");
        C8255OooO0o0.OooOOO0(str2, "sessionId");
        return new o0000OOO(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (!o0000OOO.class.equals(obj.getClass())) {
            return false;
        }
        o0000OOO o0000ooo = (o0000OOO) obj;
        return C8255OooO0o0.OooO0o(this.eventId, o0000ooo.eventId) && C8255OooO0o0.OooO0o(this.sessionId, o0000ooo.sessionId);
    }

    @NotNull
    public final String getEventId() {
        return this.eventId;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return this.sessionId.hashCode() + (this.eventId.hashCode() * 31);
    }

    public final void setSessionId(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.sessionId = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("UnclosedAd(eventId=");
        sb.append(this.eventId);
        sb.append(", sessionId=");
        return OooOOO0.OooO0OO(sb, this.sessionId, ')');
    }

    public o0000OOO(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "eventId");
        C8255OooO0o0.OooOOO0(str2, "sessionId");
        this.eventId = str;
        this.sessionId = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0000OOO(String str, String str2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, (i & 2) != 0 ? "" : str2);
    }
}
