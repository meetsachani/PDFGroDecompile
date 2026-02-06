package oOOO0O0O.o0O00OO;

import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.List;
import oOOO0O0O.o0O00O0o.DxDJysLV5r;
import oOOO0O0O.o0O00Ooo.C3679OooOoo;
import oOOO0O0O.o0O00Ooo.C3681OooOooO;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0O00OO.OooOooO  reason: case insensitive filesystem */
public final class C3629OooOooO implements OyIbF7L6XB, DxDJysLV5r {
    private File cacheFile;
    private final SJowARcXwM cb;
    private C3630OooOooo currentKey;
    private final OooO00o helper;
    private volatile C3679OooOoo loadData;
    private int modelLoaderIndex;
    private List<C3681OooOooO> modelLoaders;
    private int resourceClassIndex = -1;
    private int sourceIdIndex;
    private C4724BsUTWEAMAI sourceKey;

    public C3629OooOooO(OooO00o oooO00o, SJowARcXwM sJowARcXwM) {
        this.helper = oooO00o;
        this.cb = sJowARcXwM;
    }

    public final void DxDJysLV5r(Exception exc) {
        this.cb.DxDJysLV5r(this.currentKey, exc, this.loadData.eyd3OXAZgV, DataSource.RESOURCE_DISK_CACHE);
    }

    public final void OyIbF7L6XB(Object obj) {
        this.cb.HISPj7KHQ7(this.sourceKey, obj, this.loadData.eyd3OXAZgV, DataSource.RESOURCE_DISK_CACHE, this.currentKey);
    }

    public final boolean Wja3o2vx62() {
        List eyd3OXAZgV = this.helper.eyd3OXAZgV();
        boolean z = false;
        if (eyd3OXAZgV.isEmpty()) {
            return false;
        }
        List OooO0Oo = this.helper.OooO0Oo();
        if (OooO0Oo.isEmpty()) {
            if (File.class.equals(this.helper.OooO())) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.helper.OyIbF7L6XB() + " to " + this.helper.OooO());
        }
        while (true) {
            List<C3681OooOooO> list = this.modelLoaders;
            if (list == null || this.modelLoaderIndex >= list.size()) {
                int i = this.resourceClassIndex + 1;
                this.resourceClassIndex = i;
                if (i >= OooO0Oo.size()) {
                    int i2 = this.sourceIdIndex + 1;
                    this.sourceIdIndex = i2;
                    if (i2 >= eyd3OXAZgV.size()) {
                        return false;
                    }
                    this.resourceClassIndex = 0;
                }
                C4724BsUTWEAMAI bsUTWEAMAI = (C4724BsUTWEAMAI) eyd3OXAZgV.get(this.sourceIdIndex);
                Class cls = (Class) OooO0Oo.get(this.resourceClassIndex);
                this.currentKey = new C3630OooOooo(this.helper.Wja3o2vx62(), bsUTWEAMAI, this.helper.OooO0oO(), this.helper.OooOO0O(), this.helper.R7N8DF4OVS(), this.helper.OooOO0(cls), cls, this.helper.OooO0O0());
                File OyIbF7L6XB = this.helper.DxDJysLV5r().OyIbF7L6XB(this.currentKey);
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
                    int i3 = this.modelLoaderIndex;
                    this.modelLoaderIndex = i3 + 1;
                    this.loadData = list2.get(i3).Wja3o2vx62(this.cacheFile, this.helper.OooOO0O(), this.helper.R7N8DF4OVS(), this.helper.OooO0O0());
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
