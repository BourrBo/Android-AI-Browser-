package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i02 implements fn5 {
    public final fn5 a;
    public final k82 b;
    public final k82 c;

    public i02(fn5 fn5Var, k82 k82Var, k82 k82Var2) {
        k82Var.getClass();
        this.a = fn5Var;
        this.b = k82Var;
        this.c = k82Var2;
    }

    @Override // com.aibrowser.runtime.fn5
    public final Iterator iterator() {
        return new h02(this);
    }
}
