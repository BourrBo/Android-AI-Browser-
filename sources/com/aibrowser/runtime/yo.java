package com.aibrowser.runtime;

import android.os.Bundle;
import com.aibrowser.app.MainActivity;
import java.util.Arrays;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yo implements hc5 {
    public final /* synthetic */ byte a;
    public final Object b;

    public yo(gm2 gm2Var) {
        this.a = (byte) 1;
        this.b = new LinkedHashSet();
        gm2Var.K("androidx.savedstate.Restarter", this);
    }

    @Override // com.aibrowser.runtime.hc5
    public final Bundle a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                ((MainActivity) obj).l();
                return bundle;
            default:
                Bundle bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                qu2.E(bundleB, "classes_to_restore", is0.j1((LinkedHashSet) obj));
                return bundleB;
        }
    }

    public void b(String str) {
        ((LinkedHashSet) this.b).add(str);
    }

    public yo(MainActivity mainActivity) {
        this.a = (byte) 0;
        this.b = mainActivity;
    }
}
