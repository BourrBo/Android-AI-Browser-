package com.aibrowser.runtime;

import androidx.appcompat.widget.ActionBarContextView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements us6 {
    public boolean a = false;
    public byte b;
    public final /* synthetic */ ActionBarContextView c;

    public i(ActionBarContextView actionBarContextView) {
        this.c = actionBarContextView;
    }

    @Override // com.aibrowser.runtime.us6
    public final void a() {
        this.a = true;
    }

    @Override // com.aibrowser.runtime.us6
    public final void b() {
        super/*android.view.View*/.setVisibility(0);
        this.a = false;
    }

    @Override // com.aibrowser.runtime.us6
    public final void c() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = this.c;
        actionBarContextView.p = null;
        super/*android.view.View*/.setVisibility(this.b);
    }
}
