package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class om1 extends kq3 implements z53 {
    public c74 A;
    public boolean B;
    public ac y;
    public o82 z;

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        this.B = false;
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        um4 um4VarF = vl3Var.F(j);
        if (!cm3Var.i0() || !this.B) {
            gh4 gh4Var = (gh4) this.z.invoke(new eo2((((long) um4VarF.l) & 4294967295L) | (((long) um4VarF.k) << 32)), new tz0(j));
            ac acVar = this.y;
            yk3 yk3Var = (yk3) gh4Var.k;
            Object obj = gh4Var.l;
            if (!qp2.o(acVar.d(), yk3Var)) {
                acVar.l.setValue(yk3Var);
                bv3 bv3Var = acVar.e.b;
                boolean zG = bv3Var.g();
                if (zG) {
                    try {
                        xb xbVar = acVar.m;
                        float fD = acVar.d().d(obj);
                        if (!Float.isNaN(fD)) {
                            xb.a(xbVar, fD);
                            acVar.h(null);
                        }
                        acVar.g(obj);
                        bv3Var.b(null);
                    } catch (Throwable th) {
                        bv3Var.b(null);
                        throw th;
                    }
                }
                if (!zG) {
                    acVar.h(obj);
                }
            }
        }
        this.B = cm3Var.i0() || this.B;
        return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new p6(cm3Var, this, um4VarF, (byte) 16));
    }
}
