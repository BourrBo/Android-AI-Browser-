package com.aibrowser.runtime;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.gms.common.api.GoogleApiActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jc2 extends kc2 {
    public static final Object c = new Object();
    public static final jc2 d = new jc2();

    public static AlertDialog f(Activity activity, int i, n07 n07Var, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(zz6.b(activity, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i == 1) {
            string = resources.getString(com.google.ai.edge.litertlm.R.string.common_google_play_services_install_button);
        } else if (i != 2) {
            string = i != 3 ? resources.getString(R.string.ok) : resources.getString(com.google.ai.edge.litertlm.R.string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(com.google.ai.edge.litertlm.R.string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, n07Var);
        }
        String strC = zz6.c(activity, i);
        if (strC != null) {
            builder.setTitle(strC);
        }
        Log.w("GoogleApiAvailability", ps4.h(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void g(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof o62) {
                a72 a72Var = ((n62) ((o62) activity).F.l).b0;
                a26 a26Var = new a26();
                ip2.j("Cannot display null dialog", alertDialog);
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                a26Var.y0 = alertDialog;
                if (onCancelListener != null) {
                    a26Var.z0 = onCancelListener;
                }
                a26Var.v0 = false;
                a26Var.w0 = true;
                e10 e10Var = new e10(a72Var);
                e10Var.o = true;
                e10Var.i(0, a26Var, str);
                e10Var.f();
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ku1 ku1Var = new ku1();
        ip2.j("Cannot display null dialog", alertDialog);
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        ku1Var.k = alertDialog;
        if (onCancelListener != null) {
            ku1Var.l = onCancelListener;
        }
        ku1Var.show(fragmentManager, str);
    }

    @Override // com.aibrowser.runtime.kc2
    public final Intent b(int i, Context context, String str) {
        return super.b(i, context, str);
    }

    public final void e(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogF = f(googleApiActivity, i, new h07(super.b(i, googleApiActivity, "d"), googleApiActivity), googleApiActivity2);
        if (alertDialogF == null) {
            return;
        }
        g(googleApiActivity, alertDialogF, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(Context context, int i, PendingIntent pendingIntent) {
        NotificationManager notificationManager;
        int i2;
        Bundle bundle;
        int i3;
        int i4;
        Log.w("GoogleApiAvailability", ps4.i("GMS core API Availability. ConnectionResult=", i, ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new j07(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = i == 6 ? zz6.e(context, "common_google_play_services_resolution_required_title") : zz6.c(context, i);
        if (strE == null) {
            strE = context.getResources().getString(com.google.ai.edge.litertlm.R.string.common_google_play_services_notification_ticker);
        }
        String strD = (i == 6 || i == 19) ? zz6.d(context, "common_google_play_services_resolution_required_text", zz6.a(context)) : zz6.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        ip2.i(systemService);
        NotificationManager notificationManager2 = (NotificationManager) systemService;
        v04 v04Var = new v04();
        ArrayList arrayList = new ArrayList();
        v04Var.b = arrayList;
        v04Var.c = new ArrayList();
        v04Var.d = new ArrayList();
        v04Var.i = true;
        v04Var.k = false;
        Notification notification = new Notification();
        v04Var.o = notification;
        v04Var.a = context;
        Context context2 = null;
        v04Var.m = null;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        v04Var.h = (byte) 0;
        v04Var.p = new ArrayList();
        v04Var.n = true;
        v04Var.k = true;
        notification.flags |= 16;
        v04Var.e = v04.a(strE);
        ba1 ba1Var = new ba1((byte) 29);
        ba1Var.m = v04.a(strD);
        v04Var.b(ba1Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = wf8.a;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            wf8.a = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            notification.icon = context.getApplicationInfo().icon;
            v04Var.h = (byte) 2;
            if (wf8.a(context)) {
                arrayList.add(new u04(resources.getString(com.google.ai.edge.litertlm.R.string.common_open_on_phone), pendingIntent));
            } else {
                v04Var.g = pendingIntent;
            }
        } else {
            notification.icon = R.drawable.stat_sys_warning;
            notification.tickerText = v04.a(resources.getString(com.google.ai.edge.litertlm.R.string.common_google_play_services_notification_ticker));
            notification.when = System.currentTimeMillis();
            v04Var.g = pendingIntent;
            v04Var.f = v04.a(strD);
        }
        synchronized (c) {
        }
        NotificationChannel notificationChannel = notificationManager2.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(com.google.ai.edge.litertlm.R.string.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager2.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager2.createNotificationChannel(notificationChannel);
        }
        v04Var.m = "com.google.android.gms.availability";
        Bundle bundle2 = new Bundle();
        Context context3 = v04Var.a;
        ArrayList arrayList2 = v04Var.d;
        Notification.Builder builder = new Notification.Builder(context3, v04Var.m);
        Notification notification2 = v04Var.o;
        builder.setWhen(notification2.when).setSmallIcon(notification2.icon, notification2.iconLevel).setContent(notification2.contentView).setTicker(notification2.tickerText, null).setVibrate(notification2.vibrate).setLights(notification2.ledARGB, notification2.ledOnMS, notification2.ledOffMS).setOngoing((notification2.flags & 2) != 0).setOnlyAlertOnce((notification2.flags & 8) != 0).setAutoCancel((notification2.flags & 16) != 0).setDefaults(notification2.defaults).setContentTitle(v04Var.e).setContentText(v04Var.f).setContentInfo(null).setContentIntent(v04Var.g).setDeleteIntent(notification2.deleteIntent).setFullScreenIntent(null, (notification2.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        builder.setLargeIcon((Icon) null);
        builder.setSubText(null).setUsesChronometer(false).setPriority(v04Var.h);
        Iterator it = v04Var.b.iterator();
        while (it.hasNext()) {
            u04 u04Var = (u04) it.next();
            IconCompat iconCompatA = u04Var.b;
            if (iconCompatA == null && (i4 = u04Var.d) != 0) {
                iconCompatA = IconCompat.a(i4);
                u04Var.b = iconCompatA;
            }
            Bundle bundle3 = u04Var.a;
            Iterator it2 = it;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(iconCompatA != null ? xk8.a(iconCompatA, context2) : context2, u04Var.e, u04Var.f);
            Bundle bundle4 = new Bundle(bundle3);
            bundle4.putBoolean("android.support.allowGeneratedReplies", true);
            builder2.setAllowGeneratedReplies(true);
            bundle4.putInt("android.support.action.semanticAction", 0);
            builder2.setSemanticAction(0);
            builder2.setContextual(false);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 31) {
                le.h(builder2);
            }
            if (i5 >= 37) {
                ud.a(builder2);
                ud.c(builder2);
            }
            bundle4.putBoolean("android.support.action.showsUserInterface", u04Var.c);
            builder2.addExtras(bundle4);
            builder.addAction(builder2.build());
            it = it2;
            context2 = null;
        }
        Bundle bundle5 = v04Var.l;
        if (bundle5 != null) {
            bundle2.putAll(bundle5);
        }
        builder.setShowWhen(v04Var.i);
        builder.setLocalOnly(v04Var.k);
        builder.setGroup(null);
        builder.setSortKey(null);
        builder.setGroupSummary(false);
        builder.setCategory(null);
        builder.setColor(0);
        builder.setVisibility(0);
        builder.setPublicVersion(null);
        builder.setSound(notification2.sound, notification2.audioAttributes);
        ArrayList arrayList3 = v04Var.p;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                builder.addPerson((String) it3.next());
            }
        }
        if (arrayList2.size() > 0) {
            Bundle bundle6 = v04Var.l;
            if (bundle6 == null) {
                bundle6 = new Bundle();
                v04Var.l = bundle6;
            }
            Bundle bundle7 = bundle6.getBundle("android.car.EXTENSIONS");
            if (bundle7 == null) {
                bundle7 = new Bundle();
            }
            Bundle bundle8 = new Bundle(bundle7);
            Bundle bundle9 = new Bundle();
            int i6 = 0;
            while (i6 < arrayList2.size()) {
                String string2 = Integer.toString(i6);
                u04 u04Var2 = (u04) arrayList2.get(i6);
                Bundle bundle10 = new Bundle();
                ArrayList arrayList4 = arrayList2;
                IconCompat iconCompat = u04Var2.b;
                IconCompat iconCompat2 = iconCompat;
                if (iconCompat == null && (i3 = u04Var2.d) != 0) {
                    IconCompat iconCompatA2 = IconCompat.a(i3);
                    u04Var2.b = iconCompatA2;
                    iconCompat2 = iconCompatA2;
                }
                Bundle bundle11 = u04Var2.a;
                int i7 = i6;
                bundle10.putInt("icon", iconCompat2 != null ? iconCompat2.b() : 0);
                bundle10.putCharSequence("title", u04Var2.e);
                bundle10.putParcelable("actionIntent", u04Var2.f);
                Bundle bundle12 = new Bundle(bundle11);
                bundle12.putBoolean("android.support.allowGeneratedReplies", true);
                bundle10.putBundle("extras", bundle12);
                bundle10.putParcelableArray("remoteInputs", null);
                bundle10.putBoolean("showsUserInterface", u04Var2.c);
                bundle10.putInt("semanticAction", 0);
                bundle9.putBundle(string2, bundle10);
                i6 = i7 + 1;
                arrayList2 = arrayList4;
                notificationManager2 = notificationManager2;
            }
            notificationManager = notificationManager2;
            bundle7.putBundle("invisible_actions", bundle9);
            bundle8.putBundle("invisible_actions", bundle9);
            Bundle bundle13 = v04Var.l;
            if (bundle13 == null) {
                bundle13 = new Bundle();
                v04Var.l = bundle13;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle7);
            bundle2.putBundle("android.car.EXTENSIONS", bundle8);
        } else {
            notificationManager = notificationManager2;
        }
        builder.setExtras(v04Var.l);
        builder.setRemoteInputHistory(null);
        builder.setBadgeIconType(0);
        builder.setSettingsText(null);
        builder.setShortcutId(null);
        builder.setTimeoutAfter(0L);
        builder.setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(v04Var.m)) {
            builder.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator it4 = v04Var.c.iterator();
        if (it4.hasNext()) {
            it4.next().getClass();
            zu3.c();
            return;
        }
        builder.setAllowSystemGeneratedContextualActions(v04Var.n);
        builder.setBubbleMetadata(null);
        if (Build.VERSION.SDK_INT >= 36) {
            h3.e(builder);
        }
        ba1 ba1Var2 = v04Var.j;
        if (ba1Var2 != null) {
            new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText((CharSequence) ba1Var2.m);
        }
        Notification notificationBuild = builder.build();
        if (ba1Var2 != null) {
            v04Var.j.getClass();
        }
        if (ba1Var2 != null && (bundle = notificationBuild.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "com.aibrowser.runtime.ba1");
        }
        if (i == 1 || i == 2 || i == 3) {
            oc2.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationBuild);
    }

    public final void i(Activity activity, md3 md3Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogF = f(activity, i, new m07(super.b(i, activity, "d"), md3Var), onCancelListener);
        if (alertDialogF == null) {
            return;
        }
        g(activity, alertDialogF, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
