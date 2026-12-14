package com.aibrowser.runtime;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kv {
    public final LinkedHashSet a = new LinkedHashSet();

    public final iv a() {
        iv ivVar;
        synchronized (this.a) {
            b();
            jv jvVar = new jv(SystemClock.elapsedRealtime());
            this.a.add(jvVar);
            ivVar = new iv(this, jvVar, (byte) 0);
        }
        return ivVar;
    }

    public final void b() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            jv jvVar = (jv) it.next();
            jvVar.getClass();
            long j = jvVar.a;
            if (jElapsedRealtime - j >= 900000 || jElapsedRealtime < j) {
                it.remove();
            }
        }
    }
}
