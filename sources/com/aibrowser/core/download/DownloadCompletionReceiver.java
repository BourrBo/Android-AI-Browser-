package com.aibrowser.core.download;

import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import com.aibrowser.runtime.ck1;
import com.aibrowser.runtime.ff;
import com.aibrowser.runtime.ha2;
import com.aibrowser.runtime.hs;
import com.aibrowser.runtime.qa1;
import com.aibrowser.runtime.qp2;
import com.aibrowser.runtime.t60;
import com.aibrowser.runtime.ui1;
import com.aibrowser.runtime.vp2;
import com.aibrowser.runtime.y16;
import com.aibrowser.runtime.y75;
import com.aibrowser.runtime.z41;
import com.aibrowser.runtime.za1;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class DownloadCompletionReceiver extends BroadcastReceiver {
    public volatile boolean a = false;
    public final Object b = new Object();
    public ff c;

    public final void a(Context context, Intent intent) {
        if (this.a) {
            return;
        }
        synchronized (this.b) {
            try {
                if (!this.a) {
                    ComponentCallbacks2 componentCallbacks2Z = y75.z(context.getApplicationContext());
                    boolean z = componentCallbacks2Z instanceof ha2;
                    Class<?> cls = componentCallbacks2Z.getClass();
                    if (!z) {
                        throw new IllegalArgumentException("Hilt BroadcastReceiver must be attached to an @HiltAndroidApp Application. Found: " + cls);
                    }
                    this.c = (ff) ((z41) ((ck1) ((ha2) componentCallbacks2Z).c())).p.get();
                    this.a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        a(context, intent);
        context.getClass();
        intent.getClass();
        if (qp2.o(intent.getAction(), "android.intent.action.DOWNLOAD_COMPLETE")) {
            long longExtra = intent.getLongExtra("extra_download_id", -1L);
            if (longExtra == -1) {
                return;
            }
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            y16 y16VarB = vp2.b();
            za1 za1Var = ui1.a;
            qp2.U(qp2.j(t60.L(y16VarB, qa1.m)), null, null, new hs(this, longExtra, pendingResultGoAsync, null, (byte) 1), 3);
        }
    }
}
