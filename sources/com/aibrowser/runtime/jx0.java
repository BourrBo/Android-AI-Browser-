package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class jx0 implements k82 {
    public final /* synthetic */ byte k;
    public final c62 l;

    public /* synthetic */ jx0(c62 c62Var, byte b) {
        this.k = b;
        this.l = c62Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        c62 c62Var = this.l;
        switch (b) {
            case 0:
                wn wnVar = (wn) obj;
                wnVar.getClass();
                return wnVar.H(c62Var);
            default:
                c62 c62Var2 = (c62) obj;
                c62Var2.getClass();
                return Boolean.valueOf(!c62Var2.a.c() && c62Var2.b().equals(c62Var));
        }
    }
}
