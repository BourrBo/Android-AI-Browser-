package com.aibrowser.runtime;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zp1 implements TextWatcher {
    public final EditText k;
    public yp1 l;
    public boolean m = true;

    public zp1(EditText editText) {
        this.k = editText;
    }

    public static void a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            fp1 fp1VarA = fp1.a();
            if (editableText == null) {
                length = 0;
            } else {
                fp1VarA.getClass();
                length = editableText.length();
            }
            fp1VarA.g(0, length, 0, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Throwable {
        EditText editText = this.k;
        if (!editText.isInEditMode() && this.m && fp1.d() && i2 <= i3 && (charSequence instanceof Spannable)) {
            int iC = fp1.a().c();
            if (iC != 0) {
                if (iC == 1) {
                    fp1.a().g(i, i3 + i, 0, (Spannable) charSequence);
                    return;
                } else if (iC != 3) {
                    return;
                }
            }
            fp1 fp1VarA = fp1.a();
            yp1 yp1Var = this.l;
            if (yp1Var == null) {
                yp1Var = new yp1(editText);
                this.l = yp1Var;
            }
            fp1VarA.h(yp1Var);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
