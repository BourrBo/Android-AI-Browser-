package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fj3 implements bm3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ k82 d;
    public final /* synthetic */ k82 e;
    public final /* synthetic */ gj3 f;

    public fj3(int i, int i2, Map map, k82 k82Var, k82 k82Var2, gj3 gj3Var) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = k82Var;
        this.e = k82Var2;
        this.f = gj3Var;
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
        this.e.A(this.f.z);
    }

    @Override // com.aibrowser.runtime.bm3
    public final k82 g() {
        return this.d;
    }
}
