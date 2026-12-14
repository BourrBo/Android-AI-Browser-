package com.aibrowser.runtime;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tt4 extends cq1 {
    final /* synthetic */ ut4 this$0;

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    public static final class a extends cq1 {
        final /* synthetic */ ut4 this$0;

        public a(ut4 ut4Var) {
            this.this$0 = ut4Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            ut4 ut4Var = this.this$0;
            int i = ut4Var.l + 1;
            ut4Var.l = i;
            if (i == 1) {
                if (ut4Var.m) {
                    ut4Var.p.d(bd3.ON_RESUME);
                    ut4Var.m = false;
                } else {
                    Handler handler = ut4Var.o;
                    handler.getClass();
                    handler.removeCallbacks(ut4Var.q);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            ut4 ut4Var = this.this$0;
            int i = ut4Var.k + 1;
            ut4Var.k = i;
            if (i == 1 && ut4Var.n) {
                ut4Var.p.d(bd3.ON_START);
                ut4Var.n = false;
            }
        }
    }

    public tt4(ut4 ut4Var) {
        this.this$0 = ut4Var;
    }

    @Override // com.aibrowser.runtime.cq1, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // com.aibrowser.runtime.cq1, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        ut4 ut4Var = this.this$0;
        int i = ut4Var.l - 1;
        ut4Var.l = i;
        if (i == 0) {
            Handler handler = ut4Var.o;
            handler.getClass();
            handler.postDelayed(ut4Var.q, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        activity.registerActivityLifecycleCallbacks(new a(this.this$0));
    }

    @Override // com.aibrowser.runtime.cq1, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        ut4 ut4Var = this.this$0;
        int i = ut4Var.k - 1;
        ut4Var.k = i;
        if (i == 0 && ut4Var.m) {
            ut4Var.p.d(bd3.ON_STOP);
            ut4Var.n = true;
        }
    }
}
