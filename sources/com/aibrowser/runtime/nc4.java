package com.aibrowser.runtime;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nc4 implements hi0, Iterable {
    public final vh0 k;
    public final ga4 l;
    public final HashSet m = new HashSet();

    public nc4(vh0 vh0Var, ga4 ga4Var) {
        if (vh0Var == null) {
            lw.n("page tree root cannot be null");
            throw null;
        }
        if (ci0.L3.equals(vh0Var.j0(ci0.Z4))) {
            rh0 rh0Var = new rh0();
            rh0Var.f0(vh0Var);
            vh0 vh0Var2 = new vh0();
            this.k = vh0Var2;
            vh0Var2.z0(ci0.F2, rh0Var);
            vh0Var2.y0(ci0.L0, 1);
        } else {
            this.k = vh0Var;
        }
        this.l = ga4Var;
    }

    public static th0 e(ci0 ci0Var, vh0 vh0Var) {
        th0 th0VarL0 = vh0Var.l0(ci0Var);
        if (th0VarL0 != null) {
            return th0VarL0;
        }
        th0 th0VarM0 = vh0Var.m0(ci0.P3, ci0.K3);
        if (!(th0VarM0 instanceof vh0)) {
            return null;
        }
        vh0 vh0Var2 = (vh0) th0VarM0;
        if (ci0.M3.equals(vh0Var2.l0(ci0.Z4))) {
            return e(ci0Var, vh0Var2);
        }
        return null;
    }

    public static ArrayList f(vh0 vh0Var) {
        ArrayList arrayList = new ArrayList();
        rh0 rh0VarH0 = vh0Var.h0(ci0.F2);
        if (rh0VarH0 != null) {
            int size = rh0VarH0.k.size();
            for (int i = 0; i < size; i++) {
                th0 th0VarJ0 = rh0VarH0.j0(i);
                if (th0VarJ0 instanceof vh0) {
                    arrayList.add((vh0) th0VarJ0);
                } else {
                    Log.w("PdfBox-Android", "COSDictionary expected, but got ".concat(th0VarJ0 == null ? "null" : th0VarJ0.getClass().getSimpleName()));
                }
            }
        }
        return arrayList;
    }

    public static boolean g(vh0 vh0Var) {
        if (vh0Var == null) {
            return false;
        }
        if (vh0Var.j0(ci0.Z4) != ci0.M3) {
            return vh0Var.k.containsKey(ci0.F2);
        }
        return true;
    }

    public static void h(vh0 vh0Var) {
        ci0 ci0Var = ci0.Z4;
        ci0 ci0VarJ0 = vh0Var.j0(ci0Var);
        if (ci0VarJ0 == null) {
            vh0Var.z0(ci0Var, ci0.L3);
        } else {
            if (ci0.L3.equals(ci0VarJ0)) {
                return;
            }
            lw.o("Expected 'Page' but found ", ci0VarJ0);
        }
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return this.k;
    }

    public final vh0 c(int i, vh0 vh0Var, int i2) {
        if (i < 1) {
            lw.f(ps4.h(i, "Index out of bounds: "));
            return null;
        }
        HashSet hashSet = this.m;
        if (hashSet.contains(vh0Var)) {
            hashSet.clear();
            lw.r(ps4.h(i, "Possible recursion found when searching for page "));
            return null;
        }
        hashSet.add(vh0Var);
        if (!g(vh0Var)) {
            if (i2 == i) {
                hashSet.clear();
                return vh0Var;
            }
            lw.r(ps4.h(i, "1-based index not found: "));
            return null;
        }
        if (i > vh0Var.r0(ci0.L0, null, 0) + i2) {
            lw.f(ps4.h(i, "1-based index out of bounds: "));
            return null;
        }
        for (vh0 vh0Var2 : f(vh0Var)) {
            if (g(vh0Var2)) {
                int iR0 = vh0Var2.r0(ci0.L0, null, 0) + i2;
                if (i <= iR0) {
                    return c(i, vh0Var2, i2);
                }
                i2 = iR0;
            } else {
                i2++;
                if (i == i2) {
                    return c(i, vh0Var2, i2);
                }
            }
        }
        lw.r(ps4.h(i, "1-based index not found: "));
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new mc4(this, this.k);
    }
}
