package com.aibrowser.runtime;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c07 implements h44 {
    public final nc2 k;
    public final short l;
    public final to m;
    public final long n;
    public final long o;

    /* JADX WARN: Multi-variable type inference failed */
    public c07(nc2 nc2Var, int i, to toVar, long j, long j2) {
        this.k = nc2Var;
        this.l = i;
        this.m = toVar;
        this.n = j;
        this.o = j2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[RETURN] */
    public static yy0 b(uz6 uz6Var, com.google.android.gms.common.internal.a aVar, int i) {
        ub8 ub8Var = aVar.u;
        yy0 yy0Var = ub8Var == null ? null : ub8Var.n;
        if (yy0Var != null && yy0Var.l) {
            int[] iArr = yy0Var.n;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = yy0Var.p;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] != i) {
                            i2++;
                        }
                    }
                    if (uz6Var.n < yy0Var.o) {
                        return yy0Var;
                    }
                } else if (uz6Var.n < yy0Var.o) {
                    return yy0Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (uz6Var.n < yy0Var.o) {
                        return yy0Var;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r10
  0x0086: PHI (r10v3 int) = (r10v0 int), (r10v2 int) binds: [B:38:0x0084, B:44:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.aibrowser.runtime.h44
    public final void a(pt8 pt8Var) {
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        long j2;
        if (this.k.a()) {
            v95 v95Var = (v95) u95.T().l;
            if (v95Var == null || v95Var.l) {
                uz6 uz6Var = (uz6) this.k.j.get(this.m);
                if (uz6Var != null) {
                    fo foVar = uz6Var.d;
                    if (foVar instanceof com.google.android.gms.common.internal.a) {
                        com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) foVar;
                        int i5 = 0;
                        boolean z = this.n > 0;
                        short s = aVar.p;
                        int i6 = 100;
                        if (v95Var != null) {
                            z &= v95Var.m;
                            int i7 = v95Var.n;
                            int i8 = v95Var.o;
                            i = v95Var.k;
                            if (aVar.u != null && !aVar.d()) {
                                yy0 yy0VarB = b(uz6Var, aVar, this.l);
                                if (yy0VarB == null) {
                                    return;
                                }
                                boolean z2 = yy0VarB.m && this.n > 0;
                                i8 = yy0VarB.o;
                                z = z2;
                            }
                            i3 = i7;
                            i2 = i8;
                        } else {
                            i = 0;
                            i2 = 100;
                            i3 = 5000;
                        }
                        nc2 nc2Var = this.k;
                        int iElapsedRealtime = -1;
                        if (pt8Var.e()) {
                            i4 = 0;
                        } else if (pt8Var.d) {
                            i4 = i6;
                            i5 = -1;
                        } else {
                            Exception excB = pt8Var.b();
                            if (excB instanceof po) {
                                Status status = ((po) excB).k;
                                i6 = status.k;
                                uy0 uy0Var = status.n;
                                if (uy0Var == null) {
                                    i4 = i6;
                                    i5 = -1;
                                } else {
                                    i5 = uy0Var.l;
                                    i4 = i6;
                                }
                            } else {
                                i4 = 101;
                                i5 = -1;
                            }
                        }
                        if (z) {
                            long j3 = this.n;
                            long j4 = this.o;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = jCurrentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        d07 d07Var = new d07(new vo3(this.l, i4, i5, j, j2, null, null, s, iElapsedRealtime), i, i3, i2);
                        z07 z07Var = nc2Var.m;
                        z07Var.sendMessage(z07Var.obtainMessage(18, d07Var));
                    }
                }
            }
        }
    }
}
