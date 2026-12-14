package com.aibrowser.runtime;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ip3 {
    public static final Object b = new Object();
    public static ip3 c;
    public jv0 a;

    public static ip3 c() {
        ip3 ip3Var;
        synchronized (b) {
            ip2.l("MlKitContext has not been initialized", c != null);
            ip3Var = c;
            ip2.i(ip3Var);
        }
        return ip3Var;
    }

    public static ip3 d(Context context) {
        HashMap map;
        ip3 ip3Var;
        synchronized (b) {
            boolean z = false;
            ip2.l("MlKitContext is already initialized", c == null);
            ip3 ip3Var2 = new ip3();
            c = ip3Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList arrayListB = new cw(context, new es3((byte) 11, z)).b();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            arrayList.addAll(arrayListB);
            arrayList2.add(mu0.b(context, Context.class, new Class[0]));
            arrayList2.add(mu0.b(ip3Var2, ip3.class, new Class[0]));
            jv0 jv0Var = new jv0(arrayList, arrayList2);
            ip3Var2.a = jv0Var;
            AtomicReference atomicReference = jv0Var.c0;
            Boolean bool = Boolean.TRUE;
            do {
                if (atomicReference.compareAndSet(null, bool)) {
                    synchronized (jv0Var) {
                        map = new HashMap(jv0Var.Y);
                    }
                    jv0Var.T(map, true);
                    break;
                }
            } while (atomicReference.get() == null);
            ip3Var = c;
        }
        return ip3Var;
    }

    public final Object a(Class cls) {
        ip2.l("MlKitContext has been deleted", c == this);
        ip2.i(this.a);
        return this.a.y(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
