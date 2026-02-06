package oOOO0O0O.oO0o0o;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.BaseVariableHolder;

/* renamed from: oOOO0O0O.oO0o0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8133HISPj7KHQ7 {
    public final BaseVariableHolder HISPj7KHQ7() {
        BaseVariableHolder access$getInstance$cp = BaseVariableHolder.instance;
        if (access$getInstance$cp == null) {
            synchronized (this) {
                access$getInstance$cp = BaseVariableHolder.instance;
                if (access$getInstance$cp == null) {
                    access$getInstance$cp = new BaseVariableHolder();
                    BaseVariableHolder.instance = access$getInstance$cp;
                }
            }
        }
        return access$getInstance$cp;
    }
}
