package com.aibrowser.runtime;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oq implements AdapterView.OnItemClickListener {
    public final /* synthetic */ qq k;

    public oq(qq qqVar) {
        this.k = qqVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        qq qqVar = this.k;
        tq tqVar = qqVar.N;
        tqVar.setSelection(i);
        if (tqVar.getOnItemClickListener() != null) {
            tqVar.performItemClick(view, i, qqVar.K.getItemId(i));
        }
        qqVar.dismiss();
    }
}
