package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r73 extends g83 {
    public final l73 b;
    public final ca3 c;
    public final int d;
    public final /* synthetic */ ca3 e;
    public final /* synthetic */ d83 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r73(l73 l73Var, ca3 ca3Var, int i, d83 d83Var, int i2, int i3, long j) {
        super((byte) 1);
        this.e = ca3Var;
        this.f = d83Var;
        this.g = i2;
        this.h = i3;
        this.i = j;
        this.b = l73Var;
        this.c = ca3Var;
        this.d = i;
    }

    public final v73 w(int i, int i2, int i3, int i4, long j) {
        int i5;
        l73 l73Var = this.b;
        Object objB = l73Var.b(i);
        Object objR = l73Var.b.r(i);
        List listJ = j(this.c, i, j);
        if (tz0.f(j)) {
            i5 = tz0.j(j);
        } else {
            if (!tz0.e(j)) {
                ul2.a("does not have fixed height");
            }
            i5 = tz0.i(j);
        }
        p53 layoutDirection = this.e.l.getLayoutDirection();
        v93 v93Var = this.f.m;
        return new v73(i, objB, i5, i4, layoutDirection, this.g, this.h, listJ, this.i, objR, v93Var, j, i2, i3);
    }
}
