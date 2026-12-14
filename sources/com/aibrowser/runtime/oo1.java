package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class oo1 extends View {
    public final /* synthetic */ no1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo1(no1 no1Var, Context context) {
        super(context);
        this.k = no1Var;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        this.k.run();
    }
}
