package oOOO0O0O.o00O0Oo0;

import java.util.Arrays;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OO0.C2111OoooOOO;

/* renamed from: oOOO0O0O.o00O0Oo0.SJowARcXwM  reason: case insensitive filesystem */
public final class C2163SJowARcXwM implements C2164Wja3o2vx62 {
    private static final int AVAILABLE_EXTRA_CAPACITY = 100;
    private int allocatedCount;
    private C2147HISPj7KHQ7[] availableAllocations = new C2147HISPj7KHQ7[100];
    private int availableCount = 0;
    private final int individualAllocationSize = 65536;
    private final byte[] initialAllocationBlock = null;
    private int targetBufferSize;
    private final boolean trimOnReset = true;

    public final synchronized void BsUTWEAMAI(C2147HISPj7KHQ7 hISPj7KHQ7) {
        C2147HISPj7KHQ7[] hISPj7KHQ7Arr = this.availableAllocations;
        int i = this.availableCount;
        this.availableCount = i + 1;
        hISPj7KHQ7Arr[i] = hISPj7KHQ7;
        this.allocatedCount--;
        notifyAll();
    }

    public final synchronized void DxDJysLV5r(C2111OoooOOO ooooOOO) {
        while (ooooOOO != null) {
            try {
                C2147HISPj7KHQ7[] hISPj7KHQ7Arr = this.availableAllocations;
                int i = this.availableCount;
                this.availableCount = i + 1;
                C2147HISPj7KHQ7 hISPj7KHQ7 = ooooOOO.eyd3OXAZgV;
                hISPj7KHQ7.getClass();
                hISPj7KHQ7Arr[i] = hISPj7KHQ7;
                this.allocatedCount--;
                ooooOOO = ooooOOO.DxDJysLV5r;
                if (ooooOOO == null || ooooOOO.eyd3OXAZgV == null) {
                    ooooOOO = null;
                }
            } finally {
            }
        }
        notifyAll();
    }

    public final synchronized C2147HISPj7KHQ7 HISPj7KHQ7() {
        C2147HISPj7KHQ7 hISPj7KHQ7;
        try {
            int i = this.allocatedCount + 1;
            this.allocatedCount = i;
            int i2 = this.availableCount;
            if (i2 > 0) {
                C2147HISPj7KHQ7[] hISPj7KHQ7Arr = this.availableAllocations;
                int i3 = i2 - 1;
                this.availableCount = i3;
                hISPj7KHQ7 = hISPj7KHQ7Arr[i3];
                hISPj7KHQ7.getClass();
                this.availableAllocations[this.availableCount] = null;
            } else {
                C2147HISPj7KHQ7 hISPj7KHQ72 = new C2147HISPj7KHQ7(new byte[this.individualAllocationSize], 0);
                C2147HISPj7KHQ7[] hISPj7KHQ7Arr2 = this.availableAllocations;
                if (i > hISPj7KHQ7Arr2.length) {
                    this.availableAllocations = (C2147HISPj7KHQ7[]) Arrays.copyOf(hISPj7KHQ7Arr2, hISPj7KHQ7Arr2.length * 2);
                }
                hISPj7KHQ7 = hISPj7KHQ72;
            }
        } catch (Throwable th) {
            throw th;
        }
        return hISPj7KHQ7;
    }

    public final synchronized void R7N8DF4OVS() {
        if (this.trimOnReset) {
            cWbN6pumKk(0);
        }
    }

    public final synchronized void SJowARcXwM() {
        try {
            int i = 0;
            int max = Math.max(0, C1919OooOo0o.R7N8DF4OVS(this.targetBufferSize, this.individualAllocationSize) - this.allocatedCount);
            int i2 = this.availableCount;
            if (max < i2) {
                if (this.initialAllocationBlock != null) {
                    int i3 = i2 - 1;
                    while (i <= i3) {
                        C2147HISPj7KHQ7 hISPj7KHQ7 = this.availableAllocations[i];
                        hISPj7KHQ7.getClass();
                        if (hISPj7KHQ7.HISPj7KHQ7 == this.initialAllocationBlock) {
                            i++;
                        } else {
                            C2147HISPj7KHQ7 hISPj7KHQ72 = this.availableAllocations[i3];
                            hISPj7KHQ72.getClass();
                            if (hISPj7KHQ72.HISPj7KHQ7 != this.initialAllocationBlock) {
                                i3--;
                            } else {
                                C2147HISPj7KHQ7[] hISPj7KHQ7Arr = this.availableAllocations;
                                hISPj7KHQ7Arr[i] = hISPj7KHQ72;
                                hISPj7KHQ7Arr[i3] = hISPj7KHQ7;
                                i3--;
                                i++;
                            }
                        }
                    }
                    max = Math.max(max, i);
                    if (max >= this.availableCount) {
                        return;
                    }
                }
                Arrays.fill(this.availableAllocations, max, this.availableCount, (Object) null);
                this.availableCount = max;
            }
        } finally {
        }
    }

    public final int Wja3o2vx62() {
        return this.individualAllocationSize;
    }

    public final synchronized void cWbN6pumKk(int i) {
        boolean z = i < this.targetBufferSize;
        this.targetBufferSize = i;
        if (z) {
            SJowARcXwM();
        }
    }

    public final synchronized int eyd3OXAZgV() {
        return this.allocatedCount * this.individualAllocationSize;
    }
}
