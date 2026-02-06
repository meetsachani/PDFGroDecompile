package com.google.common.collect;

import oOOO0O0O.o0Ooo.o00000O0;

public final class o0000O0 extends R7N8DF4OVS {
    public Cut o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ o00000O0 o0000OOO;
    public final /* synthetic */ o0000O0O o0000OOo;

    public /* synthetic */ o0000O0(o0000O0O o0000o0o, Cut cut, o00000O0 o00000o0, int i) {
        this.o0000OO0 = i;
        this.o0000OOo = o0000o0o;
        this.o0000OOO = o00000o0;
        this.o0000OO = cut;
    }

    public final Object HISPj7KHQ7() {
        Range<C> range;
        switch (this.o0000OO0) {
            case 0:
                if (this.o0000OOo.complementLowerBoundWindow.upperBound.isLessThan(this.o0000OO) || this.o0000OO == Cut.aboveAll()) {
                    Wja3o2vx62();
                    return null;
                }
                o00000O0 o00000o0 = this.o0000OOO;
                if (o00000o0.hasNext()) {
                    Range range2 = (Range) o00000o0.next();
                    range = Range.create(this.o0000OO, range2.lowerBound);
                    this.o0000OO = range2.upperBound;
                } else {
                    range = Range.create(this.o0000OO, Cut.aboveAll());
                    this.o0000OO = Cut.aboveAll();
                }
                return new ImmutableEntry(range.lowerBound, range);
            default:
                if (this.o0000OO == Cut.belowAll()) {
                    Wja3o2vx62();
                    return null;
                }
                o00000O0 o00000o02 = this.o0000OOO;
                boolean hasNext = o00000o02.hasNext();
                o0000O0O o0000o0o = this.o0000OOo;
                if (hasNext) {
                    Range range3 = (Range) o00000o02.next();
                    Range<C> create = Range.create(range3.upperBound, this.o0000OO);
                    this.o0000OO = range3.lowerBound;
                    if (o0000o0o.complementLowerBoundWindow.lowerBound.isLessThan(create.lowerBound)) {
                        return new ImmutableEntry(create.lowerBound, create);
                    }
                } else if (o0000o0o.complementLowerBoundWindow.lowerBound.isLessThan(Cut.belowAll())) {
                    Range create2 = Range.create(Cut.belowAll(), this.o0000OO);
                    this.o0000OO = Cut.belowAll();
                    return new ImmutableEntry(Cut.belowAll(), create2);
                }
                Wja3o2vx62();
                return null;
        }
    }
}
