package com.aibrowser.runtime;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qr6 implements View.OnApplyWindowInsetsListener {
    public mw6 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ u34 c;

    public qr6(View view, u34 u34Var) {
        this.b = view;
        this.c = u34Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        mw6 mw6VarC = mw6.c(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        u34 u34Var = this.c;
        if (i < 30) {
            rr6.a(windowInsets, this.b);
            if (mw6VarC.equals(this.a)) {
                return u34Var.b(view, mw6VarC).b();
            }
        }
        this.a = mw6VarC;
        mw6 mw6VarB = u34Var.b(view, mw6VarC);
        if (i >= 30) {
            return mw6VarB.b();
        }
        WeakHashMap weakHashMap = xr6.a;
        view.requestApplyInsets();
        return mw6VarB.b();
    }
}
