package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ie8 {
    public static long a(int i, wu6 wu6Var) {
        int i2 = c41.a[wu6Var.ordinal()];
        int i3 = -1;
        if (i2 != -1) {
            i3 = 1;
            if (i2 == 1) {
                i3 = 0;
            } else if (i2 != 2) {
                bv1.p();
                return 0L;
            }
        }
        return (((long) i) << 32) | (((long) i3) & 4294967295L);
    }

    public static final wu6 b(long j) {
        int i = (int) (j & 4294967295L);
        if (i < 0) {
            return null;
        }
        return i == 0 ? wu6.k : wu6.l;
    }
}
