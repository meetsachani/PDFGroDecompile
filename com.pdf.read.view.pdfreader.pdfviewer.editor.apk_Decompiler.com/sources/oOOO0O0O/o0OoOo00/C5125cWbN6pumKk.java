package oOOO0O0O.o0OoOo00;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.internal.ParcelableSparseArray;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.OooO0o;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

/* renamed from: oOOO0O0O.o0OoOo00.cWbN6pumKk  reason: case insensitive filesystem */
public final class C5125cWbN6pumKk extends OooO0OO {
    private static final String STATE_ACTION_VIEWS = "android:menu:action_views";
    private static final String STATE_CHECKED_ITEM = "android:menu:checked";
    private static final int VIEW_TYPE_HEADER = 3;
    private static final int VIEW_TYPE_NORMAL = 0;
    private static final int VIEW_TYPE_SEPARATOR = 2;
    private static final int VIEW_TYPE_SUBHEADER = 1;
    public final /* synthetic */ C5107OooO0o HISPj7KHQ7;
    private OooO0o checkedItem;
    private final ArrayList<C5121OyIbF7L6XB> items = new ArrayList<>();
    private boolean updateSuspended;

    public C5125cWbN6pumKk(C5107OooO0o oooO0o) {
        this.HISPj7KHQ7 = oooO0o;
        DxDJysLV5r();
    }

    public final void BsUTWEAMAI(Bundle bundle) {
        OooO0o HISPj7KHQ72;
        View actionView;
        ParcelableSparseArray parcelableSparseArray;
        OooO0o HISPj7KHQ73;
        int i = bundle.getInt(STATE_CHECKED_ITEM, 0);
        if (i != 0) {
            this.updateSuspended = true;
            int size = this.items.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                C5121OyIbF7L6XB oyIbF7L6XB = this.items.get(i2);
                if ((oyIbF7L6XB instanceof C5104OooO0O0) && (HISPj7KHQ73 = ((C5104OooO0O0) oyIbF7L6XB).HISPj7KHQ7()) != null && HISPj7KHQ73.getItemId() == i) {
                    R7N8DF4OVS(HISPj7KHQ73);
                    break;
                }
                i2++;
            }
            this.updateSuspended = false;
            DxDJysLV5r();
        }
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(STATE_ACTION_VIEWS);
        if (sparseParcelableArray != null) {
            int size2 = this.items.size();
            for (int i3 = 0; i3 < size2; i3++) {
                C5121OyIbF7L6XB oyIbF7L6XB2 = this.items.get(i3);
                if (!(!(oyIbF7L6XB2 instanceof C5104OooO0O0) || (HISPj7KHQ72 = ((C5104OooO0O0) oyIbF7L6XB2).HISPj7KHQ7()) == null || (actionView = HISPj7KHQ72.getActionView()) == null || (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(HISPj7KHQ72.getItemId())) == null)) {
                    actionView.restoreHierarchyState(parcelableSparseArray);
                }
            }
        }
    }

    public final void DxDJysLV5r() {
        int i;
        if (!this.updateSuspended) {
            int i2 = 1;
            this.updateSuspended = true;
            this.items.clear();
            this.items.add(new Object());
            C5107OooO0o oooO0o = this.HISPj7KHQ7;
            int size = oooO0o.o0000OO.OooOO0().size();
            boolean z = false;
            int i3 = -1;
            int i4 = 0;
            boolean z2 = false;
            int i5 = 0;
            while (i4 < size) {
                OooO0o oooO0o2 = (OooO0o) oooO0o.o0000OO.OooOO0().get(i4);
                if (oooO0o2.isChecked()) {
                    R7N8DF4OVS(oooO0o2);
                }
                if (oooO0o2.isCheckable()) {
                    oooO0o2.OooO0oo(z);
                }
                if (oooO0o2.hasSubMenu()) {
                    C0744OooO0Oo oooO0Oo = (C0744OooO0Oo) oooO0o2.getSubMenu();
                    if (oooO0Oo.hasVisibleItems()) {
                        if (i4 != 0) {
                            this.items.add(new C5103OooO00o(oooO0o.o000Oo0, z ? 1 : 0));
                        }
                        this.items.add(new C5104OooO0O0(oooO0o2));
                        int size2 = oooO0Oo.size();
                        int i6 = z;
                        int i7 = i6;
                        while (i6 < size2) {
                            OooO0o oooO0o3 = (OooO0o) oooO0Oo.getItem(i6);
                            if (oooO0o3.isVisible()) {
                                if (i7 == 0 && oooO0o3.getIcon() != null) {
                                    i7 = i2;
                                }
                                if (oooO0o3.isCheckable()) {
                                    oooO0o3.OooO0oo(z);
                                }
                                if (oooO0o2.isChecked()) {
                                    R7N8DF4OVS(oooO0o2);
                                }
                                this.items.add(new C5104OooO0O0(oooO0o3));
                            }
                            i6++;
                            i2 = 1;
                            z = false;
                        }
                        if (i7 != 0) {
                            int size3 = this.items.size();
                            for (int size4 = this.items.size(); size4 < size3; size4++) {
                                ((C5104OooO0O0) this.items.get(size4)).HISPj7KHQ7 = true;
                            }
                        }
                    }
                    i = 1;
                } else {
                    int groupId = oooO0o2.getGroupId();
                    if (groupId != i3) {
                        i5 = this.items.size();
                        z2 = oooO0o2.getIcon() != null;
                        if (i4 != 0) {
                            i5++;
                            ArrayList<C5121OyIbF7L6XB> arrayList = this.items;
                            int i8 = oooO0o.o000Oo0;
                            arrayList.add(new C5103OooO00o(i8, i8));
                        }
                    } else if (!z2 && oooO0o2.getIcon() != null) {
                        int size5 = this.items.size();
                        for (int i9 = i5; i9 < size5; i9++) {
                            ((C5104OooO0O0) this.items.get(i9)).HISPj7KHQ7 = true;
                        }
                        i = 1;
                        z2 = true;
                        C5104OooO0O0 oooO0O0 = new C5104OooO0O0(oooO0o2);
                        oooO0O0.HISPj7KHQ7 = z2;
                        this.items.add(oooO0O0);
                        i3 = groupId;
                    }
                    i = 1;
                    C5104OooO0O0 oooO0O02 = new C5104OooO0O0(oooO0o2);
                    oooO0O02.HISPj7KHQ7 = z2;
                    this.items.add(oooO0O02);
                    i3 = groupId;
                }
                i4++;
                i2 = i;
                z = false;
            }
            this.updateSuspended = z;
        }
    }

    public final Bundle HISPj7KHQ7() {
        Bundle bundle = new Bundle();
        OooO0o oooO0o = this.checkedItem;
        if (oooO0o != null) {
            bundle.putInt(STATE_CHECKED_ITEM, oooO0o.getItemId());
        }
        SparseArray sparseArray = new SparseArray();
        int size = this.items.size();
        for (int i = 0; i < size; i++) {
            C5121OyIbF7L6XB oyIbF7L6XB = this.items.get(i);
            if (oyIbF7L6XB instanceof C5104OooO0O0) {
                OooO0o HISPj7KHQ72 = ((C5104OooO0O0) oyIbF7L6XB).HISPj7KHQ7();
                View actionView = HISPj7KHQ72 != null ? HISPj7KHQ72.getActionView() : null;
                if (actionView != null) {
                    SparseArray sparseArray2 = new SparseArray();
                    actionView.saveHierarchyState(sparseArray2);
                    sparseArray.put(HISPj7KHQ72.getItemId(), sparseArray2);
                }
            }
        }
        bundle.putSparseParcelableArray(STATE_ACTION_VIEWS, sparseArray);
        return bundle;
    }

    public final void R7N8DF4OVS(OooO0o oooO0o) {
        if (this.checkedItem != oooO0o && oooO0o.isCheckable()) {
            OooO0o oooO0o2 = this.checkedItem;
            if (oooO0o2 != null) {
                oooO0o2.setChecked(false);
            }
            this.checkedItem = oooO0o;
            oooO0o.setChecked(true);
        }
    }

    public final OooO0o Wja3o2vx62() {
        return this.checkedItem;
    }

    public final void cWbN6pumKk(boolean z) {
        this.updateSuspended = z;
    }

    public final int eyd3OXAZgV() {
        int i = 0;
        int i2 = 0;
        while (true) {
            C5107OooO0o oooO0o = this.HISPj7KHQ7;
            if (i >= oooO0o.o0000OOO.items.size()) {
                return i2;
            }
            int itemViewType = oooO0o.o0000OOO.getItemViewType(i);
            if (itemViewType == 0 || itemViewType == 1) {
                i2++;
            }
            i++;
        }
    }

    public final int getItemCount() {
        return this.items.size();
    }

    public final long getItemId(int i) {
        return (long) i;
    }

    public final int getItemViewType(int i) {
        C5121OyIbF7L6XB oyIbF7L6XB = this.items.get(i);
        if (oyIbF7L6XB instanceof C5103OooO00o) {
            return 2;
        }
        if (oyIbF7L6XB instanceof C5123SJowARcXwM) {
            return 3;
        }
        if (oyIbF7L6XB instanceof C5104OooO0O0) {
            return ((C5104OooO0O0) oyIbF7L6XB).HISPj7KHQ7().hasSubMenu() ? 1 : 0;
        }
        throw new RuntimeException("Unknown item type.");
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C5108OooO0o0 oooO0o0 = (C5108OooO0o0) oooOO0o;
        int itemViewType = getItemViewType(i);
        C5107OooO0o oooO0o = this.HISPj7KHQ7;
        if (itemViewType == 0) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) oooO0o0.itemView;
            navigationMenuItemView.setIconTintList(oooO0o.o0000o0o);
            navigationMenuItemView.setTextAppearance(oooO0o.o0000OoO);
            ColorStateList colorStateList = oooO0o.o0000o0O;
            if (colorStateList != null) {
                navigationMenuItemView.setTextColor(colorStateList);
            }
            Drawable drawable = oooO0o.o0000o;
            Drawable newDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            navigationMenuItemView.setBackground(newDrawable);
            RippleDrawable rippleDrawable = oooO0o.o0000oO0;
            if (rippleDrawable != null) {
                navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
            }
            C5104OooO0O0 oooO0O0 = (C5104OooO0O0) this.items.get(i);
            navigationMenuItemView.setNeedsEmptyIcon(oooO0O0.HISPj7KHQ7);
            int i3 = oooO0o.o0000oOO;
            int i4 = oooO0o.o0000oOo;
            navigationMenuItemView.setPadding(i3, i4, i3, i4);
            navigationMenuItemView.setIconPadding(oooO0o.o0000oo0);
            if (oooO0o.o000Ooo) {
                navigationMenuItemView.setIconSize(oooO0o.o0000ooO);
            }
            navigationMenuItemView.setMaxLines(oooO0o.itemMaxLines);
            OooO0o HISPj7KHQ72 = oooO0O0.HISPj7KHQ7();
            navigationMenuItemView.o0000OOo = oooO0o.o0000o0;
            navigationMenuItemView.eyd3OXAZgV(HISPj7KHQ72);
            C1550OoooOo0.OooO0o0(navigationMenuItemView, new C5122R7N8DF4OVS(this, i, false));
        } else if (itemViewType == 1) {
            TextView textView = (TextView) oooO0o0.itemView;
            textView.setText(((C5104OooO0O0) this.items.get(i)).HISPj7KHQ7().getTitle());
            textView.setTextAppearance(oooO0o.o0000Oo0);
            textView.setPadding(oooO0o.o000OoO, textView.getPaddingTop(), oooO0o.o000O0o, textView.getPaddingBottom());
            ColorStateList colorStateList2 = oooO0o.o0000Oo;
            if (colorStateList2 != null) {
                textView.setTextColor(colorStateList2);
            }
            C1550OoooOo0.OooO0o0(textView, new C5122R7N8DF4OVS(this, i, true));
        } else if (itemViewType == 2) {
            C5103OooO00o oooO00o = (C5103OooO00o) this.items.get(i);
            oooO0o0.itemView.setPadding(oooO0o.o000, oooO00o.Wja3o2vx62(), oooO0o.o000O000, oooO00o.HISPj7KHQ7());
        }
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C0372OooOO0o oooOO0o;
        C5107OooO0o oooO0o = this.HISPj7KHQ7;
        if (i == 0) {
            oooOO0o = new C0372OooOO0o(oooO0o.o0000OOo.inflate(R.layout.design_navigation_item, viewGroup, false));
            oooOO0o.itemView.setOnClickListener(oooO0o.o000O00);
        } else if (i == 1) {
            oooOO0o = new C0372OooOO0o(oooO0o.o0000OOo.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
        } else if (i == 2) {
            oooOO0o = new C0372OooOO0o(oooO0o.o0000OOo.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
        } else if (i != 3) {
            return null;
        } else {
            return new C0372OooOO0o(oooO0o.o0000OO0);
        }
        return oooOO0o;
    }

    public final void onViewRecycled(C0372OooOO0o oooOO0o) {
        C5108OooO0o0 oooO0o0 = (C5108OooO0o0) oooOO0o;
        if (oooO0o0 instanceof C5106OooO0Oo) {
            ((NavigationMenuItemView) oooO0o0.itemView).OooO0O0();
        }
    }
}
