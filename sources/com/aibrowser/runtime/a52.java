package com.aibrowser.runtime;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a52 {
    public static final rj3 a = new rj3(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final tr5 d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a55());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new tr5(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((u42) list.get(i2)).g);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static z42 b(String str, Context context, List list, int i) {
        int i2;
        Typeface typefaceA;
        rj3 rj3Var = a;
        et2.j("getFontSync");
        try {
            Typeface typeface = (Typeface) rj3Var.c(str);
            if (typeface != null) {
                z42 z42Var = new z42(typeface);
                Trace.endSection();
                return z42Var;
            }
            try {
                ex0 ex0VarA = t42.a(context, list);
                List list2 = (List) ex0VarA.b;
                boolean z = ex0VarA.a;
                if (!z) {
                    m52[] m52VarArr = (m52[]) list2.get(0);
                    if (m52VarArr == null || m52VarArr.length == 0) {
                        i2 = 1;
                    } else {
                        int length = m52VarArr.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                i2 = 0;
                                break;
                            }
                            int i4 = m52VarArr[i3].f;
                            if (i4 != 0) {
                                if (i4 >= 0) {
                                    i2 = i4;
                                    break;
                                }
                                i2 = -3;
                                break;
                            }
                            i3++;
                        }
                    }
                } else {
                    if (!z) {
                        i2 = -3;
                        break;
                    }
                    i2 = -2;
                }
                if (i2 != 0) {
                    z42 z42Var2 = new z42(i2);
                    Trace.endSection();
                    return z42Var2;
                }
                if (list2.size() > 1) {
                    es3 es3Var = pk6.a;
                    et2.j("TypefaceCompat.createFromFontInfoWithFallback");
                    try {
                        typefaceA = pk6.a.o(context, list2, i);
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    typefaceA = pk6.a(context, (m52[]) list2.get(0), i);
                }
                if (typefaceA == null) {
                    z42 z42Var3 = new z42(-3);
                    Trace.endSection();
                    return z42Var3;
                }
                rj3Var.d(str, typefaceA);
                z42 z42Var4 = new z42(typefaceA);
                Trace.endSection();
                return z42Var4;
            } catch (PackageManager.NameNotFoundException unused) {
                z42 z42Var5 = new z42(-1);
                Trace.endSection();
                return z42Var5;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public static Typeface c(Context context, List list, int i, eh0 eh0Var) {
        String strA = a(i, list);
        Typeface typeface = (Typeface) a.c(strA);
        if (typeface != null) {
            ((rg) eh0Var.m).execute(new j4((byte) 2, (fr2) eh0Var.l, typeface, false));
            return typeface;
        }
        y42 y42Var = new y42(eh0Var, (byte) 0);
        synchronized (c) {
            try {
                tr5 tr5Var = d;
                ArrayList arrayList = (ArrayList) tr5Var.get(strA);
                if (arrayList != null) {
                    arrayList.add(y42Var);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(y42Var);
                tr5Var.put(strA, arrayList2);
                x42 x42Var = new x42(strA, context, list, i, (byte) 1);
                ThreadPoolExecutor threadPoolExecutor = b;
                y42 y42Var2 = new y42(strA, (byte) 1);
                Handler handler = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                ya1 ya1Var = new ya1();
                ya1Var.l = x42Var;
                ya1Var.m = y42Var2;
                ya1Var.n = handler;
                threadPoolExecutor.execute(ya1Var);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface d(Context context, u42 u42Var, eh0 eh0Var, int i, int i2) {
        fr2 fr2Var = (fr2) eh0Var.l;
        rg rgVar = (rg) eh0Var.m;
        ArrayList arrayList = new ArrayList(1);
        Object obj = new Object[]{u42Var}[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        String strA = a(i, Collections.unmodifiableList(arrayList));
        Typeface typeface = (Typeface) a.c(strA);
        if (typeface != null) {
            rgVar.execute(new j4((byte) 2, fr2Var, typeface, false));
            return typeface;
        }
        if (i2 == -1) {
            ArrayList arrayList2 = new ArrayList(1);
            Object obj2 = new Object[]{u42Var}[0];
            Objects.requireNonNull(obj2);
            arrayList2.add(obj2);
            z42 z42VarB = b(strA, context, Collections.unmodifiableList(arrayList2), i);
            eh0Var.X(z42VarB);
            return z42VarB.a;
        }
        try {
            try {
                try {
                    z42 z42Var = (z42) b.submit(new x42(strA, context, u42Var, i, (byte) 0)).get(i2, TimeUnit.MILLISECONDS);
                    eh0Var.X(z42Var);
                    return z42Var.a;
                } catch (InterruptedException e) {
                    throw e;
                }
            } catch (ExecutionException e2) {
                throw new RuntimeException(e2);
            } catch (TimeoutException unused) {
                throw new InterruptedException("timeout");
            }
        } catch (InterruptedException unused2) {
            rgVar.execute(new ia(fr2Var, -3));
            return null;
        }
    }
}
