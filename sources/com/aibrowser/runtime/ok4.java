package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ok4 implements w35 {
    public final Set k;
    public final nu3 l = new nu3(0, new ea2[16]);

    public ok4(Set set) {
        this.k = set;
    }

    public final nu3 a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.w35
    public final void f() {
        nu3 nu3Var = this.l;
        Object[] objArr = nu3Var.k;
        int i = nu3Var.m;
        for (int i2 = 0; i2 < i; i2++) {
            w35 w35Var = ((ea2) objArr[i2]).a;
            this.k.remove(w35Var);
            w35Var.f();
        }
    }

    @Override // com.aibrowser.runtime.w35
    public final void c() {
    }

    @Override // com.aibrowser.runtime.w35
    public final void e() {
    }
}
