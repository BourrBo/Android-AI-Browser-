package com.aibrowser.runtime;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dh1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ fh1 k;

    public dh1(fh1 fh1Var) {
        this.k = fh1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        fh1 fh1Var = this.k;
        Dialog dialog = fh1Var.t0;
        if (dialog != null) {
            fh1Var.onDismiss(dialog);
        }
    }
}
