package oOOO0O0O.ooooOOo0;

/* renamed from: oOOO0O0O.ooooOOo0.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C10060Wja3o2vx62 extends C10032HISPj7KHQ7 {
    private C10062eyd3OXAZgV params;

    public C10060Wja3o2vx62(boolean z, C10062eyd3OXAZgV eyd3oxazgv) {
        super(z);
        this.params = eyd3oxazgv;
    }

    public final C10062eyd3OXAZgV HISPj7KHQ7() {
        return this.params;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C10060Wja3o2vx62)) {
            return false;
        }
        C10060Wja3o2vx62 wja3o2vx62 = (C10060Wja3o2vx62) obj;
        C10062eyd3OXAZgV eyd3oxazgv = this.params;
        return eyd3oxazgv == null ? wja3o2vx62.params == null : eyd3oxazgv.equals(wja3o2vx62.params);
    }

    public int hashCode() {
        boolean z = !this.o0000OO0;
        C10062eyd3OXAZgV eyd3oxazgv = this.params;
        return eyd3oxazgv != null ? z ^ eyd3oxazgv.hashCode() ? 1 : 0 : z ? 1 : 0;
    }
}
