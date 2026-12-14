package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hh2 implements z72 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ hh2(lh2 lh2Var, int i, id0 id0Var, int i2, boolean z) {
        this.n = lh2Var;
        this.l = i;
        this.o = id0Var;
        this.m = i2;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        switch (this.k) {
            case 0:
                lh2 lh2Var = (lh2) this.n;
                int i = this.l;
                id0 id0Var = (id0) this.o;
                int i2 = this.m;
                try {
                    lh2Var.u.getClass();
                    id0Var.g0(i2);
                    lh2Var.H.w(i, ju1.CANCEL);
                    synchronized (lh2Var) {
                        lh2Var.J.remove(Integer.valueOf(i));
                    }
                } catch (IOException unused) {
                }
                return nm6.a;
            default:
                ym4 ym4Var = (ym4) this.n;
                CharSequence charSequence = (CharSequence) this.o;
                int i3 = this.l;
                return "Expected " + ym4Var.a + " but got " + charSequence.subSequence(i3, this.m + i3 + 1).toString();
        }
    }

    public /* synthetic */ hh2(ym4 ym4Var, CharSequence charSequence, int i, int i2) {
        this.n = ym4Var;
        this.o = charSequence;
        this.l = i;
        this.m = i2;
    }
}
