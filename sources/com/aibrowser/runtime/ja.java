package com.aibrowser.runtime;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ja implements AdapterView.OnItemClickListener {
    public final /* synthetic */ na k;
    public final /* synthetic */ ka l;

    public ja(ka kaVar, na naVar) {
        this.l = kaVar;
        this.k = naVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ka kaVar = this.l;
        DialogInterface.OnClickListener onClickListener = kaVar.j;
        na naVar = this.k;
        onClickListener.onClick(naVar.b, i);
        if (kaVar.l) {
            return;
        }
        naVar.b.dismiss();
    }
}
