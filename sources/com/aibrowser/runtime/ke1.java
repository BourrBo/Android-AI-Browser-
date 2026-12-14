package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class ke1 implements z72 {
    public final /* synthetic */ byte k;
    public final le1 l;

    public /* synthetic */ ke1(le1 le1Var, byte b) {
        this.k = b;
        this.l = le1Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        le1 le1Var = this.l;
        switch (b) {
            case 0:
                vu4 vu4VarB = le1Var.Y().W().b();
                if (vu4VarB != null) {
                    return vu4VarB;
                }
                vu4 vu4VarC = lf8.c(le1Var.Y().W(), pm8.m);
                vu4VarC.v0(le1Var.Y().W().getType());
                return vu4VarC;
            default:
                return nf8.a(le1Var, true);
        }
    }
}
