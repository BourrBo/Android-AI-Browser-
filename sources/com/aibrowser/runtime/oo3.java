package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oo3 implements tx4 {
    public final l31 a;
    public final l31 b;

    public oo3(l31 l31Var, l31 l31Var2) {
        this.a = l31Var;
        this.b = l31Var2;
    }

    @Override // com.aibrowser.runtime.tx4
    public final Object get() {
        return new no3((Context) this.a.b, (oz5) this.b.get());
    }
}
