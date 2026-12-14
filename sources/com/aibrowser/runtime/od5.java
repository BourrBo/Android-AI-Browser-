package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class od5 {
    public static final Class a;
    public static final rm6 b;
    public static final rm6 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        lx4 lx4Var = lx4.c;
        rm6 rm6Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            lx4 lx4Var2 = lx4.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                rm6Var = (rm6) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = rm6Var;
        c = new rm6();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += bs0.j(((Integer) list.get(i)).intValue());
        }
        return iJ;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (bs0.h(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (bs0.h(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += bs0.j(((Integer) list.get(i)).intValue());
        }
        return iJ;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += bs0.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static int f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            int iIntValue = ((Integer) list.get(i2)).intValue();
            i += bs0.i((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return i;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iJ += bs0.j((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iJ;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += bs0.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += bs0.j(((Long) list.get(i)).longValue());
        }
        return iJ;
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
    public static void k(rm6 rm6Var, Object obj, Object obj2) {
        rm6Var.getClass();
        ra2 ra2Var = (ra2) obj;
        qm6 qm6Var = ra2Var.unknownFields;
        qm6 qm6Var2 = ((ra2) obj2).unknownFields;
        qm6 qm6Var3 = qm6.f;
        if (!qm6Var3.equals(qm6Var2)) {
            if (qm6Var3.equals(qm6Var)) {
                int i = qm6Var.a + qm6Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(qm6Var.b, i);
                System.arraycopy(qm6Var2.b, 0, iArrCopyOf, qm6Var.a, qm6Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(qm6Var.c, i);
                System.arraycopy(qm6Var2.c, 0, objArrCopyOf, qm6Var.a, qm6Var2.a);
                qm6Var = new qm6(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                qm6Var.getClass();
                if (!qm6Var2.equals(qm6Var3)) {
                    if (!qm6Var.e) {
                        throw new UnsupportedOperationException();
                    }
                    int i2 = qm6Var.a + qm6Var2.a;
                    qm6Var.a(i2);
                    System.arraycopy(qm6Var2.b, 0, qm6Var.b, qm6Var.a, qm6Var2.a);
                    System.arraycopy(qm6Var2.c, 0, qm6Var.c, qm6Var.a, qm6Var2.a);
                    qm6Var.a = i2;
                }
            }
        }
        ra2Var.unknownFields = qm6Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, d45 d45Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bs0 bs0Var = (bs0) d45Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bs0Var.o(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        bs0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        bs0Var.D(i3);
        while (i2 < list.size()) {
            bs0Var.m(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, d45 d45Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bs0 bs0Var = (bs0) d45Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                bs0Var.getClass();
                bs0Var.t(Double.doubleToRawLongBits(dDoubleValue), i);
                i2++;
            }
            return;
        }
        bs0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        bs0Var.D(i3);
        while (i2 < list.size()) {
            bs0Var.u(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, d45 d45Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bs0 bs0Var = (bs0) d45Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bs0Var.v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bs0Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += bs0.j(((Integer) list.get(i3)).intValue());
        }
        bs0Var.D(iJ);
        while (i2 < list.size()) {
            bs0Var.w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void p(int i, List list, d45 d45Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bs0 bs0Var = (bs0) d45Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bs0Var.r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bs0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        bs0Var.D(i3);
        while (i2 < list.size()) {
            bs0Var.s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, d45 d45Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bs0 bs0Var = (bs0) d45Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bs0Var.t(((Long) list.get(i2)).longValue(), i);
                i2++;
            }
            return;
        }
        bs0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        bs0Var.D(i3);
        while (i2 < list.size()) {
            bs0Var.u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void r(int i, List list, d45 d45Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bs0 bs0Var = (bs0) d45Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float fFloatValue = ((Float) list.get(i2)).floatValue();
                bs0Var.getClass();
                bs0Var.r(i, Float.floatToRawIntBits(fFloatValue));
                i2++;
            }
            return;
        }
        bs0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        bs0Var.D(i3);
        while (i2 < list.size()) {
            bs0Var.s(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, d45 d45Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bs0 bs0Var = (bs0) d45Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bs0Var.v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bs0Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += bs0.j(((Integer) list.get(i3)).intValue());
        }
        bs0Var.D(iJ);
        while (i2 < list.size()) {
            bs0Var.w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, d45 d45Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bs0 bs0Var = (bs0) d45Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bs0Var.E(((Long) list.get(i2)).longValue(), i);
                i2++;
            }
            return;
        }
        bs0Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += bs0.j(((Long) list.get(i3)).longValue());
        }
        bs0Var.D(iJ);
        while (i2 < list.size()) {
            bs0Var.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, d45 d45Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bs0 bs0Var = (bs0) d45Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bs0Var.r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bs0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        bs0Var.D(i3);
        while (i2 < list.size()) {
            bs0Var.s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, d45 d45Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bs0 bs0Var = (bs0) d45Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bs0Var.t(((Long) list.get(i2)).longValue(), i);
                i2++;
            }
            return;
        }
        bs0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        bs0Var.D(i3);
        while (i2 < list.size()) {
            bs0Var.u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, d45 d45Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bs0 bs0Var = (bs0) d45Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                bs0Var.C(i, (iIntValue >> 31) ^ (iIntValue << 1));
                i2++;
            }
            return;
        }
        bs0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int iIntValue2 = ((Integer) list.get(i4)).intValue();
            i3 += bs0.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        bs0Var.D(i3);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            bs0Var.D((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i2++;
        }
    }

    public static void x(int i, List list, d45 d45Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bs0 bs0Var = (bs0) d45Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                bs0Var.E((jLongValue >> 63) ^ (jLongValue << 1), i);
                i2++;
            }
            return;
        }
        bs0Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iJ += bs0.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        bs0Var.D(iJ);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            bs0Var.F((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i2++;
        }
    }

    public static void y(int i, List list, d45 d45Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bs0 bs0Var = (bs0) d45Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bs0Var.C(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bs0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += bs0.i(((Integer) list.get(i4)).intValue());
        }
        bs0Var.D(i3);
        while (i2 < list.size()) {
            bs0Var.D(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, d45 d45Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bs0 bs0Var = (bs0) d45Var.l;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bs0Var.E(((Long) list.get(i2)).longValue(), i);
                i2++;
            }
            return;
        }
        bs0Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += bs0.j(((Long) list.get(i3)).longValue());
        }
        bs0Var.D(iJ);
        while (i2 < list.size()) {
            bs0Var.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static Object j(Object obj, int i, mx4 mx4Var, Object obj2, rm6 rm6Var) {
        return obj2;
    }
}
