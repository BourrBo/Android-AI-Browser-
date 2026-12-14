package com.aibrowser.runtime;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class xn3 {
    public final Context a;
    public final gn3 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public co3 h;
    public vn3 i;
    public PopupWindow.OnDismissListener j;
    public int f = 8388611;
    public final wn3 k = new wn3(this);

    public xn3(Context context, gn3 gn3Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = gn3Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final vn3 a() {
        vn3 cy5Var = this.i;
        if (cy5Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (iMin >= dimensionPixelSize) {
                cy5Var = new rm0(context2, this.e, this.d, this.c);
            } else {
                cy5Var = new cy5(context2, this.b, this.e, this.d, this.c);
            }
            cy5Var.l(this.b);
            cy5Var.r(this.k);
            cy5Var.n(this.e);
            cy5Var.c(this.h);
            cy5Var.o(this.g);
            cy5Var.p(this.f);
            this.i = cy5Var;
        }
        return cy5Var;
    }

    public final boolean b() {
        vn3 vn3Var = this.i;
        return vn3Var != null && vn3Var.b();
    }

    public void c() {
        this.i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        vn3 vn3VarA = a();
        vn3VarA.s(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f, this.e.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            vn3VarA.q(i);
            vn3VarA.t(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            vn3VarA.k = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        vn3VarA.h();
    }
}
