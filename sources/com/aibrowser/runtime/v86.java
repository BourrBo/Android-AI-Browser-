package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class v86 {
    public final uc3 a;
    public final y96 b;
    public final bb6 c;
    public final boolean d;
    public final boolean e;
    public final yb6 f;
    public final k34 g;
    public final im6 h;
    public final z81 i;
    public final k82 j;
    public final int k;

    public v86(uc3 uc3Var, y96 y96Var, bb6 bb6Var, boolean z, boolean z2, yb6 yb6Var, k34 k34Var, im6 im6Var, z81 z81Var, k82 k82Var, int i) {
        this.a = uc3Var;
        this.b = y96Var;
        this.c = bb6Var;
        this.d = z;
        this.e = z2;
        this.f = yb6Var;
        this.g = k34Var;
        this.h = im6Var;
        this.i = z81Var;
        this.j = k82Var;
        this.k = i;
    }

    public final void a(List list) {
        gm2 gm2Var = this.a.d;
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(0, new lz1());
        this.j.A(gm2Var.f(arrayList));
    }
}
