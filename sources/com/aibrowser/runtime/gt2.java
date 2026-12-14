package com.aibrowser.runtime;

import android.content.res.TypedArray;
import android.view.View;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class gt2 {
    public static /* synthetic */ boolean A(zm5 zm5Var, yj5 yj5Var, yj5 yj5Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zm5.m;
        while (!atomicReferenceFieldUpdater.compareAndSet(zm5Var, yj5Var, yj5Var2)) {
            if (atomicReferenceFieldUpdater.get(zm5Var) != yj5Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ String B(int i) {
        switch (i) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return "NAME";
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return "STRING";
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return "NUMBER";
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return "BOOLEAN";
            case lo8.a /* 9 */:
                return "NULL";
            case lo8.b /* 10 */:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String C(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "STRING";
            case 3:
                return "NAME";
            case 4:
                return "LITERAL";
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return "REAL";
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return "INTEGER";
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return "START_ARRAY";
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return "END_ARRAY";
            case lo8.a /* 9 */:
                return "START_PROC";
            case lo8.b /* 10 */:
                return "END_PROC";
            case 11:
                return "START_DICT";
            case lo8.c /* 12 */:
                return "END_DICT";
            case 13:
                return "CHARSTRING";
            default:
                return "null";
        }
    }

    public static /* synthetic */ byte a(int i) {
        if (i == 1) {
            return (byte) 0;
        }
        if (i == 2) {
            return (byte) 1;
        }
        if (i == 3) {
            return (byte) 2;
        }
        if (i == 4) {
            return (byte) 4;
        }
        throw null;
    }

    public static /* synthetic */ String b(int i) {
        if (i == 1) {
            return "AbsoluteColorimetric";
        }
        if (i == 2) {
            return "RelativeColorimetric";
        }
        if (i == 3) {
            return "Saturation";
        }
        if (i == 4) {
            return "Perceptual";
        }
        throw null;
    }

    public static int c(int i, int i2, int i3) {
        return wf7.b(i) + i2 + i3;
    }

    public static int d(int i, int i2, int i3, int i4) {
        return wf7.b(i) + i2 + i3 + i4;
    }

    public static int e(int i, int i2, List list) {
        return (list.hashCode() + i) * i2;
    }

    public static int f(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static int g(long j, int i, int i2) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static int h(jc6 jc6Var, int i, int i2) {
        return (jc6Var.hashCode() + i) * i2;
    }

    public static String i(g35 g35Var, Class cls, StringBuilder sb) {
        sb.append(g35Var.b(cls));
        return sb.toString();
    }

    public static String j(String str, long j) {
        return str + j;
    }

    public static String k(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static /* synthetic */ void l() {
    }

    public static void m(int i, int i2, int i3, int i4, int i5) {
        no8.a(i);
        no8.a(i2);
        no8.a(i3);
        no8.a(i4);
        no8.a(i5);
    }

    public static /* synthetic */ void n(View view) {
        throw new ClassCastException();
    }

    public static /* synthetic */ void o(kt2 kt2Var, Object obj, yj2 yj2Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kt2.k;
        while (!atomicReferenceFieldUpdater.compareAndSet(kt2Var, obj, yj2Var) && atomicReferenceFieldUpdater.get(kt2Var) == obj) {
        }
    }

    public static /* synthetic */ void p(ei3 ei3Var, gi3 gi3Var, gi3 gi3Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ei3.a;
        while (!atomicReferenceFieldUpdater.compareAndSet(ei3Var, gi3Var, gi3Var2) && atomicReferenceFieldUpdater.get(ei3Var) == gi3Var) {
        }
    }

    public static /* synthetic */ void q(gi3 gi3Var, gi3 gi3Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = gi3.e;
        while (!atomicReferenceFieldUpdater.compareAndSet(gi3Var, null, gi3Var2) && atomicReferenceFieldUpdater.get(gi3Var) == null) {
        }
    }

    public static /* synthetic */ void r(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            } else {
                zu3.m();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static /* synthetic */ void s(Object obj) {
        throw new ClassCastException();
    }

    public static /* synthetic */ boolean t(zm5 zm5Var, yj5 yj5Var, yj5 yj5Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zm5.o;
        while (!atomicReferenceFieldUpdater.compareAndSet(zm5Var, yj5Var, yj5Var2)) {
            if (atomicReferenceFieldUpdater.get(zm5Var) != yj5Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean u(Object obj, j56 j56Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = yx6.b;
        while (!atomicReferenceFieldUpdater.compareAndSet(obj, j56Var, null)) {
            if (atomicReferenceFieldUpdater.get(obj) != j56Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean v(AtomicReference atomicReference, tu3 tu3Var, tu3 tu3Var2) {
        while (!atomicReference.compareAndSet(tu3Var, tu3Var2)) {
            if (atomicReference.get() != tu3Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean w(AtomicReferenceArray atomicReferenceArray, int i, j56 j56Var) {
        while (!atomicReferenceArray.compareAndSet(i, j56Var, null)) {
            if (atomicReferenceArray.get(i) != j56Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean x(AtomicReferenceArray atomicReferenceArray, int i, Object obj) {
        while (!atomicReferenceArray.compareAndSet(i, null, obj)) {
            if (atomicReferenceArray.get(i) != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean y(AtomicReferenceArray atomicReferenceArray, int i, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i, obj, obj2)) {
            if (atomicReferenceArray.get(i) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ void z(Object obj) throws Exception {
        boolean zIsTerminated;
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (!(obj instanceof ExecutorService)) {
            if (obj instanceof TypedArray) {
                ((TypedArray) obj).recycle();
                return;
            } else {
                zu3.m();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) obj;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }
}
