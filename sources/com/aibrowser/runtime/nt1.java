package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nt1 extends a53 implements k82 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ ot1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nt1(ot1 ot1Var, byte b) {
        super(1);
        this.l = b;
        this.m = ot1Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        mz1 mz1Var;
        mz1 mz1Var2;
        byte b = this.l;
        xs1 xs1Var = xs1.m;
        xs1 xs1Var2 = xs1.l;
        xs1 xs1Var3 = xs1.k;
        ot1 ot1Var = this.m;
        switch (b) {
            case 0:
                kg6 kg6Var = (kg6) obj;
                boolean zB = kg6Var.b(xs1Var3, xs1Var2);
                Object obj2 = null;
                if (zB) {
                    bn0 bn0Var = ot1Var.C.a.c;
                    if (bn0Var != null) {
                        obj2 = bn0Var.c;
                    }
                } else if (kg6Var.b(xs1Var2, xs1Var)) {
                    bn0 bn0Var2 = ot1Var.D.a.c;
                    if (bn0Var2 != null) {
                        obj2 = bn0Var2.c;
                    }
                } else {
                    obj2 = jt1.e;
                }
                return obj2 == null ? jt1.e : obj2;
            default:
                kg6 kg6Var2 = (kg6) obj;
                if (kg6Var2.b(xs1Var3, xs1Var2)) {
                    zt5 zt5Var = ot1Var.C.a.b;
                    return (zt5Var == null || (mz1Var2 = zt5Var.b) == null) ? jt1.d : mz1Var2;
                }
                if (!kg6Var2.b(xs1Var2, xs1Var)) {
                    return jt1.d;
                }
                zt5 zt5Var2 = ot1Var.D.a.b;
                return (zt5Var2 == null || (mz1Var = zt5Var2.b) == null) ? jt1.d : mz1Var;
        }
    }
}
