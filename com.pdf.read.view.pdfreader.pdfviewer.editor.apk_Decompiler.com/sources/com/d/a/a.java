package com.d.a;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o0O0o0.BsUTWEAMAI;
import oOOO0O0O.o0O0o0.HISPj7KHQ7;

public class a extends g implements Iterable<g> {
    private final List<g> d = new ArrayList();

    public a a(g gVar) {
        if (gVar != null) {
            this.d.add(gVar);
            return this;
        }
        throw new NullPointerException("value is null");
    }

    public int a_() {
        return this.d.size();
    }

    public boolean b() {
        return true;
    }

    public a c() {
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.d.equals(((a) obj).d);
        }
        return false;
    }

    public int hashCode() {
        return this.d.hashCode();
    }

    public Iterator<g> iterator() {
        return new HISPj7KHQ7(this.d.iterator(), 0);
    }

    public void a(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        Writer writer = bsUTWEAMAI.HISPj7KHQ7;
        writer.write(91);
        Iterator<g> it2 = iterator();
        boolean z = true;
        while (it2.hasNext()) {
            g next = it2.next();
            if (!z) {
                writer.write(44);
            }
            next.a(bsUTWEAMAI);
            z = false;
        }
        writer.write(93);
    }
}
