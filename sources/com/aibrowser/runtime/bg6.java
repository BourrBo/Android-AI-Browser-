package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bg6 {
    public final yt0 a;
    public o b;
    public final cs0 c;
    public final pd1 d;
    public final hi4 e;

    public bg6(yt0 yt0Var, o oVar, cs0 cs0Var) {
        this.a = yt0Var;
        this.b = oVar;
        this.c = cs0Var;
        this.d = cs0Var != null ? zv5.b(new m73(this, cs0Var, (byte) 25)) : null;
        wu6 wu6Var = wu6.k;
        this.e = ip2.A(new fm5(wu6Var, wu6Var));
    }

    public static void h(bg6 bg6Var, CharSequence charSequence, boolean z, boolean z2, int i) {
        boolean z3 = (i & 2) == 0;
        i86 i86Var = (i & 4) != 0 ? i86.k : i86.l;
        boolean z4 = (i & 8) != 0 ? true : z;
        boolean z5 = (i & 16) != 0 ? false : z2;
        yt0 yt0Var = bg6Var.a;
        o oVar = bg6Var.b;
        ((k76) yt0Var.c).a().y();
        k76 k76Var = (k76) yt0Var.c;
        if (z3) {
            k76Var.f(null);
        }
        long j = k76Var.p;
        k76.d(k76Var, zb6.g(j), zb6.f(j), charSequence, 0, z5, 24);
        int length = charSequence.length() + zb6.g(j);
        i68.c(k76Var, length, length);
        bg6Var.l(k76Var);
        yt0Var.b(oVar, z4, i86Var);
        yt0Var.i(true);
        yt0Var.h(((k76) yt0Var.c).n);
    }

    public static void i(bg6 bg6Var, String str, long j, boolean z, boolean z2, int i) {
        if ((i & 8) != 0) {
            z = true;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        boolean z3 = z2;
        yt0 yt0Var = bg6Var.a;
        o oVar = bg6Var.b;
        ((k76) yt0Var.c).a().y();
        k76 k76Var = (k76) yt0Var.c;
        long jE = bg6Var.e(j);
        k76.d(k76Var, zb6.g(jE), zb6.f(jE), str, 0, z3, 24);
        int length = str.length() + zb6.g(jE);
        i68.c(k76Var, length, length);
        bg6Var.l(k76Var);
        yt0Var.b(oVar, z, i86.k);
        yt0Var.i(true);
        yt0Var.h(((k76) yt0Var.c).n);
    }

    public final void a() {
        o oVar = this.b;
        yt0 yt0Var = this.a;
        ((k76) yt0Var.c).a().y();
        k76 k76Var = (k76) yt0Var.c;
        int iF = zb6.f(k76Var.p);
        i68.c(k76Var, iF, iF);
        yt0Var.b(oVar, true, i86.k);
        yt0Var.i(true);
        yt0Var.h(((k76) yt0Var.c).n);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void b(hj hjVar, h11 h11Var) {
        ag6 ag6Var;
        if (h11Var instanceof ag6) {
            ag6Var = (ag6) h11Var;
            int i = ag6Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                ag6Var.m = i - Integer.MIN_VALUE;
            } else {
                ag6Var = new ag6(this, h11Var);
            }
        } else {
            ag6Var = new ag6(this, h11Var);
        }
        Object obj = ag6Var.k;
        int i2 = ag6Var.m;
        if (i2 == 0) {
            et2.M(obj);
            ag6Var.m = 1;
            jl0 jl0Var = new jl0(1, vp2.n(ag6Var));
            jl0Var.t();
            ((nu3) this.a.i).b(hjVar);
            jl0Var.v(new a2(this, hjVar, (byte) 13));
            if (jl0Var.p() == e31.k) {
                return;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            et2.M(obj);
        }
        bv1.t();
    }

    public final void c(boolean z) {
        o oVar = this.b;
        yt0 yt0Var = this.a;
        ((k76) yt0Var.c).a().y();
        k76 k76Var = (k76) yt0Var.c;
        k76.d(k76Var, zb6.g(k76Var.p), zb6.f(k76Var.p), "", 0, z, 24);
        int iG = zb6.g(k76Var.p);
        i68.c(k76Var, iG, iG);
        l(k76Var);
        yt0Var.b(oVar, true, i86.l);
        yt0Var.i(true);
        yt0Var.h(((k76) yt0Var.c).n);
    }

    public final l76 d() {
        zf6 zf6Var;
        pd1 pd1Var = this.d;
        return (pd1Var == null || (zf6Var = (zf6) pd1Var.getValue()) == null) ? this.a.d() : zf6Var.a;
    }

    public final long e(long j) {
        zf6 zf6Var;
        pd1 pd1Var = this.d;
        go2 go2Var = (pd1Var == null || (zf6Var = (zf6) pd1Var.getValue()) == null) ? null : zf6Var.b;
        if (go2Var == null) {
            return j;
        }
        int i = zb6.c;
        long jA = go2Var.a((int) (j >> 32), false);
        long jA2 = zb6.d(j) ? jA : go2Var.a((int) (4294967295L & j), false);
        int iMin = Math.min(zb6.g(jA), zb6.g(jA2));
        int iMax = Math.max(zb6.f(jA), zb6.f(jA2));
        return zb6.h(j) ? fo2.d(iMax, iMin) : fo2.d(iMin, iMax);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bg6) {
            bg6 bg6Var = (bg6) obj;
            if (this.a == bg6Var.a && qp2.o(this.c, bg6Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final long f(long j) {
        zf6 zf6Var;
        pd1 pd1Var = this.d;
        go2 go2Var = (pd1Var == null || (zf6Var = (zf6) pd1Var.getValue()) == null) ? null : zf6Var.b;
        return go2Var != null ? u88.b(j, go2Var, (fm5) this.e.getValue()) : j;
    }

    public final void g(CharSequence charSequence) {
        o oVar = this.b;
        yt0 yt0Var = this.a;
        ((k76) yt0Var.c).a().y();
        k76 k76Var = (k76) yt0Var.c;
        k76Var.c(0, "", k76Var.l.length());
        k76Var.append(charSequence.toString());
        l(k76Var);
        yt0Var.b(oVar, true, i86.k);
        yt0Var.i(true);
        yt0Var.h(((k76) yt0Var.c).n);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        cs0 cs0Var = this.c;
        return (iHashCode + (cs0Var != null ? cs0Var.hashCode() : 0)) * 31;
    }

    public final void j(long j) {
        k(e(j));
    }

    public final void k(long j) {
        o oVar = this.b;
        yt0 yt0Var = this.a;
        ((k76) yt0Var.c).a().y();
        k76 k76Var = (k76) yt0Var.c;
        int i = zb6.c;
        i68.c(k76Var, (int) (j >> 32), (int) (j & 4294967295L));
        yt0Var.b(oVar, true, i86.k);
        yt0Var.i(true);
        yt0Var.h(((k76) yt0Var.c).n);
    }

    public final void l(k76 k76Var) {
        if (((nu3) k76Var.a().l).m <= 0 || !zb6.d(k76Var.p)) {
            return;
        }
        wu6 wu6Var = wu6.k;
        this.e.setValue(new fm5(wu6Var, wu6Var));
    }

    public final String toString() {
        yt0 yt0Var = this.a;
        return "TransformedTextFieldState(textFieldState=" + yt0Var + ", outputTransformation=null, outputTransformedText=null, codepointTransformation=" + this.c + ", codepointTransformedText=" + this.d + ", outputText=\"" + ((Object) yt0Var.d()) + "\", visualText=\"" + ((Object) d()) + "\")";
    }
}
