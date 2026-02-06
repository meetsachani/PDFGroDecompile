package com.google.common.collect;

/* renamed from: com.google.common.collect.OooOOo  reason: case insensitive filesystem */
public final class C4894OooOOo extends OooOOOO {
    public final /* synthetic */ int o0000Oo;
    public final /* synthetic */ CompactHashMap o0000OoO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4894OooOOo(CompactHashMap compactHashMap, int i) {
        super(compactHashMap);
        this.o0000Oo = i;
        this.o0000OoO = compactHashMap;
    }

    public final Object HISPj7KHQ7(int i) {
        switch (this.o0000Oo) {
            case 0:
                return this.o0000OoO.key(i);
            case 1:
                return new OooOo00(this.o0000OoO, i);
            default:
                return this.o0000OoO.value(i);
        }
    }
}
