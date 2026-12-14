package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class j35 implements k82 {
    public final boolean k;

    public j35(boolean z) {
        this.k = z;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        f03 f03Var = (f03) obj;
        f03Var.getClass();
        return (this.k ? "(raw) " : "") + f03Var;
    }
}
