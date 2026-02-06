package androidx.navigation;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle;
import oOOO0O0O.o0OoOOoO.C5063DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class NavBackStackEntryState implements Parcelable {
    public static final Parcelable.Creator<NavBackStackEntryState> CREATOR = new C5063DxDJysLV5r(18);
    private final Bundle args;
    private final int destinationId;
    private final String id;
    private final Bundle savedState;

    public NavBackStackEntryState(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "entry");
        this.id = eyd3oxazgv.BsUTWEAMAI();
        this.destinationId = eyd3oxazgv.DxDJysLV5r().OooO0O0();
        this.args = eyd3oxazgv.eyd3OXAZgV();
        Bundle bundle = new Bundle();
        this.savedState = bundle;
        eyd3oxazgv.SJowARcXwM(bundle);
    }

    public final eyd3OXAZgV BsUTWEAMAI(Context context, cWbN6pumKk cwbn6pumkk, Lifecycle.State state, NavControllerViewModel navControllerViewModel) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(state, "hostLifecycleState");
        Bundle bundle = this.args;
        if (bundle != null) {
            bundle.setClassLoader(context.getClassLoader());
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        String str = this.id;
        Bundle bundle3 = this.savedState;
        C8255OooO0o0.OooOOO0(str, "id");
        return new eyd3OXAZgV(context, cwbn6pumkk, bundle2, state, navControllerViewModel, str, bundle3);
    }

    public final int HISPj7KHQ7() {
        return this.destinationId;
    }

    public final int describeContents() {
        return 0;
    }

    public final String eyd3OXAZgV() {
        return this.id;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeInt(this.destinationId);
        parcel.writeBundle(this.args);
        parcel.writeBundle(this.savedState);
    }

    public NavBackStackEntryState(Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "inParcel");
        String readString = parcel.readString();
        C8255OooO0o0.OooOO0(readString);
        this.id = readString;
        this.destinationId = parcel.readInt();
        Class<NavBackStackEntryState> cls = NavBackStackEntryState.class;
        this.args = parcel.readBundle(cls.getClassLoader());
        Bundle readBundle = parcel.readBundle(cls.getClassLoader());
        C8255OooO0o0.OooOO0(readBundle);
        this.savedState = readBundle;
    }
}
