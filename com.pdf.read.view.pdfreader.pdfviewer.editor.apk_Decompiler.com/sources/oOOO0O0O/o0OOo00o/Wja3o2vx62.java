package oOOO0O0O.o0OOo00O;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class Wja3o2vx62 extends R7N8DF4OVS {
    private final int criticalSectionEnterTimeoutMs;
    private final long eventCleanUpAge;
    private final int loadBatchSize;
    private final int maxBlobByteSizePerRow;
    private final long maxStorageSizeInBytes;

    public Wja3o2vx62(int i, int i2, int i3, long j, long j2) {
        this.maxStorageSizeInBytes = j;
        this.loadBatchSize = i;
        this.criticalSectionEnterTimeoutMs = i2;
        this.eventCleanUpAge = j2;
        this.maxBlobByteSizePerRow = i3;
    }

    public final long BsUTWEAMAI() {
        return this.maxStorageSizeInBytes;
    }

    public final int DxDJysLV5r() {
        return this.maxBlobByteSizePerRow;
    }

    public final int HISPj7KHQ7() {
        return this.criticalSectionEnterTimeoutMs;
    }

    public final long Wja3o2vx62() {
        return this.eventCleanUpAge;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        if (this.maxStorageSizeInBytes == ((Wja3o2vx62) r7n8df4ovs).maxStorageSizeInBytes) {
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) r7n8df4ovs;
            if (this.loadBatchSize == wja3o2vx62.loadBatchSize && this.criticalSectionEnterTimeoutMs == wja3o2vx62.criticalSectionEnterTimeoutMs && this.eventCleanUpAge == wja3o2vx62.eventCleanUpAge && this.maxBlobByteSizePerRow == wja3o2vx62.maxBlobByteSizePerRow) {
                return true;
            }
        }
        return false;
    }

    public final int eyd3OXAZgV() {
        return this.loadBatchSize;
    }

    public final int hashCode() {
        long j = this.maxStorageSizeInBytes;
        long j2 = this.eventCleanUpAge;
        return ((((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.loadBatchSize) * 1000003) ^ this.criticalSectionEnterTimeoutMs) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.maxBlobByteSizePerRow;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb.append(this.maxStorageSizeInBytes);
        sb.append(", loadBatchSize=");
        sb.append(this.loadBatchSize);
        sb.append(", criticalSectionEnterTimeoutMs=");
        sb.append(this.criticalSectionEnterTimeoutMs);
        sb.append(", eventCleanUpAge=");
        sb.append(this.eventCleanUpAge);
        sb.append(", maxBlobByteSizePerRow=");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.maxBlobByteSizePerRow, "}");
    }
}
