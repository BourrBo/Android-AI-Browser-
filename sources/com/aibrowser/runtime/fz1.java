package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fz1 implements fn5 {
    public final fn5 a;
    public final boolean b;
    public final k82 c;

    public fz1(fn5 fn5Var, boolean z, k82 k82Var) {
        this.a = fn5Var;
        this.b = z;
        this.c = k82Var;
    }

    @Override // com.aibrowser.runtime.fn5
    public final Iterator iterator() {
        return new ez1(this);
    }
}
