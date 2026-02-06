package oOOO0O0O.o0O00OO;

import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.List;
import oOOO0O0O.o0O00O0o.DxDJysLV5r;
import oOOO0O0O.o0O00Ooo.C3679OooOoo;
import oOOO0O0O.o0O00Ooo.C3681OooOooO;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;

public final class BsUTWEAMAI implements OyIbF7L6XB, DxDJysLV5r {
    private File cacheFile;
    private final List<C4724BsUTWEAMAI> cacheKeys;
    private final SJowARcXwM cb;
    private final OooO00o helper;
    private volatile C3679OooOoo loadData;
    private int modelLoaderIndex;
    private List<C3681OooOooO> modelLoaders;
    private int sourceIdIndex = -1;
    private C4724BsUTWEAMAI sourceKey;

    public BsUTWEAMAI(List list, OooO00o oooO00o, SJowARcXwM sJowARcXwM) {
        this.cacheKeys = list;
        this.helper = oooO00o;
        this.cb = sJowARcXwM;
    }

    public final void DxDJysLV5r(Exception exc) {
        this.cb.DxDJysLV5r(this.sourceKey, exc, this.loadData.eyd3OXAZgV, DataSource.DATA_DISK_CACHE);
    }

    public final void OyIbF7L6XB(Object obj) {
        this.cb.HISPj7KHQ7(this.sourceKey, obj, this.loadData.eyd3OXAZgV, DataSource.DATA_DISK_CACHE, this.sourceKey);
    }

    public final boolean Wja3o2vx62() {
        while (true) {
            List<C3681OooOooO> list = this.modelLoaders;
            boolean z = false;
            if (list == null || this.modelLoaderIndex >= list.size()) {
                int i = this.sourceIdIndex + 1;
                this.sourceIdIndex = i;
                if (i >= this.cacheKeys.size()) {
                    return false;
                }
                C4724BsUTWEAMAI bsUTWEAMAI = this.cacheKeys.get(this.sourceIdIndex);
                File OyIbF7L6XB = this.helper.DxDJysLV5r().OyIbF7L6XB(new R7N8DF4OVS(bsUTWEAMAI, this.helper.OooO0oO()));
                this.cacheFile = OyIbF7L6XB;
                if (OyIbF7L6XB != null) {
                    this.sourceKey = bsUTWEAMAI;
                    this.modelLoaders = this.helper.OooO00o(OyIbF7L6XB);
                    this.modelLoaderIndex = 0;
                }
            } else {
                this.loadData = null;
                while (!z && this.modelLoaderIndex < this.modelLoaders.size()) {
                    List<C3681OooOooO> list2 = this.modelLoaders;
                    int i2 = this.modelLoaderIndex;
                    this.modelLoaderIndex = i2 + 1;
                    this.loadData = list2.get(i2).Wja3o2vx62(this.cacheFile, this.helper.OooOO0O(), this.helper.R7N8DF4OVS(), this.helper.OooO0O0());
                    if (!(this.loadData == null || this.helper.SJowARcXwM(this.loadData.eyd3OXAZgV.HISPj7KHQ7()) == null)) {
                        this.loadData.eyd3OXAZgV.eyd3OXAZgV(this.helper.OooO0OO(), this);
                        z = true;
                    }
                }
                return z;
            }
        }
    }

    public final void cancel() {
        C3679OooOoo oooOoo = this.loadData;
        if (oooOoo != null) {
            oooOoo.eyd3OXAZgV.cancel();
        }
    }
}
