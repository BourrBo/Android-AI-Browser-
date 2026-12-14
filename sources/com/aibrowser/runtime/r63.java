package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r63 implements bm3 {
    public final /* synthetic */ bm3 a;
    public final /* synthetic */ x63 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ bm3 d;

    public r63(bm3 bm3Var, x63 x63Var, int i, bm3 bm3Var2) {
        this.b = x63Var;
        this.c = i;
        this.d = bm3Var2;
        this.a = bm3Var;
    }

    @Override // com.aibrowser.runtime.bm3
    public final int a() {
        return this.a.a();
    }

    @Override // com.aibrowser.runtime.bm3
    public final int b() {
        return this.a.b();
    }

    @Override // com.aibrowser.runtime.bm3
    public final Map c() {
        return this.a.c();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0081 A[LOOP:0: B:5:0x0019->B:27:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[EDGE_INSN: B:31:0x0084->B:28:0x0084 BREAK  A[LOOP:0: B:5:0x0019->B:27:0x0081], SYNTHETIC] */
    @Override // com.aibrowser.runtime.bm3
    public final void d() {
        int i = this.c;
        x63 x63Var = this.b;
        x63Var.o = i;
        this.d.d();
        nu3 nu3Var = x63Var.w;
        du3 du3Var = x63Var.v;
        long[] jArr = du3Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            Object obj = du3Var.b[i6];
                            d16 d16Var = (d16) du3Var.c[i6];
                            int i7 = nu3Var.i(obj);
                            if (i7 < 0 || i7 >= x63Var.o) {
                                if (i7 >= 0) {
                                    Object obj2 = y75.O;
                                    Object[] objArr = nu3Var.k;
                                    Object obj3 = objArr[i7];
                                    objArr[i7] = obj2;
                                }
                                if (x63Var.t.b(obj)) {
                                    d16Var.a();
                                }
                                du3Var.m(i6);
                            } else {
                                i3 = i3;
                            }
                        } else {
                            i3 = i3;
                        }
                        j >>= i3;
                        i5++;
                        i3 = i3;
                    }
                    if (i4 != i3) {
                        break;
                    } else if (i2 != length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        x63Var.f(x63Var.n);
    }

    @Override // com.aibrowser.runtime.bm3
    public final k82 e() {
        return this.a.e();
    }

    @Override // com.aibrowser.runtime.bm3
    public final o82 f() {
        return this.a.f();
    }

    @Override // com.aibrowser.runtime.bm3
    public final k82 g() {
        return this.a.g();
    }
}
