package com.aibrowser.runtime;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vf3 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ ag3 k;

    public vf3(ag3 ag3Var) {
        this.k = ag3Var;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        nn1 nn1Var;
        if (i == -1 || (nn1Var = this.k.m) == null) {
            return;
        }
        nn1Var.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
