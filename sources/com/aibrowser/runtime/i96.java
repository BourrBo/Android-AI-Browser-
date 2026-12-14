package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i96 {
    public final an a;
    public final long b;
    public final pb6 c;
    public final k34 d;
    public final yb6 e;
    public long f;
    public final an g;
    public final bb6 h;
    public final qb6 i;

    public i96(bb6 bb6Var, k34 k34Var, qb6 qb6Var, yb6 yb6Var) {
        an anVar = bb6Var.a;
        long j = bb6Var.b;
        pb6 pb6Var = qb6Var != null ? qb6Var.a : null;
        this.a = anVar;
        this.b = j;
        this.c = pb6Var;
        this.d = k34Var;
        this.e = yb6Var;
        this.f = j;
        this.g = anVar;
        this.h = bb6Var;
        this.i = qb6Var;
    }

    public final void A() {
        Integer numD;
        this.e.a = null;
        if (this.g.l.length() <= 0 || (numD = d()) == null) {
            return;
        }
        int iIntValue = numD.intValue();
        E(iIntValue, iIntValue);
    }

    public final void B() {
        pb6 pb6Var;
        if (this.g.l.length() <= 0 || (pb6Var = this.c) == null) {
            return;
        }
        int iK = k(pb6Var, -1);
        E(iK, iK);
    }

    public final void C() {
        qb6 qb6Var;
        if (this.g.l.length() <= 0 || (qb6Var = this.i) == null) {
            return;
        }
        int iL = l(qb6Var, -1);
        E(iL, iL);
    }

    public final void D() {
        if (this.g.l.length() > 0) {
            int i = zb6.c;
            this.f = fo2.d((int) (this.b >> 32), (int) (this.f & 4294967295L));
        }
    }

    public final void E(int i, int i2) {
        this.f = fo2.d(i, i2);
    }

    public final int F() {
        long j = this.f;
        int i = zb6.c;
        return this.d.i((int) (j & 4294967295L));
    }

    public final List a(k82 k82Var) {
        if (!zb6.d(this.f)) {
            return qp2.W(new pt0(0, ""), new io5(zb6.g(this.f), zb6.g(this.f)));
        }
        vo1 vo1Var = (vo1) k82Var.A(this);
        if (vo1Var != null) {
            return qp2.V(vo1Var);
        }
        return null;
    }

    public final an b() {
        return this.g;
    }

    public final Integer c() {
        pb6 pb6Var = this.c;
        if (pb6Var == null) {
            return null;
        }
        hs3 hs3Var = pb6Var.b;
        int iF = zb6.f(this.f);
        k34 k34Var = this.d;
        return Integer.valueOf(k34Var.e(hs3Var.c(hs3Var.d(k34Var.i(iF)), true)));
    }

    public final Integer d() {
        pb6 pb6Var = this.c;
        if (pb6Var == null) {
            return null;
        }
        int iG = zb6.g(this.f);
        k34 k34Var = this.d;
        return Integer.valueOf(k34Var.e(pb6Var.h(pb6Var.b.d(k34Var.i(iG)))));
    }

    public final int e() {
        String str = this.g.l;
        long j = this.f;
        int i = zb6.c;
        return l48.a((int) (j & 4294967295L), str);
    }

    public final Integer f() {
        int length;
        pb6 pb6Var = this.c;
        if (pb6Var == null) {
            return null;
        }
        int iF = F();
        while (true) {
            an anVar = this.a;
            if (iF < anVar.l.length()) {
                int length2 = this.g.l.length() - 1;
                if (iF <= length2) {
                    length2 = iF;
                }
                long jK = pb6Var.k(length2);
                int i = zb6.c;
                int i2 = (int) (jK & 4294967295L);
                if (i2 > iF) {
                    length = this.d.e(i2);
                    break;
                }
                iF++;
            } else {
                length = anVar.l.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer g() {
        int iE;
        pb6 pb6Var = this.c;
        if (pb6Var == null) {
            return null;
        }
        for (int iF = F(); iF > 0; iF--) {
            int length = this.g.l.length() - 1;
            if (iF <= length) {
                length = iF;
            }
            long jK = pb6Var.k(length);
            int i = zb6.c;
            int i2 = (int) (jK >> 32);
            if (i2 < iF) {
                iE = this.d.e(i2);
                return Integer.valueOf(iE);
            }
        }
        iE = 0;
        return Integer.valueOf(iE);
    }

    public final long h() {
        return this.f;
    }

    public final bb6 i() {
        return bb6.a(this.h, this.g, this.f, 4);
    }

    public final boolean j() {
        pb6 pb6Var = this.c;
        return (pb6Var != null ? pb6Var.i(F()) : null) != i55.l;
    }

    public final int k(pb6 pb6Var, int i) {
        int iF = F();
        yb6 yb6Var = this.e;
        if (yb6Var.a == null) {
            yb6Var.a = Float.valueOf(pb6Var.c(iF).a);
        }
        hs3 hs3Var = pb6Var.b;
        int iD = hs3Var.d(iF) + i;
        if (iD < 0) {
            return 0;
        }
        if (iD >= hs3Var.f) {
            return this.g.l.length();
        }
        float fB = hs3Var.b(iD) - 1.0f;
        Float f = yb6Var.a;
        f.getClass();
        float fFloatValue = f.floatValue();
        if ((j() && fFloatValue >= pb6Var.g(iD)) || (!j() && fFloatValue <= pb6Var.f(iD))) {
            return hs3Var.c(iD, true);
        }
        return this.d.e(hs3Var.g((((long) Float.floatToRawIntBits(fB)) & 4294967295L) | (Float.floatToRawIntBits(f.floatValue()) << 32)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final int l(qb6 qb6Var, int i) {
        c15 c15VarG;
        o53 o53Var = qb6Var.b;
        pb6 pb6Var = qb6Var.a;
        if (o53Var == null) {
            c15VarG = c15.e;
        } else {
            o53 o53Var2 = qb6Var.c;
            c15VarG = o53Var2 != null ? o53Var2.g(o53Var, true) : null;
            if (c15VarG == null) {
                c15VarG = c15.e;
            }
        }
        long j = this.h.b;
        int i2 = zb6.c;
        k34 k34Var = this.d;
        c15 c15VarC = pb6Var.c(k34Var.i((int) (j & 4294967295L)));
        float f = c15VarC.a;
        return k34Var.e(pb6Var.b.g((((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (c15VarG.e() & 4294967295L)) * i) + c15VarC.b)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)));
    }

    public final void m() {
        pb6 pb6Var;
        if (this.g.l.length() <= 0 || (pb6Var = this.c) == null) {
            return;
        }
        int iK = k(pb6Var, 1);
        E(iK, iK);
    }

    public final void n() {
        qb6 qb6Var;
        if (this.g.l.length() <= 0 || (qb6Var = this.i) == null) {
            return;
        }
        int iL = l(qb6Var, 1);
        E(iL, iL);
    }

    public final void o() {
        int iE;
        yb6 yb6Var = this.e;
        yb6Var.a = null;
        an anVar = this.g;
        if (anVar.l.length() > 0) {
            if (j()) {
                r();
                return;
            }
            yb6Var.a = null;
            if (anVar.l.length() <= 0 || (iE = e()) == -1) {
                return;
            }
            E(iE, iE);
        }
    }

    public final void p() {
        Integer numF;
        Integer numG;
        yb6 yb6Var = this.e;
        yb6Var.a = null;
        an anVar = this.g;
        if (anVar.l.length() > 0) {
            if (j()) {
                yb6Var.a = null;
                if (anVar.l.length() <= 0 || (numG = g()) == null) {
                    return;
                }
                int iIntValue = numG.intValue();
                E(iIntValue, iIntValue);
                return;
            }
            yb6Var.a = null;
            if (anVar.l.length() <= 0 || (numF = f()) == null) {
                return;
            }
            int iIntValue2 = numF.intValue();
            E(iIntValue2, iIntValue2);
        }
    }

    public final void q() {
        this.e.a = null;
        an anVar = this.g;
        String str = anVar.l;
        String str2 = anVar.l;
        if (str.length() > 0) {
            int iA = i48.a(zb6.f(this.f), str2);
            if (iA == zb6.f(this.f) && iA != str2.length()) {
                iA = i48.a(iA + 1, str2);
            }
            E(iA, iA);
        }
    }

    public final void r() {
        this.e.a = null;
        an anVar = this.g;
        if (anVar.l.length() > 0) {
            String str = anVar.l;
            long j = this.f;
            int i = zb6.c;
            int iB = l48.b((int) (j & 4294967295L), str);
            if (iB != -1) {
                E(iB, iB);
            }
        }
    }

    public final void s() {
        this.e.a = null;
        an anVar = this.g;
        String str = anVar.l;
        String str2 = anVar.l;
        if (str.length() > 0) {
            int iB = i48.b(zb6.g(this.f), str2);
            if (iB == zb6.g(this.f) && iB != 0) {
                iB = i48.b(iB - 1, str2);
            }
            E(iB, iB);
        }
    }

    public final void t() {
        int iE;
        yb6 yb6Var = this.e;
        yb6Var.a = null;
        an anVar = this.g;
        if (anVar.l.length() > 0) {
            if (!j()) {
                r();
                return;
            }
            yb6Var.a = null;
            if (anVar.l.length() <= 0 || (iE = e()) == -1) {
                return;
            }
            E(iE, iE);
        }
    }

    public final void u() {
        Integer numG;
        Integer numF;
        yb6 yb6Var = this.e;
        yb6Var.a = null;
        an anVar = this.g;
        if (anVar.l.length() > 0) {
            if (j()) {
                yb6Var.a = null;
                if (anVar.l.length() <= 0 || (numF = f()) == null) {
                    return;
                }
                int iIntValue = numF.intValue();
                E(iIntValue, iIntValue);
                return;
            }
            yb6Var.a = null;
            if (anVar.l.length() <= 0 || (numG = g()) == null) {
                return;
            }
            int iIntValue2 = numG.intValue();
            E(iIntValue2, iIntValue2);
        }
    }

    public final void v() {
        this.e.a = null;
        an anVar = this.g;
        if (anVar.l.length() > 0) {
            int length = anVar.l.length();
            E(length, length);
        }
    }

    public final void w() {
        this.e.a = null;
        if (this.g.l.length() > 0) {
            E(0, 0);
        }
    }

    public final void x() {
        Integer numC;
        this.e.a = null;
        if (this.g.l.length() <= 0 || (numC = c()) == null) {
            return;
        }
        int iIntValue = numC.intValue();
        E(iIntValue, iIntValue);
    }

    public final void y() {
        this.e.a = null;
        if (this.g.l.length() > 0) {
            if (j()) {
                A();
            } else {
                x();
            }
        }
    }

    public final void z() {
        this.e.a = null;
        if (this.g.l.length() > 0) {
            if (j()) {
                x();
            } else {
                A();
            }
        }
    }
}
