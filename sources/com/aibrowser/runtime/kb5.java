package com.aibrowser.runtime;

import android.util.Log;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kb5 implements Runnable {
    public final /* synthetic */ byte k;
    public final Runnable l;

    public /* synthetic */ kb5(Runnable runnable, byte b) {
        this.k = b;
        this.l = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        Runnable runnable = this.l;
        switch (b) {
            case 0:
                try {
                    runnable.run();
                } catch (Exception e) {
                    Log.e("TransportRuntime.Executor", "Background execution failure.", e);
                    return;
                }
                break;
            case 1:
                Deque deque = (Deque) lp3.l.get();
                ip2.i(deque);
                deque.add(runnable);
                if (deque.size() <= 1) {
                    do {
                        runnable.run();
                        deque.removeFirst();
                        runnable = (Runnable) deque.peekFirst();
                    } while (runnable != null);
                }
                break;
            default:
                lp3.l.set(new ArrayDeque());
                runnable.run();
                break;
        }
    }
}
