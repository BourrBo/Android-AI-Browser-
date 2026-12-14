package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b40 implements c24 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ h40 l;

    public /* synthetic */ b40(h40 h40Var, byte b) {
        this.k = b;
        this.l = h40Var;
    }

    @Override // com.aibrowser.runtime.c24
    public final void O(Object obj) {
        byte b = this.k;
        CharSequence charSequenceV = null;
        h40 h40Var = this.l;
        switch (b) {
            case 0:
                l40 l40Var = (l40) obj;
                if (l40Var != null) {
                    h40Var.h0(l40Var);
                    q40 q40Var = h40Var.j0;
                    it3 it3Var = q40Var.n;
                    if (it3Var == null) {
                        it3Var = new it3();
                        q40Var.n = it3Var;
                    }
                    q40.g(it3Var, null);
                }
                break;
            case 1:
                if (((CharSequence) obj) != null) {
                    h40Var.f0();
                    q40 q40Var2 = h40Var.j0;
                    it3 it3Var2 = q40Var2.o;
                    if (it3Var2 == null) {
                        it3Var2 = new it3();
                        q40Var2.o = it3Var2;
                    }
                    q40.g(it3Var2, null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    m40 m40Var = h40Var.j0.d;
                    if (m40Var != null && (charSequenceV = (CharSequence) m40Var.d) == null) {
                        charSequenceV = "";
                    }
                    if (charSequenceV == null) {
                        charSequenceV = h40Var.v(R.string.default_error_msg);
                    }
                    h40Var.g0(13, charSequenceV);
                    h40Var.d0(2);
                    h40Var.j0.f(false);
                }
                break;
        }
    }
}
