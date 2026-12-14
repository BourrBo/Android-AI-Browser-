package com.aibrowser.runtime;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ug2 {
    public final id0 a;
    public boolean c;
    public int g;
    public int h;
    public int b = Integer.MAX_VALUE;
    public int d = 4096;
    public ce2[] e = new ce2[8];
    public int f = 7;

    public ug2(id0 id0Var) {
        this.a = id0Var;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.e.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                ce2 ce2Var = this.e[length];
                ce2Var.getClass();
                i -= ce2Var.c;
                int i4 = this.h;
                ce2 ce2Var2 = this.e[length];
                ce2Var2.getClass();
                this.h = i4 - ce2Var2.c;
                this.g--;
                i3++;
                length--;
            }
            ce2[] ce2VarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(ce2VarArr, i5, ce2VarArr, i5 + i3, this.g);
            ce2[] ce2VarArr2 = this.e;
            int i6 = this.f + 1;
            Arrays.fill(ce2VarArr2, i6, i6 + i3, (Object) null);
            this.f += i3;
        }
    }

    public final void b(ce2 ce2Var) {
        int i = ce2Var.c;
        int i2 = this.d;
        if (i > i2) {
            ce2[] ce2VarArr = this.e;
            ix.E0(0, ce2VarArr.length, null, ce2VarArr);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        a((this.h + i) - i2);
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

    public final void c(xf0 xf0Var) throws EOFException {
        xf0Var.getClass();
        int[] iArr = ai2.a;
        int iD = xf0Var.d();
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < iD; i++) {
            byte bI = xf0Var.i(i);
            byte[] bArr = kz6.a;
            j2 += (long) ai2.b[bI & 255];
        }
        int i2 = (int) ((j2 + 7) >> 3);
        int iD2 = xf0Var.d();
        id0 id0Var = this.a;
        if (i2 >= iD2) {
            e(xf0Var.d(), 127, 0);
            id0Var.k0(xf0Var);
            return;
        }
        id0 id0Var2 = new id0();
        int[] iArr2 = ai2.a;
        int iD3 = xf0Var.d();
        int i3 = 0;
        for (int i4 = 0; i4 < iD3; i4++) {
            byte bI2 = xf0Var.i(i4);
            byte[] bArr2 = kz6.a;
            int i5 = bI2 & 255;
            int i6 = ai2.a[i5];
            byte b = ai2.b[i5];
            j = (j << b) | ((long) i6);
            i3 += b;
            while (i3 >= 8) {
                i3 -= 8;
                id0Var2.l0((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            id0Var2.l0((int) ((j << (8 - i3)) | (255 >>> i3)));
        }
        xf0 xf0VarP = id0Var2.P(id0Var2.l);
        e(xf0VarP.d(), 127, 128);
        id0Var.k0(xf0VarP);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    public final void d(ArrayList arrayList) throws EOFException {
        int length;
        int length2;
        if (this.c) {
            int i = this.b;
            if (i < this.d) {
                e(i, 31, 32);
            }
            this.c = false;
            this.b = Integer.MAX_VALUE;
            e(this.d, 31, 32);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ce2 ce2Var = (ce2) arrayList.get(i2);
            xf0 xf0VarQ = ce2Var.a.q();
            xf0 xf0Var = ce2Var.b;
            Integer num = (Integer) vg2.b.get(xf0VarQ);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    ce2[] ce2VarArr = vg2.a;
                    if (qp2.o(ce2VarArr[iIntValue].b, xf0Var)) {
                        length = length2;
                    } else if (qp2.o(ce2VarArr[length2].b, xf0Var)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.e.length;
                for (int i3 = this.f + 1; i3 < length3; i3++) {
                    ce2 ce2Var2 = this.e[i3];
                    ce2Var2.getClass();
                    if (qp2.o(ce2Var2.a, xf0VarQ)) {
                        ce2 ce2Var3 = this.e[i3];
                        ce2Var3.getClass();
                        if (qp2.o(ce2Var3.b, xf0Var)) {
                            length2 = vg2.a.length + (i3 - this.f);
                            break;
                        } else if (length == -1) {
                            length = (i3 - this.f) + vg2.a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                e(length2, 127, 128);
            } else if (length == -1) {
                this.a.l0(64);
                c(xf0VarQ);
                c(xf0Var);
                b(ce2Var);
            } else {
                xf0 xf0Var2 = ce2.d;
                xf0VarQ.getClass();
                xf0Var2.getClass();
                if (!xf0VarQ.m(0, xf0Var2, xf0Var2.d()) || qp2.o(ce2.i, xf0VarQ)) {
                    e(length, 63, 64);
                    c(xf0Var);
                    b(ce2Var);
                } else {
                    e(length, 15, 0);
                    c(xf0Var);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        id0 id0Var = this.a;
        if (i < i2) {
            id0Var.l0(i | i3);
            return;
        }
        id0Var.l0(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            id0Var.l0(128 | (i4 & 127));
            i4 >>>= 7;
        }
        id0Var.l0(i4);
    }
}
