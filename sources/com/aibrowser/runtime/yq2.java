package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yq2 {
    public static final Map a = il3.U(new gh4("PACKAGE", EnumSet.noneOf(r43.class)), new gh4("TYPE", EnumSet.of(r43.CLASS, r43.FILE)), new gh4("ANNOTATION_TYPE", EnumSet.of(r43.ANNOTATION_CLASS)), new gh4("TYPE_PARAMETER", EnumSet.of(r43.TYPE_PARAMETER)), new gh4("FIELD", EnumSet.of(r43.FIELD)), new gh4("LOCAL_VARIABLE", EnumSet.of(r43.LOCAL_VARIABLE)), new gh4("PARAMETER", EnumSet.of(r43.VALUE_PARAMETER)), new gh4("CONSTRUCTOR", EnumSet.of(r43.CONSTRUCTOR)), new gh4("METHOD", EnumSet.of(r43.FUNCTION, r43.PROPERTY_GETTER, r43.PROPERTY_SETTER)), new gh4("TYPE_USE", EnumSet.of(r43.TYPE)));
    public static final Map b = il3.U(new gh4("RUNTIME", q43.k), new gh4("CLASS", q43.l), new gh4("SOURCE", q43.m));

    public static hx a(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof f25) {
                arrayList.add(obj);
            }
        }
        ArrayList<r43> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterable iterable = (EnumSet) a.get(cv3.e(((f25) it.next()).b.name()).b());
            if (iterable == null) {
                iterable = sq1.k;
            }
            ns0.s0(arrayList2, iterable);
        }
        ArrayList arrayList3 = new ArrayList(js0.p0(arrayList2, 10));
        for (r43 r43Var : arrayList2) {
            c62 c62Var = dy5.u;
            c62Var.getClass();
            arrayList3.add(new bu1(new aq0(c62Var.b(), c62Var.a.g()), cv3.e(r43Var.name())));
        }
        return new hx(arrayList3, lf1.x);
    }
}
