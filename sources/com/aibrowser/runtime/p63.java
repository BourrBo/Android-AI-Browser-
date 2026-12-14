package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class p63 implements bm3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ k82 d;
    public final /* synthetic */ q63 e;
    public final /* synthetic */ x63 f;
    public final /* synthetic */ k82 g;

    public p63(int i, int i2, Map map, k82 k82Var, q63 q63Var, x63 x63Var, k82 k82Var2) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = k82Var;
        this.e = q63Var;
        this.f = x63Var;
        this.g = k82Var2;
    }

    @Override // com.aibrowser.runtime.bm3
    public final int a() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.bm3
    public final int b() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.bm3
    public final Map c() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.bm3
    public final void d() {
        zl2 zl2Var;
        i63 i63Var = this.f.k;
        boolean zI0 = this.e.i0();
        k82 k82Var = this.g;
        if (!zI0 || (zl2Var = i63Var.P.c.m0) == null) {
            k82Var.A(i63Var.P.c.z);
        } else {
            k82Var.A(zl2Var.z);
        }
    }

    @Override // com.aibrowser.runtime.bm3
    public final k82 g() {
        return this.d;
    }
}
