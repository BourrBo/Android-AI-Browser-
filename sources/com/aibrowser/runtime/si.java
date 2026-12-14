package com.aibrowser.runtime;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class si implements ComponentCallbacks2 {
    public final /* synthetic */ ti k;

    public si(ti tiVar) {
        this.k = tiVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ti tiVar = this.k;
        synchronized (tiVar) {
            if (((zz4) ((WeakReference) tiVar.b).get()) == null) {
                tiVar.g();
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        e05 e05VarC;
        long jB;
        ti tiVar = this.k;
        synchronized (tiVar) {
            try {
                zz4 zz4Var = (zz4) ((WeakReference) tiVar.b).get();
                if (zz4Var != null) {
                    wz4 wz4Var = zz4Var.a;
                    if (i >= 40) {
                        e05 e05VarC2 = zz4Var.c();
                        if (e05VarC2 != null) {
                            synchronized (e05VarC2.c) {
                                ((j05) e05VarC2.a.c).d(-1L);
                                oa oaVar = e05VarC2.b;
                                oaVar.l = 0;
                                ((LinkedHashMap) oaVar.m).clear();
                            }
                        }
                    } else if (i >= 20) {
                        ((ri) tiVar.c).a(wz4Var.a);
                    } else if (i >= 10 && (e05VarC = zz4Var.c()) != null) {
                        synchronized (e05VarC.c) {
                            jB = ((j05) e05VarC.a.c).b();
                        }
                        long j = jB / 2;
                        synchronized (e05VarC.c) {
                            ((j05) e05VarC.a.c).d(j);
                        }
                    }
                } else {
                    tiVar.g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
