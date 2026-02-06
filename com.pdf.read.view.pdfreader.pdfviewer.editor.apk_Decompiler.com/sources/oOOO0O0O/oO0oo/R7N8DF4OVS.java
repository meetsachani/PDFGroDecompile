package oOOO0O0O.oO0oO;

import java.io.File;
import java.util.ArrayDeque;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oO0.C8195Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class R7N8DF4OVS extends C8195Wja3o2vx62 {
    public final /* synthetic */ SJowARcXwM o0000OO0;
    @NotNull
    private final ArrayDeque<cWbN6pumKk> state;

    public R7N8DF4OVS(SJowARcXwM sJowARcXwM) {
        this.o0000OO0 = sJowARcXwM;
        ArrayDeque<cWbN6pumKk> arrayDeque = new ArrayDeque<>();
        this.state = arrayDeque;
        if (sJowARcXwM.start.isDirectory()) {
            arrayDeque.push(R7N8DF4OVS(sJowARcXwM.start));
        } else if (sJowARcXwM.start.isFile()) {
            File cWbN6pumKk = sJowARcXwM.start;
            C8255OooO0o0.OooOOO0(cWbN6pumKk, "rootFile");
            arrayDeque.push(new cWbN6pumKk(cWbN6pumKk));
        } else {
            DxDJysLV5r();
        }
    }

    public final void HISPj7KHQ7() {
        File file;
        File Wja3o2vx62;
        while (true) {
            cWbN6pumKk peek = this.state.peek();
            if (peek == null) {
                file = null;
                break;
            }
            Wja3o2vx62 = peek.Wja3o2vx62();
            if (Wja3o2vx62 == null) {
                this.state.pop();
            } else if (Wja3o2vx62.equals(peek.HISPj7KHQ7()) || !Wja3o2vx62.isDirectory() || this.state.size() >= this.o0000OO0.maxDepth) {
                file = Wja3o2vx62;
            } else {
                this.state.push(R7N8DF4OVS(Wja3o2vx62));
            }
        }
        file = Wja3o2vx62;
        if (file != null) {
            BsUTWEAMAI(file);
        } else {
            DxDJysLV5r();
        }
    }

    public final C8173HISPj7KHQ7 R7N8DF4OVS(File file) {
        int i = BsUTWEAMAI.HISPj7KHQ7[this.o0000OO0.direction.ordinal()];
        if (i == 1) {
            return new DxDJysLV5r(this, file);
        }
        if (i == 2) {
            return new C8174Wja3o2vx62(this, file);
        }
        throw new NoWhenBranchMatchedException();
    }
}
