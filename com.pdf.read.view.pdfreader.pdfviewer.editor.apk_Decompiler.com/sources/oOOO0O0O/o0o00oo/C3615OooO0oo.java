package oOOO0O0O.o0O00OO;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* renamed from: oOOO0O0O.o0O00OO.OooO0oo  reason: case insensitive filesystem */
public final class C3615OooO0oo extends OooO {
    public final /* synthetic */ int BsUTWEAMAI;

    public /* synthetic */ C3615OooO0oo(int i) {
        this.BsUTWEAMAI = i;
    }

    public final boolean DxDJysLV5r(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
        switch (this.BsUTWEAMAI) {
            case 0:
                return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
            case 1:
                return false;
            case 2:
                return false;
            default:
                return ((z && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    public final boolean HISPj7KHQ7() {
        switch (this.BsUTWEAMAI) {
            case 0:
                return true;
            case 1:
                return false;
            case 2:
                return true;
            default:
                return true;
        }
    }

    public final boolean Wja3o2vx62() {
        switch (this.BsUTWEAMAI) {
            case 0:
                return true;
            case 1:
                return false;
            case 2:
                return false;
            default:
                return true;
        }
    }

    public final boolean eyd3OXAZgV(DataSource dataSource) {
        switch (this.BsUTWEAMAI) {
            case 0:
                return dataSource == DataSource.REMOTE;
            case 1:
                return false;
            case 2:
                return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
            default:
                return dataSource == DataSource.REMOTE;
        }
    }
}
