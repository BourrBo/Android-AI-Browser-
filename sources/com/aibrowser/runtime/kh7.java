package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kh7 {
    public static final nr5 a;

    static {
        gh7 gh7Var = gh7.c;
        a = new nr5();
    }

    public static void a(int i, List list, ln3 ln3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        wf7 wf7Var = (wf7) ln3Var.l;
        int i2 = 0;
        if (!(list instanceof lg7)) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    wf7Var.o(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            wf7Var.n(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iB += wf7.b((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            wf7Var.p(iB);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                wf7Var.p((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        lg7 lg7Var = (lg7) list;
        if (!z) {
            while (i2 < lg7Var.m) {
                int iB2 = lg7Var.b(i2);
                wf7Var.o(i, (iB2 >> 31) ^ (iB2 + iB2));
                i2++;
            }
            return;
        }
        wf7Var.n(i, 2);
        int iB3 = 0;
        for (int i4 = 0; i4 < lg7Var.m; i4++) {
            int iB4 = lg7Var.b(i4);
            iB3 += wf7.b((iB4 >> 31) ^ (iB4 + iB4));
        }
        wf7Var.p(iB3);
        while (i2 < lg7Var.m) {
            int iB5 = lg7Var.b(i2);
            wf7Var.p((iB5 >> 31) ^ (iB5 + iB5));
            i2++;
        }
    }

    public static void b(int i, List list, ln3 ln3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        wf7 wf7Var = (wf7) ln3Var.l;
        int i2 = 0;
        if (!(list instanceof wg7)) {
            if (!z) {
                while (i2 < list.size()) {
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    wf7Var.q((jLongValue >> 63) ^ (jLongValue + jLongValue), i);
                    i2++;
                }
                return;
            }
            wf7Var.n(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iC += wf7.c((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            wf7Var.p(iC);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                wf7Var.r((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        wg7 wg7Var = (wg7) list;
        if (!z) {
            while (i2 < wg7Var.m) {
                long jB = wg7Var.b(i2);
                wf7Var.q((jB >> 63) ^ (jB + jB), i);
                i2++;
            }
            return;
        }
        wf7Var.n(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < wg7Var.m; i4++) {
            long jB2 = wg7Var.b(i4);
            iC2 += wf7.c((jB2 >> 63) ^ (jB2 + jB2));
        }
        wf7Var.p(iC2);
        while (i2 < wg7Var.m) {
            long jB3 = wg7Var.b(i2);
            wf7Var.r((jB3 >> 63) ^ (jB3 + jB3));
            i2++;
        }
    }

    public static void c(int i, List list, ln3 ln3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        wf7 wf7Var = (wf7) ln3Var.l;
        int i2 = 0;
        if (!(list instanceof lg7)) {
            if (!z) {
                while (i2 < list.size()) {
                    wf7Var.o(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wf7Var.n(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += wf7.b(((Integer) list.get(i3)).intValue());
            }
            wf7Var.p(iB);
            while (i2 < list.size()) {
                wf7Var.p(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        lg7 lg7Var = (lg7) list;
        if (!z) {
            while (i2 < lg7Var.m) {
                wf7Var.o(i, lg7Var.b(i2));
                i2++;
            }
            return;
        }
        wf7Var.n(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < lg7Var.m; i4++) {
            iB2 += wf7.b(lg7Var.b(i4));
        }
        wf7Var.p(iB2);
        while (i2 < lg7Var.m) {
            wf7Var.p(lg7Var.b(i2));
            i2++;
        }
    }

    public static void d(int i, List list, ln3 ln3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        wf7 wf7Var = (wf7) ln3Var.l;
        int i2 = 0;
        if (!(list instanceof wg7)) {
            if (!z) {
                while (i2 < list.size()) {
                    wf7Var.q(((Long) list.get(i2)).longValue(), i);
                    i2++;
                }
                return;
            }
            wf7Var.n(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += wf7.c(((Long) list.get(i3)).longValue());
            }
            wf7Var.p(iC);
            while (i2 < list.size()) {
                wf7Var.r(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        wg7 wg7Var = (wg7) list;
        if (!z) {
            while (i2 < wg7Var.m) {
                wf7Var.q(wg7Var.b(i2), i);
                i2++;
            }
            return;
        }
        wf7Var.n(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < wg7Var.m; i4++) {
            iC2 += wf7.c(wg7Var.b(i4));
        }
        wf7Var.p(iC2);
        while (i2 < wg7Var.m) {
            wf7Var.r(wg7Var.b(i2));
            i2++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof lg7)) {
            int iC = 0;
            while (i < size) {
                iC += wf7.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return iC;
        }
        lg7 lg7Var = (lg7) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += wf7.c(lg7Var.b(i));
            i++;
        }
        return iC2;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (wf7.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (wf7.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof lg7)) {
            int iC = 0;
            while (i < size) {
                iC += wf7.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return iC;
        }
        lg7 lg7Var = (lg7) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += wf7.c(lg7Var.b(i));
            i++;
        }
        return iC2;
    }

    public static int j(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wg7)) {
            int iC = 0;
            while (i < size) {
                iC += wf7.c(((Long) list.get(i)).longValue());
                i++;
            }
            return iC;
        }
        wg7 wg7Var = (wg7) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += wf7.c(wg7Var.b(i));
            i++;
        }
        return iC2;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof lg7)) {
            int iB = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iB += wf7.b((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iB;
        }
        lg7 lg7Var = (lg7) list;
        int iB2 = 0;
        while (i < size) {
            int iB3 = lg7Var.b(i);
            iB2 += wf7.b((iB3 >> 31) ^ (iB3 + iB3));
            i++;
        }
        return iB2;
    }

    public static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wg7)) {
            int iC = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iC += wf7.c((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iC;
        }
        wg7 wg7Var = (wg7) list;
        int iC2 = 0;
        while (i < size) {
            long jB = wg7Var.b(i);
            iC2 += wf7.c((jB >> 63) ^ (jB + jB));
            i++;
        }
        return iC2;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof lg7)) {
            int iB = 0;
            while (i < size) {
                iB += wf7.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return iB;
        }
        lg7 lg7Var = (lg7) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += wf7.b(lg7Var.b(i));
            i++;
        }
        return iB2;
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wg7)) {
            int iC = 0;
            while (i < size) {
                iC += wf7.c(((Long) list.get(i)).longValue());
                i++;
            }
            return iC;
        }
        wg7 wg7Var = (wg7) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += wf7.c(wg7Var.b(i));
            i++;
        }
        return iC2;
    }

    public static void o(Object obj, Object obj2) {
        mh7 mh7Var = ((hg7) obj2).zbb.a;
        if (mh7Var.isEmpty()) {
            return;
        }
        hg7 hg7Var = (hg7) obj;
        ag7 ag7VarClone = hg7Var.zbb;
        if (ag7VarClone.b) {
            ag7VarClone = ag7VarClone.clone();
            hg7Var.zbb = ag7VarClone;
        }
        if (mh7Var.l > 0) {
            ag7VarClone.g(mh7Var.c(0));
            throw null;
        }
        Iterator it = mh7Var.a().iterator();
        if (it.hasNext()) {
            ag7VarClone.g((Map.Entry) it.next());
            throw null;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void p(Object obj, Object obj2) {
        kg7 kg7Var = (kg7) obj;
        ph7 ph7Var = kg7Var.zbc;
        ph7 ph7Var2 = ((kg7) obj2).zbc;
        ph7 ph7Var3 = ph7.f;
        if (!ph7Var3.equals(ph7Var2)) {
            if (ph7Var3.equals(ph7Var)) {
                int i = ph7Var.a + ph7Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(ph7Var.b, i);
                System.arraycopy(ph7Var2.b, 0, iArrCopyOf, ph7Var.a, ph7Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(ph7Var.c, i);
                System.arraycopy(ph7Var2.c, 0, objArrCopyOf, ph7Var.a, ph7Var2.a);
                ph7Var = new ph7(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                ph7Var.getClass();
                if (!ph7Var2.equals(ph7Var3)) {
                    if (!ph7Var.e) {
                        throw new UnsupportedOperationException();
                    }
                    int i2 = ph7Var.a + ph7Var2.a;
                    ph7Var.e(i2);
                    System.arraycopy(ph7Var2.b, 0, ph7Var.b, ph7Var.a, ph7Var2.a);
                    System.arraycopy(ph7Var2.c, 0, ph7Var.c, ph7Var.a, ph7Var2.a);
                    ph7Var.a = i2;
                }
            }
        }
        kg7Var.zbc = ph7Var;
    }

    public static void q(int i, List list, ln3 ln3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        wf7 wf7Var = (wf7) ln3Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                wf7Var.p(i << 3);
                wf7Var.d(zBooleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        wf7Var.n(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        wf7Var.p(i3);
        while (i2 < list.size()) {
            wf7Var.d(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void r(int i, List list, ln3 ln3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        wf7 wf7Var = (wf7) ln3Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                wf7Var.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()), i);
                i2++;
            }
            return;
        }
        wf7Var.n(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        wf7Var.p(i3);
        while (i2 < list.size()) {
            wf7Var.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void s(int i, List list, ln3 ln3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        wf7 wf7Var = (wf7) ln3Var.l;
        int i2 = 0;
        if (!(list instanceof lg7)) {
            if (!z) {
                while (i2 < list.size()) {
                    wf7Var.k(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wf7Var.n(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += wf7.c(((Integer) list.get(i3)).intValue());
            }
            wf7Var.p(iC);
            while (i2 < list.size()) {
                wf7Var.l(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        lg7 lg7Var = (lg7) list;
        if (!z) {
            while (i2 < lg7Var.m) {
                wf7Var.k(i, lg7Var.b(i2));
                i2++;
            }
            return;
        }
        wf7Var.n(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < lg7Var.m; i4++) {
            iC2 += wf7.c(lg7Var.b(i4));
        }
        wf7Var.p(iC2);
        while (i2 < lg7Var.m) {
            wf7Var.l(lg7Var.b(i2));
            i2++;
        }
    }

    public static void t(int i, List list, ln3 ln3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        wf7 wf7Var = (wf7) ln3Var.l;
        int i2 = 0;
        if (!(list instanceof lg7)) {
            if (!z) {
                while (i2 < list.size()) {
                    wf7Var.g(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wf7Var.n(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            wf7Var.p(i3);
            while (i2 < list.size()) {
                wf7Var.h(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        lg7 lg7Var = (lg7) list;
        if (!z) {
            while (i2 < lg7Var.m) {
                wf7Var.g(i, lg7Var.b(i2));
                i2++;
            }
            return;
        }
        wf7Var.n(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < lg7Var.m; i6++) {
            lg7Var.b(i6);
            i5 += 4;
        }
        wf7Var.p(i5);
        while (i2 < lg7Var.m) {
            wf7Var.h(lg7Var.b(i2));
            i2++;
        }
    }

    public static void u(int i, List list, ln3 ln3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        wf7 wf7Var = (wf7) ln3Var.l;
        int i2 = 0;
        if (!(list instanceof wg7)) {
            if (!z) {
                while (i2 < list.size()) {
                    wf7Var.i(((Long) list.get(i2)).longValue(), i);
                    i2++;
                }
                return;
            }
            wf7Var.n(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            wf7Var.p(i3);
            while (i2 < list.size()) {
                wf7Var.j(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        wg7 wg7Var = (wg7) list;
        if (!z) {
            while (i2 < wg7Var.m) {
                wf7Var.i(wg7Var.b(i2), i);
                i2++;
            }
            return;
        }
        wf7Var.n(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < wg7Var.m; i6++) {
            wg7Var.b(i6);
            i5 += 8;
        }
        wf7Var.p(i5);
        while (i2 < wg7Var.m) {
            wf7Var.j(wg7Var.b(i2));
            i2++;
        }
    }

    public static void v(int i, List list, ln3 ln3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        wf7 wf7Var = (wf7) ln3Var.l;
        int i2 = 0;
        if (!(list instanceof cg7)) {
            if (!z) {
                while (i2 < list.size()) {
                    wf7Var.g(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            wf7Var.n(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            wf7Var.p(i3);
            while (i2 < list.size()) {
                wf7Var.h(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        cg7 cg7Var = (cg7) list;
        if (!z) {
            while (i2 < cg7Var.m) {
                cg7Var.c(i2);
                wf7Var.g(i, Float.floatToRawIntBits(cg7Var.l[i2]));
                i2++;
            }
            return;
        }
        wf7Var.n(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < cg7Var.m; i6++) {
            cg7Var.c(i6);
            float f = cg7Var.l[i6];
            i5 += 4;
        }
        wf7Var.p(i5);
        while (i2 < cg7Var.m) {
            cg7Var.c(i2);
            wf7Var.h(Float.floatToRawIntBits(cg7Var.l[i2]));
            i2++;
        }
    }

    public static void w(int i, List list, ln3 ln3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        wf7 wf7Var = (wf7) ln3Var.l;
        int i2 = 0;
        if (!(list instanceof lg7)) {
            if (!z) {
                while (i2 < list.size()) {
                    wf7Var.k(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wf7Var.n(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += wf7.c(((Integer) list.get(i3)).intValue());
            }
            wf7Var.p(iC);
            while (i2 < list.size()) {
                wf7Var.l(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        lg7 lg7Var = (lg7) list;
        if (!z) {
            while (i2 < lg7Var.m) {
                wf7Var.k(i, lg7Var.b(i2));
                i2++;
            }
            return;
        }
        wf7Var.n(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < lg7Var.m; i4++) {
            iC2 += wf7.c(lg7Var.b(i4));
        }
        wf7Var.p(iC2);
        while (i2 < lg7Var.m) {
            wf7Var.l(lg7Var.b(i2));
            i2++;
        }
    }

    public static void x(int i, List list, ln3 ln3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        wf7 wf7Var = (wf7) ln3Var.l;
        int i2 = 0;
        if (!(list instanceof wg7)) {
            if (!z) {
                while (i2 < list.size()) {
                    wf7Var.q(((Long) list.get(i2)).longValue(), i);
                    i2++;
                }
                return;
            }
            wf7Var.n(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += wf7.c(((Long) list.get(i3)).longValue());
            }
            wf7Var.p(iC);
            while (i2 < list.size()) {
                wf7Var.r(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        wg7 wg7Var = (wg7) list;
        if (!z) {
            while (i2 < wg7Var.m) {
                wf7Var.q(wg7Var.b(i2), i);
                i2++;
            }
            return;
        }
        wf7Var.n(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < wg7Var.m; i4++) {
            iC2 += wf7.c(wg7Var.b(i4));
        }
        wf7Var.p(iC2);
        while (i2 < wg7Var.m) {
            wf7Var.r(wg7Var.b(i2));
            i2++;
        }
    }

    public static void y(int i, List list, ln3 ln3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        wf7 wf7Var = (wf7) ln3Var.l;
        int i2 = 0;
        if (!(list instanceof lg7)) {
            if (!z) {
                while (i2 < list.size()) {
                    wf7Var.g(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wf7Var.n(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            wf7Var.p(i3);
            while (i2 < list.size()) {
                wf7Var.h(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        lg7 lg7Var = (lg7) list;
        if (!z) {
            while (i2 < lg7Var.m) {
                wf7Var.g(i, lg7Var.b(i2));
                i2++;
            }
            return;
        }
        wf7Var.n(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < lg7Var.m; i6++) {
            lg7Var.b(i6);
            i5 += 4;
        }
        wf7Var.p(i5);
        while (i2 < lg7Var.m) {
            wf7Var.h(lg7Var.b(i2));
            i2++;
        }
    }

    public static void z(int i, List list, ln3 ln3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        wf7 wf7Var = (wf7) ln3Var.l;
        int i2 = 0;
        if (!(list instanceof wg7)) {
            if (!z) {
                while (i2 < list.size()) {
                    wf7Var.i(((Long) list.get(i2)).longValue(), i);
                    i2++;
                }
                return;
            }
            wf7Var.n(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            wf7Var.p(i3);
            while (i2 < list.size()) {
                wf7Var.j(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        wg7 wg7Var = (wg7) list;
        if (!z) {
            while (i2 < wg7Var.m) {
                wf7Var.i(wg7Var.b(i2), i);
                i2++;
            }
            return;
        }
        wf7Var.n(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < wg7Var.m; i6++) {
            wg7Var.b(i6);
            i5 += 8;
        }
        wf7Var.p(i5);
        while (i2 < wg7Var.m) {
            wf7Var.j(wg7Var.b(i2));
            i2++;
        }
    }
}
