package com.aibrowser.runtime;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.text.Editable;
import android.view.Window;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ag extends j92 implements p82 {
    public static final ag r = new ag(3, gg.class, "showNativeDialog", "showNativeDialog(Landroid/app/Activity;Lcom/aibrowser/core/browser/JavaScriptDialogRequest;Lkotlin/jvm/functions/Function2;)Ljava/lang/AutoCloseable;", 1);

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        final EditText editText;
        Object a65Var;
        Activity activity = (Activity) obj;
        ls2 ls2Var = (ls2) obj2;
        final o82 o82Var = (o82) obj3;
        activity.getClass();
        ls2Var.getClass();
        o82Var.getClass();
        ks2 ks2Var = ls2Var.a;
        if (ks2Var == ks2.m) {
            editText = new EditText(activity);
            String str = ls2Var.c;
            if (str == null) {
                str = "";
            }
            editText.setText(str);
            editText.setSelection(editText.getText().length());
        } else {
            editText = null;
        }
        AlertDialog.Builder onDismissListener = new AlertDialog.Builder(activity).setTitle("AI Browser").setMessage(ls2Var.b).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.aibrowser.runtime.bg
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                Editable text;
                Boolean bool = Boolean.TRUE;
                EditText editText2 = editText;
                o82Var.invoke(bool, (editText2 == null || (text = editText2.getText()) == null) ? null : text.toString());
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.aibrowser.runtime.cg
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                o82Var.invoke(Boolean.FALSE, null);
            }
        }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.aibrowser.runtime.dg
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                o82Var.invoke(Boolean.FALSE, null);
            }
        });
        if (ks2Var != ks2.k) {
            onDismissListener.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.aibrowser.runtime.eg
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    o82Var.invoke(Boolean.FALSE, null);
                }
            });
        }
        if (editText != null) {
            onDismissListener.setView(editText);
        }
        AlertDialog alertDialogCreate = onDismissListener.create();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.addFlags(8192);
        }
        try {
            alertDialogCreate.show();
            a65Var = nm6.a;
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (b65.a(a65Var) instanceof Exception) {
            alertDialogCreate.dismiss();
        }
        et2.M(a65Var);
        return new fg(alertDialogCreate, (byte) 0);
    }
}
