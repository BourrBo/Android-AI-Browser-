package com.aibrowser.runtime;

import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import com.aibrowser.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class no1 implements Runnable {
    public final /* synthetic */ qo1 k;
    public final /* synthetic */ r36 l;
    public final /* synthetic */ r36 m;
    public final /* synthetic */ MainActivity n;
    public final /* synthetic */ View o;

    public /* synthetic */ no1(qo1 qo1Var, r36 r36Var, r36 r36Var2, MainActivity mainActivity, View view) {
        this.k = qo1Var;
        this.l = r36Var;
        this.m = r36Var2;
        this.n = mainActivity;
        this.o = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window = this.n.getWindow();
        window.getClass();
        r36 r36Var = this.l;
        k82 k82Var = r36Var.c;
        View view = this.o;
        Resources resources = view.getResources();
        resources.getClass();
        boolean zBooleanValue = ((Boolean) k82Var.A(resources)).booleanValue();
        r36 r36Var2 = this.m;
        k82 k82Var2 = r36Var2.c;
        Resources resources2 = view.getResources();
        resources2.getClass();
        this.k.b(r36Var, r36Var2, window, view, zBooleanValue, ((Boolean) k82Var2.A(resources2)).booleanValue());
    }
}
