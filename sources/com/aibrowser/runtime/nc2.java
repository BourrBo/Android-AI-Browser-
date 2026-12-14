package com.aibrowser.runtime;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nc2 implements Handler.Callback {
    public static final Status o = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status p = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object q = new Object();
    public static nc2 r;
    public long a;
    public boolean b;
    public t56 c;
    public u07 d;
    public final Context e;
    public final jc2 f;
    public final ev6 g;
    public final AtomicInteger h;
    public final AtomicInteger i;
    public final ConcurrentHashMap j;
    public final gx k;
    public final gx l;
    public final z07 m;
    public volatile boolean n;

    public nc2(Context context, Looper looper) {
        jc2 jc2Var = jc2.d;
        this.a = 10000L;
        this.b = false;
        this.h = new AtomicInteger(1);
        this.i = new AtomicInteger(0);
        this.j = new ConcurrentHashMap(5, 0.75f, 1);
        this.k = new gx(0);
        this.l = new gx(0);
        this.n = true;
        this.e = context;
        z07 z07Var = new z07(looper, this);
        Looper.getMainLooper();
        this.m = z07Var;
        this.f = jc2Var;
        this.g = new ev6();
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = wf8.d;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
            wf8.d = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            this.n = false;
        }
        z07Var.sendMessage(z07Var.obtainMessage(6));
    }

    public static Status c(to toVar, uy0 uy0Var) {
        return new Status(17, "API: " + ((String) toVar.b.m) + " is not available on this device. Connection failed with: " + String.valueOf(uy0Var), uy0Var.m, uy0Var);
    }

    public static nc2 e(Context context) {
        nc2 nc2Var;
        HandlerThread handlerThread;
        synchronized (q) {
            nc2Var = r;
            if (nc2Var == null) {
                synchronized (xq8.g) {
                    try {
                        handlerThread = xq8.i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            xq8.i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = xq8.i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = jc2.c;
                nc2 nc2Var2 = new nc2(applicationContext, looper);
                r = nc2Var2;
                nc2Var = nc2Var2;
            }
        }
        return nc2Var;
    }

    public final boolean a() {
        if (this.b) {
            return false;
        }
        v95 v95Var = (v95) u95.T().l;
        if (v95Var != null && !v95Var.l) {
            return false;
        }
        int i = ((SparseIntArray) this.g.k).get(203400000, -1);
        return i == -1 || i == 0;
    }

    public final boolean b(uy0 uy0Var, int i) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        jc2 jc2Var = this.f;
        Context context = this.e;
        jc2Var.getClass();
        synchronized (fn2.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = fn2.a;
            if (context2 == null || (bool = fn2.b) == null || context2 != applicationContext) {
                fn2.b = null;
                boolean zIsInstantApp = applicationContext.getPackageManager().isInstantApp();
                fn2.b = Boolean.valueOf(zIsInstantApp);
                fn2.a = applicationContext;
                zBooleanValue = zIsInstantApp;
            } else {
                zBooleanValue = bool.booleanValue();
            }
        }
        if (!zBooleanValue) {
            int i2 = uy0Var.l;
            if (i2 == 0 || (activity = uy0Var.m) == null) {
                Intent intentB = jc2Var.b(i2, context, null);
                activity = intentB != null ? PendingIntent.getActivity(context, 0, intentB, 201326592) : null;
            }
            if (activity != null) {
                int i3 = uy0Var.l;
                int i4 = GoogleApiActivity.l;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                jc2Var.h(context, i3, PendingIntent.getActivity(context, 0, intent, v07.a | 134217728));
                return true;
            }
        }
        return false;
    }

    public final uz6 d(u07 u07Var) {
        to toVar = u07Var.e;
        ConcurrentHashMap concurrentHashMap = this.j;
        uz6 uz6Var = (uz6) concurrentHashMap.get(toVar);
        if (uz6Var == null) {
            uz6Var = new uz6(this, u07Var);
            concurrentHashMap.put(toVar, uz6Var);
        }
        if (uz6Var.d.j()) {
            this.l.add(toVar);
        }
        uz6Var.m();
        return uz6Var;
    }

    public final void f(uy0 uy0Var, int i) {
        if (b(uy0Var, i)) {
            return;
        }
        z07 z07Var = this.m;
        z07Var.sendMessage(z07Var.obtainMessage(5, i, 0, uy0Var));
    }

    /* JADX WARN: Code duplicated, block: B:172:0x033f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0345  */
    /* JADX WARN: Code duplicated, block: B:176:0x0371  */
    /* JADX WARN: Code duplicated, block: B:178:0x037b  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v5 com.aibrowser.runtime.uz6, still in use, count: 2, list:
          (r2v5 com.aibrowser.runtime.uz6) from 0x0337: IGET (r2v5 com.aibrowser.runtime.uz6) A[WRAPPED] (LINE:824) com.aibrowser.runtime.uz6.i int
          (r2v5 com.aibrowser.runtime.uz6) from 0x033d: PHI (r2 I:??) = (r2v2 com.aibrowser.runtime.uz6), (r2v5 com.aibrowser.runtime.uz6) binds: [B:170:0x033c, B:228:0x033d] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r11) {
        /*
            Method dump skipped, instruction units count: 1110
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.nc2.handleMessage(android.os.Message):boolean");
    }
}
