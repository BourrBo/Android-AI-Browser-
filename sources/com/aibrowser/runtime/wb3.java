package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wb3 implements ub5, rb5 {
    public final vb5 k;
    public final rb5 l;
    public final eu3 m;

    public wb3(ub5 ub5Var, Map map, rb5 rb5Var) {
        b6 b6Var = new b6(ub5Var, (byte) 15);
        zn1 zn1Var = wb5.a;
        this.k = new vb5(map, b6Var);
        this.l = rb5Var;
        eu3 eu3Var = hd5.a;
        this.m = new eu3();
    }

    @Override // com.aibrowser.runtime.rb5
    public final void a(Object obj) {
        this.l.a(obj);
    }

    @Override // com.aibrowser.runtime.ub5
    public final tb5 b(z72 z72Var, String str) {
        return this.k.b(z72Var, str);
    }

    @Override // com.aibrowser.runtime.ub5
    public final boolean c(Object obj) {
        return this.k.c(obj);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[LOOP:0: B:5:0x000d->B:15:0x0044, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0047 A[EDGE_INSN: B:19:0x0047->B:16:0x0047 BREAK  A[LOOP:0: B:5:0x000d->B:15:0x0044], SYNTHETIC] */
    @Override // com.aibrowser.runtime.ub5
    public final Map d() {
        eu3 eu3Var = this.m;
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
                            this.l.a(objArr[(i << 3) + i3]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return this.k.d();
    }

    @Override // com.aibrowser.runtime.ub5
    public final Object e(String str) {
        return this.k.e(str);
    }

    @Override // com.aibrowser.runtime.rb5
    public final void f(Object obj, mv0 mv0Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(-858296452);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(mv0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(this) ? 256 : 128;
        }
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            this.l.f(obj, mv0Var, z92Var, i2 & 126);
            boolean zH = z92Var.h(this) | z92Var.h(obj);
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                objK = new i50(this, obj, (byte) 5);
                z92Var.g0(objK);
            }
            rl3.f(obj, (k82) objK, z92Var);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new l70(this, obj, mv0Var, i, (byte) 3);
        }
    }
}
