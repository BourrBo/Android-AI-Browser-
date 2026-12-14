package com.aibrowser.runtime;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.aibrowser.core.database.AiBrowserDatabase_Impl;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ai implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ ai(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        boolean z = true;
        int i = 1;
        z = true;
        byte b = 0;
        Object obj = null;
        switch (this.k) {
            case 0:
                t60.D((bi) this.l);
                return nm6.a;
            case 1:
                return nm6.a;
            case 2:
                Object[] objArr = (Object[]) this.l;
                objArr.getClass();
                return new x0(objArr);
            case 3:
                return Long.valueOf(((cm5) ((bm5) this.l)).b());
            case 4:
                bx0 bx0Var = (bx0) this.l;
                boolean zA = eo2.a(0L, 0L);
                View view = bx0Var.a;
                return zA ? p78.a(view) : if8.a(ds3.h(view.getContext()));
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new p96((c74) this.l, 0.0f);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                File file = (File) this.l;
                synchronized (oy1.d) {
                    oy1.c.remove(file.getAbsolutePath());
                }
                return nm6.a;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                t72 t72Var = (t72) this.l;
                s72 s72Var = new s72(t72Var.k, t72Var.l, new u95((byte) 28), t72Var.m);
                s72Var.setWriteAheadLoggingEnabled(t72Var.o);
                return s72Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ((z92) this.l).m();
            case lo8.a /* 9 */:
                if (((ke2) this.l).F != null) {
                    return nm6.a;
                }
                ul2.b("Font resolution state is not set.");
                lw.m();
                return null;
            case lo8.b /* 10 */:
                return Float.valueOf(hq2.u(((d31) this.l).w()));
            case 11:
                Object systemService = ((View) ((kr) this.l).l).getContext().getSystemService("input_method");
                systemService.getClass();
                return (InputMethodManager) systemService;
            case lo8.c /* 12 */:
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = ((gq2) this.l).a;
                if (aiBrowserDatabase_Impl.j() && !aiBrowserDatabase_Impl.l()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 13:
                m63 m63Var = ((i63) this.l).Q;
                m63Var.p.J = true;
                mj3 mj3Var = m63Var.q;
                if (mj3Var != null) {
                    mj3Var.S0();
                }
                return nm6.a;
            case 14:
                pk3 pk3Var = (pk3) ((ud3) this.l).a.l;
                if (!pk3Var.l) {
                    if (pk3Var.m) {
                        vr4.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    pk3Var.a();
                    pk3Var.m = true;
                }
                return nm6.a;
            case xb8.e /* 15 */:
                ArrayList arrayList = (ArrayList) ((s00) this.l).e;
                if (!arrayList.isEmpty()) {
                    Object obj2 = arrayList.get(0);
                    float fC = ((jh4) obj2).a.c();
                    int size = arrayList.size() - 1;
                    if (1 <= size) {
                        while (true) {
                            Object obj3 = arrayList.get(i);
                            float fC2 = ((jh4) obj3).a.c();
                            if (Float.compare(fC, fC2) < 0) {
                                obj2 = obj3;
                                fC = fC2;
                            }
                            if (i != size) {
                                i++;
                            }
                        }
                    }
                    obj = obj2;
                }
                jh4 jh4Var = (jh4) obj;
                return Float.valueOf(jh4Var != null ? jh4Var.a.c() : 0.0f);
            case 16:
                pv3 pv3Var = (pv3) this.l;
                if (!pv3Var.s) {
                    lw.r("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
                    return null;
                }
                if (pv3Var.u.i == cd3.k) {
                    lw.r("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
                    return null;
                }
                ks6 ks6Var = (ks6) pv3Var.v.getValue();
                o31 o31VarY = hq2.y(pv3Var);
                ks6Var.getClass();
                o31VarY.getClass();
                u51 u51Var = new u51(pv3Var.f(), ks6Var, o31VarY);
                gy2 gy2VarB = f35.a.b(kc5.class);
                String strQ = gy2VarB.q();
                if (strQ != null) {
                    return ((kc5) u51Var.t(gy2VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strQ))).e();
                }
                lw.n("Local and anonymous classes can not be ViewModels");
                return null;
            case 17:
                return new zv3((String) this.l);
            case 18:
                return fo2.m((Context) this.l);
            case 19:
                return ((xx3) this.l).d;
            case 20:
                return ((by3) this.l).e1();
            case 21:
                return new d44((f44) this.l);
            case 22:
                return new vk1(qu2.x(24.0f, 16.0f, ((u86) this.l).a()));
            case 23:
                bj4 bj4Var = (bj4) this.l;
                return bj4Var.k.q(bj4Var.l);
            case 24:
                File file2 = (File) ((bl) this.l).a();
                String name = file2.getName();
                name.getClass();
                if (!j06.E0('.', name, "").equals("preferences_pb")) {
                    lw.p("File extension for file: ", file2, " does not match required extension for Preferences file: preferences_pb");
                    return null;
                }
                File absoluteFile = file2.getAbsoluteFile();
                absoluteFile.getClass();
                return absoluteFile;
            case 25:
                e15 e15Var = (e15) this.l;
                e15Var.i = null;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    e15Var.a();
                    return nm6.a;
                } finally {
                    Trace.endSection();
                }
            case 26:
                qb5 qb5Var = (qb5) this.l;
                nc5 nc5Var = qb5Var.k;
                Object obj4 = qb5Var.n;
                if (obj4 != null) {
                    return nc5Var.d(qb5Var, obj4);
                }
                lw.n("Value should be initialized");
                return null;
            case 27:
                gm2 gm2Var = ((xb5) this.l).m;
                if (gm2Var == null) {
                    return null;
                }
                Bundle bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                gm2Var.H(bundleB);
                if (bundleB.isEmpty()) {
                    return null;
                }
                return bundleB;
            case 28:
                return y75.D((ns6) this.l);
            default:
                jc5 jc5Var = (jc5) this.l;
                jc5Var.m().a(new b15(jc5Var, b));
                return nm6.a;
        }
    }
}
