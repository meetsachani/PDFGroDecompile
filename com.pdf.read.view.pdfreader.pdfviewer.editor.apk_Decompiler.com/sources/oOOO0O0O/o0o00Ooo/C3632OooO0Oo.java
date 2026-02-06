package oOOO0O0O.o0O00OOO;

import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.o00OO0o.C2264OooO0o0;

/* renamed from: oOOO0O0O.o0O00OOO.OooO0Oo  reason: case insensitive filesystem */
public final class C3632OooO0Oo implements DxDJysLV5r {
    private static final Bitmap.Config DEFAULT_CONFIG = Bitmap.Config.ARGB_8888;
    private static final String TAG = "LruBitmapPool";
    private final Set<Bitmap.Config> allowedConfigs;
    private long currentSize;
    private int evictions;
    private int hits;
    private final long initialMaxSize;
    private long maxSize;
    private int misses;
    private int puts;
    private final C3633OooO0o0 strategy;
    private final OooO0OO tracker = new C2264OooO0o0(25);

    public C3632OooO0Oo(long j) {
        OooOO0 oooOO0 = new OooOO0();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add((Object) null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        Set<Bitmap.Config> unmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.initialMaxSize = j;
        this.maxSize = j;
        this.strategy = oooOO0;
        this.allowedConfigs = unmodifiableSet;
    }

    public final synchronized void BsUTWEAMAI(long j) {
        while (this.currentSize > j) {
            try {
                Bitmap removeLast = this.strategy.removeLast();
                if (removeLast == null) {
                    if (Log.isLoggable(TAG, 5)) {
                        Log.w(TAG, "Size mismatch, resetting");
                        HISPj7KHQ7();
                    }
                    this.currentSize = 0;
                    return;
                }
                this.tracker.getClass();
                this.currentSize -= (long) this.strategy.eyd3OXAZgV(removeLast);
                this.evictions++;
                if (Log.isLoggable(TAG, 3)) {
                    Log.d(TAG, "Evicting bitmap=" + this.strategy.HISPj7KHQ7(removeLast));
                }
                if (Log.isLoggable(TAG, 2)) {
                    HISPj7KHQ7();
                }
                removeLast.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void DxDJysLV5r(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                if (!bitmap.isRecycled()) {
                    if (bitmap.isMutable() && ((long) this.strategy.eyd3OXAZgV(bitmap)) <= this.maxSize) {
                        if (this.allowedConfigs.contains(bitmap.getConfig())) {
                            int eyd3OXAZgV = this.strategy.eyd3OXAZgV(bitmap);
                            this.strategy.DxDJysLV5r(bitmap);
                            this.tracker.getClass();
                            this.puts++;
                            this.currentSize += (long) eyd3OXAZgV;
                            if (Log.isLoggable(TAG, 2)) {
                                Log.v(TAG, "Put bitmap in pool=" + this.strategy.HISPj7KHQ7(bitmap));
                            }
                            if (Log.isLoggable(TAG, 2)) {
                                HISPj7KHQ7();
                            }
                            BsUTWEAMAI(this.maxSize);
                            return;
                        }
                    }
                    if (Log.isLoggable(TAG, 2)) {
                        Log.v(TAG, "Reject bitmap from pool, bitmap: " + this.strategy.HISPj7KHQ7(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.allowedConfigs.contains(bitmap.getConfig()));
                    }
                    bitmap.recycle();
                    return;
                }
                throw new IllegalStateException("Cannot pool recycled bitmap");
            } catch (Throwable th) {
                throw th;
            }
        } else {
            throw new NullPointerException("Bitmap must not be null");
        }
    }

    public final void HISPj7KHQ7() {
        Log.v(TAG, "Hits=" + this.hits + ", misses=" + this.misses + ", puts=" + this.puts + ", evictions=" + this.evictions + ", currentSize=" + this.currentSize + ", maxSize=" + this.maxSize + "\nStrategy=" + this.strategy);
    }

    public final Bitmap OooO0O0(int i, int i2, Bitmap.Config config) {
        Bitmap Wja3o2vx62 = Wja3o2vx62(i, i2, config);
        if (Wja3o2vx62 != null) {
            return Wja3o2vx62;
        }
        if (config == null) {
            config = DEFAULT_CONFIG;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    public final void OooOO0o() {
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "clearMemory");
        }
        BsUTWEAMAI(0);
    }

    public final Bitmap R7N8DF4OVS(int i, int i2, Bitmap.Config config) {
        Bitmap Wja3o2vx62 = Wja3o2vx62(i, i2, config);
        if (Wja3o2vx62 != null) {
            Wja3o2vx62.eraseColor(0);
            return Wja3o2vx62;
        }
        if (config == null) {
            config = DEFAULT_CONFIG;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    public final synchronized Bitmap Wja3o2vx62(int i, int i2, Bitmap.Config config) {
        Bitmap R7N8DF4OVS;
        try {
            if (config != Bitmap.Config.HARDWARE) {
                R7N8DF4OVS = this.strategy.R7N8DF4OVS(i, i2, config != null ? config : DEFAULT_CONFIG);
                if (R7N8DF4OVS == null) {
                    if (Log.isLoggable(TAG, 3)) {
                        Log.d(TAG, "Missing bitmap=" + this.strategy.Wja3o2vx62(i, i2, config));
                    }
                    this.misses++;
                } else {
                    this.hits++;
                    this.currentSize -= (long) this.strategy.eyd3OXAZgV(R7N8DF4OVS);
                    this.tracker.getClass();
                    R7N8DF4OVS.setHasAlpha(true);
                    R7N8DF4OVS.setPremultiplied(true);
                }
                if (Log.isLoggable(TAG, 2)) {
                    Log.v(TAG, "Get bitmap=" + this.strategy.Wja3o2vx62(i, i2, config));
                }
                if (Log.isLoggable(TAG, 2)) {
                    HISPj7KHQ7();
                }
            } else {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
        } catch (Throwable th) {
            throw th;
        }
        return R7N8DF4OVS;
    }

    public final void eyd3OXAZgV(int i) {
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "trimMemory, level=" + i);
        }
        if (i >= 40 || i >= 20) {
            OooOO0o();
        } else if (i >= 20 || i == 15) {
            BsUTWEAMAI(this.maxSize / 2);
        }
    }
}
