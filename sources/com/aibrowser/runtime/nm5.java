package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nm5 {
    public final kq3 a;
    public final boolean b;
    public final i63 c;
    public final hm5 d;
    public nm5 e;
    public final int f;

    public nm5(kq3 kq3Var, boolean z, i63 i63Var, hm5 hm5Var) {
        this.a = kq3Var;
        this.b = z;
        this.c = i63Var;
        this.d = hm5Var;
        this.f = i63Var.l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final c15 a(qz3 qz3Var) {
        ?? M;
        nm5 nm5VarL = l();
        if (nm5VarL == null) {
            return c15.e;
        }
        kq3 kq3Var = nm5VarL.c.P.f;
        if ((kq3Var.n & 8) == 0) {
            M = 0;
            break;
        }
        loop0: while (true) {
            if (kq3Var != null) {
                if ((kq3Var.m & 8) != 0) {
                    M = kq3Var;
                    ?? nu3Var = 0;
                    while (M != 0) {
                        if (M instanceof km5) {
                            if (((km5) M).k()) {
                                break loop0;
                            }
                        } else if ((M.m & 8) != 0 && (M instanceof ic1)) {
                            kq3 kq3Var2 = ((ic1) M).z;
                            int i = 0;
                            while (kq3Var2 != null) {
                                if ((kq3Var2.m & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        M = M;
                                        nu3Var = nu3Var;
                                        nu3Var = nu3Var;
                                        M = kq3Var2;
                                    } else {
                                        if (nu3Var == 0) {
                                            nu3Var = new nu3(0, new kq3[16]);
                                        }
                                        if (M != 0) {
                                            nu3Var.b(M);
                                            M = 0;
                                        }
                                        nu3Var.b(kq3Var2);
                                    }
                                } else {
                                    M = M;
                                    nu3Var = nu3Var;
                                }
                                kq3Var2 = kq3Var2.p;
                                M = M;
                                nu3Var = nu3Var;
                            }
                            if (i == 1) {
                                M = M;
                                nu3Var = nu3Var;
                            } else {
                                M = M;
                                nu3Var = nu3Var;
                            }
                        }
                        M = t60.M(nu3Var);
                    }
                }
                if ((kq3Var.n & 8) != 0) {
                    kq3Var = kq3Var.p;
                }
            }
            M = 0;
            break;
        }
        km5 km5Var = (km5) M;
        qz3 qz3VarO = km5Var != null ? t60.O(km5Var, 8) : null;
        return qz3VarO == null ? nm5VarL.a(qz3Var) : qz3VarO.g(qz3Var, true);
    }

    public final nm5 b(l75 l75Var, k82 k82Var) {
        hm5 hm5Var = new hm5();
        hm5Var.m = false;
        hm5Var.n = false;
        k82Var.A(hm5Var);
        nm5 nm5Var = new nm5(new mm5(k82Var), false, new i63(true, this.f + (l75Var != null ? 1000000000 : 2000000000)), hm5Var);
        nm5Var.e = this;
        return nm5Var;
    }

    public final void c(i63 i63Var, ArrayList arrayList) {
        nu3 nu3VarY = i63Var.y();
        Object[] objArr = nu3VarY.k;
        int i = nu3VarY.m;
        for (int i2 = 0; i2 < i; i2++) {
            i63 i63Var2 = (i63) objArr[i2];
            if (i63Var2.I() && !i63Var2.a0) {
                if (i63Var2.P.c(8)) {
                    arrayList.add(ao2.g(i63Var2, this.b));
                } else {
                    c(i63Var2, arrayList);
                }
            }
        }
    }

    public final qz3 d() {
        if (!n()) {
            km5 km5VarF = f();
            return km5VarF != null ? t60.O(km5VarF, 8) : this.c.P.c;
        }
        nm5 nm5VarL = l();
        if (nm5VarL != null) {
            return nm5VarL.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            nm5 nm5Var = (nm5) arrayList.get(size2);
            if (nm5Var.o()) {
                arrayList2.add(nm5Var);
            } else if (!nm5Var.d.n) {
                nm5Var.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final km5 f() {
        ?? M;
        boolean z;
        ?? r0;
        boolean z2 = this.d.m;
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        r4 = 0;
        i63 i63Var = this.c;
        if (!z2) {
            kq3 kq3Var = i63Var.P.f;
            if ((kq3Var.n & 8) != 0) {
                loop3: while (kq3Var != null) {
                    if ((kq3Var.m & 8) != 0) {
                        M = kq3Var;
                        ?? nu3Var = 0;
                        while (true) {
                            if (M != 0) {
                                if (M instanceof km5) {
                                    if (((km5) M).k()) {
                                        r4 = M;
                                    }
                                } else if ((M.m & 8) != 0 && (M instanceof ic1)) {
                                    kq3 kq3Var2 = ((ic1) M).z;
                                    int i = 0;
                                    while (kq3Var2 != null) {
                                        if ((kq3Var2.m & 8) != 0) {
                                            i++;
                                            if (i == 1) {
                                                M = M;
                                                nu3Var = nu3Var;
                                                nu3Var = nu3Var;
                                                M = kq3Var2;
                                            } else {
                                                if (nu3Var == 0) {
                                                    nu3Var = new nu3(0, new kq3[16]);
                                                }
                                                if (M != 0) {
                                                    nu3Var.b(M);
                                                    M = 0;
                                                }
                                                nu3Var.b(kq3Var2);
                                            }
                                        } else {
                                            M = M;
                                            nu3Var = nu3Var;
                                        }
                                        kq3Var2 = kq3Var2.p;
                                        M = M;
                                        nu3Var = nu3Var;
                                    }
                                    if (i == 1) {
                                        M = M;
                                        nu3Var = nu3Var;
                                    } else {
                                        M = M;
                                        nu3Var = nu3Var;
                                    }
                                }
                                M = t60.M(nu3Var);
                            }
                        }
                    }
                    if ((kq3Var.n & 8) == 0) {
                        break;
                    }
                    kq3Var = kq3Var.p;
                }
            }
        } else {
            kq3 kq3Var3 = i63Var.P.f;
            if ((kq3Var3.n & 8) != 0) {
                M = 0;
                while (kq3Var3 != null) {
                    if ((kq3Var3.m & 8) != 0) {
                        kq3 kq3VarM = kq3Var3;
                        nu3 nu3Var2 = null;
                        while (kq3VarM != null) {
                            if (kq3VarM instanceof km5) {
                                km5 km5Var = (km5) kq3VarM;
                                if (km5Var.k()) {
                                    if (km5Var.L0()) {
                                        r0 = M;
                                        r0 = M;
                                        return km5Var;
                                    }
                                    if (M == 0) {
                                        r0 = km5Var;
                                    }
                                }
                                r0 = M;
                                z = false;
                                M = r0;
                            } else {
                                z = true;
                            }
                            if (z) {
                                M = M;
                                if ((kq3VarM.m & 8) != 0 && (kq3VarM instanceof ic1)) {
                                    int i2 = 0;
                                    for (kq3 kq3Var4 = ((ic1) kq3VarM).z; kq3Var4 != null; kq3Var4 = kq3Var4.p) {
                                        if ((kq3Var4.m & 8) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                kq3VarM = kq3Var4;
                                            } else {
                                                if (nu3Var2 == null) {
                                                    nu3Var2 = new nu3(0, new kq3[16]);
                                                }
                                                if (kq3VarM != null) {
                                                    nu3Var2.b(kq3VarM);
                                                    kq3VarM = null;
                                                }
                                                nu3Var2.b(kq3Var4);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                            } else {
                                M = M;
                            }
                            kq3VarM = t60.M(nu3Var2);
                        }
                    }
                    if ((kq3Var3.n & 8) == 0) {
                        break;
                    }
                    kq3Var3 = kq3Var3.p;
                    M = M;
                }
                r4 = M;
            }
        }
        return (km5) r4;
    }

    public final c15 g() {
        qz3 qz3VarD = d();
        if (qz3VarD != null) {
            if (!qz3VarD.Y0().x) {
                qz3VarD = null;
            }
            if (qz3VarD != null) {
                return fo2.n(qz3VarD).g(qz3VarD, true);
            }
        }
        return c15.e;
    }

    public final c15 h() {
        qz3 qz3VarD = d();
        if (qz3VarD != null) {
            if (!qz3VarD.Y0().x) {
                qz3VarD = null;
            }
            if (qz3VarD != null) {
                return fo2.h(qz3VarD, true);
            }
        }
        return c15.e;
    }

    public final List i(boolean z, boolean z2) {
        if (!z && this.d.n) {
            return lq1.k;
        }
        ArrayList arrayList = new ArrayList();
        if (!o()) {
            return q(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final hm5 k() {
        boolean zO = o();
        hm5 hm5Var = this.d;
        if (!zO) {
            return hm5Var;
        }
        hm5 hm5Var2 = new hm5();
        hm5Var2.m = hm5Var.m;
        hm5Var2.n = hm5Var.n;
        hm5Var2.k.k(hm5Var.k);
        p(new ArrayList(), hm5Var2);
        return hm5Var2;
    }

    public final nm5 l() {
        i63 i63VarU;
        nm5 nm5Var = this.e;
        if (nm5Var != null) {
            return nm5Var;
        }
        i63 i63Var = this.c;
        boolean z = this.b;
        if (!z) {
            i63VarU = null;
            break;
        }
        i63VarU = i63Var.u();
        while (true) {
            if (i63VarU == null) {
                i63VarU = null;
                break;
            }
            hm5 hm5VarW = i63VarU.w();
            if (hm5VarW != null && hm5VarW.m) {
                break;
            }
            i63VarU = i63VarU.u();
        }
        if (i63VarU == null) {
            for (i63 i63VarU2 = i63Var.u(); i63VarU2 != null; i63VarU2 = i63VarU2.u()) {
                if (i63VarU2.P.c(8)) {
                    i63VarU = i63VarU2;
                }
            }
            i63VarU = null;
        }
        if (i63VarU == null) {
            return null;
        }
        return ao2.g(i63VarU, z);
    }

    public final c15 m() {
        Object objF = f();
        if (objF == null) {
            return this.c.P.c.v1();
        }
        kq3 kq3Var = ((kq3) objF).k;
        Object objG = this.d.k.g(gm5.b);
        if (objG == null) {
            objG = null;
        }
        return hw2.h(kq3Var, objG != null, true);
    }

    public final boolean n() {
        return this.e != null;
    }

    public final boolean o() {
        return this.b && this.d.m;
    }

    public final void p(ArrayList arrayList, hm5 hm5Var) {
        if (this.d.n) {
            return;
        }
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            nm5 nm5Var = (nm5) arrayList.get(size2);
            if (!nm5Var.o()) {
                hm5Var.c(nm5Var.d);
                nm5Var.p(arrayList, hm5Var);
            }
        }
    }

    public final List q(ArrayList arrayList, boolean z) {
        if (n()) {
            return lq1.k;
        }
        c(this.c, arrayList);
        if (z) {
            hm5 hm5Var = this.d;
            du3 du3Var = hm5Var.k;
            Object objG = du3Var.g(rm5.z);
            if (objG == null) {
                objG = null;
            }
            l75 l75Var = (l75) objG;
            if (l75Var != null && hm5Var.m && !arrayList.isEmpty()) {
                arrayList.add(b(l75Var, new b6(l75Var, (byte) 23)));
            }
            tm5 tm5Var = rm5.a;
            if (du3Var.c(tm5Var) && !arrayList.isEmpty() && hm5Var.m) {
                Object objG2 = du3Var.g(tm5Var);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                String str = list != null ? (String) is0.F0(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new lm5(str, (byte) 0)));
                }
            }
        }
        return arrayList;
    }
}
