package com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos;

import androidx.annotation.Keep;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.LastModifiedItemsData;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.util.List;
import kotlin.Unit;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public interface DocumentsDao {
    void deleteDocumentById(long j);

    void deleteFiles(@NotNull List<String> list);

    @Nullable
    Object deleteIds(@NotNull List<Long> list, @NotNull C9872eyd3OXAZgV<? super Unit> eyd3oxazgv);

    @NotNull
    List<MasterDocsEntity> getAllDocuments(@Nullable String str, boolean z);

    @NotNull
    List<Long> getAllIds();

    @NotNull
    List<String> getAllPaths();

    @Nullable
    MasterDocsEntity getDocumentById(long j);

    @Nullable
    MasterDocsEntity getDocumentByPath(@NotNull String str);

    @Nullable
    MasterDocsEntity getDocumentsById(long j);

    @Nullable
    MasterDocsEntity getFavById(long j);

    @NotNull
    List<MasterDocsEntity> getFavoritesDocuments(@Nullable String str);

    @NotNull
    List<LastModifiedItemsData> getLastModifiedItems();

    @NotNull
    List<MasterDocsEntity> getRecentDocuments(@Nullable String str);

    void insert(@NotNull MasterDocsEntity masterDocsEntity);

    void insertAll(@NotNull List<MasterDocsEntity> list);

    boolean isDocumentFavorite(long j);

    void update(@NotNull MasterDocsEntity masterDocsEntity);

    void updateAll(@NotNull List<MasterDocsEntity> list);

    void updateHighLight(long j, boolean z);

    void updateLastModified(@Nullable Long l, long j);

    void updateLastOpenDocs(long j, long j2);

    void updateName(@Nullable Long l, @NotNull String str);

    void updateStarred(long j, boolean z);
}
