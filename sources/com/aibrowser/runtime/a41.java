package com.aibrowser.runtime;

import android.graphics.Matrix;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class a41 {
    public final sd a;
    public final kr b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public bb6 j;
    public pb6 k;
    public k34 l;
    public c15 n;
    public c15 o;
    public final Object c = new Object();
    public k82 m = z31.l;
    public final CursorAnchorInfo.Builder p = new CursorAnchorInfo.Builder();
    public final float[] q = tl3.a();
    public final Matrix r = new Matrix();

    public a41(sd sdVar, kr krVar) {
        this.a = sdVar;
        this.b = krVar;
    }

    public final void a() {
        kr krVar = this.b;
        b73 b73Var = (b73) krVar.m;
        InputMethodManager inputMethodManager = (InputMethodManager) b73Var.getValue();
        View view = (View) krVar.l;
        if (inputMethodManager.isActive(view)) {
            k82 k82Var = this.m;
            float[] fArr = this.q;
            k82Var.A(new tl3(fArr));
            this.a.p(fArr);
            Matrix matrix = this.r;
            y75.M(matrix, fArr);
            bb6 bb6Var = this.j;
            bb6Var.getClass();
            k34 k34Var = this.l;
            k34Var.getClass();
            pb6 pb6Var = this.k;
            pb6Var.getClass();
            c15 c15Var = this.n;
            c15Var.getClass();
            c15 c15Var2 = this.o;
            c15Var2.getClass();
            ((InputMethodManager) b73Var.getValue()).updateCursorAnchorInfo(view, he8.a(this.p, bb6Var, k34Var, pb6Var, matrix, c15Var, c15Var2, this.f, this.g, this.h, this.i));
            this.e = false;
        }
    }
}
