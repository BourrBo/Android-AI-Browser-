package com.aibrowser.runtime;

import android.os.LocaleList;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bd implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ sd l;

    public /* synthetic */ bd(sd sdVar, byte b) {
        this.k = b;
        this.l = sdVar;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        int i = 0;
        sd sdVar = this.l;
        switch (b) {
            case 0:
                jk jkVar = sdVar.a0;
                if (jkVar != null) {
                    int childCount = jkVar.getChildCount();
                    while (i < childCount) {
                        View childAt = jkVar.getChildAt(i);
                        dk dkVar = childAt instanceof dk ? (dk) childAt : null;
                        if (dkVar != null && dkVar.isLayoutRequested()) {
                            dkVar.layout(dkVar.getLeft(), dkVar.getTop(), dkVar.getRight(), dkVar.getBottom());
                        }
                        i++;
                    }
                }
                return nm6.a;
            case 1:
                if (sdVar.isAttachedToWindow()) {
                    if (sd.W0 == null) {
                        id idVar = new id();
                        sd.W0 = idVar;
                        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                        try {
                            if (sd.S0 == null) {
                                sd.S0 = Class.forName("android.os.SystemProperties");
                            }
                            Method declaredMethod = sd.U0;
                            if (declaredMethod == null) {
                                StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                                Class cls = sd.S0;
                                declaredMethod = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                                sd.U0 = declaredMethod;
                            }
                            if (declaredMethod != null) {
                                declaredMethod.invoke(null, idVar);
                            }
                            break;
                        } catch (Throwable unused) {
                        }
                        StrictMode.setVmPolicy(vmPolicy);
                    }
                    tt3 tt3Var = sd.V0;
                    synchronized (tt3Var) {
                        tt3Var.a(sdVar);
                    }
                }
                return nm6.a;
            case 2:
                Boolean bool = (Boolean) sdVar.z.getValue();
                bool.getClass();
                return bool;
            case 3:
                LocaleList locales = sdVar.getConfiguration().getLocales();
                rh3 rh3Var = new rh3(new sh3(locales));
                if (locales.isEmpty()) {
                    rh3Var = new rh3(new sh3(LocaleList.getDefault()));
                }
                int iC = rh3Var.c();
                ArrayList arrayList = new ArrayList(iC);
                while (i < iC) {
                    Locale localeB = rh3Var.b(i);
                    localeB.getClass();
                    arrayList.add(new ph3(localeB));
                    i++;
                }
                return new qh3(arrayList);
            default:
                MotionEvent motionEvent = sdVar.x0;
                if (motionEvent != null) {
                    boolean zContains = qp2.W(9, 7, 8).contains(Integer.valueOf(motionEvent.getActionMasked()));
                    MotionEvent motionEvent2 = sdVar.x0;
                    boolean z = motionEvent2 != null && motionEvent2.getButtonState() == 0;
                    if (zContains && z) {
                        sdVar.y0 = SystemClock.uptimeMillis();
                        sdVar.post(sdVar.F0);
                    }
                }
                sdVar.L0.a();
                return nm6.a;
        }
    }
}
