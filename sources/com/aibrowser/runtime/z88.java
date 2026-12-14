package com.aibrowser.runtime;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z88 {
    public static boolean a(int i) {
        return (i & 32768) != 0;
    }

    public static boolean b(int i) {
        if (i != 15 && i != 255) {
            if (i == 32768) {
                return Build.VERSION.SDK_INT >= 30;
            }
            if (i != 32783) {
                return i == 33023 || i == 0;
            }
            return Build.VERSION.SDK_INT > 29;
        }
        return true;
    }

    public static boolean c(int i) {
        return (i & 255) == 255;
    }

    public static final Object d(nt2 nt2Var, String str, yu2 yu2Var, zz2 zz2Var) {
        nt2Var.getClass();
        str.getClass();
        return new jv2(nt2Var, yu2Var, str, zz2Var.d()).n(zz2Var);
    }
}
