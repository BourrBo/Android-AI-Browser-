package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class eg6 implements fn5 {
    public final fn5 a;
    public final k82 b;

    public eg6(fn5 fn5Var, k82 k82Var) {
        k82Var.getClass();
        this.a = fn5Var;
        this.b = k82Var;
    }

    public final i02 c(uc5 uc5Var) {
        return new i02(this.a, this.b, uc5Var);
    }

    @Override // com.aibrowser.runtime.fn5
    public final Iterator iterator() {
        return new dg6(this);
    }
}
