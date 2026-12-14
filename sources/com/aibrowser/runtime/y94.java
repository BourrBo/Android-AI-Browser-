package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y94 extends u94 {
    @Override // com.aibrowser.runtime.pd4
    public final void e() {
        wv wvVar = new wv(this);
        List listG = g();
        if (listG.isEmpty()) {
            wvVar.d("");
        } else {
            wvVar.d((String) listG.get(0));
        }
    }
}
