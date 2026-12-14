package com.aibrowser.runtime;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mw6 {
    public static final mw6 b;
    public final iw6 a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = gw6.x;
        } else if (i >= 30) {
            b = ew6.w;
        } else {
            b = iw6.b;
        }
    }

    public mw6(mw6 mw6Var) {
        if (mw6Var == null) {
            this.a = new iw6(this);
            return;
        }
        iw6 iw6Var = mw6Var.a;
        int i = Build.VERSION.SDK_INT;
        if (i >= 35 && (iw6Var instanceof hw6)) {
            this.a = new hw6(this, (hw6) iw6Var);
        } else if (i >= 34 && (iw6Var instanceof gw6)) {
            this.a = new gw6(this, (gw6) iw6Var);
        } else if (i >= 31 && (iw6Var instanceof fw6)) {
            this.a = new fw6(this, (fw6) iw6Var);
        } else if (i >= 30 && (iw6Var instanceof ew6)) {
            this.a = new ew6(this, (ew6) iw6Var);
        } else if (iw6Var instanceof dw6) {
            this.a = new dw6(this, (dw6) iw6Var);
        } else if (iw6Var instanceof cw6) {
            this.a = new cw6(this, (cw6) iw6Var);
        } else if (iw6Var instanceof bw6) {
            this.a = new bw6(this, (bw6) iw6Var);
        } else if (iw6Var instanceof aw6) {
            this.a = new aw6(this, (aw6) iw6Var);
        } else {
            this.a = new iw6(this);
        }
        iw6Var.e(this);
    }

    public static qm2 a(qm2 qm2Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, qm2Var.a - i);
        int iMax2 = Math.max(0, qm2Var.b - i2);
        int iMax3 = Math.max(0, qm2Var.c - i3);
        int iMax4 = Math.max(0, qm2Var.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? qm2Var : qm2.b(iMax, iMax2, iMax3, iMax4);
    }

    public static mw6 c(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        mw6 mw6Var = new mw6(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = xr6.a;
            mw6 mw6VarA = sr6.a(view);
            iw6 iw6Var = mw6Var.a;
            iw6Var.y(mw6VarA);
            View rootView = view.getRootView();
            iw6Var.d(rootView);
            iw6Var.p(rootView);
            iw6Var.q();
            iw6Var.z(view.getWindowSystemUiVisibility());
        }
        return mw6Var;
    }

    public final WindowInsets b() {
        iw6 iw6Var = this.a;
        if (iw6Var instanceof aw6) {
            return ((aw6) iw6Var).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mw6) {
            return fs8.a(this.a, ((mw6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        iw6 iw6Var = this.a;
        if (iw6Var == null) {
            return 0;
        }
        return iw6Var.hashCode();
    }

    public mw6(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new hw6(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.a = new gw6(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.a = new fw6(this, windowInsets);
        } else if (i >= 30) {
            this.a = new ew6(this, windowInsets);
        } else {
            this.a = new dw6(this, windowInsets);
        }
    }
}
