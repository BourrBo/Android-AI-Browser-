package com.aibrowser.runtime;

import java.lang.reflect.Field;
import java.lang.reflect.Member;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g25 extends i25 {
    public final Field a;

    public g25(Field field) {
        this.a = field;
    }

    @Override // com.aibrowser.runtime.i25
    public final Member b() {
        return this.a;
    }
}
