package oOOO0O0O.o000oo0o;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.inputmethod.EditorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.OoooOo0.C0769DxDJysLV5r;
import oOOO0O0O.o0000o0O.C1303OooOO0o;

/* renamed from: oOOO0O0O.o000oo0o.OooO0oO  reason: case insensitive filesystem */
public final class C1772OooO0oO {
    private static final Object CONFIG_LOCK = new Object();
    private static final Object INSTANCE_LOCK = new Object();
    private static final String NOT_INITIALIZED_ERROR_TEXT = "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.";
    private static volatile boolean sHasDoneDefaultConfigLookup;
    private static volatile C1772OooO0oO sInstance;
    public final C1771OooO0o0 HISPj7KHQ7;
    private final int mEmojiSpanIndicatorColor = -16711936;
    private final boolean mEmojiSpanIndicatorEnabled = false;
    /* access modifiers changed from: private */
    public final C1769OooO0O0 mGlyphChecker;
    private final C1790OyIbF7L6XB mHelper;
    private final Set<OooO0OO> mInitCallbacks;
    private final ReadWriteLock mInitLock;
    private volatile int mLoadState = 3;
    private final Handler mMainHandler;
    private final int mMetadataLoadStrategy;
    /* access modifiers changed from: private */
    public final OooO0o mSpanFactory;

    /* JADX WARNING: type inference failed for: r5v5, types: [oOOO0O0O.o000oo0o.OyIbF7L6XB, oOOO0O0O.o000oo0o.SJowARcXwM] */
    public C1772OooO0oO(OooO oooO) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mInitLock = reentrantReadWriteLock;
        this.HISPj7KHQ7 = oooO.HISPj7KHQ7;
        int i = oooO.Wja3o2vx62;
        this.mMetadataLoadStrategy = i;
        this.mGlyphChecker = oooO.eyd3OXAZgV;
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.mInitCallbacks = new C0769DxDJysLV5r(0);
        this.mSpanFactory = new C1303OooOO0o(17);
        ? oyIbF7L6XB = new C1790OyIbF7L6XB(this);
        this.mHelper = oyIbF7L6XB;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.mLoadState = 0;
            } catch (Throwable th) {
                this.mInitLock.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (BsUTWEAMAI() == 0) {
            oyIbF7L6XB.HISPj7KHQ7();
        }
    }

    public static void R7N8DF4OVS(OooO oooO) {
        if (sInstance == null) {
            synchronized (INSTANCE_LOCK) {
                try {
                    if (sInstance == null) {
                        sInstance = new C1772OooO0oO(oooO);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static boolean cWbN6pumKk() {
        return sInstance != null;
    }

    public static C1772OooO0oO eyd3OXAZgV() {
        C1772OooO0oO oooO0oO;
        synchronized (INSTANCE_LOCK) {
            try {
                oooO0oO = sInstance;
                if (!(oooO0oO != null)) {
                    throw new IllegalStateException(NOT_INITIALIZED_ERROR_TEXT);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO0oO;
    }

    public final int BsUTWEAMAI() {
        this.mInitLock.readLock().lock();
        try {
            return this.mLoadState;
        } finally {
            this.mInitLock.readLock().unlock();
        }
    }

    public final int DxDJysLV5r() {
        return this.mEmojiSpanIndicatorColor;
    }

    /* JADX INFO: finally extract failed */
    public final void OooO00o(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.mInitLock.writeLock().lock();
        try {
            this.mLoadState = 2;
            arrayList.addAll(this.mInitCallbacks);
            this.mInitCallbacks.clear();
            this.mInitLock.writeLock().unlock();
            this.mMainHandler.post(new C1770OooO0Oo(arrayList, this.mLoadState, th));
        } catch (Throwable th2) {
            this.mInitLock.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: finally extract failed */
    public final void OooO0O0() {
        ArrayList arrayList = new ArrayList();
        this.mInitLock.writeLock().lock();
        try {
            this.mLoadState = 1;
            arrayList.addAll(this.mInitCallbacks);
            this.mInitCallbacks.clear();
            this.mInitLock.writeLock().unlock();
            this.mMainHandler.post(new C1770OooO0Oo(arrayList, this.mLoadState, (Throwable) null));
        } catch (Throwable th) {
            this.mInitLock.writeLock().unlock();
            throw th;
        }
    }

    public final CharSequence OooO0OO(int i, int i2, CharSequence charSequence, int i3, int i4) {
        if (!(BsUTWEAMAI() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        } else if (i < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        } else if (i2 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        } else if (i3 >= 0) {
            eyd3OXAZgV.OooO00o(i <= i2, "start should be <= than end");
            if (charSequence == null) {
                return null;
            }
            eyd3OXAZgV.OooO00o(i <= charSequence.length(), "start should be < than charSequence length");
            eyd3OXAZgV.OooO00o(i2 <= charSequence.length(), "end should be < than charSequence length");
            if (charSequence.length() == 0 || i == i2) {
                return charSequence;
            }
            return this.mHelper.Wja3o2vx62(charSequence, i, i2, i3, i4 == 1);
        } else {
            throw new IllegalArgumentException("maxEmojiCount cannot be negative");
        }
    }

    public final void OooO0Oo(OooO0OO oooO0OO) {
        eyd3OXAZgV.OooO0Oo(oooO0OO, "initCallback cannot be null");
        this.mInitLock.writeLock().lock();
        try {
            if (this.mLoadState != 1) {
                if (this.mLoadState != 2) {
                    this.mInitCallbacks.add(oooO0OO);
                }
            }
            this.mMainHandler.post(new C1770OooO0Oo(Arrays.asList(new OooO0OO[]{oooO0OO}), this.mLoadState, (Throwable) null));
        } finally {
            this.mInitLock.writeLock().unlock();
        }
    }

    public final void OooO0o(EditorInfo editorInfo) {
        if (BsUTWEAMAI() == 1 && editorInfo != null) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            this.mHelper.eyd3OXAZgV(editorInfo);
        }
    }

    public final void OooO0o0(OooO0OO oooO0OO) {
        eyd3OXAZgV.OooO0Oo(oooO0OO, "initCallback cannot be null");
        this.mInitLock.writeLock().lock();
        try {
            this.mInitCallbacks.remove(oooO0OO);
        } finally {
            this.mInitLock.writeLock().unlock();
        }
    }

    public final void OyIbF7L6XB() {
        if (!(this.mMetadataLoadStrategy == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        } else if (BsUTWEAMAI() != 1) {
            this.mInitLock.writeLock().lock();
            try {
                if (this.mLoadState != 0) {
                    this.mLoadState = 0;
                    this.mInitLock.writeLock().unlock();
                    this.mHelper.HISPj7KHQ7();
                }
            } finally {
                this.mInitLock.writeLock().unlock();
            }
        }
    }

    public final boolean SJowARcXwM() {
        return this.mEmojiSpanIndicatorEnabled;
    }
}
