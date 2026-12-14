package com.aibrowser.runtime;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ky3 extends j92 implements k82 {
    public static final ky3 r = new ky3(1, d74.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        Context applicationContext = ((Context) obj).getApplicationContext();
        ConnectivityManager connectivityManager = (ConnectivityManager) applicationContext.getSystemService(ConnectivityManager.class);
        if (connectivityManager != null && g58.a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            try {
                return new dz0(connectivityManager);
            } catch (Exception unused) {
            }
        }
        return cz0.a;
    }
}
