package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pz2 extends yy2 {
    public static final /* synthetic */ int n = 0;
    public final Class l;
    public final b73 m = hw2.t(fc3.k, new lz2(this, (byte) 0));

    public pz2(Class cls) {
        this.l = cls;
    }

    @Override // com.aibrowser.runtime.yy2
    public final Collection W() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.yy2
    public final Collection X() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.yy2
    public final Collection Y(cv3 cv3Var) {
        a35 a35Var = ((oz2) this.m.getValue()).e;
        yz2 yz2Var = oz2.g[1];
        Object objA = a35Var.a();
        objA.getClass();
        return ((um3) objA).g(cv3Var, ez3.l);
    }

    @Override // com.aibrowser.runtime.yy2
    public final su4 Z(int i) {
        a35 a35Var = ((oz2) this.m.getValue()).e;
        yz2 yz2Var = oz2.g[1];
        Object objA = a35Var.a();
        objA.getClass();
        um3 um3Var = (um3) objA;
        sg1 sg1Var = um3Var instanceof sg1 ? (sg1) um3Var : null;
        if (sg1Var != null) {
            xf1 xf1Var = sg1Var.b;
            dw4 dw4Var = sg1Var.h;
            pa2 pa2Var = tx2.l;
            pa2Var.getClass();
            gw4 gw4Var = (gw4) fm7.b(dw4Var, pa2Var, i);
            if (gw4Var != null) {
                ah3 ah3Var = new ah3(this);
                ev3 ev3Var = xf1Var.b;
                xw4 xw4Var = dw4Var.q;
                xw4Var.getClass();
                return (su4) uo6.g(this.l, ah3Var, gw4Var, ev3Var, new ri1(xw4Var), xf1Var.f, n.w);
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.pp0
    public final Class a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.yy2
    public final l23 a0(int i) {
        k23 k23Var = (k23) is0.b1((List) ((oz2) this.m.getValue()).c.getValue());
        if (k23Var == null) {
            return null;
        }
        h23 h23Var = zw2.b;
        h23Var.getClass();
        return (l23) is0.G0(i, ((zw2) xh8.a(k23Var.d, h23Var)).a);
    }

    @Override // com.aibrowser.runtime.yy2
    public final Class b0() {
        Class cls = (Class) ((oz2) this.m.getValue()).f.getValue();
        return cls == null ? this.l : cls;
    }

    @Override // com.aibrowser.runtime.yy2
    public final Collection c0(cv3 cv3Var) {
        a35 a35Var = ((oz2) this.m.getValue()).e;
        yz2 yz2Var = oz2.g[1];
        Object objA = a35Var.a();
        objA.getClass();
        return ((um3) objA).e(cv3Var, ez3.l);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pz2) {
            return this.l.equals(((pz2) obj).l);
        }
        return false;
    }

    public final ArrayList f0() {
        List list = (List) ((oz2) this.m.getValue()).c.getValue();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ns0.s0(arrayList, ((k23) it.next()).a);
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.l.hashCode();
    }

    public final String toString() {
        return "file class " + p15.a(this.l).a();
    }
}
