package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class vw3 extends x26 implements o82 {
    public final /* synthetic */ pg6 k;
    public final /* synthetic */ lw3 l;
    public final /* synthetic */ pv3 m;
    public final /* synthetic */ ot3 n;
    public final /* synthetic */ uy5 o;
    public final /* synthetic */ kw0 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw3(pg6 pg6Var, lw3 lw3Var, pv3 pv3Var, ot3 ot3Var, uy5 uy5Var, kw0 kw0Var, g11 g11Var) {
        super(2, g11Var);
        this.k = pg6Var;
        this.l = lw3Var;
        this.m = pv3Var;
        this.n = ot3Var;
        this.o = uy5Var;
        this.p = kw0Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new vw3(this.k, this.l, this.m, this.n, this.o, this.p, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        vw3 vw3Var = (vw3) create((d31) obj, (g11) obj2);
        nm6 nm6Var = nm6.a;
        vw3Var.invokeSuspend(nm6Var);
        return nm6Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x00d7 A[LOOP:1: B:15:0x005f->B:27:0x00d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x00da A[EDGE_INSN: B:32:0x00da->B:28:0x00da BREAK  A[LOOP:1: B:15:0x005f->B:27:0x00d7], SYNTHETIC] */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        et2.M(obj);
        pg6 pg6Var = this.k;
        Object objG = pg6Var.a.g();
        hi4 hi4Var = pg6Var.d;
        if (qp2.o(objG, hi4Var.getValue()) && (((pv3) this.l.b.f.h()) == null || qp2.o(hi4Var.getValue(), this.m))) {
            Iterator it = ((List) this.o.getValue()).iterator();
            while (it.hasNext()) {
                this.p.b().c((pv3) it.next());
            }
            ot3 ot3Var = this.n;
            long[] jArr = ot3Var.a;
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
                            if ((j & 255) < 128) {
                                int i4 = (i << 3) + i3;
                                Object obj2 = ot3Var.b[i4];
                                float f = ot3Var.c[i4];
                                if (!qp2.o((String) obj2, ((pv3) hi4Var.getValue()).p)) {
                                    ot3Var.e--;
                                    long[] jArr2 = ot3Var.a;
                                    int i5 = ot3Var.d;
                                    int i6 = i4 >> 3;
                                    int i7 = (i4 & 7) << 3;
                                    long j2 = (jArr2[i6] & (~(255 << i7))) | (254 << i7);
                                    jArr2[i6] = j2;
                                    jArr2[(((i4 - 7) & i5) + (i5 & 7)) >> 3] = j2;
                                    ot3Var.b[i4] = null;
                                }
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
        }
        return nm6.a;
    }
}
