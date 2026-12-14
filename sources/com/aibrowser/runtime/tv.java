package com.aibrowser.runtime;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aibrowser/runtime/tv;", "Lcom/aibrowser/runtime/gs6;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class tv extends gs6 {
    public final hs1 b;
    public final oz5 c;
    public final jc d;
    public final xy5 e;
    public final mz4 f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public long k;
    public Long l;
    public Long m;
    public boolean n;
    public boolean o;
    public nr p;
    public jr q;

    public tv(hs1 hs1Var, oz5 oz5Var, jc jcVar) {
        hs1Var.getClass();
        this.b = hs1Var;
        this.c = oz5Var;
        this.d = jcVar;
        nj5 nj5Var = new nj5();
        cv cvVar = cv.a;
        jr jrVar = jr.k;
        xy5 xy5VarM = rl3.m(new lv(nj5Var, false, cvVar, true, true, false, null, jrVar));
        this.e = xy5VarM;
        this.f = qp2.q(xy5VarM);
        this.g = true;
        this.i = true;
        this.q = jrVar;
        nr0 nr0VarD = b91.D(this);
        byte b = 0;
        g11 g11Var = null;
        nv nvVar = new nv(b, g11Var, this);
        g31 g31Var = g31.n;
        qp2.U(nr0VarD, null, g31Var, nvVar, 1);
        qp2.U(b91.D(this), null, g31Var, new pv(this, g11Var, b), 1);
        qp2.U(b91.D(this), null, g31Var, new pv(this, g11Var, (byte) 1), 1);
        qp2.U(b91.D(this), null, g31Var, new pv(this, g11Var, (byte) 2), 1);
    }

    public final void e() {
        long j = this.k;
        Long l = this.l;
        if (l != null && l.longValue() == j) {
            if (this.h || this.j) {
                this.g = false;
            }
            g();
            return;
        }
        Long l2 = this.m;
        if (l2 != null && l2.longValue() == j) {
            return;
        }
        this.m = Long.valueOf(j);
        qp2.U(b91.D(this), null, g31.n, new ef(this, j, null, (byte) 2), 1);
    }

    public final void f(boolean z, boolean z2) {
        this.i = true;
        this.h = false;
        this.j = z;
        if (z) {
            return;
        }
        if (!this.g) {
            i();
        }
        if (z2 || this.n) {
            return;
        }
        this.n = true;
        qp2.U(b91.D(this), null, g31.n, new pv(this, null, (byte) 4), 1);
    }

    public final void g() {
        kj5 kj5Var = (kj5) this.b.e.k.getValue();
        nj5 nj5Var = kj5Var.a;
        boolean z = kj5Var.c;
        oz5 oz5Var = this.c;
        lv lvVar = new lv(nj5Var, z, (hv) oz5Var.w().k.getValue(), ((Boolean) oz5Var.v().k.getValue()).booleanValue(), this.g, this.o, this.p, this.q);
        xy5 xy5Var = this.e;
        xy5Var.getClass();
        xy5Var.j(null, lvVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(g11 g11Var) {
        qv qvVar;
        if (g11Var instanceof qv) {
            qvVar = (qv) g11Var;
            int i = qvVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                qvVar.m = i - Integer.MIN_VALUE;
            } else {
                qvVar = new qv(this, g11Var);
            }
        } else {
            qvVar = new qv(this, g11Var);
        }
        Object objC = qvVar.k;
        int i2 = qvVar.m;
        if (i2 == 0) {
            et2.M(objC);
            qvVar.m = 1;
            objC = this.c.C(qvVar);
            e31 e31Var = e31.k;
            if (objC == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(objC);
        }
        this.p = (nr) objC;
        g();
        return objC;
    }

    public final void i() {
        this.k++;
        this.l = null;
        this.g = true;
        g();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum j(char[] cArr, char[] cArr2, g11 g11Var) throws Throwable {
        rv rvVar;
        char[] cArr3;
        char[] cArr4;
        if (g11Var instanceof rv) {
            rvVar = (rv) g11Var;
            int i = rvVar.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                rvVar.o = i - Integer.MIN_VALUE;
            } else {
                rvVar = new rv(this, g11Var);
            }
        } else {
            rvVar = new rv(this, g11Var);
        }
        Object objP = rvVar.m;
        int i2 = rvVar.o;
        if (i2 == 0) {
            et2.M(objP);
            char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
            char[] cArrCopyOf2 = Arrays.copyOf(cArr2, cArr2.length);
            try {
                oz5 oz5Var = this.c;
                rvVar.k = cArrCopyOf;
                rvVar.l = cArrCopyOf2;
                rvVar.o = 1;
                objP = oz5Var.P(cArrCopyOf, cArrCopyOf2, rvVar);
                e31 e31Var = e31.k;
                if (objP == e31Var) {
                    return e31Var;
                }
                cArr3 = cArrCopyOf;
                cArr4 = cArrCopyOf2;
            } catch (Throwable th) {
                th = th;
                cArr3 = cArrCopyOf;
                cArr4 = cArrCopyOf2;
                ix.G0(cArr3);
                ix.G0(cArr4);
                throw th;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cArr4 = rvVar.l;
            cArr3 = rvVar.k;
            try {
                et2.M(objP);
            } catch (Throwable th2) {
                th = th2;
                ix.G0(cArr3);
                ix.G0(cArr4);
                throw th;
            }
        }
        this.p = (nr) objP;
        g();
        nr nrVar = (nr) objP;
        ix.G0(cArr3);
        ix.G0(cArr4);
        return nrVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum k(char[] cArr, g11 g11Var) {
        sv svVar;
        if (g11Var instanceof sv) {
            svVar = (sv) g11Var;
            int i = svVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                svVar.n = i - Integer.MIN_VALUE;
            } else {
                svVar = new sv(this, g11Var);
            }
        } else {
            svVar = new sv(this, g11Var);
        }
        Object objQ = svVar.l;
        int i2 = svVar.n;
        try {
            if (i2 == 0) {
                et2.M(objQ);
                cArr = Arrays.copyOf(cArr, cArr.length);
                oz5 oz5Var = this.c;
                svVar.k = cArr;
                svVar.n = 1;
                objQ = oz5Var.Q(cArr, svVar);
                e31 e31Var = e31.k;
                if (objQ == e31Var) {
                    return e31Var;
                }
            } else {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                cArr = svVar.k;
                et2.M(objQ);
            }
            this.p = (nr) objQ;
            g();
            nr nrVar = (nr) objQ;
            ix.G0(cArr);
            return nrVar;
        } catch (Throwable th) {
            ix.G0(cArr);
            throw th;
        }
    }
}
