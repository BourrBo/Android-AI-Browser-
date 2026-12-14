package com.aibrowser.runtime;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.google.ai.edge.litertlm.R;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class iu6 {
    public final Context a;

    public iu6(Context context) {
        this.a = context;
    }

    public final void a(String str, bd0 bd0Var, k82 k82Var) {
        String strValueOf;
        IconCompat iconCompat;
        int i;
        InputStream inputStreamD;
        Bitmap bitmapDecodeStream;
        IconCompat iconCompat2;
        str.getClass();
        bd0Var.getClass();
        k82Var.getClass();
        String strConcat = "web-app-".concat(str);
        dr5 dr5Var = new dr5();
        Context context = this.a;
        dr5Var.a = context;
        dr5Var.b = strConcat;
        String str2 = bd0Var.e;
        dr5Var.d = str2;
        dr5Var.e = bd0Var.d;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(192, 192, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Long l = bd0Var.g;
        canvas.drawColor(l != null ? (int) l.longValue() : -12561230);
        Paint paint = new Paint(1);
        byte b = -1;
        paint.setColor(-1);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(104.0f);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        Character chValueOf = str2.length() == 0 ? null : Character.valueOf(str2.charAt(0));
        if (chValueOf == null || (strValueOf = String.valueOf(Character.toUpperCase(chValueOf.charValue()))) == null) {
            strValueOf = "W";
        }
        canvas.drawText(strValueOf, 96.0f, 132.0f, paint);
        IconCompat iconCompat3 = new IconCompat(1);
        iconCompat3.b = bitmapCreateBitmap;
        dr5Var.f = iconCompat3;
        Uri uri = Uri.parse(bd0Var.b);
        uri.getClass();
        dr5Var.c = new Intent[]{new Intent("com.aibrowser.action.OPEN_WEB_APP", uri).setComponent(new ComponentName(context.getPackageName(), "com.aibrowser.app.MainActivity")).addFlags(335544320)};
        dr5Var.g = true;
        if (TextUtils.isEmpty(dr5Var.d)) {
            lw.n("Shortcut must have a non-empty label");
            return;
        }
        Intent[] intentArr = dr5Var.c;
        if (intentArr == null || intentArr.length == 0) {
            lw.n("Shortcut must have an intent");
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        int maxShortcutCountPerActivity = ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getMaxShortcutCountPerActivity();
        if (maxShortcutCountPerActivity != 0) {
            if (i2 <= 29 && (iconCompat = dr5Var.f) != null && (((i = iconCompat.a) == 6 || i == 4) && (inputStreamD = iconCompat.d(context)) != null && (bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamD)) != null)) {
                if (i == 6) {
                    iconCompat2 = new IconCompat(5);
                    iconCompat2.b = bitmapDecodeStream;
                } else {
                    iconCompat2 = new IconCompat(1);
                    iconCompat2.b = bitmapDecodeStream;
                }
                dr5Var.f = iconCompat2;
            }
            if (i2 >= 30) {
                ((ShortcutManager) context.getSystemService(ShortcutManager.class)).pushDynamicShortcut(dr5Var.a());
            } else {
                ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
                if (!shortcutManager.isRateLimitingActive()) {
                    List<ShortcutInfo> dynamicShortcuts = shortcutManager.getDynamicShortcuts();
                    if (dynamicShortcuts.size() >= maxShortcutCountPerActivity) {
                        int rank = -1;
                        String id = null;
                        for (ShortcutInfo shortcutInfo : dynamicShortcuts) {
                            if (shortcutInfo.getRank() > rank) {
                                id = shortcutInfo.getId();
                                rank = shortcutInfo.getRank();
                            }
                        }
                        shortcutManager.removeDynamicShortcuts(Arrays.asList(id));
                    }
                    shortcutManager.addDynamicShortcuts(Arrays.asList(dr5Var.a()));
                }
            }
            try {
                fr5.b(context).getClass();
                ArrayList<dr5> arrayList = new ArrayList();
                if (arrayList.size() >= maxShortcutCountPerActivity) {
                    String[] strArr = new String[1];
                    String str3 = null;
                    for (dr5 dr5Var2 : arrayList) {
                        dr5Var2.getClass();
                        if (b < 0) {
                            str3 = dr5Var2.b;
                            b = 0;
                        }
                    }
                    strArr[0] = str3;
                    Arrays.asList(strArr);
                }
                Arrays.asList(dr5Var);
                Iterator it = ((ArrayList) fr5.a(context)).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        zu3.c();
                        return;
                    } else {
                        Collections.singletonList(dr5Var);
                        throw null;
                    }
                }
            } catch (Exception unused) {
                Iterator it2 = ((ArrayList) fr5.a(context)).iterator();
                if (it2.hasNext()) {
                    if (it2.next() != null) {
                        zu3.c();
                        return;
                    } else {
                        Collections.singletonList(dr5Var);
                        throw null;
                    }
                }
            } catch (Throwable th) {
                Iterator it3 = ((ArrayList) fr5.a(context)).iterator();
                if (!it3.hasNext()) {
                    fr5.d(context, dr5Var.b);
                    throw th;
                }
                if (it3.next() != null) {
                    zu3.c();
                    return;
                } else {
                    Collections.singletonList(dr5Var);
                    throw null;
                }
            }
            fr5.d(context, dr5Var.b);
        }
        if (((ShortcutManager) context.getSystemService(ShortcutManager.class)).isRequestPinShortcutSupported()) {
            k82Var.A(new m73(this, dr5Var, (byte) 28));
        }
    }

    public final void b(String str) {
        List<String> listV = qp2.V("web-app-".concat(str));
        Context context = this.a;
        fr5.c(context, listV);
        if (Build.VERSION.SDK_INT < 30) {
            fr5.c(context, listV);
        } else {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeLongLivedShortcuts(listV);
            fr5.b(context).getClass();
            Iterator it = ((ArrayList) fr5.a(context)).iterator();
            if (it.hasNext()) {
                it.next().getClass();
                zu3.c();
                return;
            }
        }
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).disableShortcuts(listV, context.getString(R.string.web_apps_shortcut_disabled));
        fr5.b(context).getClass();
        Iterator it2 = ((ArrayList) fr5.a(context)).iterator();
        if (it2.hasNext()) {
            it2.next().getClass();
            zu3.c();
        }
    }
}
