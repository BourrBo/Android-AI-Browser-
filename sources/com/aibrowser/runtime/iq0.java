package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class iq0 extends t {
    public final uq3 m;
    public final List n;
    public final Collection o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq0(uq3 uq3Var, List list, Collection collection, ci3 ci3Var) {
        super(ci3Var);
        if (list == null) {
            j(1);
            throw null;
        }
        if (collection == null) {
            j(2);
            throw null;
        }
        if (ci3Var == null) {
            j(3);
            throw null;
        }
        this.m = uq3Var;
        this.n = Collections.unmodifiableList(new ArrayList(list));
        this.o = Collections.unmodifiableCollection(collection);
    }

    public static /* synthetic */ void j(int i) {
        String str = (i == 4 || i == 5 || i == 6 || i == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5 || i == 6 || i == 7) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i == 4) {
            objArr[1] = "getParameters";
        } else if (i == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i != 4 && i != 5 && i != 6 && i != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5 && i != 6 && i != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // com.aibrowser.runtime.zi6
    public final boolean F() {
        return true;
    }

    @Override // com.aibrowser.runtime.g2
    public final Collection a() {
        Collection collection = this.o;
        if (collection != null) {
            return collection;
        }
        j(6);
        throw null;
    }

    @Override // com.aibrowser.runtime.zi6
    public final List g() {
        List list = this.n;
        if (list != null) {
            return list;
        }
        j(4);
        throw null;
    }

    @Override // com.aibrowser.runtime.zi6
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final uq3 A() {
        uq3 uq3Var = this.m;
        if (uq3Var != null) {
            return uq3Var;
        }
        j(5);
        throw null;
    }

    public final String toString() {
        return rf1.f(this.m).a;
    }
}
