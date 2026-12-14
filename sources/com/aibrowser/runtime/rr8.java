package com.aibrowser.runtime;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rr8 {
    public static final String a() {
        String string = UUID.randomUUID().toString();
        string.getClass();
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0014  */
    public static final void b(bt3 bt3Var, cw cwVar) {
        Application application;
        if (cwVar == null) {
            application = null;
        } else {
            Context context = cwVar.a;
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
            } else {
                application = null;
            }
        }
        Application application2 = application != null ? application : null;
        if (application2 != null) {
            bt3Var.a.put(js6.d, application2);
        }
    }

    public static final Object c(pv3 pv3Var, gy2 gy2Var) {
        gy2Var.getClass();
        Bundle bundleB = pv3Var.b();
        if (bundleB == null) {
            bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
        }
        Map mapB = pv3Var.l.b();
        LinkedHashMap linkedHashMap = new LinkedHashMap(il3.T(mapB.size()));
        for (Map.Entry entry : mapB.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((nv3) entry.getValue()).a);
        }
        return qu2.H(gy2Var).b(new ea5(bundleB, linkedHashMap));
    }
}
