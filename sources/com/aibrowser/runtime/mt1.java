package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mt1 extends a53 implements k82 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ ot1 m;
    public final /* synthetic */ long n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mt1(ot1 ot1Var, long j, byte b) {
        super(1);
        this.l = b;
        this.m = ot1Var;
        this.n = j;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        k82 k82Var;
        k82 k82Var2;
        k82 k82Var3;
        k82 k82Var4;
        int iOrdinal;
        byte b = this.l;
        long j = this.n;
        long jB = 0;
        ot1 ot1Var = this.m;
        switch (b) {
            case 0:
                int iOrdinal2 = ((xs1) obj).ordinal();
                if (iOrdinal2 == 0) {
                    bn0 bn0Var = ot1Var.C.a.c;
                    if (bn0Var != null && (k82Var = bn0Var.b) != null) {
                        j = ((eo2) k82Var.A(new eo2(j))).a;
                    }
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        bv1.p();
                        return null;
                    }
                    bn0 bn0Var2 = ot1Var.D.a.c;
                    if (bn0Var2 != null && (k82Var2 = bn0Var2.b) != null) {
                        j = ((eo2) k82Var2.A(new eo2(j))).a;
                    }
                }
                return new eo2(j);
            case 1:
                xs1 xs1Var = (xs1) obj;
                if (xs1Var == xs1.m && ot1Var.D.a.b == null) {
                    jB = ot1Var.E.i;
                } else {
                    zt5 zt5Var = ot1Var.C.a.b;
                    long j2 = (zt5Var == null || (k82Var4 = zt5Var.a) == null) ? 0L : ((vn2) k82Var4.A(new eo2(j))).a;
                    zt5 zt5Var2 = ot1Var.D.a.b;
                    long j3 = (zt5Var2 == null || (k82Var3 = zt5Var2.a) == null) ? 0L : ((vn2) k82Var3.A(new eo2(j))).a;
                    int iOrdinal3 = xs1Var.ordinal();
                    if (iOrdinal3 == 0) {
                        jB = j2;
                    } else if (iOrdinal3 != 1) {
                        if (iOrdinal3 != 2) {
                            bv1.p();
                            return null;
                        }
                        jB = j3;
                    }
                }
                return new vn2(jB);
            default:
                xs1 xs1Var2 = (xs1) obj;
                if (ot1Var.I != null && ot1Var.e1() != null && !qp2.o(ot1Var.I, ot1Var.e1()) && (iOrdinal = xs1Var2.ordinal()) != 0 && iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        bv1.p();
                        return null;
                    }
                    bn0 bn0Var3 = ot1Var.D.a.c;
                    if (bn0Var3 != null) {
                        k82 k82Var5 = bn0Var3.b;
                        long j4 = this.n;
                        long j5 = ((eo2) k82Var5.A(new eo2(j4))).a;
                        bb bbVarE1 = ot1Var.e1();
                        bbVarE1.getClass();
                        p53 p53Var = p53.k;
                        long jA = bbVarE1.a(j4, j5, p53Var);
                        bb bbVar = ot1Var.I;
                        bbVar.getClass();
                        jB = vn2.b(jA, bbVar.a(j4, j5, p53Var));
                    }
                }
                return new vn2(jB);
        }
    }
}
