package com.aibrowser.runtime;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import androidx.appcompat.widget.ActionBarContextView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class op implements u34, co3 {
    public final /* synthetic */ wp k;

    public /* synthetic */ op(wp wpVar) {
        this.k = wpVar;
    }

    @Override // com.aibrowser.runtime.co3
    public boolean M(gn3 gn3Var) {
        Window.Callback callback = this.k.v.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, gn3Var);
        return true;
    }

    @Override // com.aibrowser.runtime.co3
    public void a(gn3 gn3Var, boolean z) {
        this.k.s(gn3Var);
    }

    @Override // com.aibrowser.runtime.u34
    public mw6 b(View view, mw6 mw6Var) {
        zv6 uv6Var;
        boolean z;
        iw6 iw6Var = mw6Var.a;
        int i = iw6Var.n().b;
        int i2 = iw6Var.n().b;
        wp wpVar = this.k;
        ActionBarContextView actionBarContextView = wpVar.E;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) wpVar.E.getLayoutParams();
            boolean z2 = false;
            if (wpVar.E.isShown()) {
                if (wpVar.k0 == null) {
                    wpVar.k0 = new Rect();
                    wpVar.l0 = new Rect();
                }
                Rect rect = wpVar.k0;
                Rect rect2 = wpVar.l0;
                rect.set(iw6Var.n().a, iw6Var.n().b, iw6Var.n().c, iw6Var.n().d);
                qm2 qm2VarI = iw6Var.i(2);
                Insets systemWindowInsets = wpVar.J.computeSystemWindowInsets(new WindowInsets.Builder().setSystemWindowInsets(Insets.of(rect)).build(), rect2).getSystemWindowInsets();
                rect.set(systemWindowInsets.left, systemWindowInsets.top, systemWindowInsets.right, systemWindowInsets.bottom);
                qm2 qm2VarB = qm2.b(Math.max(0, qm2VarI.a - rect2.left), Math.max(0, qm2VarI.b - rect2.top), Math.max(0, qm2VarI.c - rect2.right), Math.max(0, qm2VarI.d - rect2.bottom));
                int i3 = qm2VarB.c;
                int i4 = marginLayoutParams.leftMargin;
                int i5 = qm2VarB.a;
                if (i4 == i5 && marginLayoutParams.rightMargin == i3) {
                    z = false;
                } else {
                    marginLayoutParams.leftMargin = i5;
                    marginLayoutParams.rightMargin = i3;
                    z = true;
                }
                ActionBarContextView actionBarContextView2 = wpVar.E;
                int i6 = rect.left - i5;
                int i7 = rect.top;
                int i8 = rect.right - i3;
                actionBarContextView2.E = i6;
                actionBarContextView2.F = i7;
                actionBarContextView2.G = i8;
                actionBarContextView2.k();
                if (!wpVar.P && rect.top > 0) {
                    i2 = 0;
                }
                z2 = z;
            }
            if (z2) {
                wpVar.E.setLayoutParams(marginLayoutParams);
            }
        }
        if (i != i2) {
            int i9 = iw6Var.n().a;
            int i10 = iw6Var.n().c;
            int i11 = iw6Var.n().d;
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 36) {
                uv6Var = new yv6(mw6Var);
            } else if (i12 >= 35) {
                uv6Var = new xv6(mw6Var);
            } else if (i12 >= 34) {
                uv6Var = new wv6(mw6Var);
            } else if (i12 >= 31) {
                uv6Var = new vv6(mw6Var);
            } else {
                uv6Var = i12 >= 30 ? new uv6(mw6Var) : new tv6(mw6Var);
            }
            uv6Var.h(qm2.b(i9, i2, i10, i11));
            mw6Var = uv6Var.b();
        }
        WeakHashMap weakHashMap = xr6.a;
        WindowInsets windowInsetsB = mw6Var.b();
        if (windowInsetsB != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsB);
            if (!windowInsetsOnApplyWindowInsets.equals(windowInsetsB)) {
                return mw6.c(windowInsetsOnApplyWindowInsets, view);
            }
        }
        return mw6Var;
    }
}
