package com.ping.comed.hash;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.ooOOoOOo.C9980OooO00o;

class Funnels$StringCharsetFunnel implements Funnel<CharSequence>, Serializable {
    private final Charset charset;

    class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final String charsetCanonicalName;

        public SerializedForm(Charset charset) {
            this.charsetCanonicalName = charset.name();
        }

        private Object readResolve() {
            return new Funnels$StringCharsetFunnel(Charset.forName(this.charsetCanonicalName));
        }
    }

    public Funnels$StringCharsetFunnel(Charset charset2) {
        charset2.getClass();
        this.charset = charset2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Funnels$StringCharsetFunnel) {
            return this.charset.equals(((Funnels$StringCharsetFunnel) obj).charset);
        }
        return false;
    }

    public void funnel(CharSequence charSequence, C9980OooO00o oooO00o) {
        Charset charset2 = this.charset;
        C8368OooOo0o oooOo0o = (C8368OooOo0o) oooO00o;
        oooOo0o.getClass();
        try {
            oooOo0o.eyd3OXAZgV(charSequence.toString().getBytes(charset2.name()));
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public int hashCode() {
        return Funnels$StringCharsetFunnel.class.hashCode() ^ this.charset.hashCode();
    }

    public String toString() {
        return "Funnels.stringFunnel(" + this.charset.name() + ")";
    }

    public Object writeReplace() {
        return new SerializedForm(this.charset);
    }
}
