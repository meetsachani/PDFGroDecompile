package oOOO0O0O.o0O0O0o;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0OoO00O.C4726HISPj7KHQ7;

public final class Wja3o2vx62 {
    private final List<C3760HISPj7KHQ7> encoders = new ArrayList();

    public final synchronized void HISPj7KHQ7(Class cls, C4726HISPj7KHQ7 hISPj7KHQ7) {
        this.encoders.add(new C3760HISPj7KHQ7(cls, hISPj7KHQ7));
    }

    public final synchronized C4726HISPj7KHQ7 Wja3o2vx62(Class cls) {
        for (C3760HISPj7KHQ7 next : this.encoders) {
            if (next.HISPj7KHQ7(cls)) {
                return next.HISPj7KHQ7;
            }
        }
        return null;
    }
}
