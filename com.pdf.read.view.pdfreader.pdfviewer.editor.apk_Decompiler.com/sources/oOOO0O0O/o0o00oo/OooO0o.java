package oOOO0O0O.o0O00OO;

public final class OooO0o {
    private boolean isEncodeComplete;
    private boolean isFailed;
    private boolean isReleased;

    public final synchronized void BsUTWEAMAI() {
        this.isEncodeComplete = false;
        this.isReleased = false;
        this.isFailed = false;
    }

    public final synchronized boolean DxDJysLV5r() {
        this.isReleased = true;
        return HISPj7KHQ7();
    }

    public final boolean HISPj7KHQ7() {
        return (this.isFailed || this.isEncodeComplete) && this.isReleased;
    }

    public final synchronized boolean Wja3o2vx62() {
        this.isEncodeComplete = true;
        return HISPj7KHQ7();
    }

    public final synchronized boolean eyd3OXAZgV() {
        this.isFailed = true;
        return HISPj7KHQ7();
    }
}
