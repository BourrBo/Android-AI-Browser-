package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class kf1 implements k82 {
    public final /* synthetic */ byte k;
    public final mf1 l;

    public /* synthetic */ kf1(mf1 mf1Var, byte b) {
        this.k = b;
        this.l = mf1Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        mf1 mf1Var = this.l;
        switch (b) {
            case 0:
                zj6 zj6Var = (zj6) obj;
                zj6Var.getClass();
                if (zj6Var.c()) {
                    return "*";
                }
                s43 s43VarB = zj6Var.b();
                s43VarB.getClass();
                String strP = mf1Var.P(s43VarB);
                if (zj6Var.a() == yp6.m) {
                    return strP;
                }
                return zj6Var.a() + ' ' + strP;
            default:
                s43 s43Var = (s43) obj;
                s43Var.getClass();
                return mf1Var.P(s43Var);
        }
    }
}
