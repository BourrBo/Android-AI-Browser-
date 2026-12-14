package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class v93 {
    public final du3 a;
    public ht3 b;
    public final eu3 c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;

    public v93() {
        long[] jArr = gd5.a;
        this.a = new du3();
        eu3 eu3Var = hd5.a;
        this.c = new eu3();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
    }

    public static int e(int[] iArr, da3 da3Var, boolean z) {
        int iH = da3Var.h();
        int iB = da3Var.b() + iH;
        int iMax = 0;
        while (iH < iB) {
            int iG = t60.G(da3Var, z) + iArr[iH];
            iArr[iH] = iG;
            iMax = Math.max(iMax, iG);
            iH++;
        }
        return iMax;
    }

    public final void a(int i, Object obj) {
        ps4.w(this.a.g(obj));
    }

    public final long b() {
        ArrayList arrayList = this.h;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        ps4.w(arrayList.get(0));
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01c0 A[EDGE_INSN: B:115:0x01c0->B:81:0x01c0 BREAK  A[LOOP:6: B:69:0x0180->B:79:0x01b7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01b7 A[LOOP:6: B:69:0x0180->B:79:0x01b7, LOOP_END] */
    public final void c(int i, int i2, ArrayList arrayList, ht3 ht3Var, g83 g83Var, boolean z, boolean z2, int i3, boolean z3, int i4, int i5) {
        ArrayList arrayList2;
        byte b;
        eu3 eu3Var;
        ht3 ht3Var2 = this.b;
        this.b = ht3Var;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            da3 da3Var = (da3) arrayList.get(i6);
            int size2 = da3Var.d().size();
            for (int i7 = 0; i7 < size2; i7++) {
                ((um4) da3Var.d().get(i7)).J();
            }
        }
        du3 du3Var = this.a;
        if (du3Var.i()) {
            d();
            return;
        }
        boolean z4 = z2 || !z3;
        Object[] objArr = du3Var.b;
        long[] jArr = du3Var.a;
        int length = jArr.length - 2;
        eu3 eu3Var2 = this.c;
        boolean z5 = z4;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j = jArr[i8];
                eu3 eu3Var3 = eu3Var2;
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    long j2 = j;
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j2 & 255) < 128) {
                            eu3Var = eu3Var3;
                            eu3Var.a(objArr[(i8 << 3) + i10]);
                        } else {
                            eu3Var = eu3Var3;
                        }
                        j2 >>= 8;
                        i10++;
                        eu3Var3 = eu3Var;
                    }
                    eu3Var2 = eu3Var3;
                    if (i9 != 8) {
                        break;
                    }
                } else {
                    eu3Var2 = eu3Var3;
                }
                if (i8 == length) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        int size3 = arrayList.size();
        for (int i11 = 0; i11 < size3; i11++) {
            da3 da3Var2 = (da3) arrayList.get(i11);
            eu3Var2.l(da3Var2.getKey());
            int size4 = da3Var2.d().size();
            for (int i12 = 0; i12 < size4; i12++) {
                ((um4) da3Var2.d().get(i12)).J();
            }
            ps4.w(du3Var.l(da3Var2.getKey()));
        }
        int[] iArr = new int[i3];
        ArrayList arrayList3 = this.e;
        ArrayList arrayList4 = this.d;
        if (z5 && ht3Var2 != null) {
            if (arrayList4.isEmpty()) {
                b = 0;
            } else {
                if (arrayList4.size() > 1) {
                    ms0.r0(arrayList4, new u93(ht3Var2, (byte) 2));
                }
                if (arrayList4.size() > 0) {
                    da3 da3Var3 = (da3) arrayList4.get(0);
                    e(iArr, da3Var3, z);
                    Object objG = du3Var.g(da3Var3.getKey());
                    objG.getClass();
                    ps4.w(objG);
                    da3Var3.g(0);
                    throw null;
                }
                b = 0;
                Arrays.fill(iArr, 0, i3, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    ms0.r0(arrayList3, new u93(ht3Var2, b));
                }
                if (arrayList3.size() > 0) {
                    da3 da3Var4 = (da3) arrayList3.get(b);
                    e(iArr, da3Var4, z);
                    t60.G(da3Var4, z);
                    Object objG2 = du3Var.g(da3Var4.getKey());
                    objG2.getClass();
                    ps4.w(objG2);
                    da3Var4.g(b);
                    throw null;
                }
                Arrays.fill(iArr, (int) b, i3, (int) b);
            }
        }
        Object[] objArr2 = eu3Var2.b;
        long[] jArr2 = eu3Var2.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j3 = jArr2[i13];
                arrayList2 = arrayList4;
                long[] jArr3 = jArr2;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    long j4 = j3;
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j4 & 255) < 128) {
                            ps4.w(du3Var.g(objArr2[(i13 << 3) + i15]));
                        }
                        j4 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    }
                    if (i13 != length2) {
                        break;
                    }
                    i13++;
                    arrayList4 = arrayList2;
                    jArr2 = jArr3;
                } else if (i13 != length2) {
                    break;
                    break;
                } else {
                    i13++;
                    arrayList4 = arrayList2;
                    jArr2 = jArr3;
                }
            }
        } else {
            arrayList2 = arrayList4;
        }
        ArrayList arrayList5 = this.f;
        if (!arrayList5.isEmpty()) {
            if (arrayList5.size() > 1) {
                ms0.r0(arrayList5, new u93(ht3Var, (byte) 3));
            }
            if (arrayList5.size() > 0) {
                da3 da3Var5 = (da3) arrayList5.get(0);
                Object objG3 = du3Var.g(da3Var5.getKey());
                objG3.getClass();
                ps4.w(objG3);
                e(iArr, da3Var5, z);
                if (!z2) {
                    throw null;
                }
                ((da3) is0.D0(arrayList)).g(0);
                throw null;
            }
            Arrays.fill(iArr, 0, i3, 0);
        }
        ArrayList arrayList6 = this.g;
        if (!arrayList6.isEmpty()) {
            byte b2 = 1;
            if (arrayList6.size() > 1) {
                ms0.r0(arrayList6, new u93(ht3Var, b2));
            }
            if (arrayList6.size() > 0) {
                da3 da3Var6 = (da3) arrayList6.get(0);
                Object objG4 = du3Var.g(da3Var6.getKey());
                objG4.getClass();
                ps4.w(objG4);
                e(iArr, da3Var6, z);
                t60.G(da3Var6, z);
                throw null;
            }
        }
        Collections.reverse(arrayList5);
        arrayList.addAll(0, arrayList5);
        arrayList.addAll(arrayList6);
        arrayList2.clear();
        arrayList3.clear();
        arrayList5.clear();
        arrayList6.clear();
        eu3Var2.b();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x004a A[LOOP:0: B:7:0x0013->B:18:0x004a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x004d A[EDGE_INSN: B:22:0x004d->B:19:0x004d BREAK  A[LOOP:0: B:7:0x0013->B:18:0x004a], SYNTHETIC] */
    public final void d() {
        du3 du3Var = this.a;
        if (du3Var.j()) {
            Object[] objArr = du3Var.c;
            long[] jArr = du3Var.a;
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
                                ps4.w(objArr[(i << 3) + i3]);
                                throw null;
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            du3Var.a();
        }
    }
}
