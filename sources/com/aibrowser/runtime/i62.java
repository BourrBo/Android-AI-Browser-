package com.aibrowser.runtime;

import android.content.Context;
import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l62 b;

    public /* synthetic */ i62(l62 l62Var, byte b) {
        this.a = b;
        this.b = l62Var;
    }

    public final void a() {
        switch (this.a) {
            case 0:
                l62 l62Var = this.b;
                ((ic5) l62Var.c0.k).a();
                y75.w(l62Var);
                Bundle bundle = l62Var.l;
                l62Var.c0.G(bundle != null ? bundle.getBundle("registryState") : null);
                break;
            default:
                l62 l62Var2 = this.b;
                w01 w01Var = l62Var2.Y;
                Context context = l62Var2.E.Z;
                w01Var.b = context;
                Iterator it = w01Var.a.iterator();
                while (it.hasNext()) {
                    ((i44) it.next()).a(context);
                }
                break;
        }
    }
}
