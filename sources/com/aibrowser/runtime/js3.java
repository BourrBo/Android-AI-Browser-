package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class js3 implements q82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ qk5 l;

    public /* synthetic */ js3(qk5 qk5Var, byte b) {
        this.k = b;
        this.l = qk5Var;
    }

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.k;
        qk5 qk5Var = this.l;
        switch (b) {
            case 0:
                jk5 jk5Var = (jk5) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                int iIntValue = ((Integer) obj3).intValue();
                ((Boolean) obj4).getClass();
                boolean z = qk5Var.c;
                if (zBooleanValue) {
                    return z ? jk5Var.e(iIntValue, 0) : jk5Var.e(iIntValue, jk5Var.f.a.a.l.length());
                }
                return z ? jk5Var.e(jk5Var.f.a.a.l.length(), iIntValue) : jk5Var.e(0, iIntValue);
            default:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                ((Integer) obj3).getClass();
                boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                qk5 qk5VarD = ((qs3) obj).d();
                if (qk5VarD == null) {
                    return null;
                }
                pk5 pk5Var = qk5VarD.b;
                pk5 pk5Var2 = qk5VarD.a;
                if (zBooleanValue2) {
                    pk5 pk5Var3 = qk5Var.a;
                    return zBooleanValue3 ? new qk5(pk5Var3, pk5Var2, true) : new qk5(pk5Var3, pk5Var, false);
                }
                pk5 pk5Var4 = qk5Var.b;
                return zBooleanValue3 ? new qk5(pk5Var, pk5Var4, true) : new qk5(pk5Var2, pk5Var4, false);
        }
    }
}
