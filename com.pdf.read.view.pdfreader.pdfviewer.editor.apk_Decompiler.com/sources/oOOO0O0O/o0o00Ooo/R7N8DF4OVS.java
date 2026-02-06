package oOOO0O0O.o0O00OOO;

import java.util.ArrayList;
import java.util.List;

public final class R7N8DF4OVS {
    public final Object HISPj7KHQ7;
    public R7N8DF4OVS Wja3o2vx62 = this;
    public R7N8DF4OVS eyd3OXAZgV = this;
    private List<Object> values;

    public R7N8DF4OVS(Object obj) {
        this.HISPj7KHQ7 = obj;
    }

    public final void HISPj7KHQ7(Object obj) {
        if (this.values == null) {
            this.values = new ArrayList();
        }
        this.values.add(obj);
    }

    public final Object Wja3o2vx62() {
        int eyd3OXAZgV2 = eyd3OXAZgV();
        if (eyd3OXAZgV2 > 0) {
            return this.values.remove(eyd3OXAZgV2 - 1);
        }
        return null;
    }

    public final int eyd3OXAZgV() {
        List<Object> list = this.values;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
}
