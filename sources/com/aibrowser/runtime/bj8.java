package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bj8 {
    public static final void a(iz2 iz2Var) {
        d02.q.getClass();
        wt1 wt1Var = qm3.m;
        ArrayList arrayList = new ArrayList(js0.p0(wt1Var, 10));
        x0 x0Var = new x0(wt1Var, (byte) 0);
        while (x0Var.hasNext()) {
            arrayList.add(((qm3) x0Var.next()).k);
        }
    }

    public static final o b(iz2 iz2Var) {
        b02 b02Var = d02.e;
        b02Var.getClass();
        wt1 wt1Var = eq3.q;
        ArrayList arrayList = new ArrayList(js0.p0(wt1Var, 10));
        x0 x0Var = new x0(wt1Var, (byte) 0);
        while (x0Var.hasNext()) {
            arrayList.add(((eq3) x0Var.next()).k);
        }
        return new o(iz2Var, b02Var, wt1Var, arrayList);
    }

    public static final void c(iz2 iz2Var, c02 c02Var) {
        wt1 wt1Var = j65.l;
        ArrayList arrayList = new ArrayList(js0.p0(wt1Var, 10));
        x0 x0Var = new x0(wt1Var, (byte) 0);
        while (x0Var.hasNext()) {
            arrayList.add(new zz1(c02Var, ((j65) x0Var.next()).ordinal()));
        }
    }

    public static final o d(iz2 iz2Var) {
        b02 b02Var = d02.d;
        b02Var.getClass();
        wt1 wt1Var = qt6.p;
        ArrayList arrayList = new ArrayList(js0.p0(wt1Var, 10));
        x0 x0Var = new x0(wt1Var, (byte) 0);
        while (x0Var.hasNext()) {
            arrayList.add(((qt6) x0Var.next()).k);
        }
        return new o(iz2Var, b02Var, wt1Var, arrayList);
    }
}
