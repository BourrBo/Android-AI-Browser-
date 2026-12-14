package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class me1 implements z72 {
    public final /* synthetic */ byte k;
    public final ne1 l;

    public /* synthetic */ me1(ne1 ne1Var, byte b) {
        this.k = b;
        this.l = ne1Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        ne1 ne1Var = this.l;
        switch (b) {
            case 0:
                zu4 zu4VarC = ne1Var.Y().W().c();
                return zu4VarC == null ? lf8.d(ne1Var.Y().W(), pm8.m) : zu4VarC;
            default:
                return nf8.a(ne1Var, false);
        }
    }
}
