package com.aibrowser.runtime;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xu0 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final ArrayList d = new ArrayList();
    public final transient LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final Bundle g = new Bundle();
    public final /* synthetic */ zu0 h;

    public xu0(zu0 zu0Var) {
        this.h = zu0Var;
    }

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        j5 j5Var = (j5) this.e.get(str);
        if ((j5Var != null ? j5Var.a : null) != null) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(str)) {
                j5Var.a.c(j5Var.b.c(intent, i2));
                arrayList.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new x4(intent, i2));
        return true;
    }

    public final void b(final int i, z4 z4Var, Object obj) {
        Bundle bundleExtra;
        final int i2;
        zu0 zu0Var = this.h;
        final k3 k3VarB = z4Var.b(zu0Var, obj);
        final byte b = 0;
        if (k3VarB != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: com.aibrowser.runtime.wu0
                public final /* synthetic */ xu0 l;

                {
                    this.l = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    Object obj2 = k3VarB;
                    int i3 = i;
                    xu0 xu0Var = this.l;
                    switch (b2) {
                        case 0:
                            Object obj3 = ((k3) obj2).a;
                            String str = (String) xu0Var.a.get(Integer.valueOf(i3));
                            if (str != null) {
                                j5 j5Var = (j5) xu0Var.e.get(str);
                                if ((j5Var != null ? j5Var.a : null) != null) {
                                    y4 y4Var = j5Var.a;
                                    if (xu0Var.d.remove(str)) {
                                        y4Var.c(obj3);
                                    }
                                } else {
                                    xu0Var.g.remove(str);
                                    xu0Var.f.put(str, obj3);
                                }
                                break;
                            }
                            break;
                        default:
                            xu0Var.a(i3, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj2));
                            break;
                    }
                }
            });
            return;
        }
        Intent intentA = z4Var.a(zu0Var, obj);
        if (intentA.getExtras() != null) {
            Bundle extras = intentA.getExtras();
            extras.getClass();
            if (extras.getClassLoader() == null) {
                intentA.setExtrasClassLoader(zu0Var.getClassLoader());
            }
        }
        if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentA.getAction())) {
            String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            g58.g(zu0Var, stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentA.getAction())) {
            g58.h(zu0Var, intentA, i, bundle);
            return;
        }
        lo2 lo2Var = (lo2) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            lo2Var.getClass();
            i2 = i;
            try {
                g58.i(zu0Var, lo2Var.d(), i2, lo2Var.a(), lo2Var.b(), lo2Var.c(), bundle);
            } catch (IntentSender.SendIntentException e) {
                e = e;
                final IntentSender.SendIntentException sendIntentException = e;
                final byte b2 = 1;
                new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: com.aibrowser.runtime.wu0
                    public final /* synthetic */ xu0 l;

                    {
                        this.l = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        Object obj2 = sendIntentException;
                        int i3 = i2;
                        xu0 xu0Var = this.l;
                        switch (b3) {
                            case 0:
                                Object obj3 = ((k3) obj2).a;
                                String str = (String) xu0Var.a.get(Integer.valueOf(i3));
                                if (str != null) {
                                    j5 j5Var = (j5) xu0Var.e.get(str);
                                    if ((j5Var != null ? j5Var.a : null) != null) {
                                        y4 y4Var = j5Var.a;
                                        if (xu0Var.d.remove(str)) {
                                            y4Var.c(obj3);
                                        }
                                    } else {
                                        xu0Var.g.remove(str);
                                        xu0Var.f.put(str, obj3);
                                    }
                                    break;
                                }
                                break;
                            default:
                                xu0Var.a(i3, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj2));
                                break;
                        }
                    }
                });
            }
        } catch (IntentSender.SendIntentException e2) {
            e = e2;
            i2 = i;
        }
    }

    public final gm2 c(String str, z4 z4Var, y4 y4Var) {
        d(str);
        this.e.put(str, new j5(y4Var, z4Var));
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            y4Var.c(obj);
        }
        Bundle bundle = this.g;
        x4 x4Var = (x4) rl3.M(str, bundle);
        if (x4Var != null) {
            bundle.remove(str);
            y4Var.c(z4Var.c(x4Var.l, x4Var.k));
        }
        gm2 gm2Var = new gm2();
        gm2Var.k = this;
        gm2Var.l = str;
        return gm2Var;
    }

    public final void d(String str) {
        LinkedHashMap linkedHashMap = this.b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : (sz0) hn5.K(new i5((byte) 0))) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.a;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        zu3.n("Sequence contains no element matching the predicate.");
    }

    public final void e(String str) {
        Integer num;
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + linkedHashMap.get(str));
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((x4) rl3.M(str, bundle)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.c;
        k5 k5Var = (k5) linkedHashMap2.get(str);
        if (k5Var != null) {
            k5Var.a();
            linkedHashMap2.remove(str);
        }
    }
}
