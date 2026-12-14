package com.aibrowser.runtime;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sk0 extends tk0 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sk0(Field field, boolean z, boolean z2, byte b) {
        super(field, z, z2);
        this.g = b;
    }

    @Override // com.aibrowser.runtime.tk0, com.aibrowser.runtime.yk0
    public void f(Object[] objArr) {
        switch (this.g) {
            case 1:
                objArr.getClass();
                super.f(objArr);
                g(ix.K0(objArr));
                break;
            default:
                super.f(objArr);
                break;
        }
    }
}
