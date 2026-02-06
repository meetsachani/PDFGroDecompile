package oOOO0O0O.o0O00Ooo;

import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o0O00O0o.BsUTWEAMAI;
import oOOO0O0O.o0O00O0o.DxDJysLV5r;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class Oooo0 implements BsUTWEAMAI, DxDJysLV5r {
    private DxDJysLV5r callback;
    private int currentIndex;
    @Nullable
    private List<Throwable> exceptions;
    private final List<BsUTWEAMAI> fetchers;
    private boolean isCancelled;
    private Priority priority;
    private final C1502DxDJysLV5r throwableListPool;

    public Oooo0(ArrayList arrayList, C1502DxDJysLV5r dxDJysLV5r) {
        this.throwableListPool = dxDJysLV5r;
        if (!arrayList.isEmpty()) {
            this.fetchers = arrayList;
            this.currentIndex = 0;
            return;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    public final DataSource BsUTWEAMAI() {
        return this.fetchers.get(0).BsUTWEAMAI();
    }

    public final void DxDJysLV5r(Exception exc) {
        List<Throwable> list = this.exceptions;
        C8368OooOo0o.OooOOo0(list, "Argument must not be null");
        list.add(exc);
        R7N8DF4OVS();
    }

    public final Class HISPj7KHQ7() {
        return this.fetchers.get(0).HISPj7KHQ7();
    }

    public final void OyIbF7L6XB(Object obj) {
        if (obj != null) {
            this.callback.OyIbF7L6XB(obj);
        } else {
            R7N8DF4OVS();
        }
    }

    public final void R7N8DF4OVS() {
        if (!this.isCancelled) {
            if (this.currentIndex < this.fetchers.size() - 1) {
                this.currentIndex++;
                eyd3OXAZgV(this.priority, this.callback);
                return;
            }
            C8368OooOo0o.OooOOOo(this.exceptions);
            this.callback.DxDJysLV5r(new GlideException("Fetch failed", (List<Throwable>) new ArrayList(this.exceptions)));
        }
    }

    public final void Wja3o2vx62() {
        List<Throwable> list = this.exceptions;
        if (list != null) {
            this.throwableListPool.HISPj7KHQ7(list);
        }
        this.exceptions = null;
        for (BsUTWEAMAI Wja3o2vx62 : this.fetchers) {
            Wja3o2vx62.Wja3o2vx62();
        }
    }

    public final void cancel() {
        this.isCancelled = true;
        for (BsUTWEAMAI cancel : this.fetchers) {
            cancel.cancel();
        }
    }

    public final void eyd3OXAZgV(Priority priority2, DxDJysLV5r dxDJysLV5r) {
        this.priority = priority2;
        this.callback = dxDJysLV5r;
        this.exceptions = (List) this.throwableListPool.Wja3o2vx62();
        this.fetchers.get(this.currentIndex).eyd3OXAZgV(priority2, this);
        if (this.isCancelled) {
            cancel();
        }
    }
}
