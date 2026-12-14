package com.aibrowser.runtime;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yq7 implements br1 {
    public static final wt2 d = new wt2((byte) 6);
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public yq7(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 2:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
        }
    }

    @Override // com.aibrowser.runtime.br1
    public final /* bridge */ /* synthetic */ br1 a(Class cls, r14 r14Var) {
        byte b = this.a;
        HashMap map = this.c;
        HashMap map2 = this.b;
        switch (b) {
            case 0:
                map2.put(cls, r14Var);
                map.remove(cls);
                break;
            case 1:
                map2.put(cls, r14Var);
                map.remove(cls);
                break;
            default:
                map2.put(cls, r14Var);
                map.remove(cls);
                break;
        }
        return this;
    }
}
