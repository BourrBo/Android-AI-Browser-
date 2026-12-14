package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bu5 implements qx0, Iterable, az2 {
    public int l;
    public int n;
    public int o;
    public boolean q;
    public int r;
    public HashMap t;
    public et3 u;
    public int[] k = new int[0];
    public Object[] m = new Object[0];
    public final Object p = new Object();
    public ArrayList s = new ArrayList();

    public final int a(t92 t92Var) {
        if (this.q) {
            ix0.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!t92Var.a()) {
            ur4.a("Anchor refers to a group that was removed");
        }
        return t92Var.a;
    }

    public final void b() {
        this.t = new HashMap();
    }

    public final au5 c() {
        if (this.q) {
            lw.r("Cannot read while a writer is pending");
            return null;
        }
        this.o++;
        return new au5(this);
    }

    public final eu5 e() {
        if (this.q) {
            ix0.a("Cannot start a writer when another writer is pending");
        }
        if (this.o > 0) {
            ix0.a("Cannot start a writer when a reader is pending");
        }
        this.q = true;
        this.r++;
        return new eu5(this);
    }

    public final boolean f(t92 t92Var) {
        int iC;
        return t92Var.a() && (iC = du5.c(this.s, t92Var.a, this.l)) >= 0 && qp2.o(this.s.get(iC), t92Var);
    }

    public final ba2 g(int i) {
        int i2;
        ArrayList arrayList;
        int iC;
        HashMap map = this.t;
        if (map != null) {
            if (this.q) {
                ix0.a("use active SlotWriter to crate an anchor for location instead");
            }
            t92 t92Var = (i < 0 || i >= (i2 = this.l) || (iC = du5.c((arrayList = this.s), i, i2)) < 0) ? null : (t92) arrayList.get(iC);
            if (t92Var != null) {
                return (ba2) map.get(t92Var);
            }
        }
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new gd2(this, 0, this.l);
    }
}
