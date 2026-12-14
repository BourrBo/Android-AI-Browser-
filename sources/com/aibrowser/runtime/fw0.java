package com.aibrowser.runtime;

import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fw0 extends ClickableSpan {
    public final ve3 k;

    public fw0(ve3 ve3Var) {
        this.k = ve3Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.k.getClass();
    }
}
