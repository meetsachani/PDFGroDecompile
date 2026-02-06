package oOOO0O0O.oO000o0;

import android.content.Context;
import android.os.Bundle;
import android.text.format.Formatter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.oO000Ooo.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class cWbN6pumKk extends C7134Wja3o2vx62 implements View.OnClickListener {
    @NotNull
    private MasterDocsEntity fileHolderModel;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public cWbN6pumKk(Context context, MasterDocsEntity masterDocsEntity) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(masterDocsEntity, "fileHolderModel");
        this.fileHolderModel = masterDocsEntity;
    }

    public static void OooO0oo(cWbN6pumKk cwbn6pumkk) {
        Toast.makeText(cwbn6pumkk.getContext(), cwbn6pumkk.fileHolderModel.getFilePath(), 0).show();
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_detail_file, (ViewGroup) null, false);
        int i = R.id.btnCancel;
        AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnCancel, inflate);
        if (appCompatTextView != null) {
            i = R.id.btnOK;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnOK, inflate);
            if (appCompatTextView2 != null) {
                i = R.id.imgDialogLine;
                View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate);
                if (OooOO0o != null) {
                    i = R.id.layoutLinear;
                    if (((LinearLayoutCompat) HISPj7KHQ7.OooOO0o(R.id.layoutLinear, inflate)) != null) {
                        i = R.id.tvFileNameLabel;
                        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvFileNameLabel, inflate)) != null) {
                            i = R.id.tvLastModified;
                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvLastModified, inflate);
                            if (appCompatTextView3 != null) {
                                i = R.id.tvLastModifiedLabel;
                                if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvLastModifiedLabel, inflate)) != null) {
                                    i = R.id.tvLastView;
                                    AppCompatTextView appCompatTextView4 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvLastView, inflate);
                                    if (appCompatTextView4 != null) {
                                        i = R.id.tvLastViewLabel;
                                        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvLastViewLabel, inflate)) != null) {
                                            i = R.id.tvNamFile;
                                            AppCompatTextView appCompatTextView5 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvNamFile, inflate);
                                            if (appCompatTextView5 != null) {
                                                i = R.id.tvPathLabel;
                                                if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvPathLabel, inflate)) != null) {
                                                    i = R.id.tvSavedPath;
                                                    AppCompatTextView appCompatTextView6 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvSavedPath, inflate);
                                                    if (appCompatTextView6 != null) {
                                                        i = R.id.tvSize;
                                                        AppCompatTextView appCompatTextView7 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvSize, inflate);
                                                        if (appCompatTextView7 != null) {
                                                            i = R.id.tvSizeLabel;
                                                            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvSizeLabel, inflate)) != null) {
                                                                i = R.id.tvTitle;
                                                                if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate)) != null) {
                                                                    return new OooOO0((ConstraintLayout) inflate, appCompatTextView, appCompatTextView2, OooOO0o, appCompatTextView3, appCompatTextView4, appCompatTextView5, appCompatTextView6, appCompatTextView7);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onClick(View view) {
        C8255OooO0o0.OooOOO0(view, "v");
        int id = view.getId();
        if (id == R.id.btnCancel) {
            dismiss();
        } else if (id == R.id.btnOK) {
            dismiss();
        }
    }

    public final void onCreate(Bundle bundle) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        super.onCreate(bundle);
        OooOO0 oooOO0 = (OooOO0) OooO0o();
        if (!(oooOO0 == null || (appCompatTextView2 = oooOO0.HISPj7KHQ7) == null)) {
            appCompatTextView2.setOnClickListener(this);
        }
        OooOO0 oooOO02 = (OooOO0) OooO0o();
        if (!(oooOO02 == null || (appCompatTextView = oooOO02.Wja3o2vx62) == null)) {
            appCompatTextView.setOnClickListener(this);
        }
        OooOO0 oooOO03 = (OooOO0) OooO0o();
        if (oooOO03 != null) {
            String substring = this.fileHolderModel.getName().substring(oOOO0O0O.oO0oOo00.OooOO0.o0000(this.fileHolderModel.getName(), ".", 6));
            C8255OooO0o0.OooOO0o(substring, "substring(...)");
            oooOO03.BsUTWEAMAI.setText(substring);
            oooOO03.R7N8DF4OVS.setText(this.fileHolderModel.getName());
            String filePath = this.fileHolderModel.getFilePath();
            AppCompatTextView appCompatTextView3 = oooOO03.cWbN6pumKk;
            appCompatTextView3.setText(filePath);
            oooOO03.SJowARcXwM.setText(Formatter.formatShortFileSize(getContext(), this.fileHolderModel.getLength()));
            String format = new SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault()).format(new Date(this.fileHolderModel.getLastModified()));
            if (format == null) {
                format = "Unknown date";
            }
            oooOO03.DxDJysLV5r.setText(format);
            oooOO03.HISPj7KHQ7.setOnClickListener(new R7N8DF4OVS(this, 0));
            appCompatTextView3.setOnClickListener(new R7N8DF4OVS(this, 1));
        }
    }
}
