package com.aibrowser.runtime;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class eg1 extends cs8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AbstractCollection b;

    public /* synthetic */ eg1(AbstractCollection abstractCollection, byte b) {
        this.a = b;
        this.b = abstractCollection;
    }

    @Override // com.aibrowser.runtime.cs8
    public final void a(ck0 ck0Var) {
        byte b = this.a;
        AbstractCollection abstractCollection = this.b;
        switch (b) {
            case 0:
                ck0Var.getClass();
                y74.r(ck0Var, null);
                ((ArrayList) abstractCollection).add(ck0Var);
                return;
            default:
                if (ck0Var == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "fakeOverride", "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4", "addFakeOverride"));
                }
                y74.r(ck0Var, null);
                ((LinkedHashSet) abstractCollection).add(ck0Var);
                return;
        }
    }

    @Override // com.aibrowser.runtime.cs8
    public final void b(ck0 ck0Var, ck0 ck0Var2) {
        switch (this.a) {
            case 0:
                if (ck0Var2 instanceof g92) {
                    g92 g92Var = (g92) ck0Var2;
                    Map linkedHashMap = g92Var.M;
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                        g92Var.M = linkedHashMap;
                    }
                    linkedHashMap.put(kg1.a, ck0Var);
                }
                break;
        }
    }

    private final void d(ck0 ck0Var, ck0 ck0Var2) {
    }
}
