package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uk5 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ rl5 l;

    public /* synthetic */ uk5(rl5 rl5Var, byte b) {
        this.k = b;
        this.l = rl5Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        int iNextIndex;
        d31 d31Var;
        o53 o53Var;
        List list;
        c15 c15Var;
        int i;
        List list2;
        o53 o53VarC;
        int[] iArr;
        List list3;
        int i2;
        List list4;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i3 = 0;
        rl5 rl5Var = this.l;
        switch (b) {
            case 0:
                c34 c34Var = (c34) rl5Var.x.getValue();
                return new c34(c34Var != null ? c34Var.a : 9205357640488583168L);
            case 1:
                c34 c34Var2 = (c34) rl5Var.y.getValue();
                return new c34(c34Var2 != null ? c34Var2.a : 9205357640488583168L);
            case 2:
                rl5Var.m();
                return nm6Var;
            case 3:
                rl5 rl5Var2 = this.l;
                rl5Var2.q(true);
                rl5Var2.z.setValue(null);
                rl5Var2.A.setValue(null);
                rl5Var2.B = null;
                if (rl5Var2.C && rl5Var2.l()) {
                    m15 m15Var = new m15();
                    m15 m15Var2 = new m15();
                    l15 l15Var = new l15();
                    cm5 cm5Var = rl5Var2.k;
                    ArrayList arrayListF = cm5Var.f(rl5Var2.n());
                    ListIterator listIterator = arrayListF.listIterator(arrayListF.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            qk5 qk5Var = (qk5) cm5Var.a().e(((qs3) listIterator.previous()).a);
                            if (qk5Var != null && qk5Var.a.b != qk5Var.b.b) {
                                iNextIndex = listIterator.nextIndex();
                            }
                        } else {
                            iNextIndex = -1;
                        }
                    }
                    if (iNextIndex != -1) {
                        int size = arrayListF.size();
                        int i4 = 0;
                        while (i4 < size) {
                            qs3 qs3Var = (qs3) arrayListF.get(i4);
                            qk5 qk5Var2 = (qk5) cm5Var.a().e(qs3Var.a);
                            if (qk5Var2 != null) {
                                an anVarE = qs3Var.e();
                                long jD = fo2.d(qk5Var2.a.b, qk5Var2.b.b);
                                boolean z = i4 >= iNextIndex;
                                long j = qs3Var.a;
                                if (z) {
                                    m15Var.k = anVarE;
                                    m15Var2.k = new zb6(jD);
                                    l15Var.k = j;
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                    Object obj = m15Var.k;
                    if (obj != null && m15Var2.k != null && l15Var.k != 0 && ((CharSequence) obj).length() > 0 && (d31Var = rl5Var2.D) != null) {
                        qp2.U(d31Var, null, null, new j7(rl5Var2, m15Var, m15Var2, l15Var, null, (byte) 10), 3);
                    }
                }
                rl5Var2.C = false;
                return nm6Var;
            case 4:
                return rl5Var.v;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                cm5 cm5Var2 = rl5Var.k;
                rl5Var.w.getValue();
                if (rl5Var.j() != null && (o53Var = rl5Var.v) != null && o53Var.s()) {
                    ArrayList arrayListF2 = cm5Var2.f(rl5Var.n());
                    ArrayList arrayList = new ArrayList(arrayListF2.size());
                    int size2 = arrayListF2.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        qs3 qs3Var2 = (qs3) arrayListF2.get(i5);
                        qk5 qk5Var3 = (qk5) cm5Var2.a().e(qs3Var2.a);
                        gh4 gh4Var = qk5Var3 != null ? new gh4(qs3Var2, qk5Var3) : null;
                        if (gh4Var != null) {
                            arrayList.add(gh4Var);
                        }
                    }
                    int size3 = arrayList.size();
                    List listW = arrayList;
                    if (size3 != 0 && size3 != 1) {
                        listW = arrayList;
                        listW = qp2.W(is0.D0(arrayList), is0.N0(arrayList));
                    }
                    listW = arrayList;
                    if (!listW.isEmpty()) {
                        boolean zIsEmpty = listW.isEmpty();
                        c15 c15Var2 = ht7.a;
                        if (zIsEmpty) {
                            c15Var = c15Var2;
                        } else {
                            int size4 = listW.size();
                            int i6 = 0;
                            float fMin = Float.POSITIVE_INFINITY;
                            float fMin2 = Float.POSITIVE_INFINITY;
                            float fMax = Float.NEGATIVE_INFINITY;
                            float fMax2 = Float.NEGATIVE_INFINITY;
                            while (i6 < size4) {
                                gh4 gh4Var2 = (gh4) list.get(i6);
                                qs3 qs3Var3 = (qs3) gh4Var2.k;
                                qk5 qk5Var4 = (qk5) gh4Var2.l;
                                int i7 = qk5Var4.a.b;
                                int i8 = qk5Var4.b.b;
                                if (i7 == i8 || (o53VarC = qs3Var3.c()) == null) {
                                    list = listW;
                                    list = listW;
                                    i = size4;
                                    list2 = list;
                                } else {
                                    int iMin = Math.min(i7, i8);
                                    int iMax = Math.max(i7, i8) - 1;
                                    if (iMin == iMax) {
                                        list = listW;
                                        iArr = new int[1];
                                        iArr[i3] = iMin;
                                    } else {
                                        list = listW;
                                        int[] iArr2 = new int[2];
                                        iArr2[i3] = iMin;
                                        iArr2[1] = iMax;
                                        iArr = iArr2;
                                    }
                                    int length = iArr.length;
                                    int i9 = i3;
                                    float fMin3 = Float.POSITIVE_INFINITY;
                                    float fMin4 = Float.POSITIVE_INFINITY;
                                    float fMax3 = Float.NEGATIVE_INFINITY;
                                    float fMax4 = Float.NEGATIVE_INFINITY;
                                    List list5 = list;
                                    while (i9 < length) {
                                        int i10 = iArr[i9];
                                        int i11 = size4;
                                        pb6 pb6Var = (pb6) qs3Var3.c.a();
                                        c15 c15VarB = c15.e;
                                        if (pb6Var == null) {
                                            list4 = list5;
                                            i2 = length;
                                        } else {
                                            list3 = list5;
                                            int length2 = pb6Var.a.a.l.length();
                                            i2 = length;
                                            if (length2 >= 1) {
                                                list4 = list3;
                                                c15VarB = pb6Var.b(et2.o(i10, 0, length2 - 1));
                                                list4 = list3;
                                            }
                                        }
                                        list4 = list3;
                                        c15 c15Var3 = c15VarB;
                                        fMin3 = Math.min(fMin3, c15Var3.a);
                                        fMin4 = Math.min(fMin4, c15Var3.b);
                                        fMax3 = Math.max(fMax3, c15Var3.c);
                                        fMax4 = Math.max(fMax4, c15Var3.d);
                                        i9++;
                                        size4 = i11;
                                        list5 = list4;
                                        length = i2;
                                    }
                                    i = size4;
                                    list2 = list5;
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMin4)) & 4294967295L) | (((long) Float.floatToRawIntBits(fMin3)) << 32);
                                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fMax3)) << 32) | (((long) Float.floatToRawIntBits(fMax4)) & 4294967295L);
                                    long jT = o53Var.T(o53VarC, jFloatToRawIntBits);
                                    long jT2 = o53Var.T(o53VarC, jFloatToRawIntBits2);
                                    fMin = Math.min(fMin, Float.intBitsToFloat((int) (jT >> 32)));
                                    fMin2 = Math.min(fMin2, Float.intBitsToFloat((int) (jT & 4294967295L)));
                                    fMax = Math.max(fMax, Float.intBitsToFloat((int) (jT2 >> 32)));
                                    fMax2 = Math.max(fMax2, Float.intBitsToFloat((int) (jT2 & 4294967295L)));
                                }
                                i6++;
                                size4 = i;
                                list = list2;
                                i3 = 0;
                            }
                            list = listW;
                            c15Var = new c15(fMin, fMin2, fMax, fMax2);
                        }
                        if (!c15Var.equals(c15Var2)) {
                            c15 c15VarG = ht7.d(o53Var).g(c15Var);
                            if (c15VarG.c - c15VarG.a >= 0.0f && c15VarG.d - c15VarG.b >= 0.0f) {
                                c15 c15VarK = c15VarG.k(o53Var.R(0L));
                                float f = c15VarK.d;
                                tm5 tm5Var = ll5.a;
                                return c15.b(c15VarK, 0.0f, 0.0f, f + 100.0f, 7);
                            }
                        }
                    }
                }
                return null;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new zl5(null, rl5Var.k, new uk5(rl5Var, (byte) 4));
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                rl5Var.b();
                if (rl5Var.k()) {
                    rl5Var.m();
                }
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return Boolean.valueOf((rl5Var.H && rl5Var.k()) ? false : true);
            default:
                cm5 cm5Var3 = rl5Var.k;
                ArrayList arrayListF3 = cm5Var3.f(rl5Var.n());
                if (!arrayListF3.isEmpty()) {
                    lt3 lt3Var = pi3.a;
                    lt3 lt3Var2 = new lt3();
                    int size5 = arrayListF3.size();
                    qk5 qk5Var5 = null;
                    qk5 qk5Var6 = null;
                    for (int i12 = 0; i12 < size5; i12++) {
                        qs3 qs3Var4 = (qs3) arrayListF3.get(i12);
                        qk5 qk5VarD = qs3Var4.d();
                        if (qk5VarD != null) {
                            if (qk5Var5 == null) {
                                qk5Var5 = qk5VarD;
                            }
                            long j2 = qs3Var4.a;
                            int iC = lt3Var2.c(j2);
                            Object[] objArr = lt3Var2.c;
                            Object obj2 = objArr[iC];
                            lt3Var2.b[iC] = j2;
                            objArr[iC] = qk5VarD;
                            qk5Var6 = qk5VarD;
                        }
                    }
                    if (lt3Var2.e != 0) {
                        if (qk5Var5 != qk5Var6) {
                            qk5Var5.getClass();
                            pk5 pk5Var = qk5Var5.a;
                            qk5Var6.getClass();
                            qk5Var5 = new qk5(pk5Var, qk5Var6.b, false);
                        }
                        cm5Var3.k.setValue(lt3Var2);
                        rl5Var.n.A(qk5Var5);
                        rl5Var.B = null;
                        o32.a(rl5Var.r);
                        rl5Var.q(true);
                    }
                }
                return nm6Var;
        }
    }
}
