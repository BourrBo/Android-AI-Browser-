package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xu1 {
    public static final xu1 a = new xu1();
    public static final nu1 b = nu1.k;
    public static final iu1 c = new iu1(cv3.g(String.format("<Error class: %s>", Arrays.copyOf(new Object[]{"unknown class"}, 1))));
    public static final tu1 d = c(vu1.r, new String[0]);
    public static final tu1 e = c(vu1.E, new String[0]);
    public static final Set f = hw2.w(new ou1());

    public static final ru1 a(su1 su1Var, boolean z, String... strArr) {
        if (!z) {
            return new ru1(su1Var, (String[]) Arrays.copyOf(strArr, strArr.length));
        }
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        return new ld6(su1Var, (String[]) Arrays.copyOf(strArr2, strArr2.length));
    }

    public static final ru1 b(su1 su1Var, String... strArr) {
        return a(su1Var, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final tu1 c(vu1 vu1Var, String... strArr) {
        vu1Var.getClass();
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        return e(vu1Var, lq1.k, d(vu1Var, (String[]) Arrays.copyOf(strArr2, strArr2.length)), (String[]) Arrays.copyOf(strArr2, strArr2.length));
    }

    public static uu1 d(vu1 vu1Var, String... strArr) {
        vu1Var.getClass();
        return new uu1(vu1Var, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static tu1 e(vu1 vu1Var, List list, zi6 zi6Var, String... strArr) {
        vu1Var.getClass();
        return new tu1(zi6Var, b(su1.ERROR_TYPE_SCOPE, zi6Var.toString()), vu1Var, list, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final boolean f(f91 f91Var) {
        if (f91Var != null) {
            return (f91Var instanceof iu1) || (f91Var.q() instanceof iu1) || f91Var == b;
        }
        return false;
    }
}
