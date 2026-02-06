package oOOO0O0O.o0oOoooO;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.grow.pdfpro.photopick.MimeType;
import com.grow.pdfpro.photopick.internal.entity.Item;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import oOOO0O0O.o0oOooo0.C6434Wja3o2vx62;
import oOOO0O0O.o0oOooo0.C6435eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

/* renamed from: oOOO0O0O.o0oOoooO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C6436BsUTWEAMAI {
    private int mCollectionType = 0;
    private final Context mContext;
    private Set<Item> mItems;

    public C6436BsUTWEAMAI(Context context) {
        this.mContext = context;
    }

    public final int BsUTWEAMAI(Item item) {
        int indexOf = new ArrayList(this.mItems).indexOf(item);
        if (indexOf == -1) {
            return Integer.MIN_VALUE;
        }
        return indexOf + 1;
    }

    public final ArrayList DxDJysLV5r() {
        ArrayList arrayList = new ArrayList();
        for (Item contentUri : this.mItems) {
            arrayList.add(contentUri.getContentUri());
        }
        return arrayList;
    }

    public final void HISPj7KHQ7(Item item) {
        if (OooO0oO(item)) {
            Log.e(C6436BsUTWEAMAI.class.getSimpleName(), "Can't select images and videos at the same time");
        }
        if (this.mItems.add(item)) {
            int i = this.mCollectionType;
            if (i == 0) {
                if (item.isImage()) {
                    this.mCollectionType = 1;
                } else if (item.isVideo()) {
                    this.mCollectionType = 2;
                }
            } else if (i == 1) {
                if (item.isVideo()) {
                    this.mCollectionType = 3;
                }
            } else if (i == 2 && item.isImage()) {
                this.mCollectionType = 3;
            }
        }
    }

    public final boolean OooO00o(Item item) {
        return this.mItems.contains(item);
    }

    public final boolean OooO0O0() {
        int i;
        int size = this.mItems.size();
        int i2 = C6435eyd3OXAZgV.INSTANCE.BsUTWEAMAI;
        if (i2 <= 0 && ((i = this.mCollectionType) == 1 || i == 2)) {
            i2 = 0;
        }
        return size == i2;
    }

    public final void OooO0OO(Bundle bundle) {
        if (bundle == null) {
            this.mItems = new LinkedHashSet();
            return;
        }
        this.mItems = new LinkedHashSet(bundle.getParcelableArrayList("state_selection"));
        this.mCollectionType = bundle.getInt("state_collection_type", 0);
    }

    public final void OooO0Oo(Bundle bundle) {
        bundle.putParcelableArrayList("state_selection", new ArrayList(this.mItems));
        bundle.putInt("state_collection_type", this.mCollectionType);
    }

    public final void OooO0o(Item item) {
        if (this.mItems.remove(item)) {
            boolean z = false;
            if (this.mItems.isEmpty()) {
                this.mCollectionType = 0;
            } else if (this.mCollectionType == 3) {
                boolean z2 = false;
                for (Item next : this.mItems) {
                    if (next.isImage() && !z) {
                        z = true;
                    }
                    if (next.isVideo() && !z2) {
                        z2 = true;
                    }
                }
                if (z && z2) {
                    this.mCollectionType = 3;
                } else if (z) {
                    this.mCollectionType = 1;
                } else if (z2) {
                    this.mCollectionType = 2;
                }
            }
        }
    }

    public final void OooO0o0(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            this.mCollectionType = 0;
        } else {
            this.mCollectionType = i;
        }
        this.mItems.clear();
        this.mItems.addAll(arrayList);
    }

    public final boolean OooO0oO(Item item) {
        int i;
        if (!C6435eyd3OXAZgV.INSTANCE.R7N8DF4OVS) {
            return false;
        }
        if (item.isImage() && ((i = this.mCollectionType) == 2 || i == 3)) {
            return true;
        }
        if (!item.isVideo()) {
            return false;
        }
        int i2 = this.mCollectionType;
        return i2 == 1 || i2 == 3;
    }

    public final C6434Wja3o2vx62 OyIbF7L6XB(Item item) {
        int i;
        if (OooO0O0()) {
            int i2 = C6435eyd3OXAZgV.INSTANCE.BsUTWEAMAI;
            if (i2 <= 0 && ((i = this.mCollectionType) == 1 || i == 2)) {
                i2 = 0;
            }
            return new C6434Wja3o2vx62(this.mContext.getString(R.string.error_over_count, new Object[]{Integer.valueOf(i2)}));
        } else if (OooO0oO(item)) {
            return new C6434Wja3o2vx62(this.mContext.getString(R.string.error_type_conflict));
        } else {
            Context context = this.mContext;
            if (context != null) {
                ContentResolver contentResolver = context.getContentResolver();
                for (MimeType checkType : C6435eyd3OXAZgV.INSTANCE.cWbN6pumKk) {
                    if (checkType.checkType(contentResolver, item.getContentUri())) {
                        C6435eyd3OXAZgV.INSTANCE.getClass();
                        return null;
                    }
                }
            }
            return new C6434Wja3o2vx62(context.getString(R.string.error_file_type));
        }
    }

    public final int R7N8DF4OVS() {
        return this.mItems.size();
    }

    public final Bundle SJowARcXwM() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("state_selection", new ArrayList(this.mItems));
        bundle.putInt("state_collection_type", this.mCollectionType);
        return bundle;
    }

    public final ArrayList Wja3o2vx62() {
        return new ArrayList(this.mItems);
    }

    public final int cWbN6pumKk() {
        return this.mCollectionType;
    }

    public final ArrayList eyd3OXAZgV() {
        ArrayList arrayList = new ArrayList();
        for (Item contentUri : this.mItems) {
            arrayList.add(C8259OooOO0O.Oooo00o(this.mContext, contentUri.getContentUri()));
        }
        return arrayList;
    }
}
