package coil.network;

import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oooOO.C8792OooOoO;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Response;

public final class HISPj7KHQ7 {
    private final C8218SJowARcXwM cacheControl$delegate;
    private final C8218SJowARcXwM contentType$delegate;
    private final boolean isTls;
    private final long receivedResponseAtMillis;
    private final Headers responseHeaders;
    private final long sentRequestAtMillis;

    public HISPj7KHQ7(C8794OooOoOO oooOoOO) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.cacheControl$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new CacheResponse$cacheControl$2(this));
        this.contentType$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new CacheResponse$contentType$2(this));
        this.sentRequestAtMillis = Long.parseLong(oooOoOO.OooOo0(Long.MAX_VALUE));
        this.receivedResponseAtMillis = Long.parseLong(oooOoOO.OooOo0(Long.MAX_VALUE));
        this.isTls = Integer.parseInt(oooOoOO.OooOo0(Long.MAX_VALUE)) > 0;
        int parseInt = Integer.parseInt(oooOoOO.OooOo0(Long.MAX_VALUE));
        Headers.Builder builder = new Headers.Builder();
        int i = 0;
        while (i < parseInt) {
            String OooOo0 = oooOoOO.OooOo0(Long.MAX_VALUE);
            int i2 = C3167R7N8DF4OVS.HISPj7KHQ7;
            int o00000OO = OooOO0.o00000OO(OooOo0, ':', 0, false, 6);
            if (o00000OO != -1) {
                String substring = OooOo0.substring(0, o00000OO);
                C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                String obj = OooOO0.o0000ooO(substring).toString();
                String substring2 = OooOo0.substring(o00000OO + 1);
                C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String).substring(startIndex)");
                builder.addUnsafeNonAscii(obj, substring2);
                i++;
            } else {
                throw new IllegalArgumentException("Unexpected header: ".concat(OooOo0).toString());
            }
        }
        this.responseHeaders = builder.build();
    }

    public final long BsUTWEAMAI() {
        return this.sentRequestAtMillis;
    }

    public final Headers DxDJysLV5r() {
        return this.responseHeaders;
    }

    public final CacheControl HISPj7KHQ7() {
        return (CacheControl) this.cacheControl$delegate.getValue();
    }

    public final boolean R7N8DF4OVS() {
        return this.isTls;
    }

    public final MediaType Wja3o2vx62() {
        return (MediaType) this.contentType$delegate.getValue();
    }

    public final void cWbN6pumKk(C8792OooOoO oooOoO) {
        oooOoO.OoooO(this.sentRequestAtMillis);
        oooOoO.writeByte(10);
        oooOoO.OoooO(this.receivedResponseAtMillis);
        oooOoO.writeByte(10);
        oooOoO.OoooO(this.isTls ? 1 : 0);
        oooOoO.writeByte(10);
        oooOoO.OoooO((long) this.responseHeaders.size());
        oooOoO.writeByte(10);
        int size = this.responseHeaders.size();
        for (int i = 0; i < size; i++) {
            oooOoO.OooOoO(this.responseHeaders.name(i));
            oooOoO.OooOoO(": ");
            oooOoO.OooOoO(this.responseHeaders.value(i));
            oooOoO.writeByte(10);
        }
    }

    public final long eyd3OXAZgV() {
        return this.receivedResponseAtMillis;
    }

    public HISPj7KHQ7(Response response) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.cacheControl$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new CacheResponse$cacheControl$2(this));
        this.contentType$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new CacheResponse$contentType$2(this));
        this.sentRequestAtMillis = response.sentRequestAtMillis();
        this.receivedResponseAtMillis = response.receivedResponseAtMillis();
        this.isTls = response.handshake() != null;
        this.responseHeaders = response.headers();
    }
}
