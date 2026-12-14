package com.aibrowser.runtime;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class fh1 extends l62 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler i0;
    public boolean r0;
    public Dialog t0;
    public boolean u0;
    public boolean v0;
    public boolean w0;
    public final mc j0 = new mc((Object) this, (byte) 3);
    public final ch1 k0 = new ch1(this);
    public final dh1 l0 = new dh1(this);
    public int m0 = 0;
    public int n0 = 0;
    public boolean o0 = true;
    public boolean p0 = true;
    public int q0 = -1;
    public final u95 s0 = new u95((Object) this, (byte) 20);
    public boolean x0 = false;

    @Override // com.aibrowser.runtime.l62
    public final void E() {
        this.O = true;
    }

    @Override // com.aibrowser.runtime.l62
    public final void G(Context context) {
        super.G(context);
        it3 it3Var = this.a0;
        it3Var.getClass();
        it3.a("observeForever");
        u95 u95Var = this.s0;
        fg3 fg3Var = new fg3(it3Var, u95Var);
        hg3 hg3Var = (hg3) it3Var.b.b(u95Var, fg3Var);
        if (hg3Var instanceof gg3) {
            lw.n("Cannot add the same observer with different lifecycles");
            return;
        }
        if (hg3Var == null) {
            fg3Var.a(true);
        }
        if (this.w0) {
            return;
        }
        this.v0 = false;
    }

    @Override // com.aibrowser.runtime.l62
    public void H(Bundle bundle) {
        super.H(bundle);
        this.i0 = new Handler();
        this.p0 = this.I == 0;
        if (bundle != null) {
            this.m0 = bundle.getInt("android:style", 0);
            this.n0 = bundle.getInt("android:theme", 0);
            this.o0 = bundle.getBoolean("android:cancelable", true);
            this.p0 = bundle.getBoolean("android:showsDialog", this.p0);
            this.q0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // com.aibrowser.runtime.l62
    public final void I() {
        this.O = true;
        Dialog dialog = this.t0;
        if (dialog != null) {
            this.u0 = true;
            dialog.setOnDismissListener(null);
            this.t0.dismiss();
            if (!this.v0) {
                onDismiss(this.t0);
            }
            this.t0 = null;
            this.x0 = false;
        }
    }

    @Override // com.aibrowser.runtime.l62
    public final void J() {
        this.O = true;
        if (!this.w0 && !this.v0) {
            this.v0 = true;
        }
        it3 it3Var = this.a0;
        it3Var.getClass();
        it3.a("removeObserver");
        hg3 hg3Var = (hg3) it3Var.b.c(this.s0);
        if (hg3Var == null) {
            return;
        }
        hg3Var.c();
        hg3Var.a(false);
    }

    @Override // com.aibrowser.runtime.l62
    public final LayoutInflater K(Bundle bundle) {
        LayoutInflater layoutInflaterK = super.K(bundle);
        boolean z = this.p0;
        if (z && !this.r0) {
            if (z && !this.x0) {
                try {
                    this.r0 = true;
                    Dialog dialogE0 = e0();
                    this.t0 = dialogE0;
                    if (this.p0) {
                        int i = this.m0;
                        if (i == 1 || i == 2) {
                            dialogE0.requestWindowFeature(1);
                        } else if (i == 3) {
                            Window window = dialogE0.getWindow();
                            if (window != null) {
                                window.addFlags(24);
                            }
                            dialogE0.requestWindowFeature(1);
                        }
                        Context contextL = l();
                        if (contextL instanceof Activity) {
                            this.t0.setOwnerActivity((Activity) contextL);
                        }
                        this.t0.setCancelable(this.o0);
                        this.t0.setOnCancelListener(this.k0);
                        this.t0.setOnDismissListener(this.l0);
                        this.x0 = true;
                    } else {
                        this.t0 = null;
                    }
                    this.r0 = false;
                } catch (Throwable th) {
                    this.r0 = false;
                    throw th;
                }
            }
            if (a72.J(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.t0;
            if (dialog != null) {
                return layoutInflaterK.cloneInContext(dialog.getContext());
            }
        } else if (a72.J(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.p0) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return layoutInflaterK;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return layoutInflaterK;
    }

    @Override // com.aibrowser.runtime.l62
    public final void O(Bundle bundle) {
        Dialog dialog = this.t0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.m0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.n0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.o0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.p0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.q0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // com.aibrowser.runtime.l62
    public final void P() {
        this.O = true;
        Dialog dialog = this.t0;
        if (dialog != null) {
            this.u0 = false;
            dialog.show();
            View decorView = this.t0.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // com.aibrowser.runtime.l62
    public final void Q() {
        this.O = true;
        Dialog dialog = this.t0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // com.aibrowser.runtime.l62
    public final void U(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.U(layoutInflater, viewGroup, bundle);
        if (this.t0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.t0.onRestoreInstanceState(bundle2);
    }

    @Override // com.aibrowser.runtime.l62
    public final t60 b() {
        return new eh1(this, new eh1(this));
    }

    public final void d0(boolean z) {
        if (this.v0) {
            return;
        }
        this.v0 = true;
        this.w0 = false;
        Dialog dialog = this.t0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.t0.dismiss();
            if (!z) {
                if (Looper.myLooper() == this.i0.getLooper()) {
                    onDismiss(this.t0);
                } else {
                    this.i0.post(this.j0);
                }
            }
        }
        this.u0 = true;
        if (this.q0 < 0) {
            e10 e10Var = new e10(r());
            e10Var.o = true;
            e10Var.o(this);
            e10Var.g(true, true);
            return;
        }
        a72 a72VarR = r();
        int i = this.q0;
        if (i < 0) {
            lw.n(ps4.h(i, "Bad id: "));
        } else {
            a72VarR.y(new y62(a72VarR, i), true);
            this.q0 = -1;
        }
    }

    public Dialog e0() {
        if (a72.J(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new bv0(a0(), this.n0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.u0) {
            return;
        }
        if (a72.J(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        d0(true);
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
