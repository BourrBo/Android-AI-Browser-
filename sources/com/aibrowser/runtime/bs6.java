package com.aibrowser.runtime;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bs6 extends dk {
    public final View L;
    public final xx3 M;
    public tb5 N;
    public k82 O;
    public k82 P;
    public k82 Q;

    public bs6(Context context, k82 k82Var, x92 x92Var, ub5 ub5Var, int i, q84 q84Var) {
        View view = (View) k82Var.A(context);
        xx3 xx3Var = new xx3();
        super(context, x92Var, i, xx3Var, view, q84Var);
        this.L = view;
        this.M = xx3Var;
        setClipChildren(false);
        String strValueOf = String.valueOf(i);
        Object objE = ub5Var != null ? ub5Var.e(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objE instanceof SparseArray ? (SparseArray) objE : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (ub5Var != null) {
            setSavableRegistryEntry(ub5Var.b(new zj(this, (byte) 2), strValueOf));
        }
        w1 w1Var = fn2.c;
        this.O = w1Var;
        this.P = w1Var;
        this.Q = w1Var;
    }

    public static final void p(bs6 bs6Var) {
        bs6Var.Q.A(bs6Var.L);
        bs6Var.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(tb5 tb5Var) {
        tb5 tb5Var2 = this.N;
        if (tb5Var2 != null) {
            ((kr) tb5Var2).M();
        }
        this.N = tb5Var;
    }

    public final xx3 getDispatcher() {
        return this.M;
    }

    public final k82 getReleaseBlock() {
        return this.Q;
    }

    public final k82 getResetBlock() {
        return this.P;
    }

    public /* bridge */ /* synthetic */ k0 getSubCompositionView() {
        return null;
    }

    public final k82 getUpdateBlock() {
        return this.O;
    }

    public final void setReleaseBlock(k82 k82Var) {
        this.Q = k82Var;
        setRelease(new zj(this, (byte) 3));
    }

    public final void setResetBlock(k82 k82Var) {
        this.P = k82Var;
        setReset(new zj(this, (byte) 4));
    }

    public final void setUpdateBlock(k82 k82Var) {
        this.O = k82Var;
        setUpdate(new zj(this, (byte) 5));
    }

    public View getViewRoot() {
        return this;
    }
}
