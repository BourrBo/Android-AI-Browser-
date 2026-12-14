package com.aibrowser.runtime;

import android.content.Context;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class we6 implements View.OnClickListener {
    public final e4 k;
    public final /* synthetic */ ye6 l;

    public we6(ye6 ye6Var) {
        this.l = ye6Var;
        Context context = ye6Var.a.getContext();
        CharSequence charSequence = ye6Var.h;
        e4 e4Var = new e4();
        e4Var.e = 4096;
        e4Var.g = 4096;
        e4Var.l = null;
        e4Var.m = null;
        e4Var.n = false;
        e4Var.o = false;
        e4Var.p = 16;
        e4Var.i = context;
        e4Var.a = charSequence;
        this.k = e4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ye6 ye6Var = this.l;
        Window.Callback callback = ye6Var.k;
        if (callback == null || !ye6Var.l) {
            return;
        }
        callback.onMenuItemSelected(0, this.k);
    }
}
