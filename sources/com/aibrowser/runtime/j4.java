package com.aibrowser.runtime;

import android.app.job.JobParameters;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import android.view.View;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j4 implements Runnable {
    public final /* synthetic */ byte k;
    public final Object l;
    public final Object m;

    public /* synthetic */ j4(ws8 ws8Var, ev6 ev6Var) {
        this.k = (byte) 19;
        in8 in8Var = in8.UNKNOWN_EVENT;
        this.l = ws8Var;
        this.m = ev6Var;
    }

    public static j4 a(zb3 zb3Var, ux4 ux4Var) {
        return new j4((byte) 4, zb3Var, ux4Var, false);
    }

    public static j4 b(y64 y64Var, ux4 ux4Var) {
        return new j4((byte) 3, y64Var, ux4Var, false);
    }

    private final void c() {
        cc6 cc6Var = (cc6) this.l;
        l56 l56Var = (l56) this.m;
        int iDecrementAndGet = cc6Var.b.decrementAndGet();
        if (iDecrementAndGet < 0) {
            throw new IllegalStateException();
        }
        if (iDecrementAndGet == 0) {
            synchronized (cc6Var) {
                cc6.i = true;
                cc6Var.d.b();
            }
            cc6Var.c.set(false);
        }
        qq8.k.clear();
        qr8.a.clear();
        l56Var.a.g(null);
    }

    private final void d() {
        synchronized (((y28) this.m).m) {
            ((v44) ((y28) this.m).n).g(((pt8) this.l).c());
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        en3 en3Var;
        pc2 pc2Var;
        ci2 ci2Var;
        ci2 qt8Var;
        fk7 fk7Var = null;
        switch (this.k) {
            case 0:
                h4 h4Var = (h4) this.l;
                l4 l4Var = (l4) this.m;
                gn3 gn3Var = l4Var.m;
                if (gn3Var != null && (en3Var = gn3Var.e) != null) {
                    en3Var.i(gn3Var);
                }
                View view = (View) l4Var.r;
                if (view != null && view.getWindowToken() != null) {
                    if (h4Var.b()) {
                        l4Var.C = h4Var;
                    } else if (h4Var.e != null) {
                        h4Var.d(0, 0, false, false);
                        l4Var.C = h4Var;
                    }
                }
                l4Var.E = null;
                return;
            case 1:
                q40 q40Var = ((h40) this.m).j0;
                k40 n40Var = q40Var.c;
                if (n40Var == null) {
                    n40Var = new n40();
                    q40Var.c = n40Var;
                }
                n40Var.c((l40) this.l);
                return;
            case 2:
                fr2 fr2Var = (fr2) this.l;
                Typeface typeface = (Typeface) this.m;
                uq uqVar = (uq) fr2Var.l;
                if (uqVar != null) {
                    uqVar.v(typeface);
                    return;
                }
                return;
            case 3:
                y64 y64Var = (y64) this.l;
                ux4 ux4Var = (ux4) this.m;
                if (y64Var.b != x64.a) {
                    lw.r("provide() can be called only once.");
                    return;
                }
                synchronized (y64Var) {
                    pc2Var = y64Var.a;
                    y64Var.a = null;
                    y64Var.b = ux4Var;
                    break;
                }
                pc2Var.getClass();
                return;
            case 4:
                zb3 zb3Var = (zb3) this.l;
                ux4 ux4Var2 = (ux4) this.m;
                synchronized (zb3Var) {
                    try {
                        if (zb3Var.b == null) {
                            zb3Var.a.add(ux4Var2);
                        } else {
                            zb3Var.b.add(ux4Var2.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.l;
                JobParameters jobParameters = (JobParameters) this.m;
                int i = JobInfoSchedulerService.k;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                vp2.n((i33) this.l).resumeWith(et2.r((Throwable) this.m));
                return;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((y42) this.l).accept(this.m);
                return;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((jl0) this.m).C((tv1) this.l);
                return;
            case lo8.a /* 9 */:
                uy0 uy0Var = (uy0) this.l;
                wz6 wz6Var = (wz6) this.m;
                fo foVar = wz6Var.k;
                uz6 uz6Var = (uz6) wz6Var.p.j.get(wz6Var.l);
                if (uz6Var == null) {
                    return;
                }
                if (uy0Var.l != 0) {
                    uz6Var.o(uy0Var, null);
                    return;
                }
                wz6Var.o = true;
                if (foVar.j()) {
                    if (!wz6Var.o || (ci2Var = wz6Var.m) == null) {
                        return;
                    }
                    foVar.k(ci2Var, wz6Var.n);
                    return;
                }
                try {
                    foVar.k(null, foVar.a());
                    return;
                } catch (SecurityException e) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
                    foVar.b("Failed to get service from broker.");
                    uz6Var.o(new uy0(10), null);
                    return;
                }
            case lo8.b /* 10 */:
                g07 g07Var = (g07) this.m;
                t07 t07Var = (t07) this.l;
                uy0 uy0Var2 = t07Var.l;
                if (uy0Var2.l == 0) {
                    a17 a17Var = t07Var.m;
                    ip2.i(a17Var);
                    uy0 uy0Var3 = a17Var.m;
                    if (uy0Var3.l != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(uy0Var3)), new Exception());
                        g07Var.j.a(uy0Var3);
                        g07Var.i.n();
                        return;
                    }
                    wz6 wz6Var2 = g07Var.j;
                    IBinder iBinder = a17Var.l;
                    if (iBinder == null) {
                        qt8Var = null;
                    } else {
                        int i2 = w3.d;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.aibrowser.runtime.ci2");
                        qt8Var = iInterfaceQueryLocalInterface instanceof ci2 ? (ci2) iInterfaceQueryLocalInterface : new qt8(iBinder, "com.aibrowser.runtime.ci2", (byte) 1);
                    }
                    Set set = g07Var.g;
                    wz6Var2.getClass();
                    if (qt8Var == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        wz6Var2.a(new uy0(4));
                    } else {
                        wz6Var2.m = qt8Var;
                        wz6Var2.n = set;
                        if (wz6Var2.o) {
                            wz6Var2.k.k(qt8Var, set);
                        }
                    }
                } else {
                    g07Var.j.a(uy0Var2);
                }
                g07Var.i.n();
                return;
            case 11:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.l;
                while (!((Set) this.m).isEmpty()) {
                    try {
                        sq7 sq7Var = (sq7) referenceQueue.remove();
                        if (sq7Var.a.remove(sq7Var)) {
                            sq7Var.clear();
                        }
                    } catch (InterruptedException unused) {
                    }
                }
                return;
            case lo8.c /* 12 */:
                Callable callable = (Callable) this.l;
                pt8 pt8Var = ((l56) this.m).a;
                try {
                    pt8Var.g(callable.call());
                    return;
                } catch (jp3 e2) {
                    pt8Var.f(e2);
                    return;
                } catch (Exception e3) {
                    pt8Var.f(new jp3("Internal error has occurred when executing ML Kit tasks", e3));
                    return;
                }
            case 13:
                synchronized (((y28) this.m).m) {
                    ((h44) ((y28) this.m).n).a((pt8) this.l);
                    break;
                }
                return;
            case 14:
                synchronized (((y28) this.m).m) {
                    n44 n44Var = (n44) ((y28) this.m).n;
                    Exception excB = ((pt8) this.l).b();
                    ip2.i(excB);
                    n44Var.B0(excB);
                    break;
                }
                return;
            case xb8.e /* 15 */:
                c();
                return;
            case 16:
                d();
                return;
            case 17:
                y28 y28Var = (y28) this.m;
                pt8 pt8Var2 = (pt8) y28Var.n;
                try {
                    pt8 pt8VarC = ((ev6) y28Var.m).c(((pt8) this.l).c());
                    xk xkVar = pt8VarC.b;
                    xr8 xr8Var = m56.b;
                    xkVar.a(new y28((Executor) xr8Var, (v44) y28Var));
                    pt8VarC.k();
                    xkVar.a(new y28((Executor) xr8Var, (n44) y28Var));
                    pt8VarC.k();
                    xkVar.a(new y28((Executor) xr8Var, y28Var));
                    pt8VarC.k();
                    return;
                } catch (qa5 e4) {
                    if (e4.getCause() instanceof Exception) {
                        y28Var.B0((Exception) e4.getCause());
                        return;
                    } else {
                        pt8Var2.f(e4);
                        return;
                    }
                } catch (CancellationException unused2) {
                    pt8Var2.h();
                    return;
                } catch (Exception e5) {
                    pt8Var2.f(e5);
                    return;
                }
            case 18:
                ld1 ld1Var = (ld1) this.l;
                AtomicReference atomicReference = (AtomicReference) ld1Var.e;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                    throw new IllegalStateException();
                }
                try {
                    ((Runnable) this.m).run();
                    atomicReference.set(null);
                    ld1Var.b();
                    return;
                } catch (Throwable th2) {
                    try {
                        atomicReference.set(null);
                        ld1Var.b();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            default:
                ws8 ws8Var = (ws8) this.l;
                in8 in8Var = in8.AGGREGATED_ON_DEVICE_TEXT_DETECTION;
                ev6 ev6Var = (ev6) this.m;
                HashMap map = ws8Var.j;
                nk7 nk7Var = (nk7) map.get(in8Var);
                if (nk7Var != null) {
                    xl7 xl7Var = nk7Var.m;
                    ij7 ij7Var = nk7Var.k;
                    if (ij7Var == null) {
                        ij7Var = new ij7(nk7Var, xl7Var);
                        nk7Var.k = ij7Var;
                    }
                    for (Object obj : ij7Var) {
                        Object arrayList = (Collection) xl7Var.get(obj);
                        if (arrayList == null) {
                            arrayList = new ArrayList(3);
                        }
                        List list = (List) arrayList;
                        ArrayList arrayList2 = new ArrayList(list instanceof RandomAccess ? new vj7(nk7Var, obj, list, fk7Var) : new fk7(nk7Var, obj, list, fk7Var));
                        Collections.sort(arrayList2);
                        lc lcVar = new lc();
                        Iterator it = arrayList2.iterator();
                        long jLongValue = 0;
                        while (it.hasNext()) {
                            jLongValue = ((Long) it.next()).longValue() + jLongValue;
                        }
                        lcVar.m = Long.valueOf((jLongValue / ((long) arrayList2.size())) & Long.MAX_VALUE);
                        lcVar.k = Long.valueOf(ws8.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        lcVar.p = Long.valueOf(ws8.a(arrayList2, 75.0d) & Long.MAX_VALUE);
                        lcVar.o = Long.valueOf(ws8.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        lcVar.n = Long.valueOf(ws8.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        lcVar.l = Long.valueOf(Long.MAX_VALUE & ws8.a(arrayList2, 0.0d));
                        vl8 vl8Var = new vl8(lcVar);
                        int size = arrayList2.size();
                        cc6 cc6Var = (cc6) ev6Var.k;
                        wv7 wv7Var = (wv7) obj;
                        lc lcVar2 = new lc();
                        lcVar2.m = cc6Var.g.a() ? en8.TYPE_THICK : en8.TYPE_THIN;
                        os5 os5Var = new os5();
                        os5Var.b = Integer.valueOf(size & Integer.MAX_VALUE);
                        os5Var.a = wv7Var;
                        os5Var.c = vl8Var;
                        lcVar2.p = new bw7(os5Var);
                        ak7.a(1, new pm0(ws8Var, new xk(lcVar2, 0), in8Var, ws8Var.c(), (byte) 2));
                        fk7Var = null;
                    }
                    map.remove(in8Var);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ j4(byte b, Object obj, Object obj2, boolean z) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    public /* synthetic */ j4(Object obj, Object obj2, byte b) {
        this.k = b;
        this.m = obj;
        this.l = obj2;
    }
}
