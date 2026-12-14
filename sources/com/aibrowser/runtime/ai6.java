package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ai6 implements zz2 {
    public final zz2 a;
    public final zz2 b;
    public final zz2 c;
    public final pn5 d;

    public ai6(zz2 zz2Var, zz2 zz2Var2, zz2 zz2Var3) {
        pn5 pn5Var;
        zz2Var.getClass();
        zz2Var2.getClass();
        zz2Var3.getClass();
        this.a = zz2Var;
        this.b = zz2Var2;
        this.c = zz2Var3;
        nn5[] nn5VarArr = new nn5[0];
        cl5 cl5Var = new cl5((Object) this, (byte) 10);
        if (j06.o0("com.aibrowser.runtime.zh6")) {
            lw.n("Blank serial names are prohibited");
            pn5Var = null;
        } else {
            hq0 hq0Var = new hq0("com.aibrowser.runtime.zh6");
            cl5Var.A(hq0Var);
            pn5Var = new pn5("com.aibrowser.runtime.zh6", s06.b, hq0Var.c.size(), ix.d1(nn5VarArr), hq0Var);
        }
        this.d = pn5Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        zh6 zh6Var = (zh6) obj;
        zh6Var.getClass();
        pn5 pn5Var = this.d;
        he heVarK = heVar.k(pn5Var);
        heVarK.P(pn5Var, 0, this.a, zh6Var.k);
        heVarK.P(pn5Var, 1, this.b, zh6Var.l);
        heVarK.P(pn5Var, 2, this.c, zh6Var.m);
        heVarK.V(pn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        pn5 pn5Var = this.d;
        kx0 kx0VarA = t91Var.a(pn5Var);
        Object obj = ju7.a;
        Object objO = obj;
        Object objO2 = objO;
        Object objO3 = objO2;
        while (true) {
            int iL = kx0VarA.l(pn5Var);
            if (iL == -1) {
                kx0VarA.r(pn5Var);
                if (objO == obj) {
                    throw new un5("Element 'first' is missing");
                }
                if (objO2 == obj) {
                    throw new un5("Element 'second' is missing");
                }
                if (objO3 != obj) {
                    return new zh6(objO, objO2, objO3);
                }
                throw new un5("Element 'third' is missing");
            }
            if (iL == 0) {
                objO = kx0VarA.o(pn5Var, 0, this.a, null);
            } else if (iL == 1) {
                objO2 = kx0VarA.o(pn5Var, 1, this.b, null);
            } else {
                if (iL != 2) {
                    throw new un5(ps4.h(iL, "Unexpected index "));
                }
                objO3 = kx0VarA.o(pn5Var, 2, this.c, null);
            }
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return this.d;
    }
}
