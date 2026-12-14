package com.aibrowser.runtime;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppLocalesMetadataHolderService;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mp {
    public static final kp k = new kp(new lp());
    public static final int l = -100;
    public static rh3 m = null;
    public static rh3 n = null;
    public static Boolean o = null;
    public static boolean p = false;
    public static final gx q = new gx(0);
    public static final Object r = new Object();
    public static final Object s = new Object();

    public static void a() {
        rh3 rh3Var;
        gx gxVar = q;
        gxVar.getClass();
        xw xwVar = new xw(gxVar);
        while (xwVar.hasNext()) {
            mp mpVar = (mp) ((WeakReference) xwVar.next()).get();
            if (mpVar != null) {
                wp wpVar = (wp) mpVar;
                Context context = wpVar.u;
                if (d(context) && (rh3Var = m) != null && !rh3Var.equals(n)) {
                    k.execute(new jp(context, (byte) 1));
                }
                wpVar.o(true, true);
            }
        }
    }

    public static Object b() {
        Context context;
        gx gxVar = q;
        gxVar.getClass();
        xw xwVar = new xw(gxVar);
        while (xwVar.hasNext()) {
            mp mpVar = (mp) ((WeakReference) xwVar.next()).get();
            if (mpVar != null && (context = ((wp) mpVar).u) != null) {
                return context.getSystemService("locale");
            }
        }
        return null;
    }

    public static boolean d(Context context) {
        if (o == null) {
            try {
                int i = AppLocalesMetadataHolderService.k;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), 640).metaData;
                if (bundle != null) {
                    o = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                o = Boolean.FALSE;
            }
        }
        return o.booleanValue();
    }

    public static void g(wp wpVar) {
        synchronized (r) {
            try {
                gx gxVar = q;
                gxVar.getClass();
                xw xwVar = new xw(gxVar);
                while (xwVar.hasNext()) {
                    mp mpVar = (mp) ((WeakReference) xwVar.next()).get();
                    if (mpVar == wpVar || mpVar == null) {
                        xwVar.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void n(Context context) {
        if (d(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (p) {
                    return;
                }
                k.execute(new jp(context, (byte) 0));
                return;
            }
            synchronized (s) {
                try {
                    rh3 rh3Var = m;
                    if (rh3Var == null) {
                        rh3 rh3VarA = n;
                        if (rh3VarA == null) {
                            rh3VarA = rh3.a(t25.h(context));
                            n = rh3VarA;
                        }
                        if (rh3VarA.a.a.isEmpty()) {
                        } else {
                            m = n;
                        }
                    } else if (!rh3Var.equals(n)) {
                        rh3 rh3Var2 = m;
                        n = rh3Var2;
                        t25.g(context, rh3Var2.a.a.toLanguageTags());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public abstract void c();

    public abstract void e();

    public abstract void f();

    public abstract boolean h(int i);

    public abstract void j(int i);

    public abstract void k(View view);

    public abstract void l(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void m(CharSequence charSequence);
}
