package com.aibrowser.runtime;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jk8 extends mp3 implements ac6 {
    public final bc6 p;

    public jk8(cc6 cc6Var, Executor executor, ws8 ws8Var, bc6 bc6Var) {
        super(cc6Var, executor);
        this.p = bc6Var;
        lc lcVar = new lc();
        lcVar.m = bc6Var.a() ? en8.TYPE_THICK : en8.TYPE_THIN;
        os5 os5Var = new os5();
        ln3 ln3Var = new ln3((byte) 29, false);
        ln3Var.l = yq8.LATIN;
        os5Var.c = new zq8(ln3Var);
        lcVar.n = new wq8(os5Var);
        ak7.a(1, new pm0(ws8Var, new xk(lcVar, 1), in8.ON_DEVICE_TEXT_CREATE, ws8Var.c(), (byte) 2));
    }

    @Override // com.aibrowser.runtime.v64
    public final tx1[] a() {
        return this.p.a() ? w64.a : new tx1[]{w64.c};
    }
}
