package com.aibrowser.runtime;

import java.util.Collection;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qf1 extends cs8 {
    public final /* synthetic */ pu1 a;
    public final /* synthetic */ LinkedHashSet b;
    public final /* synthetic */ boolean c;

    public qf1(pu1 pu1Var, LinkedHashSet linkedHashSet, boolean z) {
        this.a = pu1Var;
        this.b = linkedHashSet;
        this.c = z;
    }

    public static /* synthetic */ void d(int i) {
        Object[] objArr = new Object[3];
        if (i == 1) {
            objArr[0] = "fromSuper";
        } else if (i == 2) {
            objArr[0] = "fromCurrent";
        } else if (i == 3) {
            objArr[0] = "member";
        } else if (i != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i == 1 || i == 2) {
            objArr[2] = "conflict";
        } else if (i == 3 || i == 4) {
            objArr[2] = "setOverriddenDescriptors";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // com.aibrowser.runtime.cs8
    public final void a(ck0 ck0Var) {
        if (ck0Var == null) {
            d(0);
            throw null;
        }
        y74.r(ck0Var, new m(this, (byte) 14));
        this.b.add(ck0Var);
    }

    @Override // com.aibrowser.runtime.cs8
    public final void c(ck0 ck0Var, Collection collection) {
        if (ck0Var == null) {
            d(3);
            throw null;
        }
        if (!this.c || ck0Var.h() == 2) {
            ck0Var.e0(collection);
        }
    }
}
