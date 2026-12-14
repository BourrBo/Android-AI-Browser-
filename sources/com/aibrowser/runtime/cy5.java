package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cy5 extends vn3 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public boolean A;
    public int B;
    public boolean D;
    public final Context l;
    public final gn3 m;
    public final dn3 n;
    public final boolean o;
    public final int p;
    public final int q;
    public final zn3 r;
    public PopupWindow.OnDismissListener u;
    public View v;
    public View w;
    public co3 x;
    public ViewTreeObserver y;
    public boolean z;
    public final lq s = new lq(this, 3);
    public final om0 t = new om0(this, 1);
    public int C = 0;

    public cy5(Context context, gn3 gn3Var, View view, int i, boolean z) {
        this.l = context;
        this.m = gn3Var;
        this.o = z;
        this.n = new dn3(gn3Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.q = i;
        Resources resources = context.getResources();
        this.p = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.v = view;
        this.r = new zn3(context, null, i);
        gn3Var.b(this, context);
    }

    @Override // com.aibrowser.runtime.do3
    public final void a(gn3 gn3Var, boolean z) {
        if (gn3Var != this.m) {
            return;
        }
        dismiss();
        co3 co3Var = this.x;
        if (co3Var != null) {
            co3Var.a(gn3Var, z);
        }
    }

    @Override // com.aibrowser.runtime.ir5
    public final boolean b() {
        return !this.z && this.r.I.isShowing();
    }

    @Override // com.aibrowser.runtime.do3
    public final void c(co3 co3Var) {
        this.x = co3Var;
    }

    @Override // com.aibrowser.runtime.ir5
    public final void dismiss() {
        if (b()) {
            this.r.dismiss();
        }
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean e() {
        return false;
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean f(z06 z06Var) {
        boolean z;
        if (z06Var.hasVisibleItems()) {
            xn3 xn3Var = new xn3(this.l, z06Var, this.w, this.o, this.q, 0);
            co3 co3Var = this.x;
            xn3Var.h = co3Var;
            vn3 vn3Var = xn3Var.i;
            if (vn3Var != null) {
                vn3Var.c(co3Var);
            }
            int size = z06Var.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = z06Var.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            xn3Var.g = z;
            vn3 vn3Var2 = xn3Var.i;
            if (vn3Var2 != null) {
                vn3Var2.o(z);
            }
            xn3Var.j = this.u;
            this.u = null;
            this.m.c(false);
            zn3 zn3Var = this.r;
            int width = zn3Var.p;
            int iO = zn3Var.o();
            if ((Gravity.getAbsoluteGravity(this.C, this.v.getLayoutDirection()) & 7) == 5) {
                width += this.v.getWidth();
            }
            if (!xn3Var.b()) {
                if (xn3Var.e != null) {
                    xn3Var.d(width, iO, true, true);
                }
            }
            co3 co3Var2 = this.x;
            if (co3Var2 != null) {
                co3Var2.M(z06Var);
            }
            return true;
        }
        return false;
    }

    @Override // com.aibrowser.runtime.ir5
    public final void h() {
        View view;
        if (b()) {
            return;
        }
        if (this.z || (view = this.v) == null) {
            lw.r("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.w = view;
        zn3 zn3Var = this.r;
        fq fqVar = zn3Var.I;
        fq fqVar2 = zn3Var.I;
        fqVar.setOnDismissListener(this);
        zn3Var.z = this;
        zn3Var.H = true;
        fqVar2.setFocusable(true);
        View view2 = this.w;
        boolean z = this.y == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.y = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.s);
        }
        view2.addOnAttachStateChangeListener(this.t);
        zn3Var.y = view2;
        zn3Var.v = this.C;
        boolean z2 = this.A;
        Context context = this.l;
        dn3 dn3Var = this.n;
        if (!z2) {
            this.B = vn3.m(dn3Var, context, this.p);
            this.A = true;
        }
        zn3Var.q(this.B);
        fqVar2.setInputMethodMode(2);
        Rect rect = this.k;
        zn3Var.G = rect != null ? new Rect(rect) : null;
        zn3Var.h();
        nn1 nn1Var = zn3Var.m;
        nn1Var.setOnKeyListener(this);
        if (this.D) {
            gn3 gn3Var = this.m;
            if (gn3Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) nn1Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(gn3Var.m);
                }
                frameLayout.setEnabled(false);
                nn1Var.addHeaderView(frameLayout, null, false);
            }
        }
        zn3Var.p(dn3Var);
        zn3Var.h();
    }

    @Override // com.aibrowser.runtime.do3
    public final void i() {
        this.A = false;
        dn3 dn3Var = this.n;
        if (dn3Var != null) {
            dn3Var.notifyDataSetChanged();
        }
    }

    @Override // com.aibrowser.runtime.ir5
    public final nn1 j() {
        return this.r.m;
    }

    @Override // com.aibrowser.runtime.vn3
    public final void n(View view) {
        this.v = view;
    }

    @Override // com.aibrowser.runtime.vn3
    public final void o(boolean z) {
        this.n.c = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.z = true;
        this.m.c(true);
        ViewTreeObserver viewTreeObserver = this.y;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.y = this.w.getViewTreeObserver();
            }
            this.y.removeGlobalOnLayoutListener(this.s);
            this.y = null;
        }
        this.w.removeOnAttachStateChangeListener(this.t);
        PopupWindow.OnDismissListener onDismissListener = this.u;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // com.aibrowser.runtime.vn3
    public final void p(int i) {
        this.C = i;
    }

    @Override // com.aibrowser.runtime.vn3
    public final void q(int i) {
        this.r.p = i;
    }

    @Override // com.aibrowser.runtime.vn3
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.u = onDismissListener;
    }

    @Override // com.aibrowser.runtime.vn3
    public final void s(boolean z) {
        this.D = z;
    }

    @Override // com.aibrowser.runtime.vn3
    public final void t(int i) {
        this.r.l(i);
    }
}
