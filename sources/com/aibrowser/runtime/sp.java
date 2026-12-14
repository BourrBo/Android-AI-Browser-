package com.aibrowser.runtime;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sp extends v2 {
    public final /* synthetic */ byte c = 0;
    public final /* synthetic */ wp d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp(wp wpVar, Context context) {
        super(wpVar);
        this.d = wpVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // com.aibrowser.runtime.v2
    public final IntentFilter e() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // com.aibrowser.runtime.v2
    public final int g() {
        Location location;
        boolean z;
        long j;
        Location lastKnownLocation;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((PowerManager) obj).isPowerSaveMode() ? 2 : 1;
            default:
                os5 os5Var = (os5) obj;
                LocationManager locationManager = (LocationManager) os5Var.b;
                hi6 hi6Var = (hi6) os5Var.c;
                if (hi6Var.b <= System.currentTimeMillis()) {
                    Context context = (Context) os5Var.a;
                    Location lastKnownLocation2 = null;
                    if (hl7.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (hl7.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                        location = lastKnownLocation2;
                    }
                    z = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        gi6 gi6Var = gi6.d;
                        if (gi6Var == null) {
                            gi6Var = new gi6();
                            gi6.d = gi6Var;
                        }
                        gi6 gi6Var2 = gi6Var;
                        gi6Var2.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                        gi6Var2.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        z = gi6Var2.c;
                        long j2 = gi6Var2.b;
                        long j3 = gi6Var2.a;
                        gi6Var2.a(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        long j4 = gi6Var2.b;
                        if (j2 == -1 || j3 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j3) {
                                j2 = j4;
                            } else if (jCurrentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        hi6Var.a = z;
                        hi6Var.b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i = Calendar.getInstance().get(11);
                        if (i < 6 || i >= 22) {
                            z = true;
                        }
                    }
                    break;
                } else {
                    z = hi6Var.a;
                }
                return z ? 2 : 1;
        }
    }

    @Override // com.aibrowser.runtime.v2
    public final void l() {
        byte b = this.c;
        wp wpVar = this.d;
        switch (b) {
            case 0:
                wpVar.o(true, true);
                break;
            default:
                wpVar.o(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp(wp wpVar, os5 os5Var) {
        super(wpVar);
        this.d = wpVar;
        this.e = os5Var;
    }
}
