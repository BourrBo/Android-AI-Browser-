package com.aibrowser.runtime;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cw implements ep1 {
    public final Context a;

    public cw(Context context, byte b) {
        switch (b) {
            case 3:
                this.a = context.getApplicationContext();
                break;
            default:
                this.a = context.getApplicationContext();
                break;
        }
    }

    @Override // com.aibrowser.runtime.ep1
    public void a(final qp2 qp2Var) {
        fy0 fy0Var = new fy0("EmojiCompatInitializer");
        final ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), fy0Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new Runnable() { // from class: com.aibrowser.runtime.hp1
            @Override // java.lang.Runnable
            public final void run() {
                cw cwVar = this.k;
                qp2 qp2Var2 = qp2Var;
                ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                try {
                    w42 w42VarS = y75.s(cwVar.a);
                    if (w42VarS == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    v42 v42Var = (v42) w42VarS.a;
                    synchronized (v42Var.c) {
                        v42Var.e = threadPoolExecutor2;
                    }
                    w42VarS.a.a(new ip1(qp2Var2, threadPoolExecutor2));
                } catch (Throwable th) {
                    qp2Var2.Z(th);
                    threadPoolExecutor2.shutdown();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.List] */
    public ArrayList b() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = this.a;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) MlKitComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", MlKitComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        for (final String str2 : arrayList) {
            arrayList2.add(new ux4(str2) { // from class: com.aibrowser.runtime.cv0
                public final String a;

                {
                    this.a = str2;
                }

                @Override // com.aibrowser.runtime.ux4
                public final Object get() {
                    String str3 = this.a;
                    try {
                        Class<?> cls = Class.forName(str3);
                        if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                            return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                        }
                        throw new bq2("Class " + str3 + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                    } catch (ClassNotFoundException unused2) {
                        Log.w("ComponentDiscovery", "Class " + str3 + " is not an found.");
                        return null;
                    } catch (IllegalAccessException e) {
                        throw new bq2(ps4.l("Could not instantiate ", str3, "."), e);
                    } catch (InstantiationException e2) {
                        throw new bq2(ps4.l("Could not instantiate ", str3, "."), e2);
                    } catch (NoSuchMethodException e3) {
                        throw new bq2(ps4.k("Could not instantiate ", str3), e3);
                    } catch (InvocationTargetException e4) {
                        throw new bq2(ps4.k("Could not instantiate ", str3), e4);
                    }
                }
            });
        }
        return arrayList2;
    }

    public cw(Context context, es3 es3Var) {
        this.a = context;
    }

    public /* synthetic */ cw(Context context, char c) {
        this.a = context;
    }
}
