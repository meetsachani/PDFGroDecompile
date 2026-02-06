package com.pdf.read.view.pdfreader.pdfviewer.editor.di.vm;

import android.app.Activity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.grow.pdfpro.photopick.internal.entity.Album;
import com.itextpdf.text.pdf.PdfObject;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.OperationTypes;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MasterDataViewModel extends ViewModel {
    @NotNull
    private final MutableLiveData<ArrayList<MasterDocsEntity>> _documentList;
    @NotNull
    private final LiveData<ArrayList<MasterDocsEntity>> documentList;
    /* access modifiers changed from: private */
    @Nullable
    public String fileformet = Album.ALBUM_NAME_ALL;

    public MasterDataViewModel() {
        MutableLiveData<ArrayList<MasterDocsEntity>> mutableLiveData = new MutableLiveData<>();
        this._documentList = mutableLiveData;
        this.documentList = mutableLiveData;
    }

    public final void DxDJysLV5r(Activity activity, String str, OperationTypes operationTypes, Function1 function1) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(operationTypes, "operationTypes");
        if (eyd3OXAZgV.BsUTWEAMAI()) {
            String str2 = (C8337OooOOo0.o00Oo0(str, Album.ALBUM_NAME_ALL, false) || str == null) ? PdfObject.TEXT_PDFDOCENCODING : null;
            if (str2 != null) {
                str = str2;
            }
        }
        this.fileformet = str;
        HISPj7KHQ7.SJowARcXwM(Wja3o2vx62.Wja3o2vx62(), (C9869SJowARcXwM) null, (CoroutineStart) null, new MasterDataViewModel$getDocuments$2(activity, this, operationTypes, function1, (C9872eyd3OXAZgV<? super MasterDataViewModel$getDocuments$2>) null), 3);
    }
}
