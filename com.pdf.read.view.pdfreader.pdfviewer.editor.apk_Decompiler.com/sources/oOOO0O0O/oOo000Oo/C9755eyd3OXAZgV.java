package oOOO0O0O.oOo000oo;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import okio.ByteString;

/* renamed from: oOOO0O0O.oOo000oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9755eyd3OXAZgV {
    public int DxDJysLV5r = 0;
    public C9753Wja3o2vx62[] HISPj7KHQ7 = new C9753Wja3o2vx62[8];
    public int Wja3o2vx62 = 7;
    public int eyd3OXAZgV = 0;
    private final List<C9753Wja3o2vx62> headerList = new ArrayList();
    private int headerTableSizeSetting = 4096;
    private int maxDynamicTableByteCount = 4096;
    private final C8770OooO0O0 source;

    public C9755eyd3OXAZgV(C9751R7N8DF4OVS r7n8df4ovs) {
        this.source = SJowARcXwM.OooO0Oo(r7n8df4ovs);
    }

    public final void BsUTWEAMAI(C9753Wja3o2vx62 wja3o2vx62) {
        this.headerList.add(wja3o2vx62);
        int i = this.maxDynamicTableByteCount;
        int i2 = wja3o2vx62.eyd3OXAZgV;
        if (i2 > i) {
            Arrays.fill(this.HISPj7KHQ7, (Object) null);
            this.Wja3o2vx62 = this.HISPj7KHQ7.length - 1;
            this.eyd3OXAZgV = 0;
            this.DxDJysLV5r = 0;
            return;
        }
        HISPj7KHQ7((this.DxDJysLV5r + i2) - i);
        int i3 = this.eyd3OXAZgV + 1;
        C9753Wja3o2vx62[] wja3o2vx62Arr = this.HISPj7KHQ7;
        if (i3 > wja3o2vx62Arr.length) {
            C9753Wja3o2vx62[] wja3o2vx62Arr2 = new C9753Wja3o2vx62[(wja3o2vx62Arr.length * 2)];
            System.arraycopy(wja3o2vx62Arr, 0, wja3o2vx62Arr2, wja3o2vx62Arr.length, wja3o2vx62Arr.length);
            this.Wja3o2vx62 = this.HISPj7KHQ7.length - 1;
            this.HISPj7KHQ7 = wja3o2vx62Arr2;
        }
        int i4 = this.Wja3o2vx62;
        this.Wja3o2vx62 = i4 - 1;
        this.HISPj7KHQ7[i4] = wja3o2vx62;
        this.eyd3OXAZgV++;
        this.DxDJysLV5r += i2;
    }

    public final void DxDJysLV5r(int i) {
        this.headerTableSizeSetting = i;
        this.maxDynamicTableByteCount = i;
        int i2 = this.DxDJysLV5r;
        if (i >= i2) {
            return;
        }
        if (i == 0) {
            Arrays.fill(this.HISPj7KHQ7, (Object) null);
            this.Wja3o2vx62 = this.HISPj7KHQ7.length - 1;
            this.eyd3OXAZgV = 0;
            this.DxDJysLV5r = 0;
            return;
        }
        HISPj7KHQ7(i2 - i);
    }

    public final int HISPj7KHQ7(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.HISPj7KHQ7.length;
            while (true) {
                length--;
                i2 = this.Wja3o2vx62;
                if (length < i2 || i <= 0) {
                    C9753Wja3o2vx62[] wja3o2vx62Arr = this.HISPj7KHQ7;
                    System.arraycopy(wja3o2vx62Arr, i2 + 1, wja3o2vx62Arr, i2 + 1 + i3, this.eyd3OXAZgV);
                    this.Wja3o2vx62 += i3;
                } else {
                    int i4 = this.HISPj7KHQ7[length].eyd3OXAZgV;
                    i -= i4;
                    this.DxDJysLV5r -= i4;
                    this.eyd3OXAZgV--;
                    i3++;
                }
            }
            C9753Wja3o2vx62[] wja3o2vx62Arr2 = this.HISPj7KHQ7;
            System.arraycopy(wja3o2vx62Arr2, i2 + 1, wja3o2vx62Arr2, i2 + 1 + i3, this.eyd3OXAZgV);
            this.Wja3o2vx62 += i3;
        }
        return i3;
    }

    public final ByteString R7N8DF4OVS() {
        byte readByte = this.source.readByte();
        byte b2 = readByte & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        boolean z = (readByte & 128) == 128;
        int SJowARcXwM = SJowARcXwM(b2, 127);
        return z ? ByteString.of(OooO0OO.DxDJysLV5r().HISPj7KHQ7(this.source.Oooo0((long) SJowARcXwM))) : this.source.OoooOOO((long) SJowARcXwM);
    }

    public final int SJowARcXwM(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte readByte = this.source.readByte();
            byte b2 = readByte & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if ((readByte & 128) == 0) {
                return i2 + (b2 << i4);
            }
            i2 += (readByte & Byte.MAX_VALUE) << i4;
            i4 += 7;
        }
    }

    public final ArrayList Wja3o2vx62() {
        ArrayList arrayList = new ArrayList(this.headerList);
        this.headerList.clear();
        return arrayList;
    }

    public final void cWbN6pumKk() {
        while (!this.source.Oooooo0()) {
            byte readByte = this.source.readByte();
            byte b2 = readByte & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (b2 == 128) {
                throw new IOException("index == 0");
            } else if ((readByte & 128) == 128) {
                int SJowARcXwM = SJowARcXwM(b2, 127);
                int i = SJowARcXwM - 1;
                if (i < 0 || i > C9745BsUTWEAMAI.STATIC_HEADER_TABLE.length - 1) {
                    int length = this.Wja3o2vx62 + 1 + (i - C9745BsUTWEAMAI.STATIC_HEADER_TABLE.length);
                    if (length >= 0) {
                        C9753Wja3o2vx62[] wja3o2vx62Arr = this.HISPj7KHQ7;
                        if (length <= wja3o2vx62Arr.length - 1) {
                            this.headerList.add(wja3o2vx62Arr[length]);
                        }
                    }
                    throw new IOException(C2371HISPj7KHQ7.cWbN6pumKk(SJowARcXwM, "Header index too large "));
                }
                this.headerList.add(C9745BsUTWEAMAI.STATIC_HEADER_TABLE[i]);
            } else if (b2 == 64) {
                ByteString R7N8DF4OVS = R7N8DF4OVS();
                C9745BsUTWEAMAI.Wja3o2vx62(R7N8DF4OVS);
                BsUTWEAMAI(new C9753Wja3o2vx62(R7N8DF4OVS, R7N8DF4OVS()));
            } else if ((readByte & 64) == 64) {
                BsUTWEAMAI(new C9753Wja3o2vx62(eyd3OXAZgV(SJowARcXwM(b2, 63) - 1), R7N8DF4OVS()));
            } else if ((readByte & 32) == 32) {
                int SJowARcXwM2 = SJowARcXwM(b2, 31);
                this.maxDynamicTableByteCount = SJowARcXwM2;
                if (SJowARcXwM2 < 0 || SJowARcXwM2 > this.headerTableSizeSetting) {
                    throw new IOException("Invalid dynamic table size update " + this.maxDynamicTableByteCount);
                }
                int i2 = this.DxDJysLV5r;
                if (SJowARcXwM2 < i2) {
                    if (SJowARcXwM2 == 0) {
                        Arrays.fill(this.HISPj7KHQ7, (Object) null);
                        this.Wja3o2vx62 = this.HISPj7KHQ7.length - 1;
                        this.eyd3OXAZgV = 0;
                        this.DxDJysLV5r = 0;
                    } else {
                        HISPj7KHQ7(i2 - SJowARcXwM2);
                    }
                }
            } else if (b2 == 16 || b2 == 0) {
                ByteString R7N8DF4OVS2 = R7N8DF4OVS();
                C9745BsUTWEAMAI.Wja3o2vx62(R7N8DF4OVS2);
                this.headerList.add(new C9753Wja3o2vx62(R7N8DF4OVS2, R7N8DF4OVS()));
            } else {
                this.headerList.add(new C9753Wja3o2vx62(eyd3OXAZgV(SJowARcXwM(b2, 15) - 1), R7N8DF4OVS()));
            }
        }
    }

    public final ByteString eyd3OXAZgV(int i) {
        if (i >= 0 && i <= C9745BsUTWEAMAI.STATIC_HEADER_TABLE.length - 1) {
            return C9745BsUTWEAMAI.STATIC_HEADER_TABLE[i].HISPj7KHQ7;
        }
        int length = this.Wja3o2vx62 + 1 + (i - C9745BsUTWEAMAI.STATIC_HEADER_TABLE.length);
        if (length >= 0) {
            C9753Wja3o2vx62[] wja3o2vx62Arr = this.HISPj7KHQ7;
            if (length < wja3o2vx62Arr.length) {
                return wja3o2vx62Arr[length].HISPj7KHQ7;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }
}
