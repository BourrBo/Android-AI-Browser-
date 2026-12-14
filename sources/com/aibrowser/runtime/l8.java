package com.aibrowser.runtime;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class l8 {
    public static /* synthetic */ boolean a(int i) {
        if (i == 1 || i == 2) {
            return false;
        }
        if (i == 3 || i == 4) {
            return true;
        }
        throw null;
    }

    public static int b(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int c(int i, int i2, k82 k82Var) {
        return (k82Var.hashCode() + i) * i2;
    }

    public static int d(z72 z72Var, int i, int i2) {
        return (z72Var.hashCode() + i) * i2;
    }

    public static ci0 e(String str, String str2) {
        new ci0(str, true);
        return new ci0(str2, true);
    }

    public static ci0 f(String str, String str2, String str3) {
        new ci0(str, true);
        new ci0(str2, true);
        return new ci0(str3, true);
    }

    public static ClassCastException g(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static String h(z92 z92Var, int i, int i2, z92 z92Var2, boolean z) {
        z92Var.W(i);
        String strB = ao2.B(i2, z92Var2);
        z92Var.p(z);
        return strB;
    }

    public static String i(String str, zz1 zz1Var, String str2) {
        return str + zz1Var + str2;
    }

    public static String j(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static String k(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder l(String str, aj6 aj6Var, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(aj6Var);
        sb.append(str2);
        return sb;
    }

    public static void m(long j, StringBuilder sb, String str) {
        sb.append((Object) ps0.h(j));
        sb.append(str);
    }

    public static /* synthetic */ void n(iv1 iv1Var, Object obj, gi3 gi3Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = iv1.q;
        while (!atomicReferenceFieldUpdater.compareAndSet(iv1Var, obj, gi3Var) && atomicReferenceFieldUpdater.get(iv1Var) == obj) {
        }
    }

    public static void o(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static /* synthetic */ boolean p(rd0 rd0Var, kp3 kp3Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = rd0.s;
        while (!atomicReferenceFieldUpdater.compareAndSet(rd0Var, null, kp3Var)) {
            if (atomicReferenceFieldUpdater.get(rd0Var) != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean q(rd0 rd0Var, yj5 yj5Var, sn0 sn0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = rd0.r;
        while (!atomicReferenceFieldUpdater.compareAndSet(rd0Var, yj5Var, sn0Var)) {
            if (atomicReferenceFieldUpdater.get(rd0Var) != yj5Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean r(rd0 rd0Var, yj5 yj5Var, yj5 yj5Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = rd0.r;
        while (!atomicReferenceFieldUpdater.compareAndSet(rd0Var, yj5Var, yj5Var2)) {
            if (atomicReferenceFieldUpdater.get(rd0Var) != yj5Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean s(rd0 rd0Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = rd0.s;
        while (!atomicReferenceFieldUpdater.compareAndSet(rd0Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(rd0Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean t(jy0 jy0Var, Object obj, jy0 jy0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = jy0.k;
        while (!atomicReferenceFieldUpdater.compareAndSet(jy0Var, obj, jy0Var2)) {
            if (atomicReferenceFieldUpdater.get(jy0Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean u(iv1 iv1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = iv1.q;
        nv5 nv5Var = ds3.k;
        while (!atomicReferenceFieldUpdater.compareAndSet(iv1Var, null, nv5Var)) {
            if (atomicReferenceFieldUpdater.get(iv1Var) != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean v(iv1 iv1Var, Object obj, gi3 gi3Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = iv1.q;
        while (!atomicReferenceFieldUpdater.compareAndSet(iv1Var, obj, gi3Var)) {
            if (atomicReferenceFieldUpdater.get(iv1Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean w(iv1 iv1Var, Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = iv1.q;
        while (!atomicReferenceFieldUpdater.compareAndSet(iv1Var, null, runnable)) {
            if (atomicReferenceFieldUpdater.get(iv1Var) != null) {
                return false;
            }
        }
        return true;
    }

    public static boolean x(String str, String str2, Bundle bundle) {
        bundle.getClass();
        str.getClass();
        return bundle.containsKey(str2);
    }

    public static /* synthetic */ String y(int i) {
        if (i == 1) {
            return "DECLARATION";
        }
        if (i == 2) {
            return "FAKE_OVERRIDE";
        }
        if (i != 3) {
            return i != 4 ? "null" : "SYNTHESIZED";
        }
        return "DELEGATION";
    }

    public static /* synthetic */ int z(String str) {
        if (str == null) {
            zu3.f("Name is null");
            return 0;
        }
        if (str.equals("TTF")) {
            return 1;
        }
        if (str.equals("OTF")) {
            return 2;
        }
        if (str.equals("PFB")) {
            return 3;
        }
        lw.n("No enum constant com.tom_roush.pdfbox.pdmodel.font.FontFormat.".concat(str));
        return 0;
    }
}
