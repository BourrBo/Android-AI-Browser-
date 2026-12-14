package com.aibrowser.runtime;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e35 extends vj8 {
    public final /* synthetic */ byte B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e35(byte b) {
        super((byte) 29);
        this.B = b;
    }

    @Override // com.aibrowser.runtime.vj8
    public String o(Method method, int i) {
        switch (this.B) {
            case 1:
                Parameter parameter = method.getParameters()[i];
                if (!parameter.isNamePresent()) {
                    return super.o(method, i);
                }
                return "parameter '" + parameter.getName() + '\'';
            default:
                return super.o(method, i);
        }
    }

    @Override // com.aibrowser.runtime.vj8
    public final Object q(Object obj, Method method, Object[] objArr) {
        switch (this.B) {
            case 0:
                break;
        }
        return ef8.a(obj, method, objArr);
    }

    @Override // com.aibrowser.runtime.vj8
    public final boolean r(Method method) {
        switch (this.B) {
            case 0:
                break;
        }
        return method.isDefault();
    }
}
