package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aibrowser/runtime/up5;", "Lcom/aibrowser/runtime/gs6;", "settings"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class up5 extends gs6 {
    public final hs1 b;
    public final tc c;
    public final d14 d;
    public final di e;
    public final sr5 f;
    public final rr1 g;
    public final o h;
    public final mz4 i;
    public final mz4 j;
    public final xy5 k;
    public final mz4 l;
    public final xy5 m;
    public final mz4 n;

    /* JADX WARN: Multi-variable type inference failed */
    public up5(hs1 hs1Var, tc tcVar, d14 d14Var, di diVar, sr5 sr5Var, rr1 rr1Var, o oVar) {
        hs1Var.getClass();
        tcVar.getClass();
        diVar.getClass();
        sr5Var.getClass();
        rr1Var.getClass();
        this.b = hs1Var;
        this.c = tcVar;
        this.d = d14Var;
        this.e = diVar;
        this.f = sr5Var;
        this.g = rr1Var;
        this.h = oVar;
        this.i = (mz4) oVar.n;
        this.j = (mz4) oVar.o;
        xy5 xy5VarM = rl3.m(new no5(null, 3));
        this.k = xy5VarM;
        this.l = qp2.q(xy5VarM);
        xy5 xy5VarM2 = rl3.m(new lp5(null, false, false, null));
        this.m = xy5VarM2;
        byte b = 7;
        this.n = qp2.i0(new ba1((Object) new e12[]{hs1Var.e, xy5VarM2, sr5Var.f}, (Object) new sp5(4, null), (byte) 15), b91.D(this), new qy5(5000L, Long.MAX_VALUE), new mp5(new kj5(b), null, new rt4(false, 0 == true ? 1 : 0, null, 31), false, false, null));
        qp2.U(b91.D(this), null, null, new gn0(b, 0 == true ? 1 : 0, this), 3);
    }

    public final void e() {
        xy5 xy5Var = this.k;
        if (((no5) xy5Var.getValue()).a()) {
            return;
        }
        no5 no5Var = new no5(null, 3);
        xy5Var.getClass();
        xy5Var.j(null, no5Var);
    }

    public final void f(o82 o82Var) {
        qp2.U(b91.D(this), null, g31.n, new r12(o82Var, this, null, (byte) 20), 1);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00a0 A[LOOP:0: B:52:0x009e->B:53:0x00a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.aibrowser.runtime.k82] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final Enum g(char[][] cArr, k82 k82Var, h11 h11Var) throws Throwable {
        rp5 rp5Var;
        boolean z;
        nr nrVar;
        int length;
        if (h11Var instanceof rp5) {
            rp5Var = (rp5) h11Var;
            int i = rp5Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                rp5Var.o = i - Integer.MIN_VALUE;
            } else {
                rp5Var = new rp5(this, h11Var);
            }
        } else {
            rp5Var = new rp5(this, h11Var);
        }
        Object objA = rp5Var.m;
        int i2 = rp5Var.o;
        xy5 xy5Var = this.k;
        int i3 = 0;
        ?? r4 = 1;
        r4 = 1;
        try {
            try {
                if (i2 == 0) {
                    et2.M(objA);
                    try {
                        if (((no5) xy5Var.getValue()).a()) {
                            nr nrVar2 = nr.r;
                            int length2 = cArr.length;
                            while (i3 < length2) {
                                ix.G0(cArr[i3]);
                                i3++;
                            }
                            return nrVar2;
                        }
                        no5 no5Var = new no5(null, 2);
                        try {
                            xy5Var.getClass();
                            xy5Var.j(null, no5Var);
                            try {
                                rp5Var.k = cArr;
                                rp5Var.l = true;
                                rp5Var.o = 1;
                                objA = k82Var.A(rp5Var);
                                e31 e31Var = e31.k;
                                if (objA == e31Var) {
                                    return e31Var;
                                }
                                z = true;
                                nrVar = (nr) objA;
                                k82Var = z;
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Exception unused) {
                                z = true;
                                nrVar = nr.t;
                                k82Var = z;
                                no5 no5Var2 = new no5(nrVar, 1);
                                xy5Var.getClass();
                                xy5Var.j(null, no5Var2);
                                length = cArr.length;
                                while (i3 < length) {
                                    ix.G0(cArr[i3]);
                                    i3++;
                                }
                                if (k82Var != 0) {
                                    no5 no5Var3 = new no5(null, 3);
                                    xy5Var.getClass();
                                    xy5Var.j(null, no5Var3);
                                }
                                return nrVar;
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r4 = 0;
                    }
                    int length3 = cArr.length;
                    while (i3 < length3) {
                        ix.G0(cArr[i3]);
                        i3++;
                    }
                    if (r4 != 0 && ((no5) xy5Var.getValue()).a()) {
                        no5 no5Var4 = new no5(null, 3);
                        xy5Var.getClass();
                        xy5Var.j(null, no5Var4);
                    }
                    throw th;
                }
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                boolean z2 = rp5Var.l;
                char[][] cArr2 = rp5Var.k;
                try {
                    et2.M(objA);
                    z = z2;
                    cArr = cArr2;
                    try {
                        nrVar = (nr) objA;
                        k82Var = z;
                    } catch (CancellationException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                        nrVar = nr.t;
                        k82Var = z;
                    }
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception unused3) {
                    z = z2;
                    cArr = cArr2;
                    nrVar = nr.t;
                    k82Var = z;
                    no5 no5Var5 = new no5(nrVar, 1);
                    xy5Var.getClass();
                    xy5Var.j(null, no5Var5);
                    length = cArr.length;
                    while (i3 < length) {
                        ix.G0(cArr[i3]);
                        i3++;
                    }
                    if (k82Var != 0) {
                        no5 no5Var6 = new no5(null, 3);
                        xy5Var.getClass();
                        xy5Var.j(null, no5Var6);
                    }
                    return nrVar;
                } catch (Throwable th3) {
                    th = th3;
                    r4 = z2;
                    cArr = cArr2;
                }
                no5 no5Var7 = new no5(nrVar, 1);
                xy5Var.getClass();
                xy5Var.j(null, no5Var7);
                length = cArr.length;
                while (i3 < length) {
                    ix.G0(cArr[i3]);
                    i3++;
                }
                if (k82Var != 0 && ((no5) xy5Var.getValue()).a()) {
                    no5 no5Var8 = new no5(null, 3);
                    xy5Var.getClass();
                    xy5Var.j(null, no5Var8);
                }
                return nrVar;
            } catch (Throwable th4) {
                th = th4;
                r4 = k82Var;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final void h(po5 po5Var, String str, o82 o82Var) {
        xy5 xy5Var = this.m;
        if (((lp5) xy5Var.getValue()).c) {
            return;
        }
        lp5 lp5VarA = lp5.a((lp5) xy5Var.getValue(), null, false, true, null, 3);
        xy5Var.getClass();
        xy5Var.j(null, lp5VarA);
        qp2.U(b91.D(this), null, null, new a7(str, o82Var, this, po5Var, null), 3);
    }
}
