package oOOO0O0O.o00O0000;

import android.database.Cursor;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.io.PrintWriter;
import java.util.Arrays;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O0ooO.BsUTWEAMAI;
import oOOO0O0O.o0O0ooO.HISPj7KHQ7;

public final class eyd3OXAZgV extends MutableLiveData {
    private final Bundle mArgs;
    private final int mId;
    private LifecycleOwner mLifecycleOwner;
    private final BsUTWEAMAI mLoader;
    private DxDJysLV5r mObserver;
    private BsUTWEAMAI mPriorLoader = null;

    public eyd3OXAZgV(int i, Bundle bundle, BsUTWEAMAI bsUTWEAMAI) {
        this.mId = i;
        this.mArgs = bundle;
        this.mLoader = bsUTWEAMAI;
        if (bsUTWEAMAI.Wja3o2vx62 == null) {
            bsUTWEAMAI.Wja3o2vx62 = this;
            bsUTWEAMAI.HISPj7KHQ7 = i;
            return;
        }
        throw new IllegalStateException("There is already a listener registered");
    }

    public final BsUTWEAMAI DxDJysLV5r(LifecycleOwner lifecycleOwner, HISPj7KHQ7 hISPj7KHQ7) {
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(this.mLoader, hISPj7KHQ7);
        observe(lifecycleOwner, dxDJysLV5r);
        DxDJysLV5r dxDJysLV5r2 = this.mObserver;
        if (dxDJysLV5r2 != null) {
            removeObserver(dxDJysLV5r2);
        }
        this.mLifecycleOwner = lifecycleOwner;
        this.mObserver = dxDJysLV5r;
        return this.mLoader;
    }

    public final void HISPj7KHQ7() {
        this.mLoader.HISPj7KHQ7();
        this.mLoader.BsUTWEAMAI = true;
        DxDJysLV5r dxDJysLV5r = this.mObserver;
        if (dxDJysLV5r != null) {
            removeObserver(dxDJysLV5r);
            dxDJysLV5r.eyd3OXAZgV();
        }
        BsUTWEAMAI bsUTWEAMAI = this.mLoader;
        eyd3OXAZgV eyd3oxazgv = bsUTWEAMAI.Wja3o2vx62;
        if (eyd3oxazgv == null) {
            throw new IllegalStateException("No listener register");
        } else if (eyd3oxazgv == this) {
            bsUTWEAMAI.Wja3o2vx62 = null;
            if (dxDJysLV5r != null) {
                boolean Wja3o2vx62 = dxDJysLV5r.Wja3o2vx62();
            }
            this.mLoader.Wja3o2vx62();
        } else {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
    }

    public final void Wja3o2vx62(String str, PrintWriter printWriter) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.mId);
        printWriter.print(" mArgs=");
        printWriter.println(this.mArgs);
        printWriter.print(str);
        printWriter.print("mLoader=");
        printWriter.println(this.mLoader);
        BsUTWEAMAI bsUTWEAMAI = this.mLoader;
        String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(str, "  ");
        oOOO0O0O.o0O0ooO.eyd3OXAZgV eyd3oxazgv = (oOOO0O0O.o0O0ooO.eyd3OXAZgV) bsUTWEAMAI;
        eyd3oxazgv.getClass();
        printWriter.print(OyIbF7L6XB);
        printWriter.print("mId=");
        printWriter.print(eyd3oxazgv.HISPj7KHQ7);
        printWriter.print(" mListener=");
        printWriter.println(eyd3oxazgv.Wja3o2vx62);
        if (eyd3oxazgv.DxDJysLV5r || eyd3oxazgv.cWbN6pumKk || eyd3oxazgv.SJowARcXwM) {
            printWriter.print(OyIbF7L6XB);
            printWriter.print("mStarted=");
            printWriter.print(eyd3oxazgv.DxDJysLV5r);
            printWriter.print(" mContentChanged=");
            printWriter.print(eyd3oxazgv.cWbN6pumKk);
            printWriter.print(" mProcessingChange=");
            printWriter.println(eyd3oxazgv.SJowARcXwM);
        }
        if (eyd3oxazgv.BsUTWEAMAI || eyd3oxazgv.R7N8DF4OVS) {
            printWriter.print(OyIbF7L6XB);
            printWriter.print("mAbandoned=");
            printWriter.print(eyd3oxazgv.BsUTWEAMAI);
            printWriter.print(" mReset=");
            printWriter.println(eyd3oxazgv.R7N8DF4OVS);
        }
        if (eyd3oxazgv.OyIbF7L6XB != null) {
            printWriter.print(OyIbF7L6XB);
            printWriter.print("mTask=");
            printWriter.print(eyd3oxazgv.OyIbF7L6XB);
            printWriter.print(" waiting=");
            eyd3oxazgv.OyIbF7L6XB.getClass();
            printWriter.println(false);
        }
        if (eyd3oxazgv.OooO00o != null) {
            printWriter.print(OyIbF7L6XB);
            printWriter.print("mCancellingTask=");
            printWriter.print(eyd3oxazgv.OooO00o);
            printWriter.print(" waiting=");
            eyd3oxazgv.OooO00o.getClass();
            printWriter.println(false);
        }
        printWriter.print(OyIbF7L6XB);
        printWriter.print("mUri=");
        printWriter.println(eyd3oxazgv.OooO0OO);
        printWriter.print(OyIbF7L6XB);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(eyd3oxazgv.OooO0Oo));
        printWriter.print(OyIbF7L6XB);
        printWriter.print("mSelection=");
        printWriter.println(eyd3oxazgv.OooO0o0);
        printWriter.print(OyIbF7L6XB);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(eyd3oxazgv.OooO0o));
        printWriter.print(OyIbF7L6XB);
        printWriter.print("mSortOrder=");
        printWriter.println(eyd3oxazgv.OooO0oO);
        printWriter.print(OyIbF7L6XB);
        printWriter.print("mCursor=");
        printWriter.println(eyd3oxazgv.OooO0oo);
        printWriter.print(OyIbF7L6XB);
        printWriter.print("mContentChanged=");
        printWriter.println(eyd3oxazgv.cWbN6pumKk);
        if (this.mObserver != null) {
            printWriter.print(str);
            printWriter.print("mCallbacks=");
            printWriter.println(this.mObserver);
            DxDJysLV5r dxDJysLV5r = this.mObserver;
            dxDJysLV5r.HISPj7KHQ7(str + "  ", printWriter);
        }
        printWriter.print(str);
        printWriter.print("mData=");
        BsUTWEAMAI bsUTWEAMAI2 = this.mLoader;
        Object value = getValue();
        bsUTWEAMAI2.getClass();
        StringBuilder sb = new StringBuilder(64);
        Wja3o2vx62.OooO0oO(value, sb);
        sb.append("}");
        printWriter.println(sb.toString());
        printWriter.print(str);
        printWriter.print("mStarted=");
        printWriter.println(hasActiveObservers());
    }

    public final void eyd3OXAZgV() {
        LifecycleOwner lifecycleOwner = this.mLifecycleOwner;
        DxDJysLV5r dxDJysLV5r = this.mObserver;
        if (lifecycleOwner != null && dxDJysLV5r != null) {
            super.removeObserver(dxDJysLV5r);
            observe(lifecycleOwner, dxDJysLV5r);
        }
    }

    public final void onActive() {
        BsUTWEAMAI bsUTWEAMAI = this.mLoader;
        bsUTWEAMAI.DxDJysLV5r = true;
        bsUTWEAMAI.R7N8DF4OVS = false;
        bsUTWEAMAI.BsUTWEAMAI = false;
        oOOO0O0O.o0O0ooO.eyd3OXAZgV eyd3oxazgv = (oOOO0O0O.o0O0ooO.eyd3OXAZgV) bsUTWEAMAI;
        Cursor cursor = eyd3oxazgv.OooO0oo;
        if (cursor != null) {
            eyd3oxazgv.BsUTWEAMAI(cursor);
        }
        boolean z = eyd3oxazgv.cWbN6pumKk;
        eyd3oxazgv.cWbN6pumKk = false;
        eyd3oxazgv.SJowARcXwM |= z;
        if (z || eyd3oxazgv.OooO0oo == null) {
            eyd3oxazgv.HISPj7KHQ7();
            eyd3oxazgv.OyIbF7L6XB = new HISPj7KHQ7(eyd3oxazgv);
            eyd3oxazgv.eyd3OXAZgV();
        }
    }

    public final void onInactive() {
        BsUTWEAMAI bsUTWEAMAI = this.mLoader;
        bsUTWEAMAI.DxDJysLV5r = false;
        ((oOOO0O0O.o0O0ooO.eyd3OXAZgV) bsUTWEAMAI).HISPj7KHQ7();
    }

    public final void removeObserver(Observer observer) {
        super.removeObserver(observer);
        this.mLifecycleOwner = null;
        this.mObserver = null;
    }

    public final void setValue(Object obj) {
        super.setValue(obj);
        BsUTWEAMAI bsUTWEAMAI = this.mPriorLoader;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.Wja3o2vx62();
            this.mPriorLoader = null;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #");
        sb.append(this.mId);
        sb.append(" : ");
        Wja3o2vx62.OooO0oO(this.mLoader, sb);
        sb.append("}}");
        return sb.toString();
    }
}
