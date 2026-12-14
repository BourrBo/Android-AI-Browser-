package com.aibrowser.runtime;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ij8 {
    public static final View a(kq3 kq3Var) {
        bs6 bs6Var = t60.Q(kq3Var.k).y;
        View interopView = bs6Var != null ? bs6Var.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        lw.r("Could not fetch interop view");
        return null;
    }
}
