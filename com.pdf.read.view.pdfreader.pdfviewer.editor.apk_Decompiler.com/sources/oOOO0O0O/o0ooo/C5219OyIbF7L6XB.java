package oOOO0O0O.o0Ooo;

import java.util.Iterator;

/* renamed from: oOOO0O0O.o0Ooo.OyIbF7L6XB  reason: case insensitive filesystem */
public class C5219OyIbF7L6XB extends o000O000 {
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ o000OOO o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5219OyIbF7L6XB(o000OOO o000ooo, int i) {
        super(2);
        this.o0000OOO = i;
        this.o0000OOo = o000ooo;
    }

    public o000OOO Wja3o2vx62() {
        switch (this.o0000OOO) {
            case 0:
                return (OooO00o) this.o0000OOo;
            default:
                return (C5199Oooo0oo) this.o0000OOo;
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OOO) {
            case 0:
                return ((OooO00o) this.o0000OOo).entryIterator();
            default:
                return ((OooO0o) ((C5199Oooo0oo) this.o0000OOo)).o0000OO0.descendingEntryIterator();
        }
    }

    public final int size() {
        switch (this.o0000OOO) {
            case 0:
                return ((OooO00o) this.o0000OOo).distinctElements();
            default:
                return ((OooO0o) ((C5199Oooo0oo) this.o0000OOo)).o0000OO0.entrySet().size();
        }
    }
}
