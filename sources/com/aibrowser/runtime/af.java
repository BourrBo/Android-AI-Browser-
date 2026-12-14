package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class af implements am3 {
    public static final af b = new af(0);
    public static final af c = new af(1);
    public static final af d = new af(2);
    public static final af e = new af(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ af(byte b2) {
        this.a = b2;
    }

    public static final void b(ArrayList arrayList, k15 k15Var, cm3 cm3Var, ArrayList arrayList2, ArrayList arrayList3, k15 k15Var2, ArrayList arrayList4, k15 k15Var3, k15 k15Var4) {
        if (!arrayList.isEmpty()) {
            k15Var.k = cm3Var.B0(12.0f) + k15Var.k;
        }
        arrayList.add(0, is0.j1(arrayList2));
        arrayList3.add(Integer.valueOf(k15Var2.k));
        arrayList4.add(Integer.valueOf(k15Var.k));
        k15Var.k += k15Var2.k;
        k15Var3.k = Math.max(k15Var3.k, k15Var4.k);
        arrayList2.clear();
        k15Var4.k = 0;
        k15Var2.k = 0;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0115 A[PHI: r7 r8
  0x0115: PHI (r7v12 int) = (r7v11 int), (r7v17 int), (r7v17 int) binds: [B:68:0x012f, B:61:0x010a, B:63:0x0110] A[DONT_GENERATE, DONT_INLINE]
  0x0115: PHI (r8v13 int) = (r8v12 int), (r8v18 int), (r8v18 int) binds: [B:68:0x012f, B:61:0x010a, B:63:0x0110] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.aibrowser.runtime.am3
    public final bm3 i(cm3 cm3Var, List list, long j) {
        ArrayList arrayList;
        Object obj;
        Object obj2;
        int iB0;
        int iMax;
        int i;
        int iW;
        byte b2 = this.a;
        mq1 mq1Var = mq1.k;
        switch (b2) {
            case 0:
                ArrayList arrayList2 = new ArrayList(list.size());
                int size = list.size();
                int iJ = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    um4 um4VarF = ((vl3) list.get(i3)).F(j);
                    iJ = Math.max(iJ, um4VarF.k);
                    i2 = Math.max(i2, um4VarF.l);
                    arrayList2.add(um4VarF);
                }
                if (list.isEmpty()) {
                    iJ = tz0.j(j);
                    i2 = tz0.i(j);
                }
                return cm3Var.Z(iJ, i2, mq1Var, new f0(arrayList2, (byte) 10));
            case 1:
                int size2 = list.size();
                if (size2 == 0) {
                    return cm3Var.Z(0, 0, mq1Var, th.l);
                }
                if (size2 == 1) {
                    um4 um4VarF2 = ((vl3) list.get(0)).F(j);
                    return cm3Var.Z(um4VarF2.k, um4VarF2.l, mq1Var, new m(um4VarF2, (byte) 7));
                }
                ArrayList arrayList3 = new ArrayList(list.size());
                int size3 = list.size();
                int iMax2 = 0;
                int iMax3 = 0;
                for (int i4 = 0; i4 < size3; i4++) {
                    um4 um4VarF3 = ((vl3) list.get(i4)).F(j);
                    iMax2 = Math.max(iMax2, um4VarF3.k);
                    iMax3 = Math.max(iMax3, um4VarF3.l);
                    arrayList3.add(um4VarF3);
                }
                return cm3Var.Z(iMax2, iMax3, mq1Var, new m(arrayList3, (byte) 8));
            case 2:
                return cm3Var.Z(tz0.j(j), tz0.i(j), mq1Var, new vm0((byte) 25));
            case 3:
                return cm3Var.Z(tz0.j(j), tz0.i(j), mq1Var, new ak6((byte) 28));
            case 4:
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                k15 k15Var = new k15();
                k15 k15Var2 = new k15();
                ArrayList arrayList7 = new ArrayList();
                k15 k15Var3 = new k15();
                k15 k15Var4 = new k15();
                int size4 = list.size();
                int i5 = 0;
                while (i5 < size4) {
                    um4 um4VarF4 = ((vl3) list.get(i5)).F(j);
                    if (!arrayList7.isEmpty()) {
                        ArrayList arrayList8 = arrayList4;
                        k15 k15Var5 = k15Var2;
                        if (cm3Var.B0(8.0f) + k15Var3.k + um4VarF4.k <= tz0.h(j)) {
                            arrayList4 = arrayList8;
                            k15Var2 = k15Var5;
                        } else {
                            arrayList4 = arrayList8;
                            k15Var2 = k15Var5;
                            b(arrayList4, k15Var2, cm3Var, arrayList7, arrayList5, k15Var4, arrayList6, k15Var, k15Var3);
                        }
                    }
                    if (!arrayList7.isEmpty()) {
                        k15Var3.k = cm3Var.B0(8.0f) + k15Var3.k;
                    }
                    arrayList7.add(um4VarF4);
                    k15Var3.k += um4VarF4.k;
                    k15Var4.k = Math.max(k15Var4.k, um4VarF4.l);
                    i5++;
                    arrayList4 = arrayList4;
                }
                ArrayList arrayList9 = arrayList4;
                if (arrayList7.isEmpty()) {
                    arrayList = arrayList9;
                } else {
                    arrayList = arrayList9;
                    b(arrayList, k15Var2, cm3Var, arrayList7, arrayList5, k15Var4, arrayList6, k15Var, k15Var3);
                }
                int iMax4 = Math.max(k15Var.k, tz0.j(j));
                return cm3Var.Z(iMax4, Math.max(k15Var2.k, tz0.i(j)), mq1Var, new o76(arrayList, cm3Var, iMax4, arrayList6));
            default:
                int iMin = Math.min(tz0.h(j), cm3Var.B0(600.0f));
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 < size5) {
                        obj = list.get(i6);
                        if (!qp2.o(ds3.P((vl3) obj), "action")) {
                            i6++;
                        }
                    } else {
                        obj = null;
                    }
                }
                vl3 vl3Var = (vl3) obj;
                um4 um4VarF5 = vl3Var != null ? vl3Var.F(j) : null;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size6) {
                        obj2 = list.get(i7);
                        if (!qp2.o(ds3.P((vl3) obj2), "dismissAction")) {
                            i7++;
                        }
                    } else {
                        obj2 = null;
                    }
                }
                vl3 vl3Var2 = (vl3) obj2;
                um4 um4VarF6 = vl3Var2 != null ? vl3Var2.F(j) : null;
                int i8 = um4VarF5 != null ? um4VarF5.k : 0;
                int i9 = um4VarF5 != null ? um4VarF5.l : 0;
                int i10 = um4VarF6 != null ? um4VarF6.k : 0;
                int i11 = um4VarF6 != null ? um4VarF6.l : 0;
                int iB1 = ((iMin - i8) - i10) - (i10 == 0 ? cm3Var.B0(8.0f) : 0);
                int iJ2 = tz0.j(j);
                if (iB1 < iJ2) {
                    iB1 = iJ2;
                }
                int size7 = list.size();
                int i12 = 0;
                while (i12 < size7) {
                    vl3 vl3Var3 = (vl3) list.get(i12);
                    if (qp2.o(ds3.P(vl3Var3), "text")) {
                        int i13 = i9;
                        int i14 = i11;
                        final um4 um4VarF7 = vl3Var3.F(tz0.a(j, 0, iB1, 0, 0, 9));
                        fg2 fg2Var = fb.a;
                        int iW2 = um4VarF7.W(fg2Var);
                        int iW3 = um4VarF7.W(fb.b);
                        boolean z = iW2 == iW3 || !(iW2 != Integer.MIN_VALUE && iW3 != Integer.MIN_VALUE);
                        final int i15 = iMin - i10;
                        final int i16 = i15 - i8;
                        if (z) {
                            iMax = Math.max(cm3Var.B0(qt7.i), Math.max(i13, i14));
                            iB0 = (iMax - um4VarF7.l) / 2;
                            if (um4VarF5 == null || (iW = um4VarF5.W(fg2Var)) == Integer.MIN_VALUE) {
                                i = 0;
                            } else {
                                i = (iW2 + iB0) - iW;
                            }
                        } else {
                            iB0 = cm3Var.B0(30.0f) - iW2;
                            iMax = Math.max(cm3Var.B0(qt7.j), um4VarF7.l + iB0);
                            if (um4VarF5 != null) {
                                i = (iMax - um4VarF5.l) / 2;
                            } else {
                                i = 0;
                            }
                        }
                        final int i17 = i;
                        final int i18 = iB0;
                        final int i19 = um4VarF6 != null ? (iMax - um4VarF6.l) / 2 : 0;
                        final um4 um4Var = um4VarF5;
                        final um4 um4Var2 = um4VarF6;
                        return cm3Var.Z(iMin, iMax, mq1Var, new k82() { // from class: com.aibrowser.runtime.ev5
                            @Override // com.aibrowser.runtime.k82
                            public final Object A(Object obj3) {
                                tm4 tm4Var = (tm4) obj3;
                                tm4.i(tm4Var, um4VarF7, 0, i18);
                                um4 um4Var3 = um4Var2;
                                if (um4Var3 != null) {
                                    tm4.i(tm4Var, um4Var3, i15, i19);
                                }
                                um4 um4Var4 = um4Var;
                                if (um4Var4 != null) {
                                    tm4.i(tm4Var, um4Var4, i16, i17);
                                }
                                return nm6.a;
                            }
                        });
                    }
                    i12++;
                    um4VarF5 = um4VarF5;
                    um4VarF6 = um4VarF6;
                    i9 = i9;
                    iB1 = iB1;
                    i11 = i11;
                }
                bg3.b("Collection contains no element matching the predicate.");
                bv1.t();
                return null;
        }
    }
}
