package com.aibrowser.runtime;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lc5 implements ks6 {
    public final Application a;
    public final js6 b;
    public final Bundle c;
    public final rd3 d;
    public final gm2 e;

    public lc5(Application application, jc5 jc5Var, Bundle bundle) {
        js6 js6Var;
        this.e = jc5Var.j();
        this.d = jc5Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            js6Var = js6.c;
            if (js6Var == null) {
                js6Var = new js6(application);
                js6.c = js6Var;
            }
        } else {
            js6Var = new js6(null);
        }
        this.b = js6Var;
    }

    @Override // com.aibrowser.runtime.ks6
    public final gs6 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        lw.n("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // com.aibrowser.runtime.ks6
    public final gs6 b(gy2 gy2Var, bt3 bt3Var) {
        gy2Var.getClass();
        return c(hw2.m(gy2Var), bt3Var);
    }

    @Override // com.aibrowser.runtime.ks6
    public final gs6 c(Class cls, bt3 bt3Var) {
        lr0 lr0Var = qp2.h;
        LinkedHashMap linkedHashMap = bt3Var.a;
        String str = (String) linkedHashMap.get(lr0Var);
        if (str == null) {
            lw.r("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(y75.J) == null || linkedHashMap.get(y75.K) == null) {
            if (this.d != null) {
                return d(cls, str);
            }
            lw.r("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(js6.d);
        boolean zIsAssignableFrom = fk.class.isAssignableFrom(cls);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? mc5.c(cls, mc5.b) : mc5.c(cls, mc5.a);
        if (constructorC == null) {
            return this.b.c(cls, bt3Var);
        }
        return (!zIsAssignableFrom || application == null) ? mc5.d(cls, constructorC, y75.v(bt3Var)) : mc5.d(cls, constructorC, application, y75.v(bt3Var));
    }

    public final gs6 d(Class cls, String str) {
        rd3 rd3Var = this.d;
        if (rd3Var == null) {
            lw.w("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean zIsAssignableFrom = fk.class.isAssignableFrom(cls);
        Application application = this.a;
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? mc5.c(cls, mc5.b) : mc5.c(cls, mc5.a);
        if (constructorC != null) {
            gm2 gm2Var = this.e;
            gm2Var.getClass();
            bc5 bc5VarB = rp8.b(gm2Var, rd3Var, str, this.c);
            gs6 gs6VarD = (!zIsAssignableFrom || application == null) ? mc5.d(cls, constructorC, bc5VarB.d()) : mc5.d(cls, constructorC, application, bc5VarB.d());
            gs6VarD.a("androidx.lifecycle.savedstate.vm.tag", bc5VarB);
            return gs6VarD;
        }
        if (application != null) {
            return this.b.a(cls);
        }
        ls6 ls6Var = ls6.a;
        if (ls6Var == null) {
            ls6Var = new ls6();
            ls6.a = ls6Var;
        }
        return ls6Var.a(cls);
    }

    public lc5() {
        this.b = new js6(null);
    }
}
