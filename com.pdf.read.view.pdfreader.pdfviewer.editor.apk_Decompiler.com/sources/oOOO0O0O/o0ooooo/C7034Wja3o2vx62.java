package oOOO0O0O.o0oooOo;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import oOOO0O0O.oO0oO0.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oooOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7034Wja3o2vx62 {
    @Nullable
    private final ArrayList<MasterDocsEntity> documentList;
    private boolean isMultiSelectMode;
    @NotNull
    private final Set<Integer> selectedItems = new LinkedHashSet();

    public C7034Wja3o2vx62(ArrayList arrayList) {
        this.documentList = arrayList;
    }

    public final boolean BsUTWEAMAI() {
        return this.isMultiSelectMode;
    }

    public final Set DxDJysLV5r() {
        return this.selectedItems;
    }

    public final void HISPj7KHQ7() {
        this.selectedItems.clear();
    }

    public final boolean OyIbF7L6XB(int i) {
        if (this.selectedItems.contains(Integer.valueOf(i))) {
            this.selectedItems.remove(Integer.valueOf(i));
            return false;
        }
        this.selectedItems.add(Integer.valueOf(i));
        return true;
    }

    public final boolean R7N8DF4OVS(int i) {
        return this.selectedItems.contains(Integer.valueOf(i));
    }

    public final void SJowARcXwM() {
        HISPj7KHQ7();
        this.isMultiSelectMode = false;
    }

    public final ArrayList Wja3o2vx62() {
        ArrayList arrayList = new ArrayList();
        for (Number intValue : this.selectedItems) {
            int intValue2 = intValue.intValue();
            ArrayList<MasterDocsEntity> arrayList2 = this.documentList;
            MasterDocsEntity masterDocsEntity = arrayList2 != null ? (MasterDocsEntity) OooOO0.o0000O00(intValue2, arrayList2) : null;
            if (masterDocsEntity != null) {
                arrayList.add(masterDocsEntity);
            }
        }
        return arrayList;
    }

    public final void cWbN6pumKk(int i) {
        HISPj7KHQ7();
        for (int i2 = 0; i2 < i; i2++) {
            this.selectedItems.add(Integer.valueOf(i2));
        }
    }

    public final int eyd3OXAZgV() {
        return this.selectedItems.size();
    }
}
