package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pd8 {
    public static final pe a(String str) {
        return new pe(hw2.w(str));
    }

    public static final String[] b(v01 v01Var) {
        v01Var.getClass();
        return (String[]) ((pe) v01Var).b.toArray(new String[0]);
    }

    public static void c(int i, int i2) {
        String strC;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strC = qd8.c("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    lw.n(ps4.h(i2, "negative size: "));
                    return;
                }
                strC = qd8.c("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strC);
        }
    }

    public static void d(int i, int i2, int i3) {
        String strE;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strE = e(i, "start index", i3);
            } else {
                strE = (i2 < 0 || i2 > i3) ? e(i2, "end index", i3) : qd8.c("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strE);
        }
    }

    public static String e(int i, String str, int i2) {
        if (i < 0) {
            return qd8.c("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return qd8.c("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        lw.n(ps4.h(i2, "negative size: "));
        return null;
    }
}
