package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tg2 {
    public long c;
    public final oz4 d;
    public int g;
    public int h;
    public int a = 4096;
    public final ArrayList b = new ArrayList();
    public ce2[] e = new ce2[8];
    public int f = 7;

    public tg2(nh2 nh2Var) {
        this.d = new oz4(nh2Var);
    }

    public final void a(ce2 ce2Var) {
        this.b.add(ce2Var);
        long jD = this.c + ((long) (ce2Var.b.d() + ce2Var.a.d()));
        this.c = jD;
        if (jD <= 262144) {
            return;
        }
        lw.u("header byte count limit of 262144 exceeded");
    }

    public final int b(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.e.length;
            while (true) {
                length--;
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                ce2 ce2Var = this.e[length];
                ce2Var.getClass();
                int i4 = ce2Var.c;
                i -= i4;
                this.h -= i4;
                this.g--;
                i3++;
            }
            ce2[] ce2VarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(ce2VarArr, i5, ce2VarArr, i5 + i3, this.g);
            this.f += i3;
        }
        return i3;
    }

    public final xf0 c(int i) throws IOException {
        if (i >= 0) {
            ce2[] ce2VarArr = vg2.a;
            if (i <= ce2VarArr.length - 1) {
                return ce2VarArr[i].a;
            }
        }
        int length = this.f + 1 + (i - vg2.a.length);
        if (length >= 0) {
            ce2[] ce2VarArr2 = this.e;
            if (length < ce2VarArr2.length) {
                ce2 ce2Var = ce2VarArr2[length];
                ce2Var.getClass();
                return ce2Var.a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public final void d(ce2 ce2Var) {
        a(ce2Var);
        int i = ce2Var.c;
        int i2 = this.a;
        if (i > i2) {
            ce2[] ce2VarArr = this.e;
            ix.E0(0, ce2VarArr.length, null, ce2VarArr);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        b((this.h + i) - i2);
        int i3 = this.g + 1;
        ce2[] ce2VarArr2 = this.e;
        if (i3 > ce2VarArr2.length) {
            ce2[] ce2VarArr3 = new ce2[ce2VarArr2.length * 2];
            System.arraycopy(ce2VarArr2, 0, ce2VarArr3, ce2VarArr2.length, ce2VarArr2.length);
            this.f = this.e.length - 1;
            this.e = ce2VarArr3;
            ce2VarArr2 = ce2VarArr3;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        ce2VarArr2[i4] = ce2Var;
        this.g++;
        this.h += i;
    }

    public final xf0 e() {
        oz4 oz4Var = this.d;
        byte bD = oz4Var.d();
        byte[] bArr = kz6.a;
        int i = bD & 255;
        int i2 = 0;
        boolean z = (bD & 128) == 128;
        long jF = f(i, 127);
        if (this.c + jF > 262144) {
            lw.u("header byte count limit of 262144 exceeded");
            return null;
        }
        if (!z) {
            return oz4Var.j(jF);
        }
        id0 id0Var = new id0();
        pf0 pf0Var = ai2.c;
        pf0 pf0Var2 = pf0Var;
        int i3 = 0;
        for (long j = 0; j < jF; j++) {
            byte bD2 = oz4Var.d();
            byte[] bArr2 = kz6.a;
            i2 = (i2 << 8) | (bD2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                pf0[] pf0VarArr = (pf0[]) pf0Var2.n;
                pf0VarArr.getClass();
                pf0Var2 = pf0VarArr[(i2 >>> (i3 - 8)) & 255];
                pf0Var2.getClass();
                if (((pf0[]) pf0Var2.n) == null) {
                    id0Var.l0(pf0Var2.l);
                    i3 -= pf0Var2.m;
                    pf0Var2 = pf0Var;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            pf0[] pf0VarArr2 = (pf0[]) pf0Var2.n;
            pf0VarArr2.getClass();
            pf0 pf0Var3 = pf0VarArr2[(i2 << (8 - i3)) & 255];
            pf0Var3.getClass();
            int i4 = pf0Var3.m;
            if (((pf0[]) pf0Var3.n) != null || i4 > i3) {
                break;
            }
            id0Var.l0(pf0Var3.l);
            i3 -= i4;
            pf0Var2 = pf0Var;
        }
        return id0Var.P(id0Var.l);
    }

    public final int f(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        long j = i2;
        int i4 = 0;
        int i5 = 0;
        while (i4 != 5) {
            byte bD = this.d.d();
            byte[] bArr = kz6.a;
            i4++;
            long j2 = ((long) (bD & 127)) << i5;
            if (j2 > 2147483647L - j) {
                lw.u("HPACK integer overflow");
                return 0;
            }
            j += j2;
            if ((bD & 128) == 0) {
                return (int) j;
            }
            i5 += 7;
        }
        lw.u("HPACK integer overflow");
        return 0;
    }
}
