package com.aibrowser.runtime;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dn7 {
    public static final int[] a = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
    public static final int[] b = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};
    public static final int[] c = {3, 6};
    public static final int[] d = {1, 2, 4, 5, 7, 8};

    /* JADX WARN: Code duplicated, block: B:68:0x00ef  */
    public static x25 a(Class cls) {
        a33 a33Var;
        k33 ln3Var;
        z23 z23Var;
        dz4 dz4Var = new dz4();
        dz4Var.k = null;
        dz4Var.l = null;
        boolean z = false;
        dz4Var.m = 0;
        dz4Var.n = null;
        dz4Var.o = null;
        dz4Var.p = null;
        dz4Var.q = null;
        Annotation[] declaredAnnotations = cls.getDeclaredAnnotations();
        declaredAnnotations.getClass();
        for (Annotation annotation : declaredAnnotations) {
            annotation.getClass();
            Class clsM = hw2.m(hw2.j(annotation));
            aq0 aq0VarA = p15.a(clsM);
            if (aq0VarA.a().equals(sv2.a)) {
                ln3Var = new fr2((Object) dz4Var, (byte) 15);
            } else if (dz4.r || dz4Var.q != null || (z23Var = (z23) dz4.s.get(aq0VarA)) == null) {
                ln3Var = null;
            } else {
                dz4Var.q = z23Var;
                ln3Var = new ln3((Object) dz4Var, (byte) 6);
            }
            if (ln3Var != null) {
                ym7.e(ln3Var, annotation, clsM);
            }
        }
        uo3 uo3Var = uo3.g;
        if (dz4Var.q == null || dz4Var.k == null) {
            a33Var = null;
        } else {
            uo3 uo3Var2 = new uo3(dz4Var.k, (dz4Var.m & 8) != 0);
            uo3Var.getClass();
            uo3 uo3Var3 = uo3Var2.f ? uo3Var : uo3.h;
            int i = uo3Var3.b;
            int i2 = uo3Var.b;
            if (i > i2 || (i >= i2 && uo3Var3.c > uo3Var.c)) {
                uo3Var = uo3Var3;
            }
            int i3 = uo3Var2.c;
            int i4 = uo3Var2.b;
            if ((i4 != 1 || i3 != 0) && i4 != 0) {
                int i5 = uo3Var.b;
                if (i4 > i5 || (i4 >= i5 && i3 > uo3Var.c)) {
                    z = true;
                }
                z = !z;
            }
            if (z) {
                z23 z23Var2 = dz4Var.q;
                if ((z23Var2 == z23.CLASS || z23Var2 == z23.FILE_FACADE || z23Var2 == z23.MULTIFILE_CLASS_PART) && dz4Var.n == null) {
                    a33Var = null;
                }
            } else {
                dz4Var.p = dz4Var.n;
                dz4Var.n = null;
            }
            a33Var = new a33(dz4Var.q, uo3Var2, dz4Var.n, dz4Var.p, dz4Var.o, dz4Var.l, dz4Var.m);
        }
        if (a33Var == null) {
            return null;
        }
        return new x25(cls, a33Var);
    }

    public static final void b(StringBuilder sb, StringBuilder sb2, int i) {
        if (i < 10) {
            sb.append('0');
        }
        sb2.append(i);
    }

    public static final hc2 c(String str, String str2, int i, k82 k82Var) {
        char cCharAt = str.charAt(i);
        if (((Boolean) k82Var.A(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return d(str, "Expected " + str2 + ", but got '" + cCharAt + "' at position " + i);
    }

    public static final hc2 d(String str, String str2) {
        return new hc2(str2 + " when parsing an Instant from \"" + f(64, str) + '\"', str);
    }

    public static final int e(int i, String str) {
        return (str.charAt(i + 1) - '0') + ((str.charAt(i) - '0') * 10);
    }

    public static final String f(int i, String str) {
        if (str.length() <= i) {
            return str.toString();
        }
        return str.subSequence(0, i).toString() + "...";
    }
}
