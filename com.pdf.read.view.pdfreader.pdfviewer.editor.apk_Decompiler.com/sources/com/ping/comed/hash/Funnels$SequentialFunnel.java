package com.ping.comed.hash;

import java.io.Serializable;
import oOOO0O0O.ooOOoOOo.C9980OooO00o;

class Funnels$SequentialFunnel<E> implements Funnel<Iterable<? extends E>>, Serializable {
    private final Funnel<E> elementFunnel;

    public Funnels$SequentialFunnel(Funnel<E> funnel) {
        funnel.getClass();
        this.elementFunnel = funnel;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Funnels$SequentialFunnel) {
            return this.elementFunnel.equals(((Funnels$SequentialFunnel) obj).elementFunnel);
        }
        return false;
    }

    public void funnel(Iterable<? extends E> iterable, C9980OooO00o oooO00o) {
        for (Object funnel : iterable) {
            this.elementFunnel.funnel(funnel, oooO00o);
        }
    }

    public int hashCode() {
        return Funnels$SequentialFunnel.class.hashCode() ^ this.elementFunnel.hashCode();
    }

    public String toString() {
        return "Funnels.sequentialFunnel(" + this.elementFunnel + ")";
    }
}
