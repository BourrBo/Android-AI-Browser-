package com.aibrowser.runtime;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hf8 {
    public static final View a(hc1 hc1Var) {
        if (!((kq3) hc1Var).k.x) {
            rl2.b("Cannot get View because the Modifier node is not currently attached.");
        }
        return (View) l63.a(t60.Q(hc1Var));
    }
}
