package com.aibrowser.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g58 {
    public static int a(Context context, String str) {
        if (str == null) {
            zu3.f("permission must be non-null");
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return new w04(context).a.areNotificationsEnabled() ? 0 : -1;
    }

    public static final boolean b(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                int i4 = i3 + 1;
                if (i3 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt == ')' && (i2 = i2 - 1) == 0 && i3 != str.length() - 1) {
                    }
                    i++;
                    i3 = i4;
                }
            }
            if (i2 == 0) {
                return qp2.o(j06.K0(str.substring(1, str.length() - 1)).toString(), str2);
            }
        }
        return false;
    }

    public static final String c(Collection collection) {
        return !collection.isEmpty() ? k06.M(is0.L0(collection, ",\n", "\n", "\n", null, 56)).concat("},") : " }";
    }

    public static ColorStateList d(Context context, int i) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        o55 o55Var;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        p55 p55Var = new p55(resources, theme);
        synchronized (q55.c) {
            try {
                SparseArray sparseArray = (SparseArray) q55.b.get(p55Var);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (o55Var = (o55) sparseArray.get(i)) == null) {
                    colorStateList = null;
                } else {
                    if (o55Var.b.equals(resources.getConfiguration())) {
                        if (theme != null || o55Var.c != 0) {
                            if (theme == null || o55Var.c != theme.hashCode()) {
                            }
                        }
                        colorStateList = o55Var.a;
                    }
                    sparseArray.remove(i);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = q55.a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        if (i2 < 28 || i2 > 31) {
            try {
                colorStateListA = bt0.a(resources, resources.getXml(i), theme);
            } catch (Exception e) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
            }
        }
        if (colorStateListA == null) {
            return resources.getColorStateList(i, theme);
        }
        synchronized (q55.c) {
            try {
                WeakHashMap weakHashMap = q55.b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(p55Var);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(p55Var, sparseArray2);
                }
                sparseArray2.append(i, new o55(colorStateListA, p55Var.a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }

    public static final String e(Collection collection) {
        return k06.M(is0.L0(collection, ",", null, null, null, 62)).concat(k06.M(" }"));
    }

    public static final String f(Collection collection) {
        return k06.M(is0.L0(collection, ",", null, null, null, 62)).concat(k06.M("},"));
    }

    public static void g(Activity activity, String[] strArr, int i) {
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (TextUtils.isEmpty(strArr[i2])) {
                lw.n(ps4.n(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
                return;
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i2], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i2));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < strArr.length; i4++) {
                if (!hashSet.contains(Integer.valueOf(i4))) {
                    strArr2[i3] = strArr[i4];
                    i3++;
                }
            }
        }
        activity.requestPermissions(strArr, i);
    }

    public static void h(Activity activity, Intent intent, int i, Bundle bundle) {
        activity.startActivityForResult(intent, i, bundle);
    }

    public static void i(Activity activity, IntentSender intentSender, int i, Intent intent, int i2, int i3, Bundle bundle) throws IntentSender.SendIntentException {
        activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, 0, bundle);
    }
}
