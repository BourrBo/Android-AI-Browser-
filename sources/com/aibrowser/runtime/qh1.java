package com.aibrowser.runtime;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.google.ai.edge.litertlm.R;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qh1 extends bv0 {
    public z72 o;
    public nh1 p;
    public final View q;
    public final kh1 r;
    public boolean s;

    public qh1(z72 z72Var, nh1 nh1Var, View view, p53 p53Var, wc1 wc1Var, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), nh1Var.e ? R.style.DialogWindowTheme : R.style.FloatingDialogWindowTheme), 0);
        this.o = z72Var;
        this.p = nh1Var;
        this.q = view;
        Window window = getWindow();
        if (window == null) {
            lw.r("Dialog has no window");
            throw null;
        }
        nh1 nh1Var2 = this.p;
        Window window2 = getWindow();
        if (window2 != null) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.type = nh1Var2.g;
            window2.setAttributes(attributes);
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        fo2.A(window, this.p.e);
        window.setGravity(17);
        if (!this.p.e) {
            window.addFlags(65792);
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            ho.a.a(attributes2);
            if (Build.VERSION.SDK_INT >= 30) {
                io ioVar = io.a;
                ioVar.b(attributes2, 0);
                ioVar.c(attributes2, 0);
            }
            window.setAttributes(attributes2);
        }
        kh1 kh1Var = new kh1(getContext(), window);
        setTitle(this.p.f);
        kh1Var.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        kh1Var.setClipChildren(false);
        kh1Var.setElevation(wc1Var.m0(8.0f));
        kh1Var.setOutlineProvider(new ph1((byte) 0));
        this.r = kh1Var;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            f(viewGroup);
        }
        setContentView(kh1Var);
        kh1Var.setTag(R.id.view_tree_lifecycle_owner, qu2.q(view));
        kh1Var.setTag(R.id.view_tree_view_model_store_owner, ao2.s(view));
        kh1Var.setTag(R.id.view_tree_saved_state_registry_owner, hw2.i(view));
        g(this.o, this.p, p53Var);
        f44 f44VarA = a();
        xe xeVar = new xe(this, (byte) 1);
        f44VarA.getClass();
        f44VarA.a(this, new fk3(xeVar, (byte) 1));
    }

    public static final void f(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof kh1) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                f(viewGroup2);
            }
        }
    }

    public final void g(z72 z72Var, nh1 nh1Var, p53 p53Var) {
        int i;
        this.o = z72Var;
        this.p = nh1Var;
        gj5 gj5Var = nh1Var.c;
        boolean zB = uh.b(this.q);
        int iOrdinal = gj5Var.ordinal();
        int i2 = 0;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zB = true;
            } else {
                if (iOrdinal != 2) {
                    bv1.p();
                    return;
                }
                zB = false;
            }
        }
        Window window = getWindow();
        window.getClass();
        window.setFlags(zB ? 8192 : -8193, 8192);
        int iOrdinal2 = p53Var.ordinal();
        if (iOrdinal2 == 0) {
            i = 0;
        } else {
            if (iOrdinal2 != 1) {
                bv1.p();
                return;
            }
            i = 1;
        }
        kh1 kh1Var = this.r;
        kh1Var.setLayoutDirection(i);
        boolean z = nh1Var.e;
        boolean z2 = nh1Var.d;
        Window window2 = kh1Var.t;
        boolean z3 = (kh1Var.x && z2 == kh1Var.v && z == kh1Var.w) ? false : true;
        kh1Var.v = z2;
        kh1Var.w = z;
        if (z3) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            int i3 = z2 ? -2 : -1;
            if (i3 != attributes.width || !kh1Var.x) {
                window2.setLayout(i3, -2);
                kh1Var.x = true;
            }
        }
        setCanceledOnTouchOutside(nh1Var.b);
        Window window3 = getWindow();
        if (window3 != null) {
            if (!z) {
                i2 = Build.VERSION.SDK_INT < 31 ? 16 : 48;
            }
            window3.setSoftInputMode(i2);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!this.p.a || !keyEvent.isTracking() || keyEvent.isCanceled() || i != 111) {
            return super.onKeyUp(i, keyEvent);
        }
        this.o.a();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked;
        View childAt;
        int iU;
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (!this.p.b) {
            actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
            }
            this.s = false;
            return zOnTouchEvent;
        }
        kh1 kh1Var = this.r;
        kh1Var.getClass();
        if (Math.abs(motionEvent.getX()) <= Float.MAX_VALUE && Math.abs(motionEvent.getY()) <= Float.MAX_VALUE && (childAt = kh1Var.getChildAt(0)) != null) {
            int left = childAt.getLeft() + kh1Var.getLeft();
            int width = childAt.getWidth() + left;
            int top = childAt.getTop() + kh1Var.getTop();
            int height = childAt.getHeight() + top;
            int iU2 = rl3.U(motionEvent.getX());
            if (left <= iU2 && iU2 <= width && top <= (iU = rl3.U(motionEvent.getY())) && iU <= height) {
                actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0 || actionMasked == 1 || actionMasked == 3) {
                    this.s = false;
                    return zOnTouchEvent;
                }
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0) {
            this.s = true;
            return true;
        }
        if (actionMasked2 != 1) {
            if (actionMasked2 == 3) {
                this.s = false;
                return zOnTouchEvent;
            }
        } else if (this.s) {
            this.o.a();
            this.s = false;
            return true;
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
