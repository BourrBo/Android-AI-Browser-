package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class jf1 implements z72 {
    public final /* synthetic */ byte k;
    public final mf1 l;
    public final y23 m;

    public /* synthetic */ jf1(mf1 mf1Var, y23 y23Var, byte b) {
        this.k = b;
        this.l = mf1Var;
        this.m = y23Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        y23 y23Var = this.m;
        mf1 mf1Var = this.l;
        switch (b) {
            case 0:
                String strB = mf1Var.a.o().b(y23Var.j(dy5.C), mf1Var);
                strB.getClass();
                int iM0 = j06.m0(strB, "Collection", 0, false, 6);
                return iM0 == -1 ? strB : strB.substring(0, iM0);
            default:
                String strB2 = mf1Var.a.o().b(y23Var.k("Array"), mf1Var);
                strB2.getClass();
                int iM1 = j06.m0(strB2, "Array", 0, false, 6);
                return iM1 == -1 ? strB2 : strB2.substring(0, iM1);
        }
    }
}
