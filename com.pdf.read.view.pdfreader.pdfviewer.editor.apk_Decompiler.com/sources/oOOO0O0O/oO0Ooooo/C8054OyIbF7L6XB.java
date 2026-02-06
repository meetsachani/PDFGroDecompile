package oOOO0O0O.oO0OoooO;

import java.io.IOException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8779OooOO0o;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OoooO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C8054OyIbF7L6XB extends C8779OooOO0o {
    final /* synthetic */ C8039OooO00o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8054OyIbF7L6XB(C8039OooO00o oooO00o, C8770OooO0O0 oooO0O0) {
        super(oooO0O0);
        this.this$0 = oooO00o;
    }

    public long read(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, long j) throws IOException {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
        try {
            return super.read(oyIbF7L6XB, j);
        } catch (IOException e) {
            this.this$0.setThrownException(e);
            throw e;
        }
    }
}
