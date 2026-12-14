package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ia3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ ka3 c;

    public ia3(ka3 ka3Var, int i) {
        this.c = ka3Var;
        this.a = i;
    }

    public final int a() {
        return this.a;
    }

    public final void b(int i) {
        ka3 ka3Var = this.c;
        i53 i53Var = ka3Var.c;
        if (i53Var == null) {
            return;
        }
        this.b.add(new ss4(i53Var, i, ka3Var.b, null));
    }
}
