package com.aibrowser.runtime;

import android.os.Build;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wl7 {
    public static final mv0 a = new mv0(109456981, false, new xv0((byte) 2));
    public static final mv0 b = new mv0(-839139201, false, new xv0((byte) 3));
    public static final mv0 c = new mv0(633139392, false, new xv0((byte) 4));
    public static final mv0 d = new mv0(1942070360, false, new xv0((byte) 5));
    public static final mv0 e = new mv0(-1620415715, false, new xv0((byte) 6));
    public static final mv0 f = new mv0(1471790659, false, new nv0((byte) 27));

    /* JADX WARN: Code duplicated, block: B:117:0x02bf A[PHI: r14 r15
  0x02bf: PHI (r14v4 java.util.List) = (r14v3 java.util.List), (r14v5 java.util.List) binds: [B:103:0x0273, B:116:0x02bd] A[DONT_GENERATE, DONT_INLINE]
  0x02bf: PHI (r15v6 int) = (r15v5 int), (r15v7 int) binds: [B:103:0x0273, B:116:0x02bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:119:0x02c3 A[LOOP:3: B:102:0x0265->B:119:0x02c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:181:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:186:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:190:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:193:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:195:0x03f6 A[LOOP:5: B:194:0x03f4->B:195:0x03f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x0438  */
    /* JADX WARN: Code duplicated, block: B:206:0x043f  */
    /* JADX WARN: Code duplicated, block: B:208:0x0448  */
    /* JADX WARN: Code duplicated, block: B:232:0x02cb A[EDGE_INSN: B:232:0x02cb->B:121:0x02cb BREAK  A[LOOP:3: B:102:0x0265->B:119:0x02c3], SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:195:0x03f6, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r1v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1, types: [int] */
    /* JADX WARN: Type inference failed for: r38v12 */
    /* JADX WARN: Type inference failed for: r41v0, types: [android.view.ViewStructure] */
    public static final void a(ViewStructure viewStructure, i63 i63Var, AutofillId autofillId, String str, e15 e15Var) {
        ?? r38;
        long j;
        long j2;
        char c2;
        long j3;
        boolean zBooleanValue;
        oe oeVar;
        an anVar;
        pf pfVar;
        ke6 ke6Var;
        l75 l75Var;
        boolean z;
        v01 v01Var;
        Boolean bool;
        boolean z2;
        Integer num;
        Object obj;
        List list;
        Integer numValueOf;
        int i;
        int i2;
        int i3;
        int i4;
        ?? r15;
        String strJ;
        int size;
        String str2;
        int i5;
        String[] strArrB;
        String[] strArrB2;
        int i6;
        int i7;
        int i8;
        boolean z3;
        oe oeVar2;
        ke6 ke6Var2;
        an anVar2;
        pf pfVar2;
        l75 l75Var2;
        boolean z4;
        tm5 tm5Var = rm5.a;
        tm5 tm5Var2 = gm5.a;
        hm5 hm5VarW = i63Var.w();
        boolean z5 = true;
        if (hm5VarW != null) {
            du3 du3Var = hm5VarW.k;
            j = 128;
            Object[] objArr = du3Var.b;
            Object[] objArr2 = du3Var.c;
            long[] jArr = du3Var.a;
            j2 = 255;
            int length = jArr.length - 2;
            if (length >= 0) {
                zBooleanValue = true;
                int i9 = 0;
                oeVar2 = null;
                z = false;
                ke6Var2 = null;
                anVar2 = null;
                pfVar2 = null;
                v01Var = null;
                bool = null;
                l75Var2 = null;
                z2 = false;
                num = null;
                obj = null;
                c2 = 7;
                while (true) {
                    long j4 = jArr[i9];
                    j3 = -9187201950435737472L;
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i10 = 8 - ((~(i9 - length)) >>> 31);
                        int i11 = 0;
                        while (i11 < i10) {
                            if ((j4 & 255) < 128) {
                                int i12 = (i9 << 3) + i11;
                                Object obj2 = objArr[i12];
                                Object obj3 = objArr2[i12];
                                tm5 tm5Var3 = (tm5) obj2;
                                if (qp2.o(tm5Var3, rm5.s)) {
                                    obj3.getClass();
                                    oeVar2 = (oe) obj3;
                                } else if (qp2.o(tm5Var3, rm5.a)) {
                                    obj3.getClass();
                                    String str3 = (String) is0.F0((List) obj3);
                                    if (str3 != null) {
                                        viewStructure.setContentDescription(str3);
                                    }
                                } else if (qp2.o(tm5Var3, rm5.r)) {
                                    obj3.getClass();
                                    v01Var = (v01) obj3;
                                } else if (qp2.o(tm5Var3, rm5.t)) {
                                    obj3.getClass();
                                    pfVar2 = (pf) obj3;
                                } else if (qp2.o(tm5Var3, rm5.G)) {
                                    obj3.getClass();
                                    anVar2 = (an) obj3;
                                } else if (qp2.o(tm5Var3, rm5.l)) {
                                    obj3.getClass();
                                    viewStructure.setFocused(((Boolean) obj3).booleanValue());
                                } else if (qp2.o(tm5Var3, rm5.R)) {
                                    obj3.getClass();
                                    num = (Integer) obj3;
                                } else if (qp2.o(tm5Var3, rm5.N)) {
                                    z2 = z5;
                                } else if (qp2.o(tm5Var3, rm5.o)) {
                                    obj3.getClass();
                                    zBooleanValue = ((Boolean) obj3).booleanValue();
                                } else if (qp2.o(tm5Var3, rm5.z)) {
                                    obj3.getClass();
                                    l75Var2 = (l75) obj3;
                                } else if (qp2.o(tm5Var3, rm5.K)) {
                                    obj3.getClass();
                                    bool = (Boolean) obj3;
                                } else if (qp2.o(tm5Var3, rm5.L)) {
                                    obj3.getClass();
                                    ke6Var2 = (ke6) obj3;
                                } else if (qp2.o(tm5Var3, gm5.b)) {
                                    viewStructure.setClickable(z5);
                                } else if (qp2.o(tm5Var3, gm5.c)) {
                                    viewStructure.setLongClickable(z5);
                                } else if (qp2.o(tm5Var3, gm5.w)) {
                                    viewStructure.setFocusable(z5);
                                } else if (qp2.o(tm5Var3, gm5.k)) {
                                    z = z5;
                                }
                                z4 = z5;
                                if (Build.VERSION.SDK_INT >= 34 && qp2.o(tm5Var3, qp2.f)) {
                                    obj = obj3;
                                }
                            } else {
                                z4 = z5;
                            }
                            j4 >>= 8;
                            i11++;
                            z5 = z4;
                        }
                        z3 = z5;
                        z3 = z3;
                        if (i10 != 8) {
                            break;
                        }
                    } else {
                        z3 = z5 ? 1 : 0;
                    }
                    if (i9 == length) {
                        break;
                    }
                    i9++;
                    z5 = z3 ? 1 : 0;
                }
            } else {
                z3 = true;
                c2 = 7;
                j3 = -9187201950435737472L;
                zBooleanValue = true;
                oeVar2 = null;
                z = false;
                ke6Var2 = null;
                anVar2 = null;
                pfVar2 = null;
                v01Var = null;
                bool = null;
                l75Var2 = null;
                z2 = false;
                num = null;
                obj = null;
            }
            oeVar = oeVar2;
            ke6Var = ke6Var2;
            anVar = anVar2;
            pfVar = pfVar2;
            l75Var = l75Var2;
            r38 = z3;
        } else {
            r38 = 1;
            j = 128;
            j2 = 255;
            c2 = 7;
            j3 = -9187201950435737472L;
            zBooleanValue = true;
            oeVar = null;
            anVar = null;
            pfVar = null;
            ke6Var = null;
            l75Var = null;
            z = false;
            v01Var = null;
            bool = null;
            z2 = false;
            num = null;
            obj = null;
        }
        hm5 hm5VarW2 = i63Var.w();
        if (hm5VarW2 != null && hm5VarW2.m && !hm5VarW2.n) {
            hm5 hm5Var = new hm5();
            hm5Var.m = hm5VarW2.m;
            hm5Var.n = hm5VarW2.n;
            hm5Var.k.k(hm5VarW2.k);
            tt3 tt3Var = new tt3(((mu3) i63Var.n()).k.m);
            tt3Var.c(i63Var.n());
            while (tt3Var.j()) {
                i63 i63Var2 = (i63) tt3Var.l(tt3Var.b - 1);
                hm5 hm5VarW3 = i63Var2.w();
                if (hm5VarW3 != null && !hm5VarW3.m) {
                    hm5Var.c(hm5VarW3);
                    if (!hm5VarW3.n) {
                        tt3Var.c(i63Var2.n());
                    }
                }
            }
            hm5VarW2 = hm5Var;
        }
        if (hm5VarW2 != null) {
            du3 du3Var2 = hm5VarW2.k;
            Object[] objArr3 = du3Var2.b;
            Object[] objArr4 = du3Var2.c;
            long[] jArr2 = du3Var2.a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i13 = 8;
                list = null;
                int i14 = 0;
                while (true) {
                    long j5 = jArr2[i14];
                    long[] jArr3 = jArr2;
                    Object[] objArr5 = objArr3;
                    if ((((~j5) << c2) & j5 & j3) == j3) {
                        i6 = i14;
                        if (i6 != length2) {
                            break;
                            break;
                        } else {
                            i14 = i6 + 1;
                            objArr3 = objArr5;
                            jArr2 = jArr3;
                        }
                    } else {
                        int i15 = 8 - ((~(i14 - length2)) >>> 31);
                        int i16 = 0;
                        while (i16 < i15) {
                            if ((j5 & j2) < j) {
                                int i17 = (i14 << 3) + i16;
                                Object obj4 = objArr5[i17];
                                Object obj5 = objArr4[i17];
                                i8 = i13;
                                tm5 tm5Var4 = (tm5) obj4;
                                i7 = i16;
                                if (qp2.o(tm5Var4, rm5.j)) {
                                    viewStructure.setEnabled(false);
                                } else if (qp2.o(tm5Var4, rm5.C)) {
                                    obj5.getClass();
                                    list = (List) obj5;
                                }
                            } else {
                                i7 = i16;
                                i8 = i13;
                            }
                            j5 >>= i8;
                            i16 = i7 + 1;
                            i13 = i8;
                        }
                        if (i15 != i13) {
                            break;
                        }
                        i6 = i14;
                        if (i6 != length2) {
                            break;
                        }
                        i14 = i6 + 1;
                        objArr3 = objArr5;
                        jArr2 = jArr3;
                    }
                }
            } else {
                list = null;
            }
        } else {
            list = null;
        }
        Integer numValueOf2 = Integer.valueOf(i63Var.l);
        if (i63Var.u() == null) {
            numValueOf2 = null;
        }
        int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
        viewStructure.setAutofillId(autofillId, iIntValue);
        viewStructure.setId(iIntValue, str, null, null);
        if (oeVar != null) {
            numValueOf = Integer.valueOf(oeVar.a);
        } else if (z) {
            numValueOf = Integer.valueOf((int) r38);
        } else {
            numValueOf = ke6Var != null ? 2 : null;
        }
        if (numValueOf != null) {
            viewStructure.setAutofillType(numValueOf.intValue());
        }
        if (anVar != null) {
            viewStructure.setAutofillValue(AutofillValue.forText(d98.c(anVar.l)));
        }
        if (pfVar != null) {
            viewStructure.setAutofillValue(pfVar.a);
        }
        if (v01Var != null && (strArrB2 = pd8.b(v01Var)) != null) {
            viewStructure.setAutofillHints(strArrB2);
        }
        i63 i63Var3 = (i63) e15Var.a.b(i63Var.l);
        if (i63Var3 == null || i63Var3.q == -4) {
            i = 0;
        } else {
            ht3 ht3Var = e15Var.c;
            int iD = e15Var.d(i63Var3);
            long[] jArr4 = (long[]) ht3Var.b;
            long j6 = jArr4[iD];
            long j7 = jArr4[iD + 1];
            int i18 = (int) (j6 >> 32);
            int i19 = (int) j6;
            i = 0;
            viewStructure.setDimens(i18, i19, 0, 0, ((int) (j7 >> 32)) - i18, ((int) j7) - i19);
        }
        if (bool != null) {
            viewStructure.setSelected(bool.booleanValue());
        }
        if (ke6Var != null) {
            viewStructure.setCheckable(r38);
            viewStructure.setChecked(ke6Var == ke6.k ? 1 : i);
        } else if (bool != null && (l75Var == null || l75Var.a != 4)) {
            viewStructure.setCheckable(true);
            viewStructure.setChecked(bool.booleanValue());
        }
        v01.a.getClass();
        String str4 = (String) ix.J0(pd8.b(u01.b));
        if (v01Var != null && (strArrB = pd8.b(v01Var)) != null) {
            boolean zS0 = ix.s0(str4, strArrB);
            i2 = 1;
            if (zS0) {
                i3 = 1;
            }
            if (z2 && i3 == 0) {
                i4 = i;
            } else {
                i4 = i2;
            }
            if (i4 == 0 || zBooleanValue) {
                r15 = i2;
            } else {
                r15 = i;
            }
            viewStructure.setDataIsSensitive(r15);
            viewStructure.setVisibility(i63Var.P.d.h1() ? 4 : i);
            if (list != null) {
                size = list.size();
                str2 = "";
                for (i5 = i; i5 < size; i5++) {
                    str2 = ((Object) str2) + ((an) list.get(i5)).l + "\n";
                }
                viewStructure.setText(str2);
                viewStructure.setClassName("android.widget.TextView");
            }
            if (((mu3) i63Var.n()).isEmpty() && l75Var != null && (strJ = ip2.J(l75Var.a)) != null) {
                viewStructure.setClassName(strJ);
            }
            if (z) {
                viewStructure.setClassName("android.widget.EditText");
                if (num != null) {
                    viewStructure.setMaxTextLength(num.intValue());
                }
                if (i4 != 0) {
                    viewStructure.setInputType(129);
                }
            }
            if (Build.VERSION.SDK_INT >= 35 || obj == null) {
            }
            zu3.c();
            return;
        }
        i2 = 1;
        i3 = i;
        if (z2) {
            i4 = i2;
        } else {
            i4 = i2;
        }
        if (i4 == 0) {
            r15 = i2;
        } else {
            r15 = i2;
        }
        viewStructure.setDataIsSensitive(r15);
        viewStructure.setVisibility(i63Var.P.d.h1() ? 4 : i);
        if (list != null) {
            size = list.size();
            str2 = "";
            while (i5 < size) {
                str2 = ((Object) str2) + ((an) list.get(i5)).l + "\n";
            }
            viewStructure.setText(str2);
            viewStructure.setClassName("android.widget.TextView");
        }
        if (((mu3) i63Var.n()).isEmpty()) {
            viewStructure.setClassName(strJ);
        }
        if (z) {
            viewStructure.setClassName("android.widget.EditText");
            if (num != null) {
                viewStructure.setMaxTextLength(num.intValue());
            }
            if (i4 != 0) {
                viewStructure.setInputType(129);
            }
        }
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }
}
