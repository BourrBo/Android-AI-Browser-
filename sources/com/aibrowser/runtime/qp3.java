package com.aibrowser.runtime;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.google.ai.edge.litertlm.R;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qp3 extends bv0 {
    public z72 o;
    public bq3 p;
    public long q;
    public final View r;
    public final np3 s;

    public qp3(z72 z72Var, bq3 bq3Var, long j, View view, p53 p53Var, wc1 wc1Var, UUID uuid, al alVar, d31 d31Var) {
        super(new ContextThemeWrapper(view.getContext(), R.style.EdgeToEdgeFloatingDialogWindowTheme), 0);
        this.o = z72Var;
        this.p = bq3Var;
        this.q = j;
        this.r = view;
        Window window = getWindow();
        if (window == null) {
            lw.r("Dialog has no window");
            throw null;
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        fo2.A(window, false);
        np3 np3Var = new np3(getContext(), window);
        np3Var.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        np3Var.setClipChildren(false);
        np3Var.setElevation(wc1Var.m0(8.0f));
        np3Var.setOutlineProvider(new ph1((byte) 1));
        this.s = np3Var;
        setContentView(np3Var);
        np3Var.setTag(R.id.view_tree_lifecycle_owner, qu2.q(view));
        np3Var.setTag(R.id.view_tree_view_model_store_owner, ao2.s(view));
        np3Var.setTag(R.id.view_tree_saved_state_registry_owner, hw2.i(view));
        f(this.o, this.p, this.q, p53Var);
        nv5 nv5Var = new nv5(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        vp2 pw6Var = i >= 35 ? new pw6(window, nv5Var) : i >= 30 ? new ow6(window, nv5Var) : new nw6(window, nv5Var);
        this.p.getClass();
        pw6Var.w(cr8.b(this.q));
        this.p.getClass();
        pw6Var.v(cr8.b(this.q));
        f44 f44VarA = a();
        this.p.getClass();
        f44VarA.a(this, new pp3(d31Var, alVar, new p73(this, (byte) 2)));
    }

    public final void f(z72 z72Var, bq3 bq3Var, long j, p53 p53Var) {
        this.o = z72Var;
        this.p = bq3Var;
        this.q = j;
        gj5 gj5Var = bq3Var.a;
        ViewGroup.LayoutParams layoutParams = this.r.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        int i = 1;
        boolean z = (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
        int iOrdinal = gj5Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                z = true;
            } else {
                if (iOrdinal != 2) {
                    bv1.p();
                    return;
                }
                z = false;
            }
        }
        Window window = getWindow();
        window.getClass();
        window.setFlags(z ? 8192 : -8193, 8192);
        int iOrdinal2 = p53Var.ordinal();
        if (iOrdinal2 == 0) {
            i = 0;
        } else if (iOrdinal2 != 1) {
            bv1.p();
            return;
        }
        this.s.setLayoutDirection(i);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            this.o.a();
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
