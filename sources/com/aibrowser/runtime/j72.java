package com.aibrowser.runtime;

import android.util.Log;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j72 {
    public static final i72 a = i72.a;

    public static i72 a(l62 l62Var) {
        while (l62Var != null) {
            if (l62Var.z()) {
                l62Var.r();
            }
            l62Var = l62Var.G;
        }
        return a;
    }

    public static void b(f72 f72Var) {
        if (a72.J(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(f72Var.k.getClass().getName()), f72Var);
        }
    }

    public static final void c(l62 l62Var, String str) {
        str.getClass();
        b(new f72(l62Var, "Attempting to reuse fragment " + l62Var + " with previous ID " + str));
        a(l62Var).getClass();
    }

    public static final void d(l62 l62Var, ViewGroup viewGroup) {
        b(new f72(l62Var, "Attempting to use <fragment> tag to add fragment " + l62Var + " to container " + viewGroup));
        a(l62Var).getClass();
    }
}
