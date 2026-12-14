package com.aibrowser.runtime;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ku1 extends DialogFragment {
    public Dialog k;
    public DialogInterface.OnCancelListener l;
    public AlertDialog m;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.l;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.k;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        AlertDialog alertDialog = this.m;
        if (alertDialog != null) {
            return alertDialog;
        }
        Activity activity = getActivity();
        ip2.i(activity);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(activity).create();
        this.m = alertDialogCreate;
        return alertDialogCreate;
    }
}
