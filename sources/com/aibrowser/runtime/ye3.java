package com.aibrowser.runtime;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ye3 extends AbstractSet {
    public final /* synthetic */ byte k;
    public final /* synthetic */ af3 l;

    public /* synthetic */ ye3(af3 af3Var, byte b) {
        this.k = b;
        this.l = af3Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.k;
        af3 af3Var = this.l;
        switch (b) {
            case 0:
                af3Var.clear();
                break;
            default:
                af3Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        ze3 ze3VarA;
        byte b = this.k;
        af3 af3Var = this.l;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                ze3 ze3Var = null;
                if (key != null) {
                    try {
                        ze3VarA = af3Var.a(key, false);
                    } catch (ClassCastException unused) {
                        ze3VarA = null;
                    }
                    break;
                } else {
                    ze3VarA = null;
                }
                if (ze3VarA != null && Objects.equals(ze3VarA.q, entry.getValue())) {
                    ze3Var = ze3VarA;
                }
                return ze3Var != null;
            default:
                return af3Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.k;
        af3 af3Var = this.l;
        switch (b) {
            case 0:
                return new xe3(af3Var, (byte) 0);
            default:
                return new xe3(af3Var, (byte) 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        ze3 ze3VarA;
        byte b = this.k;
        ze3 ze3VarA2 = null;
        af3 af3Var = this.l;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                if (key != null) {
                    try {
                        ze3VarA = af3Var.a(key, false);
                    } catch (ClassCastException unused) {
                        ze3VarA = null;
                    }
                    break;
                } else {
                    ze3VarA = null;
                }
                if (ze3VarA != null && Objects.equals(ze3VarA.q, entry.getValue())) {
                    ze3VarA2 = ze3VarA;
                }
                if (ze3VarA2 == null) {
                    return false;
                }
                af3Var.c(ze3VarA2, true);
                return true;
            default:
                if (obj != null) {
                    try {
                        ze3VarA2 = af3Var.a(obj, false);
                        break;
                    } catch (ClassCastException unused2) {
                    }
                }
                if (ze3VarA2 != null) {
                    af3Var.c(ze3VarA2, true);
                }
                return ze3VarA2 != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.k;
        af3 af3Var = this.l;
        switch (b) {
            case 0:
                break;
        }
        return af3Var.m;
    }
}
