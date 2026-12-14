package com.aibrowser.runtime;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class eh1 extends t60 {
    public final /* synthetic */ byte Y = 0;
    public final /* synthetic */ l62 Z;

    public eh1(fh1 fh1Var, eh1 eh1Var) {
        this.Z = fh1Var;
    }

    @Override // com.aibrowser.runtime.t60
    public final View J(int i) {
        byte b = this.Y;
        l62 l62Var = this.Z;
        switch (b) {
            case 0:
                Dialog dialog = ((fh1) l62Var).t0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + l62Var + " does not have a view");
        }
    }

    @Override // com.aibrowser.runtime.t60
    public final boolean K() {
        switch (this.Y) {
            case 0:
                return ((fh1) this.Z).x0;
            default:
                return false;
        }
    }

    public eh1(l62 l62Var) {
        this.Z = l62Var;
    }
}
