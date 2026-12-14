package com.aibrowser.runtime;

import android.app.AlertDialog;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fg implements AutoCloseable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ fg(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                AlertDialog alertDialog = (AlertDialog) obj;
                Window window = alertDialog.getWindow();
                if (window != null) {
                    window.addFlags(8216);
                    window.getDecorView().setVisibility(4);
                    window.getDecorView().setImportantForAccessibility(4);
                    window.getDecorView().clearFocus();
                }
                alertDialog.dismiss();
                break;
            default:
                ((sj3) obj).j();
                break;
        }
    }
}
