package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class ir2 implements z72 {
    public final /* synthetic */ byte k;
    public final lr2 l;

    public /* synthetic */ ir2(lr2 lr2Var, byte b) {
        this.k = b;
        this.l = lr2Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        lr2 lr2Var = this.l;
        switch (b) {
            case 0:
                gy2 gy2VarB = f35.a.b(ut1.class);
                f03 f03Var = f03.c;
                return ao8.c(gy2VarB, qp2.V(co8.a(ao8.c(lr2Var.m, null, false, 7))), false, 6);
            default:
                return new jr2(lr2Var);
        }
    }
}
