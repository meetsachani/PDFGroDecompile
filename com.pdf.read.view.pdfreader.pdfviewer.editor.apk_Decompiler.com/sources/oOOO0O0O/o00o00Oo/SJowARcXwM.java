package oOOO0O0O.o00O00OO;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

public final class SJowARcXwM {
    private Object customData;
    private int flags;
    private byte[] httpBody;
    private int httpMethod;
    private Map<String, String> httpRequestHeaders;
    private String key;
    private long length;
    private long position;
    private Uri uri;
    private long uriPositionOffset;

    public SJowARcXwM() {
        this.httpMethod = 1;
        this.httpRequestHeaders = Collections.emptyMap();
        this.length = -1;
    }

    public final void BsUTWEAMAI(Map map) {
        this.httpRequestHeaders = map;
    }

    public final void DxDJysLV5r() {
        this.httpMethod = 2;
    }

    public final OyIbF7L6XB HISPj7KHQ7() {
        if (this.uri != null) {
            return new OyIbF7L6XB(this.uri, this.uriPositionOffset, this.httpMethod, this.httpBody, this.httpRequestHeaders, this.position, this.length, this.key, this.flags, this.customData);
        }
        throw new IllegalStateException("The uri must be set.");
    }

    public final void OyIbF7L6XB(String str) {
        this.uri = Uri.parse(str);
    }

    public final void R7N8DF4OVS(String str) {
        this.key = str;
    }

    public final void SJowARcXwM(Uri uri2) {
        this.uri = uri2;
    }

    public final void Wja3o2vx62(int i) {
        this.flags = i;
    }

    public final void cWbN6pumKk(long j) {
        this.position = j;
    }

    public final void eyd3OXAZgV(byte[] bArr) {
        this.httpBody = bArr;
    }

    public SJowARcXwM(OyIbF7L6XB oyIbF7L6XB) {
        this.uri = oyIbF7L6XB.HISPj7KHQ7;
        this.uriPositionOffset = oyIbF7L6XB.Wja3o2vx62;
        this.httpMethod = oyIbF7L6XB.eyd3OXAZgV;
        this.httpBody = oyIbF7L6XB.DxDJysLV5r;
        this.httpRequestHeaders = oyIbF7L6XB.BsUTWEAMAI;
        this.position = oyIbF7L6XB.R7N8DF4OVS;
        this.length = oyIbF7L6XB.cWbN6pumKk;
        this.key = oyIbF7L6XB.SJowARcXwM;
        this.flags = oyIbF7L6XB.OyIbF7L6XB;
        this.customData = oyIbF7L6XB.OooO00o;
    }
}
