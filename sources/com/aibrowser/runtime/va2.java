package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class va2 implements fn5 {
    public final z72 a;
    public final k82 b;

    public va2(z72 z72Var, k82 k82Var) {
        k82Var.getClass();
        this.a = z72Var;
        this.b = k82Var;
    }

    @Override // com.aibrowser.runtime.fn5
    public final Iterator iterator() {
        return new ua2(this);
    }
}
