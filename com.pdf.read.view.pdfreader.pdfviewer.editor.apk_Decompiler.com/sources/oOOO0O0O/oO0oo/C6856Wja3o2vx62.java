package oOOO0O0O.oO0Oo;

/* renamed from: oOOO0O0O.oO0Oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6856Wja3o2vx62 {
    private final C6855HISPj7KHQ7[] ecBlocks;
    private final int ecCodewordsPerBlock;

    public C6856Wja3o2vx62(int i, C6855HISPj7KHQ7... hISPj7KHQ7Arr) {
        this.ecCodewordsPerBlock = i;
        this.ecBlocks = hISPj7KHQ7Arr;
    }

    public final int DxDJysLV5r() {
        return eyd3OXAZgV() * this.ecCodewordsPerBlock;
    }

    public final C6855HISPj7KHQ7[] HISPj7KHQ7() {
        return this.ecBlocks;
    }

    public final int Wja3o2vx62() {
        return this.ecCodewordsPerBlock;
    }

    public final int eyd3OXAZgV() {
        int i = 0;
        for (C6855HISPj7KHQ7 HISPj7KHQ7 : this.ecBlocks) {
            i += HISPj7KHQ7.HISPj7KHQ7();
        }
        return i;
    }
}
