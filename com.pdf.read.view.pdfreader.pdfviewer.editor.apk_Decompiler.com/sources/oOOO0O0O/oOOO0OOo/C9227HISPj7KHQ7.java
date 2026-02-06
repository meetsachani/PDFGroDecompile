package oOOO0O0O.oOOO0Ooo;

import com.ironsource.d9;

/* renamed from: oOOO0O0O.oOOO0Ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9227HISPj7KHQ7 {
    public final /* synthetic */ C9228Wja3o2vx62 HISPj7KHQ7;
    private final String sharedPrefix;
    private final String sharedSuffix;

    public C9227HISPj7KHQ7(C9228Wja3o2vx62 wja3o2vx62) {
        this.HISPj7KHQ7 = wja3o2vx62;
        String HISPj7KHQ72 = C9228Wja3o2vx62.HISPj7KHQ7(wja3o2vx62);
        this.sharedPrefix = HISPj7KHQ72;
        this.sharedSuffix = C9228Wja3o2vx62.Wja3o2vx62(wja3o2vx62, HISPj7KHQ72);
    }

    public final String HISPj7KHQ7() {
        int length = this.sharedPrefix.length();
        C9228Wja3o2vx62 wja3o2vx62 = this.HISPj7KHQ7;
        if (length <= wja3o2vx62.contextLength) {
            return this.sharedPrefix;
        }
        StringBuilder sb = new StringBuilder("...");
        String str = this.sharedPrefix;
        sb.append(str.substring(str.length() - wja3o2vx62.contextLength));
        return sb.toString();
    }

    public final String Wja3o2vx62() {
        int length = this.sharedSuffix.length();
        C9228Wja3o2vx62 wja3o2vx62 = this.HISPj7KHQ7;
        if (length <= wja3o2vx62.contextLength) {
            return this.sharedSuffix;
        }
        return this.sharedSuffix.substring(0, wja3o2vx62.contextLength) + "...";
    }

    public final String eyd3OXAZgV(String str) {
        return d9.i.d + str.substring(this.sharedPrefix.length(), str.length() - this.sharedSuffix.length()) + d9.i.e;
    }
}
