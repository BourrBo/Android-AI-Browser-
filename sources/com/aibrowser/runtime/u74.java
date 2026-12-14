package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class u74 implements am3 {
    public final k82 a;
    public final boolean b;
    public final x86 c;
    public final u86 d;
    public final se4 e;
    public final float f;

    public u74(k82 k82Var, boolean z, x86 x86Var, u86 u86Var, se4 se4Var, float f) {
        this.a = k82Var;
        this.b = z;
        this.c = x86Var;
        this.d = u86Var;
        this.e = se4Var;
        this.f = f;
    }

    public static final int j(int i, u74 u74Var, int i2, int i3, um4 um4Var, um4 um4Var2) {
        if (u74Var.b) {
            i3 = Math.round(((i2 - um4Var2.l) / 2.0f) * 1.0f);
        }
        return Math.max(i + i3, (um4Var != null ? um4Var.l : 0) / 2);
    }

    @Override // com.aibrowser.runtime.am3
    public final int a(jp2 jp2Var, List list, int i) {
        return h(jp2Var, list, i, new xv0((byte) 24));
    }

    public final int b(wc1 wc1Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, float f) {
        int[] iArr = {i7, i3, i4, qu2.y(f, i6, 0)};
        for (int i9 = 0; i9 < 4; i9++) {
            i5 = Math.max(i5, iArr[i9]);
        }
        se4 se4Var = this.e;
        float fM0 = wc1Var.m0(se4Var.c());
        return uz0.f(j, Math.max(i, Math.max(i2, rl3.U(qu2.x(fM0, Math.max(fM0, i6 / 2.0f), f) + i5 + wc1Var.m0(se4Var.a())))) + i8);
    }

    @Override // com.aibrowser.runtime.am3
    public final int c(jp2 jp2Var, List list, int i) {
        return h(jp2Var, list, i, new xv0((byte) 26));
    }

    @Override // com.aibrowser.runtime.am3
    public final int d(jp2 jp2Var, List list, int i) {
        return f(jp2Var, list, i, new xv0((byte) 25));
    }

    public final int e(wc1 wc1Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, float f) {
        int i8 = i3 + i4;
        int iMax = Math.max(i5 + i8, Math.max(i7 + i8, qu2.y(f, i6, 0))) + i + i2;
        se4 se4Var = this.e;
        p53 p53Var = p53.k;
        return uz0.g(j, Math.max(iMax, rl3.U((i6 + wc1Var.m0(se4Var.b(p53Var) + se4Var.d(p53Var))) * f)));
    }

    public final int f(jp2 jp2Var, List list, int i, o82 o82Var) {
        Object obj;
        int iM;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int iIntValue4;
        Object obj6;
        Object obj7;
        u74 u74Var = this;
        float fA = u74Var.d.a();
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (qp2.o(hq2.v((vl3) obj), "Leading")) {
                break;
            }
            i2++;
        }
        vl3 vl3Var = (vl3) obj;
        if (vl3Var != null) {
            iM = hq2.M(i, vl3Var.w(Integer.MAX_VALUE));
            iIntValue = ((Number) o82Var.invoke(vl3Var, Integer.valueOf(i))).intValue();
        } else {
            iM = i;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i3);
            if (qp2.o(hq2.v((vl3) obj2), "Trailing")) {
                break;
            }
            i3++;
        }
        vl3 vl3Var2 = (vl3) obj2;
        if (vl3Var2 != null) {
            iM = hq2.M(iM, vl3Var2.w(Integer.MAX_VALUE));
            iIntValue2 = ((Number) o82Var.invoke(vl3Var2, Integer.valueOf(i))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i4);
            if (qp2.o(hq2.v((vl3) obj3), "Label")) {
                break;
            }
            i4++;
        }
        Object obj8 = (vl3) obj3;
        int iIntValue5 = obj8 != null ? ((Number) o82Var.invoke(obj8, Integer.valueOf(qu2.y(fA, iM, i)))).intValue() : 0;
        int size4 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i5);
            if (qp2.o(hq2.v((vl3) obj4), "Prefix")) {
                break;
            }
            i5++;
        }
        vl3 vl3Var3 = (vl3) obj4;
        if (vl3Var3 != null) {
            iIntValue3 = ((Number) o82Var.invoke(vl3Var3, Integer.valueOf(iM))).intValue();
            iM = hq2.M(iM, vl3Var3.w(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i6);
            if (qp2.o(hq2.v((vl3) obj5), "Suffix")) {
                break;
            }
            i6++;
        }
        vl3 vl3Var4 = (vl3) obj5;
        if (vl3Var4 != null) {
            iIntValue4 = ((Number) o82Var.invoke(vl3Var4, Integer.valueOf(iM))).intValue();
            iM = hq2.M(iM, vl3Var4.w(Integer.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj9 = list.get(i7);
            if (qp2.o(hq2.v((vl3) obj9), "TextField")) {
                int iIntValue6 = ((Number) o82Var.invoke(obj9, Integer.valueOf(iM))).intValue();
                int size7 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i8);
                    if (qp2.o(hq2.v((vl3) obj6), "Hint")) {
                        break;
                    }
                    i8++;
                }
                Object obj10 = (vl3) obj6;
                int iIntValue7 = obj10 != null ? ((Number) o82Var.invoke(obj10, Integer.valueOf(iM))).intValue() : 0;
                int size8 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i9);
                    if (qp2.o(hq2.v((vl3) obj7), "Supporting")) {
                        break;
                    }
                    i9++;
                }
                Object obj11 = (vl3) obj7;
                return u74Var.b(jp2Var, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue6, iIntValue5, iIntValue7, obj11 != null ? ((Number) o82Var.invoke(obj11, Integer.valueOf(i))).intValue() : 0, uz0.b(0, 0, 0, 0, 15), fA);
            }
            i7++;
            iIntValue4 = iIntValue4;
            u74Var = this;
            iIntValue3 = iIntValue3;
        }
        bg3.b("Collection contains no element matching the predicate.");
        lw.m();
        return 0;
    }

    @Override // com.aibrowser.runtime.am3
    public final int g(jp2 jp2Var, List list, int i) {
        return f(jp2Var, list, i, new xv0((byte) 23));
    }

    public final int h(jp2 jp2Var, List list, int i, o82 o82Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (qp2.o(hq2.v((vl3) obj7), "TextField")) {
                int iIntValue = ((Number) o82Var.invoke(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (qp2.o(hq2.v((vl3) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                vl3 vl3Var = (vl3) obj2;
                int iIntValue2 = vl3Var != null ? ((Number) o82Var.invoke(vl3Var, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (qp2.o(hq2.v((vl3) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                vl3 vl3Var2 = (vl3) obj3;
                int iIntValue3 = vl3Var2 != null ? ((Number) o82Var.invoke(vl3Var2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (qp2.o(hq2.v((vl3) obj4), "Leading")) {
                        break;
                    }
                    i5++;
                }
                vl3 vl3Var3 = (vl3) obj4;
                int iIntValue4 = vl3Var3 != null ? ((Number) o82Var.invoke(vl3Var3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (qp2.o(hq2.v((vl3) obj5), "Prefix")) {
                        break;
                    }
                    i6++;
                }
                vl3 vl3Var4 = (vl3) obj5;
                int iIntValue5 = vl3Var4 != null ? ((Number) o82Var.invoke(vl3Var4, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (qp2.o(hq2.v((vl3) obj6), "Suffix")) {
                        break;
                    }
                    i7++;
                }
                vl3 vl3Var5 = (vl3) obj6;
                int iIntValue6 = vl3Var5 != null ? ((Number) o82Var.invoke(vl3Var5, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    Object obj8 = list.get(i8);
                    if (qp2.o(hq2.v((vl3) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                vl3 vl3Var6 = (vl3) obj;
                return e(jp2Var, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, vl3Var6 != null ? ((Number) o82Var.invoke(vl3Var6, Integer.valueOf(i))).intValue() : 0, uz0.b(0, 0, 0, 0, 15), this.d.a());
            }
        }
        bg3.b("Collection contains no element matching the predicate.");
        lw.m();
        return 0;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v17 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // com.aibrowser.runtime.am3
    public final com.aibrowser.runtime.bm3 i(com.aibrowser.runtime.cm3 r44, java.util.List r45, long r46) {
        /*
            Method dump skipped, instruction units count: 1133
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.u74.i(com.aibrowser.runtime.cm3, java.util.List, long):com.aibrowser.runtime.bm3");
    }
}
