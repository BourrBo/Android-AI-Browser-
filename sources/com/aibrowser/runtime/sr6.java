package com.aibrowser.runtime;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sr6 {
    public static mw6 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        mw6 mw6VarC = mw6.c(rootWindowInsets, null);
        iw6 iw6Var = mw6VarC.a;
        iw6Var.y(mw6VarC);
        View rootView = view.getRootView();
        iw6Var.d(rootView);
        iw6Var.p(rootView);
        iw6Var.q();
        return mw6VarC;
    }
}
