package com.aibrowser.runtime;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class in3 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, co3 {
    public gn3 k;
    public pa l;
    public uf3 m;

    @Override // com.aibrowser.runtime.co3
    public final boolean M(gn3 gn3Var) {
        return false;
    }

    @Override // com.aibrowser.runtime.co3
    public final void a(gn3 gn3Var, boolean z) {
        pa paVar;
        if ((z || gn3Var == this.k) && (paVar = this.l) != null) {
            paVar.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        gn3 gn3Var = this.k;
        uf3 uf3Var = this.m;
        tf3 tf3Var = uf3Var.p;
        if (tf3Var == null) {
            tf3Var = new tf3(uf3Var);
            uf3Var.p = tf3Var;
        }
        gn3Var.q(tf3Var.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.m.a(this.k, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        gn3 gn3Var = this.k;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.l.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.l.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                gn3Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return gn3Var.performShortcut(i, keyEvent, 0);
    }
}
