package com.aibrowser.runtime;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xf3 extends DataSetObserver {
    public final /* synthetic */ ag3 a;

    public xf3(ag3 ag3Var) {
        this.a = ag3Var;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        ag3 ag3Var = this.a;
        if (ag3Var.I.isShowing()) {
            ag3Var.h();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.a.dismiss();
    }
}
