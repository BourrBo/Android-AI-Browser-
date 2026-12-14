package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vw extends gs0 {
    public final /* synthetic */ byte b;
    public final sf3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw(zz2 zz2Var, byte b) {
        super(zz2Var);
        this.b = b;
        zz2Var.getClass();
        switch (b) {
            case 1:
                super(zz2Var);
                nn5 nn5VarD = zz2Var.d();
                nn5VarD.getClass();
                this.c = new tw(nn5VarD, (byte) 2);
                break;
            case 2:
                super(zz2Var);
                nn5 nn5VarD2 = zz2Var.d();
                nn5VarD2.getClass();
                this.c = new tw(nn5VarD2, (byte) 3);
                break;
            default:
                nn5 nn5VarD3 = zz2Var.d();
                nn5VarD3.getClass();
                this.c = new tw(nn5VarD3, (byte) 1);
                break;
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        byte b = this.b;
        sf3 sf3Var = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return (tw) sf3Var;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object e() {
        switch (this.b) {
            case 0:
                return new ArrayList();
            case 1:
                return new HashSet();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // com.aibrowser.runtime.h0
    public final int f(Object obj) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList.size();
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                return hashSet.size();
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet.size();
        }
    }

    @Override // com.aibrowser.runtime.h0
    public final Object k(Object obj) {
        switch (this.b) {
            case 0:
                throw null;
            case 1:
                throw null;
            default:
                throw null;
        }
    }

    @Override // com.aibrowser.runtime.h0
    public final Object l(Object obj) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList;
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                return hashSet;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet;
        }
    }

    @Override // com.aibrowser.runtime.gs0
    public final void m(int i, Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                arrayList.add(i, obj2);
                break;
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                hashSet.add(obj2);
                break;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                linkedHashSet.add(obj2);
                break;
        }
    }
}
