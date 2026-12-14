package com.aibrowser.runtime;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r2 extends ClickableSpan {
    public final int k;
    public final l3 l;
    public final int m;

    public r2(int i, l3 l3Var, int i2) {
        this.k = i;
        this.l = l3Var;
        this.m = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.k);
        this.l.a.performAction(this.m, bundle);
    }
}
