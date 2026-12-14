package com.aibrowser.runtime;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tm0 implements zg6 {
    public final fr2 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final jr0 e;
    public final jr0 f;

    public tm0(Context context, jr0 jr0Var, jr0 jr0Var2) {
        zt2 zt2Var = new zt2();
        jz jzVar = jz.a;
        zt2Var.a(q30.class, jzVar);
        zt2Var.a(tz.class, jzVar);
        mz mzVar = mz.a;
        zt2Var.a(ji3.class, mzVar);
        zt2Var.a(b00.class, mzVar);
        kz kzVar = kz.a;
        zt2Var.a(cr0.class, kzVar);
        zt2Var.a(uz.class, kzVar);
        iz izVar = iz.a;
        zt2Var.a(xc.class, izVar);
        zt2Var.a(rz.class, izVar);
        lz lzVar = lz.a;
        zt2Var.a(ii3.class, lzVar);
        zt2Var.a(a00.class, lzVar);
        nz nzVar = nz.a;
        zt2Var.a(jy3.class, nzVar);
        zt2Var.a(d00.class, nzVar);
        zt2Var.d = true;
        this.a = new fr2((Object) zt2Var, (byte) 1);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(cg0.c);
        this.e = jr0Var2;
        this.f = jr0Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(ps4.k("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:30:0x010b  */
    public final xz a(xz xzVar) {
        int type;
        int subtype;
        HashMap map;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        lc lcVarC = xzVar.c();
        int i = Build.VERSION.SDK_INT;
        HashMap map2 = (HashMap) lcVarC.p;
        if (map2 == null) {
            lw.r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map2.put("sdk-version", String.valueOf(i));
        lcVarC.a("model", Build.MODEL);
        lcVarC.a("hardware", Build.HARDWARE);
        lcVarC.a("device", Build.DEVICE);
        lcVarC.a("product", Build.PRODUCT);
        lcVarC.a("os-uild", Build.ID);
        lcVarC.a("manufacturer", Build.MANUFACTURER);
        lcVarC.a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map3 = (HashMap) lcVarC.p;
        if (map3 == null) {
            lw.r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = iy3.k;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap map4 = (HashMap) lcVarC.p;
        if (map4 == null) {
            lw.r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = hy3.k;
                subtype = 100;
            } else if (((hy3) hy3.k.get(subtype)) == null) {
            }
            map = (HashMap) lcVarC.p;
            if (map != null) {
                lw.r("Property \"autoMetadata\" has not been set");
                return null;
            }
            map.put("mobile-subtype", String.valueOf(subtype));
            lcVarC.a("country", Locale.getDefault().getCountry());
            lcVarC.a("locale", Locale.getDefault().getLanguage());
            Context context = this.c;
            lcVarC.a("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("TransportRuntime.CctTransportBackend", "Unable to find version code for package", e);
            }
            lcVarC.a("application_build", Integer.toString(i2));
            return lcVarC.h();
        }
        SparseArray sparseArray3 = hy3.k;
        subtype = 0;
        map = (HashMap) lcVarC.p;
        if (map != null) {
            lw.r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map.put("mobile-subtype", String.valueOf(subtype));
        lcVarC.a("country", Locale.getDefault().getCountry());
        lcVarC.a("locale", Locale.getDefault().getLanguage());
        Context context2 = this.c;
        lcVarC.a("mcc_mnc", ((TelephonyManager) context2.getSystemService("phone")).getSimOperator());
        i2 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
        lcVarC.a("application_build", Integer.toString(i2));
        return lcVarC.h();
    }
}
