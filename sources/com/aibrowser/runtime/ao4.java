package com.aibrowser.runtime;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ao4 {
    public final Context a;

    public ao4(Context context) {
        this.a = context;
    }

    public final boolean a() {
        try {
            return Settings.System.getInt(this.a.getContentResolver(), "show_password") > 0;
        } catch (Exception e) {
            Log.w("BasicSecureTextField", "Failed to fetch show password setting, using value: true", e);
            return true;
        }
    }

    public Runnable b(f8 f8Var) {
        Uri uriFor = Settings.System.getUriFor("show_password");
        zn4 zn4Var = new zn4(f8Var, Handler.createAsync(Looper.getMainLooper()));
        this.a.getContentResolver().registerContentObserver(uriFor, false, zn4Var);
        return new ke(this, zn4Var, (byte) 5);
    }

    public boolean c() {
        return a();
    }

    public boolean d() {
        return a();
    }
}
