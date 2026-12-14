package com.aibrowser.runtime;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jp implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Context l;

    public /* synthetic */ jp(Context context, byte b) {
        this.k = b;
        this.l = context;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    @Override // java.lang.Runnable
    public final void run() {
        rh3 rh3Var;
        byte b = this.k;
        Context context = this.l;
        switch (b) {
            case 0:
                int i = Build.VERSION.SDK_INT;
                if (i >= 33) {
                    ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i >= 33) {
                            Object objB = mp.b();
                            if (objB != null) {
                                rh3Var = new rh3(new sh3(g3.e(objB)));
                            } else {
                                rh3Var = rh3.b;
                            }
                        } else {
                            rh3Var = mp.m;
                            if (rh3Var == null) {
                                rh3Var = rh3.b;
                            }
                        }
                        if (rh3Var.a.a.isEmpty()) {
                            String strH = t25.h(context);
                            Object systemService = context.getSystemService("locale");
                            if (systemService != null) {
                                g3.f(systemService, LocaleList.forLanguageTags(strH));
                            }
                        }
                        context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                mp.p = true;
                break;
            default:
                mp.n(context);
                break;
        }
    }
}
