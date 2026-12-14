package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class dy6 extends kq3 implements z53 {
    public ai1 y;
    public o82 z;

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(final cm3 cm3Var, vl3 vl3Var, long j) {
        final um4 um4VarF = vl3Var.F(uz0.a(this.y != ai1.k ? 0 : tz0.j(j), tz0.h(j), this.y == ai1.l ? tz0.i(j) : 0, tz0.g(j)));
        final int iO = et2.o(um4VarF.k, tz0.j(j), tz0.h(j));
        final int iO2 = et2.o(um4VarF.l, tz0.i(j), tz0.g(j));
        return cm3Var.Z(iO, iO2, mq1.k, new k82() { // from class: com.aibrowser.runtime.cy6
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                o82 o82Var = this.k.z;
                um4 um4Var = um4VarF;
                tm4.g((tm4) obj, um4Var, ((vn2) o82Var.invoke(new eo2((((long) (iO - um4Var.k)) << 32) | (((long) (iO2 - um4Var.l)) & 4294967295L)), cm3Var.getLayoutDirection())).a);
                return nm6.a;
            }
        });
    }
}
