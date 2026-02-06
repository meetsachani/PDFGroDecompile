package oOOO0O0O.o0OoOOoO;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.Mp4LocationData;
import androidx.media3.container.Mp4OrientationData;
import androidx.media3.container.Mp4TimestampData;
import androidx.media3.container.XmpData;
import androidx.navigation.NavBackStackEntryState;
import com.google.android.material.datepicker.DateValidatorPointBackward;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.RangeDateSelector;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.android.material.internal.ParcelableSparseBooleanArray;
import com.google.android.material.internal.ParcelableSparseIntArray;
import com.grow.pdfpro.photopick.internal.entity.Album;
import com.grow.pdfpro.photopick.internal.entity.Item;
import com.h6ah4i.android.widget.advrecyclerview.expandable.RecyclerViewExpandableItemManager$SavedState;
import com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.SavedState;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import zendesk.belvedere.b$b;
import zendesk.belvedere.p;
import zendesk.belvedere.q;

/* renamed from: oOOO0O0O.o0OoOOoO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C5063DxDJysLV5r implements Parcelable.Creator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C5063DxDJysLV5r(int i) {
        this.HISPj7KHQ7 = i;
    }

    public static Album[] HISPj7KHQ7(int i) {
        return HISPj7KHQ7(i);
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [com.google.android.material.datepicker.SingleDateSelector, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new DateValidatorPointBackward(parcel.readLong());
            case 1:
                return new DateValidatorPointForward(parcel.readLong());
            case 2:
                RangeDateSelector rangeDateSelector = new RangeDateSelector();
                Class<Long> cls = Long.class;
                rangeDateSelector.selectedStartItem = (Long) parcel.readValue(cls.getClassLoader());
                rangeDateSelector.selectedEndItem = (Long) parcel.readValue(cls.getClassLoader());
                return rangeDateSelector;
            case 3:
                ? obj = new Object();
                obj.selectedItem = (Long) parcel.readValue(Long.class.getClassLoader());
                return obj;
            case 4:
                int readInt = parcel.readInt();
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(readInt);
                int[] iArr = new int[readInt];
                boolean[] zArr = new boolean[readInt];
                parcel.readIntArray(iArr);
                parcel.readBooleanArray(zArr);
                for (int i = 0; i < readInt; i++) {
                    sparseBooleanArray.put(iArr[i], zArr[i]);
                }
                return sparseBooleanArray;
            case 5:
                int readInt2 = parcel.readInt();
                SparseIntArray sparseIntArray = new SparseIntArray(readInt2);
                int[] iArr2 = new int[readInt2];
                int[] iArr3 = new int[readInt2];
                parcel.readIntArray(iArr2);
                parcel.readIntArray(iArr3);
                for (int i2 = 0; i2 < readInt2; i2++) {
                    sparseIntArray.put(iArr2[i2], iArr3[i2]);
                }
                return sparseIntArray;
            case 6:
                C8255OooO0o0.OooOOO0(parcel, "source");
                return new Album(parcel, (C8263OyIbF7L6XB) null);
            case 7:
                return new Item(0, parcel);
            case 8:
                return new RecyclerViewExpandableItemManager$SavedState(parcel);
            case 9:
                C8255OooO0o0.OooOOO0(parcel, "in");
                return new SavedState(parcel);
            case 10:
                return new MdtaMetadataEntry(parcel);
            case 11:
                return new Mp4LocationData(parcel);
            case 12:
                return new Mp4OrientationData(parcel);
            case 13:
                return new Mp4TimestampData(parcel);
            case 14:
                return new XmpData(parcel);
            case 15:
                return new b$b(parcel);
            case 16:
                return new p(parcel);
            case 17:
                return new q(parcel);
            default:
                C8255OooO0o0.OooOOO0(parcel, "inParcel");
                return new NavBackStackEntryState(parcel);
        }
    }

    public final Object[] newArray(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new DateValidatorPointBackward[i];
            case 1:
                return new DateValidatorPointForward[i];
            case 2:
                return new RangeDateSelector[i];
            case 3:
                return new SingleDateSelector[i];
            case 4:
                return new ParcelableSparseBooleanArray[i];
            case 5:
                return new ParcelableSparseIntArray[i];
            case 6:
                return HISPj7KHQ7(i);
            case 7:
                return new Item[i];
            case 8:
                return new RecyclerViewExpandableItemManager$SavedState[i];
            case 9:
                return new SavedState[i];
            case 10:
                return new MdtaMetadataEntry[i];
            case 11:
                return new Mp4LocationData[i];
            case 12:
                return new Mp4OrientationData[i];
            case 13:
                return new Mp4TimestampData[i];
            case 14:
                return new XmpData[i];
            case 15:
                return new b$b[i];
            case 16:
                return new p[i];
            case 17:
                return new q[i];
            default:
                return new NavBackStackEntryState[i];
        }
    }
}
