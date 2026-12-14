package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ht3 {
    public int a;
    public Object b;
    public Object c;

    /* JADX WARN: Code duplicated, block: B:31:0x00d9  */
    public ht3(yn2 yn2Var, fo2 fo2Var) {
        Object ta1Var;
        ht3 ht3VarT = fo2Var.t();
        int i = yn2Var.k;
        if (i < 0) {
            ul2.c("negative nearestRange.first");
        }
        int iMin = Math.min(yn2Var.l, ht3VarT.a - 1);
        if (iMin < i) {
            pt3 pt3Var = u14.a;
            pt3Var.getClass();
            this.b = pt3Var;
            this.c = new Object[0];
            this.a = 0;
            return;
        }
        int i2 = (iMin - i) + 1;
        this.c = new Object[i2];
        this.a = i;
        pt3 pt3Var2 = new pt3(i2);
        nu3 nu3Var = (nu3) ht3VarT.b;
        if (i < 0 || i >= ht3VarT.a) {
            ul2.e("Index " + i + ", size " + ht3VarT.a);
        }
        if (iMin < 0 || iMin >= ht3VarT.a) {
            ul2.e("Index " + iMin + ", size " + ht3VarT.a);
        }
        if (iMin < i) {
            ul2.a("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i + ")");
        }
        int iE = ip2.e(i, nu3Var);
        int i3 = ((hp2) nu3Var.k[iE]).a;
        while (i3 <= iMin) {
            hp2 hp2Var = (hp2) nu3Var.k[iE];
            k82 key = hp2Var.c.getKey();
            int i4 = hp2Var.a;
            int iMax = Math.max(i, i4);
            int iMin2 = Math.min(iMin, (hp2Var.b + i4) - 1);
            if (iMax <= iMin2) {
                while (true) {
                    if (key != null) {
                        ta1Var = key.A(Integer.valueOf(iMax - i4));
                        ta1Var = ta1Var == null ? new ta1(iMax) : ta1Var;
                    }
                    pt3Var2.g(iMax, ta1Var);
                    ((Object[]) this.c)[iMax - this.a] = ta1Var;
                    iMax = iMax != iMin2 ? iMax + 1 : iMax;
                }
            }
            i3 += hp2Var.b;
            iE++;
        }
        this.b = pt3Var2;
    }

    public void a(int i, t93 t93Var) {
        if (i < 0) {
            ul2.a("size should be >=0");
        }
        if (i == 0) {
            return;
        }
        hp2 hp2Var = new hp2(this.a, i, t93Var);
        this.a += i;
        ((nu3) this.b).b(hp2Var);
    }

    public hp2 b(int i) {
        if (i < 0 || i >= this.a) {
            ul2.e("Index " + i + ", size " + this.a);
        }
        hp2 hp2Var = (hp2) this.c;
        if (hp2Var != null) {
            int i2 = hp2Var.a;
            if (i < hp2Var.b + i2 && i2 <= i) {
                return hp2Var;
            }
        }
        nu3 nu3Var = (nu3) this.b;
        hp2 hp2Var2 = (hp2) nu3Var.k[ip2.e(i, nu3Var)];
        this.c = hp2Var2;
        return hp2Var2;
    }

    public int c(Object obj) {
        pt3 pt3Var = (pt3) this.b;
        int iD = pt3Var.d(obj);
        if (iD >= 0) {
            return pt3Var.c[iD];
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int d(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2, boolean z3) {
        int i8 = i & 33554431;
        long[] jArr = (long[]) this.b;
        int i9 = this.a;
        int i10 = i9 + 3;
        this.a = i10;
        int length = jArr.length;
        if (length <= i10) {
            int iMax = Math.max(length * 2, i10);
            this.b = Arrays.copyOf(jArr, iMax);
            this.c = Arrays.copyOf((long[]) this.c, iMax);
        }
        long[] jArr2 = (long[]) this.b;
        jArr2[i9] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
        jArr2[i9 + 1] = (((long) i4) << 32) | (((long) i5) & 4294967295L);
        int i11 = i6 & 33554431;
        jArr2[i9 + 2] = ((z3 ? 1L : 0L) << 63) | ((z2 ? 1L : 0L) << 62) | ((z ? 1L : 0L) << 61) | 1152921504606846976L | (((long) Math.min(0, 1023)) << 50) | (((long) i11) << 25) | ((long) (i & 33554431));
        if (i6 == -1) {
            return i9;
        }
        if ((i7 != -4) == false) {
            rl2.b("Inserted child " + i8 + " without valid parent index");
        }
        int i12 = i7 + 2;
        long j = jArr2[i12];
        if (!((33554431 & ((int) j)) == i11)) {
            rl2.b("Inserted child " + i8 + " without valid parent index or parent " + i11 + " not found");
        }
        int i13 = d15.b;
        jArr2[i12] = ((-1151795604700004353L) & j) | (((long) Math.min((i9 - i7) / 3, 1023)) << 50);
        return i9;
    }

    public void e(long j, int i, int i2, int i3) {
        long j2;
        char c;
        int i4;
        char c2 = '2';
        if ((((int) (j >> 50)) & 1023) > 0) {
            int i5 = d15.b;
            long j3 = -1125899873288193L;
            int i6 = 33554431;
            char c3 = 25;
            long[] jArr = (long[]) this.b;
            long[] jArr2 = (long[]) this.c;
            int i7 = this.a;
            jArr2[0] = (j & (-1125899873288193L)) | (((long) (i & 33554431)) << 25);
            int i8 = 1;
            while (i8 > 0) {
                i8--;
                long j4 = jArr2[i8];
                int i9 = ((int) j4) & i6;
                int i10 = ((int) (j4 >> c3)) & i6;
                int i11 = ((int) (j4 >> c2)) & 1023;
                int i12 = i11 == 1023 ? i7 : (i11 * 3) + i10;
                if (i10 < 0) {
                    return;
                }
                while (i10 < i7 - 2 && i10 <= i12) {
                    int i13 = i10 + 2;
                    long j5 = jArr[i13];
                    char c4 = c2;
                    int i14 = i6;
                    if ((((int) (j5 >> c3)) & i14) == i9) {
                        long j6 = jArr[i10];
                        int i15 = i10 + 1;
                        j2 = j3;
                        long j7 = jArr[i15];
                        c = c3;
                        i4 = i12;
                        jArr[i10] = (((long) (((int) j6) + i3)) & 4294967295L) | (((long) (((int) (j6 >> 32)) + i2)) << 32);
                        jArr[i15] = (((long) (((int) j7) + i3)) & 4294967295L) | (((long) (((int) (j7 >> 32)) + i2)) << 32);
                        jArr[i13] = (((j5 >> 63) & 1) << 60) | j5;
                        if ((((int) (j5 >> c4)) & 1023) > 0) {
                            int i16 = d15.b;
                            jArr2[i8] = (j5 & j2) | (((long) ((i10 + 3) & i14)) << c);
                            i8++;
                        }
                    } else {
                        j2 = j3;
                        c = c3;
                        i4 = i12;
                    }
                    i10 += 3;
                    i12 = i4;
                    i6 = i14;
                    c3 = c;
                    c2 = c4;
                    j3 = j2;
                }
                i6 = i6;
                c3 = c3;
                c2 = c2;
                j3 = j3;
            }
        }
    }

    public ht3() {
        this.b = new nu3(0, new hp2[16]);
    }
}
