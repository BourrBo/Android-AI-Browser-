package com.aibrowser.runtime;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class js6 extends ls6 {
    public static js6 c;
    public static final wz7 d = new wz7((byte) 21);
    public final Application b;

    public js6(Application application) {
        this.b = application;
    }

    @Override // com.aibrowser.runtime.ls6, com.aibrowser.runtime.ks6
    public final gs6 a(Class cls) {
        Application application = this.b;
        if (application != null) {
            return d(cls, application);
        }
        lw.w("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    @Override // com.aibrowser.runtime.ls6, com.aibrowser.runtime.ks6
    public final gs6 c(Class cls, bt3 bt3Var) {
        if (this.b != null) {
            return a(cls);
        }
        Application application = (Application) bt3Var.a.get(d);
        if (application != null) {
            return d(cls, application);
        }
        if (!fk.class.isAssignableFrom(cls)) {
            return ao2.o(cls);
        }
        lw.n("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    public final gs6 d(Class cls, Application application) {
        if (!fk.class.isAssignableFrom(cls)) {
            return ao2.o(cls);
        }
        try {
            gs6 gs6Var = (gs6) cls.getConstructor(Application.class).newInstance(application);
            gs6Var.getClass();
            return gs6Var;
        } catch (IllegalAccessException e) {
            zu3.k("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            zu3.k("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            zu3.k("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            zu3.k("Cannot create an instance of ", cls, e4);
            return null;
        }
    }
}
