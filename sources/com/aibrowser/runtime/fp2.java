package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class fp2 implements k82 {
    public final /* synthetic */ byte k;
    public final k82 l;

    public /* synthetic */ fp2(k82 k82Var, byte b) {
        this.k = b;
        this.l = k82Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        k82 k82Var = this.l;
        switch (b) {
            case 0:
                s43 s43Var = (s43) obj;
                s43Var.getClass();
                return k82Var.A(s43Var).toString();
            default:
                return k82Var.A(Long.valueOf(((Number) obj).longValue() / 1000000));
        }
    }
}
