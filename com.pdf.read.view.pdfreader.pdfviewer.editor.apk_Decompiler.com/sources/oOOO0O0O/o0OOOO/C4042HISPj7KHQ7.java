package oOOO0O0O.o0OOOo;

import com.google.android.datatransport.Priority;

/* renamed from: oOOO0O0O.o0OOOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4042HISPj7KHQ7 extends C4041DxDJysLV5r {
    private final Integer code = null;
    private final C4040BsUTWEAMAI eventContext;
    private final Object payload;
    private final Priority priority;
    private final C4045R7N8DF4OVS productData;

    public C4042HISPj7KHQ7(Object obj, Priority priority2, C4047Wja3o2vx62 wja3o2vx62) {
        if (obj != null) {
            this.payload = obj;
            if (priority2 != null) {
                this.priority = priority2;
                this.productData = wja3o2vx62;
                return;
            }
            throw new NullPointerException("Null priority");
        }
        throw new NullPointerException("Null payload");
    }

    public final C4045R7N8DF4OVS DxDJysLV5r() {
        return this.productData;
    }

    public final Integer HISPj7KHQ7() {
        return this.code;
    }

    public final Object Wja3o2vx62() {
        return this.payload;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4041DxDJysLV5r)) {
            return false;
        }
        C4041DxDJysLV5r dxDJysLV5r = (C4041DxDJysLV5r) obj;
        Integer num = this.code;
        if (num != null ? num.equals(((C4042HISPj7KHQ7) dxDJysLV5r).code) : ((C4042HISPj7KHQ7) dxDJysLV5r).code == null) {
            if (this.payload.equals(((C4042HISPj7KHQ7) dxDJysLV5r).payload)) {
                C4042HISPj7KHQ7 hISPj7KHQ7 = (C4042HISPj7KHQ7) dxDJysLV5r;
                if (this.priority.equals(hISPj7KHQ7.priority)) {
                    C4045R7N8DF4OVS r7n8df4ovs = this.productData;
                    if (r7n8df4ovs == null) {
                        if (hISPj7KHQ7.productData == null) {
                            return true;
                        }
                    } else if (r7n8df4ovs.equals(hISPj7KHQ7.productData)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final Priority eyd3OXAZgV() {
        return this.priority;
    }

    public final int hashCode() {
        Integer num = this.code;
        int i = 0;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.payload.hashCode()) * 1000003) ^ this.priority.hashCode()) * 1000003;
        C4045R7N8DF4OVS r7n8df4ovs = this.productData;
        if (r7n8df4ovs != null) {
            i = r7n8df4ovs.hashCode();
        }
        return (hashCode ^ i) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.code + ", payload=" + this.payload + ", priority=" + this.priority + ", productData=" + this.productData + ", eventContext=null}";
    }
}
