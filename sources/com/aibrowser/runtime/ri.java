package com.aibrowser.runtime;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ri implements Application.ActivityLifecycleCallbacks {
    public final double k;
    public final /* synthetic */ ti l;

    public ri(ti tiVar, zz4 zz4Var) {
        this.l = tiVar;
        wz4 wz4Var = zz4Var.a;
        k3 k3Var = ti2.a;
        Object obj = wz4Var.b.n.a.get(ti2.d);
        this.k = ((Number) (obj == null ? Double.valueOf(1.0d) : obj)).doubleValue();
    }

    public final void a(Context context) {
        long j;
        double d = this.k;
        if (d == 1.0d) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
        ti tiVar = this.l;
        zz4 zz4Var = (zz4) ((WeakReference) tiVar.b).get();
        if (zz4Var == null) {
            tiVar.g();
            return;
        }
        e05 e05VarC = zz4Var.c();
        if (e05VarC != null) {
            synchronized (e05VarC.c) {
                j = e05VarC.a.a;
            }
            e05VarC.a((long) (d * j));
        }
    }

    public final void b(Context context) {
        long j;
        if (this.k == 1.0d) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this);
        ti tiVar = this.l;
        zz4 zz4Var = (zz4) ((WeakReference) tiVar.b).get();
        if (zz4Var == null) {
            tiVar.g();
            return;
        }
        e05 e05VarC = zz4Var.c();
        if (e05VarC != null) {
            synchronized (e05VarC.c) {
                j = e05VarC.a.a;
            }
            e05VarC.a(j);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
