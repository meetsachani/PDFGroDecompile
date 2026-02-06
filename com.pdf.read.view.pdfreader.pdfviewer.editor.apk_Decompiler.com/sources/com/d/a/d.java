package com.d.a;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o0O0o0.BsUTWEAMAI;
import oOOO0O0O.o0O0o0.DxDJysLV5r;
import oOOO0O0O.o0O0o0.Wja3o2vx62;
import oOOO0O0O.o0O0o0.eyd3OXAZgV;

public class d extends g implements Iterable<DxDJysLV5r> {
    private final List<String> d = new ArrayList();
    private final List<g> e = new ArrayList();
    private transient eyd3OXAZgV f = new eyd3OXAZgV();

    public static d a(Reader reader) throws IOException {
        return g.b(reader).g();
    }

    public d b(String str) {
        if (str != null) {
            int d2 = d(str);
            if (d2 != -1) {
                this.f.Wja3o2vx62(d2);
                this.d.remove(d2);
                this.e.remove(d2);
            }
            return this;
        }
        throw new NullPointerException("name is null");
    }

    public List<String> b_() {
        return Collections.unmodifiableList(this.d);
    }

    public g c(String str) {
        if (str != null) {
            int d2 = d(str);
            if (d2 != -1) {
                return this.e.get(d2);
            }
            return null;
        }
        throw new NullPointerException("name is null");
    }

    public int d(String str) {
        int HISPj7KHQ7 = this.f.HISPj7KHQ7(str);
        return (HISPj7KHQ7 == -1 || !str.equals(this.d.get(HISPj7KHQ7))) ? this.d.lastIndexOf(str) : HISPj7KHQ7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.d.equals(dVar.d) && this.e.equals(dVar.e);
    }

    public boolean f() {
        return true;
    }

    public d g() {
        return this;
    }

    public int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + 31) * 31);
    }

    public Iterator<DxDJysLV5r> iterator() {
        return new Wja3o2vx62(this.d.iterator(), this.e.iterator());
    }

    public static d a(String str) {
        return g.e(str).g();
    }

    public d b(String str, g gVar) {
        if (str == null) {
            throw new NullPointerException("name is null");
        } else if (gVar != null) {
            int d2 = d(str);
            if (d2 != -1) {
                this.e.set(d2, gVar);
            } else {
                this.f.eyd3OXAZgV(str, this.d.size());
                this.d.add(str);
                this.e.add(gVar);
            }
            return this;
        } else {
            throw new NullPointerException("value is null");
        }
    }

    public d a(String str, long j) {
        b(str, g.a(j));
        return this;
    }

    public d b(String str, String str2) {
        b(str, g.f(str2));
        return this;
    }

    public d a(String str, g gVar) {
        if (str == null) {
            throw new NullPointerException("name is null");
        } else if (gVar != null) {
            this.f.eyd3OXAZgV(str, this.d.size());
            this.d.add(str);
            this.e.add(gVar);
            return this;
        } else {
            throw new NullPointerException("value is null");
        }
    }

    public d a(String str, String str2) {
        a(str, g.f(str2));
        return this;
    }

    public void a(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        Writer writer = bsUTWEAMAI.HISPj7KHQ7;
        writer.write(Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
        Iterator<DxDJysLV5r> it2 = iterator();
        boolean z = true;
        while (it2.hasNext()) {
            DxDJysLV5r next = it2.next();
            if (!z) {
                writer.write(44);
            }
            bsUTWEAMAI.HISPj7KHQ7(next.HISPj7KHQ7());
            writer.write(58);
            next.Wja3o2vx62().a(bsUTWEAMAI);
            z = false;
        }
        writer.write(Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
    }
}
