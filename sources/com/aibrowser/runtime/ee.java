package com.aibrowser.runtime;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ee {
    public static final ee a = new ee();

    public final void a(View view) {
        view.clearViewTranslationCallback();
    }

    public final void b(View view) {
        be beVar = be.a;
        be beVar2 = be.a;
        view.setViewTranslationCallback(beVar);
    }
}
