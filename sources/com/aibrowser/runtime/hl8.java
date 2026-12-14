package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hl8 {
    public static final void a(k76 k76Var, int i, int i2) {
        k76Var.n = false;
        zb6 zb6Var = k76Var.q;
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        k76Var.c(iMin, "", iMax);
        if (zb6Var != null) {
            long jA = i68.a(zb6Var.a, iMin, iMax, 0);
            if (zb6.d(jA)) {
                k76Var.f(null);
            } else {
                k76Var.e(zb6.g(jA), zb6.f(jA), null);
            }
        }
    }

    public static final void b(k76 k76Var, int i, int i2, CharSequence charSequence) {
        k76 k76Var2;
        ui4 ui4Var = k76Var.l;
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        int i3 = 0;
        int i4 = iMin;
        while (i4 < iMax && i3 < charSequence.length() && charSequence.charAt(i3) == ui4Var.charAt(i4)) {
            i3++;
            i4++;
        }
        int length = charSequence.length();
        int i5 = iMax;
        while (i5 > i4 && length > i3 && charSequence.charAt(length - 1) == ui4Var.charAt(i5 - 1)) {
            length--;
            i5--;
        }
        if (i4 == i5 && i3 == length) {
            k76Var.f(null);
            k76Var.s = null;
            k76Var2 = k76Var;
        } else {
            CharSequence charSequenceSubSequence = (i3 == 0 && length == charSequence.length()) ? charSequence : charSequence.subSequence(i3, length);
            k76Var2 = k76Var;
            k76.d(k76Var2, i4, i5, charSequenceSubSequence, 0, false, 24);
        }
        int length2 = charSequence.length() + iMin;
        k76Var2.g(fo2.d(length2, length2));
    }
}
