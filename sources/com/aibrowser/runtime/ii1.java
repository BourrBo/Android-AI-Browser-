package com.aibrowser.runtime;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ii1 extends i56 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ii1(Object obj, String str, byte b) {
        super(str, true);
        this.e = b;
        this.f = obj;
    }

    @Override // com.aibrowser.runtime.i56
    public final long c() {
        long j;
        tz4 tz4Var;
        int i = 0;
        long j2 = -1;
        switch (this.e) {
            case 0:
                li1 li1Var = (li1) this.f;
                synchronized (li1Var) {
                    if (li1Var.w && !li1Var.x) {
                        try {
                            li1Var.J();
                        } catch (IOException unused) {
                            li1Var.y = true;
                        }
                        try {
                            if (li1Var.t()) {
                                li1Var.G();
                                li1Var.t = 0;
                            }
                        } catch (IOException unused2) {
                            li1Var.z = true;
                            nz4 nz4Var = li1Var.r;
                            if (nz4Var != null) {
                                kz6.c(nz4Var);
                            }
                            li1Var.r = new nz4(new d50());
                        }
                    }
                    break;
                }
                return -1L;
            case 1:
                yo1 yo1Var = (yo1) this.f;
                long jNanoTime = System.nanoTime();
                long j3 = (jNanoTime - yo1Var.a) + 1;
                Iterator it = ((ConcurrentLinkedQueue) yo1Var.d).iterator();
                it.getClass();
                long j4 = Long.MAX_VALUE;
                tz4 tz4Var2 = null;
                long j5 = j3;
                tz4 tz4Var3 = null;
                int i2 = 0;
                while (it.hasNext()) {
                    long j6 = j2;
                    tz4 tz4Var4 = (tz4) it.next();
                    tz4Var4.getClass();
                    synchronized (tz4Var4) {
                        if (yo1Var.a(tz4Var4, jNanoTime) > 0) {
                            i2++;
                        } else {
                            long j7 = j5;
                            long j8 = tz4Var4.r;
                            if (j8 < j7) {
                                tz4Var3 = tz4Var4;
                                j7 = j8;
                            }
                            i++;
                            if (j8 < j4) {
                                tz4Var2 = tz4Var4;
                                j4 = j8;
                            }
                            j5 = j7;
                        }
                    }
                    j2 = j6;
                }
                long j9 = j2;
                long j10 = j5;
                if (tz4Var3 != null) {
                    tz4Var = tz4Var3;
                    j = j10;
                } else if (i > 5) {
                    j = j4;
                    tz4Var = tz4Var2;
                } else {
                    j = j9;
                    tz4Var = null;
                }
                if (tz4Var == null) {
                    if (tz4Var2 != null) {
                        return (j4 + yo1Var.a) - jNanoTime;
                    }
                    return i2 > 0 ? yo1Var.a : j9;
                }
                synchronized (tz4Var) {
                    if (tz4Var.q.isEmpty() && tz4Var.r == j) {
                        tz4Var.k = true;
                        ((ConcurrentLinkedQueue) yo1Var.d).remove(tz4Var);
                        mz6.c(tz4Var.e);
                        if (!((ConcurrentLinkedQueue) yo1Var.d).isEmpty()) {
                            return 0L;
                        }
                        o56 o56Var = (o56) yo1Var.b;
                        synchronized (o56Var.a) {
                            if (o56Var.a()) {
                                o56Var.a.c(o56Var);
                            }
                            break;
                        }
                        return 0L;
                    }
                    return 0L;
                }
            case 2:
                ((z72) this.f).a();
                return -1L;
            default:
                return ((Number) ((eh2) this.f).a()).longValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ii1(String str, z72 z72Var, byte b) {
        super(str, true);
        this.e = b;
        this.f = z72Var;
    }
}
