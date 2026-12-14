package com.aibrowser.runtime;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cc6 {
    public static boolean i = true;
    public final th8 d;
    public final ws8 e;
    public final bc6 g;
    public static final ej2 j = ej2.b;
    public static final ld1 h = new ld1();
    public final AtomicInteger b = new AtomicInteger(0);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final ld1 a = h;
    public final fm8 f = new fm8(ip3.c().b(), (byte) 1);

    public cc6(ws8 ws8Var, th8 th8Var, bc6 bc6Var) {
        this.e = ws8Var;
        this.d = th8Var;
        this.g = bc6Var;
    }

    public final pt8 a(Executor executor, final Callable callable, final ln3 ln3Var) {
        if (this.b.get() <= 0) {
            throw new IllegalStateException();
        }
        if (((pt8) ln3Var.l).d()) {
            pt8 pt8Var = new pt8();
            pt8Var.h();
            return pt8Var;
        }
        final ml0 ml0Var = new ml0();
        final l56 l56Var = new l56(ml0Var.a);
        this.a.n(new kp(executor, ln3Var, ml0Var, l56Var), new Runnable() { // from class: com.aibrowser.runtime.ik8
            @Override // java.lang.Runnable
            public final void run() {
                cc6 cc6Var = this.k;
                ln3 ln3Var2 = ln3Var;
                ml0 ml0Var2 = ml0Var;
                Callable callable2 = callable;
                l56 l56Var2 = l56Var;
                try {
                    if (((pt8) ln3Var2.l).d()) {
                        ml0Var2.a();
                        return;
                    }
                    try {
                        if (!cc6Var.c.get()) {
                            synchronized (cc6Var) {
                                cc6Var.d.zzb();
                            }
                            cc6Var.c.set(true);
                        }
                        if (((pt8) ln3Var2.l).d()) {
                            ml0Var2.a();
                            return;
                        }
                        Object objCall = callable2.call();
                        if (((pt8) ln3Var2.l).d()) {
                            ml0Var2.a();
                        } else {
                            l56Var2.a.g(objCall);
                        }
                    } catch (RuntimeException e) {
                        throw new jp3("Internal error has occurred when executing ML Kit tasks", e);
                    }
                } catch (Exception e2) {
                    if (((pt8) ln3Var2.l).d()) {
                        ml0Var2.a();
                    } else {
                        l56Var2.a.f(e2);
                    }
                }
            }
        });
        return l56Var.a;
    }

    public final a66 b(fm2 fm2Var) {
        a66 a66VarA;
        synchronized (this) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a66VarA = this.d.a(fm2Var);
                c(gn8.NO_ERROR, jElapsedRealtime, fm2Var);
                i = false;
            } catch (jp3 e) {
                c(e.k == 14 ? gn8.MODEL_NOT_DOWNLOADED : gn8.UNKNOWN_ERROR, jElapsedRealtime, fm2Var);
                throw e;
            }
        }
        return a66VarA;
    }

    public final void c(gn8 gn8Var, long j2, fm2 fm2Var) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
        this.e.b(new yo1(this, jElapsedRealtime, gn8Var, fm2Var), in8.ON_DEVICE_TEXT_DETECT);
        os5 os5Var = new os5();
        os5Var.a = gn8Var;
        os5Var.b = Boolean.valueOf(i);
        ln3 ln3Var = new ln3((byte) 29, false);
        ln3Var.l = yq8.LATIN;
        os5Var.c = new zq8(ln3Var);
        final wv7 wv7Var = new wv7(os5Var);
        final ev6 ev6Var = new ev6(this);
        in8 in8Var = in8.UNKNOWN_EVENT;
        final ws8 ws8Var = this.e;
        ak7.a(1, new Runnable() { // from class: com.aibrowser.runtime.us8
            {
                in8 in8Var2 = in8.UNKNOWN_EVENT;
            }

            @Override // java.lang.Runnable
            public final void run() {
                in8 in8Var2 = in8.AGGREGATED_ON_DEVICE_TEXT_DETECTION;
                ws8 ws8Var2 = ws8Var;
                HashMap map = ws8Var2.j;
                if (!map.containsKey(in8Var2)) {
                    xl7 xl7Var = new xl7();
                    nk7 nk7Var = new nk7();
                    if (!xl7Var.isEmpty()) {
                        zu3.m();
                        throw null;
                    }
                    nk7Var.m = xl7Var;
                    map.put(in8Var2, nk7Var);
                }
                nk7 nk7Var2 = (nk7) map.get(in8Var2);
                Long lValueOf = Long.valueOf(jElapsedRealtime);
                xl7 xl7Var2 = nk7Var2.m;
                wv7 wv7Var2 = wv7Var;
                Collection collection = (Collection) xl7Var2.get(wv7Var2);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(lValueOf)) {
                        throw new AssertionError("New Collection violated the Collection spec");
                    }
                    xl7Var2.put(wv7Var2, arrayList);
                } else {
                    collection.add(lValueOf);
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                if (ws8Var2.d(in8Var2, jElapsedRealtime2)) {
                    ws8Var2.i.put(in8Var2, Long.valueOf(jElapsedRealtime2));
                    ak7.a(1, new j4(ws8Var2, ev6Var));
                }
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j3 = jCurrentTimeMillis - jElapsedRealtime;
        fm8 fm8Var = this.f;
        int i2 = this.g.a() ? 24317 : 24306;
        short s = gn8Var.k;
        synchronized (fm8Var) {
            AtomicLong atomicLong = fm8Var.b;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() != -1 && jElapsedRealtime2 - fm8Var.b.get() <= 1800000) {
                return;
            }
            pt8 pt8VarB = fm8Var.a.b(new t56(0, Arrays.asList(new vo3(i2, s, 0, j3, jCurrentTimeMillis, null, null, 0, -1))));
            ie2 ie2Var = new ie2((byte) 3, jElapsedRealtime2, fm8Var);
            pt8VarB.getClass();
            pt8VarB.b.a(new y28(m56.a, ie2Var));
            pt8VarB.k();
        }
    }
}
