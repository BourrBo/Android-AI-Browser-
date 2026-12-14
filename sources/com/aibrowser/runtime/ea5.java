package com.aibrowser.runtime;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ea5 extends pj6 {
    public final d14 o0;
    public int p0 = -1;
    public String q0 = "";
    public final lr0 r0 = rl3.M;

    public ea5(Bundle bundle, LinkedHashMap linkedHashMap) {
        this.o0 = new d14((byte) 16, bundle, linkedHashMap, false);
    }

    @Override // com.aibrowser.runtime.pj6
    public final Object X() {
        return x0();
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final t91 f(nn5 nn5Var) {
        nn5Var.getClass();
        if (fo2.y(nn5Var)) {
            this.q0 = nn5Var.f(0);
            this.p0 = 0;
        }
        return this;
    }

    @Override // com.aibrowser.runtime.kx0
    public final lr0 i() {
        return this.r0;
    }

    @Override // com.aibrowser.runtime.kx0
    public final int l(nn5 nn5Var) {
        String strF;
        nn5Var.getClass();
        int i = this.p0;
        do {
            i++;
            if (i >= nn5Var.e()) {
                return -1;
            }
            strF = nn5Var.f(i);
            strF.getClass();
        } while (!((Bundle) this.o0.l).containsKey(strF));
        this.p0 = i;
        this.q0 = strF;
        return i;
    }

    @Override // com.aibrowser.runtime.t91
    public final Object n(zz2 zz2Var) {
        zz2Var.getClass();
        return x0();
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final boolean q() {
        String str = this.q0;
        str.getClass();
        d14 d14Var = this.o0;
        dx3 dx3Var = (dx3) ((LinkedHashMap) d14Var.m).get(str);
        return (dx3Var != null ? dx3Var.a(str, (Bundle) d14Var.l) : null) != null;
    }

    public final Object x0() {
        String str = this.q0;
        str.getClass();
        d14 d14Var = this.o0;
        dx3 dx3Var = (dx3) ((LinkedHashMap) d14Var.m).get(str);
        Object objA = dx3Var != null ? dx3Var.a(str, (Bundle) d14Var.l) : null;
        if (objA != null) {
            return objA;
        }
        zu3.e(ps4.k("Unexpected null value for non-nullable argument ", this.q0));
        return null;
    }
}
