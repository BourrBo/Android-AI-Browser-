package com.aibrowser.runtime;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class x92 extends ox0 {
    public final long a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final eu3 e;
    public final hi4 f;
    public final /* synthetic */ z92 g;

    public x92(z92 z92Var, long j, boolean z, boolean z2, d45 d45Var) {
        this.g = z92Var;
        this.a = j;
        this.b = z;
        this.c = z2;
        eu3 eu3Var = hd5.a;
        this.e = new eu3();
        this.f = new hi4(zl4.n, es3.q);
    }

    @Override // com.aibrowser.runtime.ox0
    public final void a(tx0 tx0Var, o82 o82Var) {
        this.g.b.a(tx0Var, o82Var);
    }

    @Override // com.aibrowser.runtime.ox0
    public final eu3 b(tx0 tx0Var, gr5 gr5Var, o82 o82Var) {
        return this.g.b.b(tx0Var, gr5Var, o82Var);
    }

    @Override // com.aibrowser.runtime.ox0
    public final void c() {
        this.g.A--;
    }

    @Override // com.aibrowser.runtime.ox0
    public final boolean d() {
        return this.g.b.d();
    }

    @Override // com.aibrowser.runtime.ox0
    public final boolean e() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.ox0
    public final boolean f() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.ox0
    public final long g() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.ox0
    public final nx0 h() {
        return this.g.h;
    }

    @Override // com.aibrowser.runtime.ox0
    public final zl4 i() {
        return (zl4) this.f.getValue();
    }

    @Override // com.aibrowser.runtime.ox0
    public final u21 j() {
        return this.g.b.j();
    }

    @Override // com.aibrowser.runtime.ox0
    public final boolean k() {
        return this.g.b.k();
    }

    @Override // com.aibrowser.runtime.ox0
    public final void l(tx0 tx0Var) {
        z92 z92Var = this.g;
        ox0 ox0Var = z92Var.b;
        ox0Var.l(z92Var.h);
        ox0Var.l(tx0Var);
    }

    @Override // com.aibrowser.runtime.ox0
    public final zr3 m(as3 as3Var) {
        return this.g.b.m(as3Var);
    }

    @Override // com.aibrowser.runtime.ox0
    public final eu3 n(tx0 tx0Var, gr5 gr5Var, eu3 eu3Var) {
        return this.g.b.n(tx0Var, gr5Var, eu3Var);
    }

    @Override // com.aibrowser.runtime.ox0
    public final void o(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // com.aibrowser.runtime.ox0
    public final void p(z92 z92Var) {
        this.e.a(z92Var);
    }

    @Override // com.aibrowser.runtime.ox0
    public final void q(s05 s05Var) {
        this.g.b.q(s05Var);
    }

    @Override // com.aibrowser.runtime.ox0
    public final void r(tx0 tx0Var) {
        this.g.b.r(tx0Var);
    }

    @Override // com.aibrowser.runtime.ox0
    public final kl0 s(ai aiVar) {
        return this.g.b.s(aiVar);
    }

    @Override // com.aibrowser.runtime.ox0
    public final void t() {
        this.g.A++;
    }

    @Override // com.aibrowser.runtime.ox0
    public final void u(z92 z92Var) {
        HashSet<Set> hashSet = this.d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                z92Var.getClass();
                set.remove(z92Var.v());
            }
        }
        if (z92Var != null) {
            this.e.l(z92Var);
        }
    }

    @Override // com.aibrowser.runtime.ox0
    public final void v(tx0 tx0Var) {
        this.g.b.v(tx0Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[LOOP:0: B:9:0x0017->B:22:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[EDGE_INSN: B:26:0x0066->B:23:0x0066 BREAK  A[LOOP:0: B:9:0x0017->B:22:0x0063], SYNTHETIC] */
    public final void w() {
        eu3 eu3Var = this.e;
        if (eu3Var.h()) {
            HashSet hashSet = this.d;
            if (hashSet != null) {
                Object[] objArr = eu3Var.b;
                long[] jArr = eu3Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    z92 z92Var = (z92) objArr[(i << 3) + i3];
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        ((Set) it.next()).remove(z92Var.v());
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            eu3Var.b();
        }
    }
}
