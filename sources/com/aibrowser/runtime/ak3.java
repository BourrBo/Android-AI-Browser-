package com.aibrowser.runtime;

import com.aibrowser.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ak3 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ MainActivity l;

    public /* synthetic */ ak3(MainActivity mainActivity, byte b) {
        this.k = b;
        this.l = mainActivity;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        MainActivity mainActivity = this.l;
        switch (b) {
            case 0:
                int i = MainActivity.Z;
                kv kvVar = mainActivity.P;
                if (kvVar != null) {
                    return new f84(new n8(kvVar));
                }
                qp2.m0("ownedActivityGuard");
                throw null;
            default:
                int i2 = MainActivity.Z;
                x98.a(mainActivity.a(), mainActivity.Y);
                return nm6.a;
        }
    }
}
