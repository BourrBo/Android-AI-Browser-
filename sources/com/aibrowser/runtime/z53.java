package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface z53 extends hc1 {
    default int F0(gj3 gj3Var, vl3 vl3Var, int i) {
        byte b = 1;
        return new y53(this, b).a(new xp2(gj3Var, gj3Var.getLayoutDirection()), new pa1(vl3Var, tz3.k, uz3.k, b), uz0.b(0, 0, 0, i, 7)).b();
    }

    default int I0(gj3 gj3Var, vl3 vl3Var, int i) {
        return new y53(this, (byte) 0).a(new xp2(gj3Var, gj3Var.getLayoutDirection()), new pa1(vl3Var, tz3.l, uz3.l, (byte) 1), uz0.b(0, i, 0, 0, 13)).a();
    }

    default int M0(gj3 gj3Var, vl3 vl3Var, int i) {
        return e(new xp2(gj3Var, gj3Var.getLayoutDirection()), new pa1(vl3Var, tz3.l, uz3.k, (byte) 1), uz0.b(0, 0, 0, i, 7)).b();
    }

    bm3 e(cm3 cm3Var, vl3 vl3Var, long j);

    default int p(gj3 gj3Var, vl3 vl3Var, int i) {
        return new fr2((Object) this, (byte) 5).y(new xp2(gj3Var, gj3Var.getLayoutDirection()), new pa1(vl3Var, tz3.k, uz3.l, (byte) 1), uz0.b(0, i, 0, 0, 13)).a();
    }
}
