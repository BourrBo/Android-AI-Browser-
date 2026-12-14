package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class rm6 {
    public static qm6 a(Object obj) {
        ra2 ra2Var = (ra2) obj;
        qm6 qm6Var = ra2Var.unknownFields;
        if (qm6Var != qm6.f) {
            return qm6Var;
        }
        qm6 qm6Var2 = new qm6(0, new int[8], new Object[8], true);
        ra2Var.unknownFields = qm6Var2;
        return qm6Var2;
    }

    public static boolean b(int i, zr0 zr0Var, Object obj) throws aq2 {
        int i2 = zr0Var.a;
        vn0 vn0Var = (vn0) zr0Var.d;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            zr0Var.y(0);
            ((qm6) obj).c(i3 << 3, Long.valueOf(vn0Var.s()));
            return true;
        }
        if (i4 == 1) {
            zr0Var.y(1);
            ((qm6) obj).c((i3 << 3) | 1, Long.valueOf(vn0Var.p()));
            return true;
        }
        if (i4 == 2) {
            ((qm6) obj).c((i3 << 3) | 2, zr0Var.g());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw aq2.b();
            }
            zr0Var.y(5);
            ((qm6) obj).c(5 | (i3 << 3), Integer.valueOf(vn0Var.o()));
            return true;
        }
        qm6 qm6Var = new qm6(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new aq2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (zr0Var.a() != Integer.MAX_VALUE && b(i7, zr0Var, qm6Var)) {
        }
        if (i6 != zr0Var.a) {
            throw new aq2("Protocol message end-group tag did not match expected tag.");
        }
        if (qm6Var.e) {
            qm6Var.e = false;
        }
        ((qm6) obj).c(i5 | 3, qm6Var);
        return true;
    }
}
