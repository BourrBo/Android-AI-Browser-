package com.aibrowser.runtime;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class dg1 implements z72 {
    public final /* synthetic */ byte k;
    public final fg1 l;

    public /* synthetic */ dg1(fg1 fg1Var, byte b) {
        this.k = b;
        this.l = fg1Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        fg1 fg1Var = this.l;
        switch (b) {
            case 0:
                hf1 hf1Var = hf1.m;
                um3.a.getClass();
                return fg1Var.i(hf1Var, hb3.m);
            default:
                x43 x43Var = fg1Var.g;
                hg1 hg1Var = fg1Var.j;
                x43Var.getClass();
                hg1Var.getClass();
                Collection collectionD = ((g2) hg1Var.m()).d();
                collectionD.getClass();
                return collectionD;
        }
    }
}
