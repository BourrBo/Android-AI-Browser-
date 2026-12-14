package com.aibrowser.runtime;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ok0 extends pk0 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ok0(Field field, boolean z, byte b) {
        super(field, z);
        this.f = b;
    }

    @Override // com.aibrowser.runtime.yk0
    public void f(Object[] objArr) {
        switch (this.f) {
            case 1:
                objArr.getClass();
                e(objArr.length);
                g(ix.K0(objArr));
                break;
            default:
                super.f(objArr);
                break;
        }
    }
}
