package oOOO0O0O.oO0OoooO;

import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

/* renamed from: oOOO0O0O.oO0OoooO.SJowARcXwM  reason: case insensitive filesystem */
public final class C8056SJowARcXwM {
    private C8056SJowARcXwM() {
    }

    /* access modifiers changed from: private */
    public final void throwIfFatal(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw th;
        } else if (th instanceof ThreadDeath) {
            throw th;
        } else if (th instanceof LinkageError) {
            throw th;
        }
    }

    public /* synthetic */ C8056SJowARcXwM(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
