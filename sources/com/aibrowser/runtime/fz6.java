package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fz6 implements o82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ m15 l;
    public final /* synthetic */ oz4 m;
    public final /* synthetic */ m15 n;
    public final /* synthetic */ m15 o;

    public /* synthetic */ fz6(oz4 oz4Var, m15 m15Var, m15 m15Var2, m15 m15Var3) {
        this.m = oz4Var;
        this.l = m15Var;
        this.n = m15Var2;
        this.o = m15Var3;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws IOException {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        m15 m15Var = this.o;
        m15 m15Var2 = this.n;
        oz4 oz4Var = this.m;
        m15 m15Var3 = this.l;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue != 21589) {
                    return nm6Var;
                }
                if (jLongValue >= 1) {
                    byte bD = oz4Var.d();
                    boolean z = (bD & 1) == 1;
                    boolean z2 = (bD & 2) == 2;
                    boolean z3 = (bD & 4) == 4;
                    long j = z ? 5L : 1L;
                    if (z2) {
                        j += 4;
                    }
                    if (z3) {
                        j += 4;
                    }
                    if (jLongValue >= j) {
                        if (z) {
                            m15Var3.k = Integer.valueOf(oz4Var.t());
                        }
                        if (z2) {
                            m15Var2.k = Integer.valueOf(oz4Var.t());
                        }
                        if (!z3) {
                            return nm6Var;
                        }
                        m15Var.k = Integer.valueOf(oz4Var.t());
                        return nm6Var;
                    }
                    lw.u("bad zip: extended timestamp extra too short");
                } else {
                    lw.u("bad zip: extended timestamp extra too short");
                }
                return null;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                long jLongValue2 = ((Long) obj2).longValue();
                if (iIntValue2 != 1) {
                    return nm6Var;
                }
                if (m15Var3.k != null) {
                    lw.u("bad zip: NTFS extra attribute tag 0x0001 repeated");
                } else {
                    if (jLongValue2 == 24) {
                        m15Var3.k = Long.valueOf(oz4Var.w());
                        m15Var2.k = Long.valueOf(oz4Var.w());
                        m15Var.k = Long.valueOf(oz4Var.w());
                        return nm6Var;
                    }
                    lw.u("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                }
                return null;
        }
    }

    public /* synthetic */ fz6(m15 m15Var, oz4 oz4Var, m15 m15Var2, m15 m15Var3) {
        this.l = m15Var;
        this.m = oz4Var;
        this.n = m15Var2;
        this.o = m15Var3;
    }
}
