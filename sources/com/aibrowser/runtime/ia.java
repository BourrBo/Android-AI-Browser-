package com.aibrowser.runtime;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ia implements Runnable {
    public static final ia l = new ia(0);
    public final /* synthetic */ byte k;

    public ia(fr2 fr2Var, int i) {
        this.k = (byte) 1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.k) {
            case 0:
                int i = AlarmManagerSchedulerBroadcastReceiver.a;
                break;
        }
    }

    public /* synthetic */ ia(byte b) {
        this.k = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
