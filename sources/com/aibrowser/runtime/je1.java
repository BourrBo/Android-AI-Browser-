package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class je1 extends ud1 implements zy2, sz2 {
    public je1() {
        super(fy2.j);
    }

    @Override // com.aibrowser.runtime.r25
    public final yy2 D() {
        return Y().r;
    }

    @Override // com.aibrowser.runtime.r25
    public final Object H() {
        return Y().u;
    }

    public abstract qu4 X();

    public abstract xe1 Y();

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.zy2
    public final boolean i() {
        X();
        return false;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean j() {
        return X().s;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean l() {
        return X().p;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean p() {
        X();
        return false;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean t() {
        X();
        return false;
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 y() {
        return null;
    }
}
