package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hd8 {
    public static final List a(au5 au5Var) {
        boolean z = au5Var.f;
        int[] iArr = au5Var.b;
        if (z || au5Var.c == 0) {
            return lq1.k;
        }
        iz4 iz4Var = new iz4(au5Var);
        int iQ = au5Var.i;
        Object objValueOf = Integer.valueOf(au5Var.l - du5.d(iArr, iQ));
        while (iQ >= 0) {
            iz4Var.c(au5Var.i(iQ), au5Var.k(iQ) ? au5Var.p(iArr, iQ) : dx0.a, au5Var.a.g(iQ), objValueOf);
            objValueOf = au5Var.a(iQ);
            iQ = au5Var.q(iQ);
        }
        return iz4Var.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aibrowser.runtime.iz4, com.aibrowser.runtime.vw0] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.aibrowser.runtime.t92] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Integer] */
    public static final List b(eu5 eu5Var, Integer num, int i, Integer num2) {
        int iD;
        int iR;
        tt3 tt3Var;
        if (eu5Var.w || eu5Var.o() == 0) {
            return lq1.k;
        }
        ?? iz4Var = new iz4(eu5Var);
        if (num2 != null) {
            iD = num2.intValue();
        } else {
            iD = eu5Var.v;
            if (iD < 0) {
                iD = eu5Var.D(eu5Var.b, i);
            }
        }
        if (num == 0) {
            int iM = eu5Var.i - eu5Var.M(eu5Var.b, eu5Var.q(i));
            et3 et3Var = eu5Var.s;
            num = Integer.valueOf(iM + ((et3Var == null || (tt3Var = (tt3) et3Var.b(i)) == null) ? 0 : tt3Var.b));
        }
        int iQ = eu5Var.q(i) * 5;
        int[] iArr = eu5Var.b;
        if (iQ < iArr.length) {
            iR = eu5Var.r(i);
        } else {
            int iD2 = iD >= 0 ? eu5Var.D(iArr, iD) : iD;
            iR = eu5Var.r(iD);
            int i2 = iD;
            iD = iD2;
            i = i2;
        }
        while (i >= 0) {
            iz4Var.c(iR, (eu5Var.b[(eu5Var.q(i) * 5) + 1] & 536870912) != 0 ? eu5Var.s(i) : dx0.a, eu5Var.N(i), num);
            num = eu5Var.b(i);
            if (iD >= 0) {
                int iD3 = eu5Var.D(eu5Var.b, iD);
                iR = eu5Var.r(iD);
                int i3 = iD;
                iD = iD3;
                i = i3;
            } else {
                i = iD;
            }
        }
        return iz4Var.k;
    }

    public static List c(eu5 eu5Var) {
        return b(eu5Var, null, eu5Var.t, null);
    }

    public static final Integer d(bu5 bu5Var, ox0 ox0Var) {
        au5 au5VarC = bu5Var.c();
        try {
            return e(au5VarC, ox0Var, 0, au5VarC.c);
        } finally {
            au5VarC.c();
        }
    }

    public static final Integer e(au5 au5Var, ox0 ox0Var, int i, int i2) {
        Integer numE;
        int[] iArr = au5Var.b;
        while (true) {
            if (i >= i2) {
                return null;
            }
            int i3 = iArr[(i * 5) + 3] + i;
            if (au5Var.j(i) && au5Var.i(i) == 206 && qp2.o(au5Var.p(iArr, i), ix0.e)) {
                Object objH = au5Var.h(i, 0);
                ea2 ea2Var = objH instanceof ea2 ? (ea2) objH : null;
                w35 w35Var = ea2Var != null ? ea2Var.a : null;
                w92 w92Var = w35Var instanceof w92 ? (w92) w35Var : null;
                if (w92Var != null && w92Var.k == ox0Var) {
                    return Integer.valueOf(i);
                }
            }
            if (au5Var.d(i) && (numE = e(au5Var, ox0Var, i + 1, i3)) != null) {
                return Integer.valueOf(numE.intValue());
            }
            i = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.aibrowser.runtime.iz4, com.aibrowser.runtime.vw0] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final ArrayList f(au5 au5Var, int i, Integer num) {
        ?? iz4Var = new iz4(au5Var);
        i = au5Var.q(i);
        t92 t92VarA = au5Var.a(i);
        while (i >= 0) {
            iz4Var.c(au5Var.i(i), au5Var.k(i) ? au5Var.p(au5Var.b, i) : dx0.a, au5Var.a.g(i), num);
            if (i >= 0) {
                t92 t92Var = t92VarA;
                t92VarA = au5Var.a(i);
                i = au5Var.q(i);
                num = t92Var;
            } else {
                num = t92VarA;
            }
        }
        return iz4Var.k;
    }

    public static boolean g(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
