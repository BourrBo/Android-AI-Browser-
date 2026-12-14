package com.aibrowser.runtime;

import android.app.Application;
import com.aibrowser.feature.password.AiBrowserAutofillService;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ao5 implements ha2 {
    public final AiBrowserAutofillService k;
    public x41 l;

    public ao5(AiBrowserAutofillService aiBrowserAutofillService) {
        this.k = aiBrowserAutofillService;
    }

    @Override // com.aibrowser.runtime.ha2
    public final Object c() {
        x41 x41Var = this.l;
        if (x41Var != null) {
            return x41Var;
        }
        Application application = this.k.getApplication();
        boolean z = application instanceof ha2;
        Class<?> cls = application.getClass();
        if (!z) {
            lw.o("Hilt service must be attached to an @HiltAndroidApp Application. Found: ", cls);
            return null;
        }
        x41 x41Var2 = new x41(((z41) ((zn5) pj6.b0(application, zn5.class))).b);
        this.l = x41Var2;
        return x41Var2;
    }
}
