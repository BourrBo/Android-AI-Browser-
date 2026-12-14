package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rd2 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ List l;

    public /* synthetic */ rd2(List list, byte b) {
        this.k = b;
        this.l = list;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        List list = this.l;
        switch (b) {
            case 0:
                return list;
            case 1:
                return ((a03) list.get(0)).J();
            default:
                return ((a03) list.get(0)).J();
        }
    }
}
