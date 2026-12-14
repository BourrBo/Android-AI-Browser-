package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xa3 implements t93 {
    public final k82 a;
    public final k82 b;
    public final mv0 c;

    public xa3(k82 k82Var, k82 k82Var2, mv0 mv0Var) {
        this.a = k82Var;
        this.b = k82Var2;
        this.c = mv0Var;
    }

    @Override // com.aibrowser.runtime.t93
    public final k82 getKey() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.t93
    public final k82 getType() {
        return this.b;
    }
}
