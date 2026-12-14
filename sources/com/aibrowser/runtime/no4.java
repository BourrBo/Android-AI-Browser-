package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class no4 {
    public static final zn1 a = new zn1(new si2(29), (byte) 1);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(ko4 ko4Var, o82 o82Var, h11 h11Var) {
        lo4 lo4Var;
        if (h11Var instanceof lo4) {
            lo4Var = (lo4) h11Var;
            int i = lo4Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                lo4Var.l = i - Integer.MIN_VALUE;
            } else {
                lo4Var = new lo4(h11Var);
            }
        } else {
            lo4Var = new lo4(h11Var);
        }
        Object obj = lo4Var.k;
        int i2 = lo4Var.l;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return;
            } else {
                et2.M(obj);
                bv1.t();
                return;
            }
        }
        et2.M(obj);
        if (!((kq3) ko4Var).k.x) {
            lw.n("establishTextInputSession called from an unattached node");
            return;
        }
        q84 q84VarR = t60.R(ko4Var);
        zl4 zl4Var = (zl4) t60.Q(ko4Var).L;
        zl4Var.getClass();
        if (qp2.g0(zl4Var, a) != null) {
            zu3.c();
        } else {
            lo4Var.l = 1;
            b(q84VarR, o82Var, lo4Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void b(q84 q84Var, o82 o82Var, h11 h11Var) {
        mo4 mo4Var;
        if (h11Var instanceof mo4) {
            mo4Var = (mo4) h11Var;
            int i = mo4Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                mo4Var.l = i - Integer.MIN_VALUE;
            } else {
                mo4Var = new mo4(h11Var);
            }
        } else {
            mo4Var = new mo4(h11Var);
        }
        Object obj = mo4Var.k;
        int i2 = mo4Var.l;
        if (i2 == 0) {
            et2.M(obj);
            mo4Var.l = 1;
            ((sd) q84Var).I(o82Var, mo4Var);
        } else if (i2 == 1) {
            et2.M(obj);
            bv1.t();
        } else if (i2 != 2) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
        } else {
            et2.M(obj);
            bv1.t();
        }
    }
}
