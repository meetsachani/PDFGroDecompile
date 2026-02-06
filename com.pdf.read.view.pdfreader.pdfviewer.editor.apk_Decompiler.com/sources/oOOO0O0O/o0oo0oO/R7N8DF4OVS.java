package oOOO0O0O.o0Oo0Oo;

public final class R7N8DF4OVS {
    private final C4652eyd3OXAZgV clock = C4652eyd3OXAZgV.HISPj7KHQ7;
    private boolean isOpen;

    public R7N8DF4OVS(int i) {
    }

    public final synchronized boolean BsUTWEAMAI() {
        if (this.isOpen) {
            return false;
        }
        this.isOpen = true;
        notifyAll();
        return true;
    }

    public final synchronized boolean DxDJysLV5r() {
        return this.isOpen;
    }

    public final synchronized void HISPj7KHQ7() {
        while (!this.isOpen) {
            wait();
        }
    }

    public final synchronized void Wja3o2vx62() {
        boolean z = false;
        while (!this.isOpen) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public final synchronized void eyd3OXAZgV() {
        this.isOpen = false;
    }
}
