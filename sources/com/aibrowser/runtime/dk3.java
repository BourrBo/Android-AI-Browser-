package com.aibrowser.runtime;

import com.aibrowser.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dk3 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ MainActivity l;

    public /* synthetic */ dk3(MainActivity mainActivity, byte b) {
        this.k = b;
        this.l = mainActivity;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        MainActivity mainActivity = this.l;
        switch (b) {
            case 0:
                int i = MainActivity.Z;
                mainActivity.finish();
                break;
            default:
                int i2 = MainActivity.Z;
                mainActivity.T.setValue(null);
                break;
        }
        return nm6Var;
    }
}
