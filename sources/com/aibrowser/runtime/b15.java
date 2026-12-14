package com.aibrowser.runtime;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class b15 implements ld3 {
    public final /* synthetic */ byte k;
    public final Object l;

    public /* synthetic */ b15(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.ld3
    public final void b(od3 od3Var, bd3 bd3Var) {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                jc5 jc5Var = (jc5) obj;
                if (bd3Var != bd3.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                od3Var.m().f(this);
                Bundle bundleJ = jc5Var.j().j("androidx.savedstate.Restarter");
                if (bundleJ == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleJ.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    lw.r("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    return;
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, b15.class.getClassLoader()).asSubclass(gc5.class);
                        clsAsSubclass.getClass();
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                objNewInstance.getClass();
                                ((rc3) ((gc5) objNewInstance)).a(jc5Var);
                            } catch (Exception e) {
                                zu3.l(ps4.k("Failed to instantiate ", str), e);
                                return;
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        zu3.l(ps4.l("Class ", str, " wasn't found"), e3);
                        return;
                    }
                }
                return;
            case 1:
                zu0 zu0Var = (zu0) obj;
                if (zu0Var.o == null) {
                    uu0 uu0Var = (uu0) zu0Var.getLastNonConfigurationInstance();
                    if (uu0Var != null) {
                        zu0Var.o = uu0Var.a;
                    }
                    if (zu0Var.o == null) {
                        zu0Var.o = new ms6();
                    }
                }
                zu0Var.k.f(this);
                return;
            default:
                if (bd3Var != bd3.ON_CREATE) {
                    zu3.g("Next event must be ON_CREATE, it was ", bd3Var);
                    return;
                } else {
                    od3Var.m().f(this);
                    ((ec5) obj).b();
                    return;
                }
        }
    }
}
