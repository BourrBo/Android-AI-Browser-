package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class s63 implements bm3 {
    public final /* synthetic */ bm3 a;
    public final /* synthetic */ x63 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ bm3 d;

    public s63(bm3 bm3Var, x63 x63Var, int i, bm3 bm3Var2) {
        this.b = x63Var;
        this.c = i;
        this.d = bm3Var2;
        this.a = bm3Var;
    }

    @Override // com.aibrowser.runtime.bm3
    public final int a() {
        return this.a.a();
    }

    @Override // com.aibrowser.runtime.bm3
    public final int b() {
        return this.a.b();
    }

    @Override // com.aibrowser.runtime.bm3
    public final Map c() {
        return this.a.c();
    }

    @Override // com.aibrowser.runtime.bm3
    public final void d() {
        int i = this.c;
        x63 x63Var = this.b;
        x63Var.n = i;
        this.d.d();
        if (x63Var.k.r == null) {
            x63Var.f(x63Var.n);
        }
    }

    @Override // com.aibrowser.runtime.bm3
    public final k82 e() {
        return this.a.e();
    }

    @Override // com.aibrowser.runtime.bm3
    public final o82 f() {
        return this.a.f();
    }

    @Override // com.aibrowser.runtime.bm3
    public final k82 g() {
        return this.a.g();
    }
}
