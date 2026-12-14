package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rn7 {
    public static final oz5 a;
    public static oz5 b;

    static {
        Object obj = null;
        a = new oz5(obj, obj, obj, (byte) 17);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0066 A[PHI: r2
  0x0066: PHI (r2v6 int) = (r2v5 int), (r2v5 int), (r2v13 int) binds: [B:32:0x006a, B:37:0x0077, B:29:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object a(wg4 wg4Var, s85 s85Var, int i, ce3 ce3Var, h11 h11Var) {
        n85 n85Var;
        int i2;
        int iMax;
        int i3;
        int i4 = i;
        if (h11Var instanceof n85) {
            n85Var = (n85) h11Var;
            int i5 = n85Var.o;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                n85Var.o = i5 - Integer.MIN_VALUE;
            } else {
                n85Var = new n85(h11Var);
            }
        } else {
            n85Var = new n85(h11Var);
        }
        Object objF = n85Var.n;
        int i6 = n85Var.o;
        Integer num = null;
        if (i6 == 0) {
            et2.M(objF);
            Integer num2 = (Integer) wg4Var.a();
            int iIntValue = num2 != null ? num2.intValue() : 0;
            boolean z = wg4Var instanceof ug4;
            if (z) {
                i2 = ((ug4) wg4Var).a;
                if (iIntValue < i2) {
                    i2 = iIntValue;
                }
            } else {
                i2 = wg4Var.a;
            }
            if (z) {
                int i7 = ((ug4) wg4Var).a;
                if (iIntValue < i7) {
                    iMax = 0;
                } else {
                    iIntValue -= i7;
                    iMax = iIntValue;
                }
            } else if (wg4Var instanceof tg4) {
                iMax = iIntValue;
            } else {
                if (!(wg4Var instanceof vg4)) {
                    bv1.p();
                    return null;
                }
                int i8 = i4 - ((vg4) wg4Var).a;
                if (iIntValue >= i8) {
                    iMax = Math.max(0, i8);
                } else {
                    iMax = iIntValue;
                }
            }
            int i9 = i2 + iMax > i4 ? i4 - iMax : i2;
            Object s85Var2 = new s85("SELECT * FROM ( " + s85Var.a + " ) LIMIT " + i2 + " OFFSET " + iMax, s85Var.b);
            Object num3 = new Integer(i9);
            n85Var.k = i4;
            n85Var.l = i2;
            n85Var.m = iMax;
            n85Var.o = 1;
            objF = ce3Var.f(s85Var2, num3, n85Var);
            Object obj = e31.k;
            if (objF == obj) {
                return obj;
            }
            i3 = i2;
        } else {
            if (i6 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iMax = n85Var.m;
            i3 = n85Var.l;
            i4 = n85Var.k;
            et2.M(objF);
        }
        int i10 = iMax;
        List list = (List) objF;
        int size = list.size() + i10;
        Integer num4 = (list.isEmpty() || list.size() < i3 || size >= i4) ? null : new Integer(size);
        if (i10 > 0 && !list.isEmpty()) {
            num = new Integer(i10);
        }
        return new zg4(list, num, num4, i10, Math.max(0, i4 - size));
    }
}
