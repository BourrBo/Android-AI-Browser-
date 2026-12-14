package com.aibrowser.runtime;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pj4 implements Comparable {
    public static final String l;
    public final xf0 k;

    static {
        String str = File.separator;
        str.getClass();
        l = str;
    }

    public pj4(xf0 xf0Var) {
        xf0Var.getClass();
        this.k = xf0Var;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iC = c.c(this);
        xf0 xf0Var = this.k;
        if (iC == -1) {
            iC = 0;
        } else if (iC < xf0Var.d() && xf0Var.i(iC) == 92) {
            iC++;
        }
        int iD = xf0Var.d();
        int i = iC;
        while (iC < iD) {
            if (xf0Var.i(iC) == 47 || xf0Var.i(iC) == 92) {
                arrayList.add(xf0Var.o(i, iC));
                i = iC + 1;
            }
            iC++;
        }
        if (i < xf0Var.d()) {
            arrayList.add(xf0Var.o(i, xf0Var.d()));
        }
        return arrayList;
    }

    public final String b() {
        xf0 xf0Var = c.a;
        xf0 xf0VarP = this.k;
        int iK = xf0.k(xf0VarP, xf0Var);
        if (iK == -1) {
            iK = xf0.k(xf0VarP, c.b);
        }
        if (iK != -1) {
            xf0VarP = xf0.p(xf0VarP, iK + 1, 0, 2);
        } else if (f() != null && xf0VarP.d() == 2) {
            xf0VarP = xf0.n;
        }
        return xf0VarP.s();
    }

    public final pj4 c() {
        xf0 xf0Var = c.d;
        xf0 xf0Var2 = this.k;
        if (qp2.o(xf0Var2, xf0Var)) {
            return null;
        }
        xf0 xf0Var3 = c.a;
        if (qp2.o(xf0Var2, xf0Var3)) {
            return null;
        }
        xf0 xf0Var4 = c.b;
        if (qp2.o(xf0Var2, xf0Var4)) {
            return null;
        }
        xf0 xf0Var5 = c.e;
        xf0Var2.getClass();
        xf0Var5.getClass();
        int iD = xf0Var2.d();
        byte[] bArr = xf0Var5.k;
        if (xf0Var2.m(iD - bArr.length, xf0Var5, bArr.length) && (xf0Var2.d() == 2 || xf0Var2.m(xf0Var2.d() - 3, xf0Var3, 1) || xf0Var2.m(xf0Var2.d() - 3, xf0Var4, 1))) {
            return null;
        }
        int iK = xf0.k(xf0Var2, xf0Var3);
        if (iK == -1) {
            iK = xf0.k(xf0Var2, xf0Var4);
        }
        if (iK == 2 && f() != null) {
            if (xf0Var2.d() == 3) {
                return null;
            }
            return new pj4(xf0.p(xf0Var2, 0, 3, 1));
        }
        if (iK == 1) {
            xf0Var4.getClass();
            if (xf0Var2.m(0, xf0Var4, xf0Var4.d())) {
                return null;
            }
        }
        if (iK != -1 || f() == null) {
            if (iK == -1) {
                return new pj4(xf0Var);
            }
            return iK == 0 ? new pj4(xf0.p(xf0Var2, 0, 1, 1)) : new pj4(xf0.p(xf0Var2, 0, iK, 1));
        }
        if (xf0Var2.d() == 2) {
            return null;
        }
        return new pj4(xf0.p(xf0Var2, 0, 2, 1));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        pj4 pj4Var = (pj4) obj;
        pj4Var.getClass();
        return this.k.compareTo(pj4Var.k);
    }

    public final pj4 d(pj4 pj4Var) {
        pj4Var.getClass();
        xf0 xf0Var = pj4Var.k;
        int iC = c.c(this);
        xf0 xf0Var2 = this.k;
        pj4 pj4Var2 = iC == -1 ? null : new pj4(xf0Var2.o(0, iC));
        int iC2 = c.c(pj4Var);
        if (!qp2.o(pj4Var2, iC2 == -1 ? null : new pj4(xf0Var.o(0, iC2)))) {
            zu3.t("Paths of different roots cannot be relative to each other: ", this, " and ", pj4Var);
            return null;
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = pj4Var.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i = 0;
        while (i < iMin && qp2.o(arrayListA.get(i), arrayListA2.get(i))) {
            i++;
        }
        if (i == iMin && xf0Var2.d() == xf0Var.d()) {
            return zs8.F0(".");
        }
        if (arrayListA2.subList(i, arrayListA2.size()).indexOf(c.e) != -1) {
            zu3.t("Impossible relative path to resolve: ", this, " and ", pj4Var);
            return null;
        }
        if (qp2.o(xf0Var, c.d)) {
            return this;
        }
        id0 id0Var = new id0();
        xf0 xf0VarB = c.b(pj4Var);
        if (xf0VarB == null && (xf0VarB = c.b(this)) == null) {
            xf0VarB = c.f(l);
        }
        int size = arrayListA2.size();
        for (int i2 = i; i2 < size; i2++) {
            id0Var.k0(c.e);
            id0Var.k0(xf0VarB);
        }
        int size2 = arrayListA.size();
        while (i < size2) {
            id0Var.k0((xf0) arrayListA.get(i));
            id0Var.k0(xf0VarB);
            i++;
        }
        return c.d(id0Var, false);
    }

    public final pj4 e(String str) {
        str.getClass();
        id0 id0Var = new id0();
        id0Var.q0(str);
        return c.a(this, c.d(id0Var, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof pj4) && qp2.o(((pj4) obj).k, this.k);
    }

    public final Character f() {
        xf0 xf0Var = c.a;
        xf0 xf0Var2 = this.k;
        if (xf0.g(xf0Var2, xf0Var) != -1 || xf0Var2.d() < 2 || xf0Var2.i(1) != 58) {
            return null;
        }
        char cI = (char) xf0Var2.i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final File toFile() {
        return new File(this.k.s());
    }

    public final String toString() {
        return this.k.s();
    }
}
