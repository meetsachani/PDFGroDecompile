package oOOO0O0O.o0OOo00O;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class HISPj7KHQ7 {
    private Integer criticalSectionEnterTimeoutMs;
    private Long eventCleanUpAge;
    private Integer loadBatchSize;
    private Integer maxBlobByteSizePerRow;
    private Long maxStorageSizeInBytes;

    public final void BsUTWEAMAI() {
        this.maxBlobByteSizePerRow = 81920;
    }

    public final void DxDJysLV5r() {
        this.loadBatchSize = 200;
    }

    public final Wja3o2vx62 HISPj7KHQ7() {
        String str = this.maxStorageSizeInBytes == null ? " maxStorageSizeInBytes" : "";
        if (this.loadBatchSize == null) {
            str = str.concat(" loadBatchSize");
        }
        if (this.criticalSectionEnterTimeoutMs == null) {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(str, " criticalSectionEnterTimeoutMs");
        }
        if (this.eventCleanUpAge == null) {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(str, " eventCleanUpAge");
        }
        if (this.maxBlobByteSizePerRow == null) {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(str, " maxBlobByteSizePerRow");
        }
        if (str.isEmpty()) {
            return new Wja3o2vx62(this.loadBatchSize.intValue(), this.criticalSectionEnterTimeoutMs.intValue(), this.maxBlobByteSizePerRow.intValue(), this.maxStorageSizeInBytes.longValue(), this.eventCleanUpAge.longValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public final void R7N8DF4OVS() {
        this.maxStorageSizeInBytes = 10485760L;
    }

    public final void Wja3o2vx62() {
        this.criticalSectionEnterTimeoutMs = 10000;
    }

    public final void eyd3OXAZgV() {
        this.eventCleanUpAge = 604800000L;
    }
}
