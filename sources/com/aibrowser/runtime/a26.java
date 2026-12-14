package com.aibrowser.runtime;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class a26 extends fh1 {
    public AlertDialog A0;
    public Dialog y0;
    public DialogInterface.OnCancelListener z0;

    @Override // com.aibrowser.runtime.fh1
    public final Dialog e0() {
        Dialog dialog = this.y0;
        if (dialog != null) {
            return dialog;
        }
        this.p0 = false;
        AlertDialog alertDialog = this.A0;
        if (alertDialog != null) {
            return alertDialog;
        }
        Context contextL = l();
        ip2.i(contextL);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(contextL).create();
        this.A0 = alertDialogCreate;
        return alertDialogCreate;
    }

    @Override // com.aibrowser.runtime.fh1, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.z0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
