package oOOO0O0O.o0OOo0Oo;

import android.media.AudioAttributes;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0Oo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4267cWbN6pumKk {
    public final AudioAttributes HISPj7KHQ7;

    public C4267cWbN6pumKk(C4263OyIbF7L6XB oyIbF7L6XB) {
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(oyIbF7L6XB.o0000OO0).setFlags(oyIbF7L6XB.o0000OO).setUsage(oyIbF7L6XB.o0000OOO);
        int i = C4650Oooo0o0.HISPj7KHQ7;
        if (i >= 29) {
            C4226BsUTWEAMAI.HISPj7KHQ7(usage, oyIbF7L6XB.o0000OOo);
        }
        if (i >= 32) {
            C4264R7N8DF4OVS.HISPj7KHQ7(usage, oyIbF7L6XB.o0000Oo0);
        }
        this.HISPj7KHQ7 = usage.build();
    }
}
