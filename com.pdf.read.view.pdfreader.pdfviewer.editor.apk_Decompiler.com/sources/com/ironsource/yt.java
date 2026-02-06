package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public enum yt {
    Off(0),
    CurrentlyLoadedAds(1),
    CurrentlyLoadedAdsAndFullHistory(2);
    
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f5366b = null;
    /* access modifiers changed from: private */
    public final int a;

    public static final class a {
        private a() {
        }

        @NotNull
        public final yt a(int i) {
            yt ytVar;
            yt[] values = yt.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    ytVar = null;
                    break;
                }
                ytVar = values[i2];
                if (ytVar.a == i) {
                    break;
                }
                i2++;
            }
            return ytVar == null ? yt.CurrentlyLoadedAds : ytVar;
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    static {
        f5366b = new a((C8263OyIbF7L6XB) null);
    }

    private yt(int i) {
        this.a = i;
    }

    public final int b() {
        return this.a;
    }
}
