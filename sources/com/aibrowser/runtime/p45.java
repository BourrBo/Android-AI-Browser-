package com.aibrowser.runtime;

import android.app.Activity;
import android.app.FragmentManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p45 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, bd3 bd3Var) {
        bd3Var.getClass();
        if (activity instanceof od3) {
            rd3 rd3VarM = ((od3) activity).m();
            if (rd3VarM instanceof rd3) {
                rd3VarM.d(bd3Var);
            }
        }
    }

    public static void b(Activity activity) {
        r45.a.Companion.getClass();
        activity.registerActivityLifecycleCallbacks(new r45.a());
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new r45(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
