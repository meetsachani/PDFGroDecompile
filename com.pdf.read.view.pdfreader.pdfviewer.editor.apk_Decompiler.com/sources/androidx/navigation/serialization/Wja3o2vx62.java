package androidx.navigation.serialization;

import com.ironsource.d9;
import com.ironsource.dc;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.oOooo0o.C3500OooOOOO;
import oOOO0O0O.oOooo0o.C3507OooOo0O;

public final class Wja3o2vx62 {
    private final String path;
    private String pathArgs = "";
    private String queryArgs = "";
    private final KSerializer serializer;

    public Wja3o2vx62(KSerializer kSerializer) {
        this.serializer = kSerializer;
        this.path = kSerializer.getDescriptor().SJowARcXwM();
    }

    public final RouteBuilder$ParamType DxDJysLV5r(int i, C3507OooOo0O oooOo0O) {
        return ((oooOo0O instanceof C3500OooOOOO) || this.serializer.getDescriptor().OyIbF7L6XB(i)) ? RouteBuilder$ParamType.QUERY : RouteBuilder$ParamType.PATH;
    }

    public final void HISPj7KHQ7(String str) {
        this.pathArgs += '/' + str;
    }

    public final void Wja3o2vx62(String str, String str2) {
        this.queryArgs += (this.queryArgs.length() == 0 ? "?" : d9.i.c) + str + dc.T + str2;
    }

    public final String eyd3OXAZgV() {
        return this.path + this.pathArgs + this.queryArgs;
    }
}
