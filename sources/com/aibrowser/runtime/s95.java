package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s95 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ArrayList l;

    public /* synthetic */ s95(ArrayList arrayList, byte b) {
        this.k = b;
        this.l = arrayList;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ArrayList arrayList = this.l;
        tm4 tm4Var = (tm4) obj;
        switch (b) {
            case 0:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    tm4.k(tm4Var, (um4) arrayList.get(i), 0, 0);
                }
                break;
            default:
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    tm4.f(tm4Var, (um4) arrayList.get(i2), 0, 0);
                }
                break;
        }
        return nm6Var;
    }
}
