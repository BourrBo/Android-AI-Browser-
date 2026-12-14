package com.aibrowser.runtime;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zr4 {
    public static final us2 a = new us2(e14.l, false);
    public static final us2 b;
    public static final us2 c;
    public static final LinkedHashMap d;

    static {
        e14 e14Var = e14.m;
        b = new us2(e14Var, false);
        c = new us2(e14Var, true);
        ry3 ry3Var = new ry3();
        new d14(ry3Var, "java/util/Iterator", (byte) 19).J0("forEachRemaining", null, new dj6((byte) 17));
        new d14(ry3Var, "java/lang/Iterable", (byte) 19).J0("spliterator", null, new dj6((byte) 28));
        d14 d14Var = new d14(ry3Var, "java/util/Collection", (byte) 19);
        d14Var.J0("removeIf", null, new xr4((byte) 9));
        d14Var.J0("stream", null, new xr4((byte) 20));
        d14Var.J0("parallelStream", null, new xr4((byte) 25));
        d14 d14Var2 = new d14(ry3Var, "java/util/List", (byte) 19);
        d14Var2.J0("replaceAll", null, new xr4((byte) 26));
        d14Var2.J0("addFirst", "2.1", new xr4((byte) 27));
        d14Var2.J0("addLast", "2.1", new xr4((byte) 28));
        d14Var2.J0("removeFirst", "2.1", new xr4((byte) 29));
        d14Var2.J0("removeLast", "2.1", new yr4((byte) 0));
        d14 d14Var3 = new d14(ry3Var, "java/util/LinkedList", (byte) 19);
        d14Var3.J0("addFirst", "2.1", new dj6((byte) 18));
        d14Var3.J0("addLast", "2.1", new dj6((byte) 19));
        d14Var3.J0("removeFirst", "2.1", new dj6((byte) 20));
        d14Var3.J0("removeLast", "2.1", new dj6((byte) 21));
        d14 d14Var4 = new d14(ry3Var, "java/util/LinkedHashSet", (byte) 19);
        d14Var4.J0("addFirst", "2.2", new dj6((byte) 22));
        d14Var4.J0("addLast", "2.2", new dj6((byte) 23));
        d14Var4.J0("removeFirst", "2.2", new dj6((byte) 24));
        d14Var4.J0("removeLast", "2.2", new dj6((byte) 25));
        d14Var4.J0("getFirst", "2.2", new dj6((byte) 26));
        d14Var4.J0("getLast", "2.2", new dj6((byte) 27));
        d14 d14Var5 = new d14(ry3Var, "java/util/Map", (byte) 19);
        d14Var5.J0("forEach", null, new dj6((byte) 29));
        d14Var5.J0("putIfAbsent", null, new xr4((byte) 0));
        d14Var5.J0("replace", null, new xr4((byte) 1));
        d14Var5.J0("replace", null, new xr4((byte) 2));
        d14Var5.J0("replaceAll", null, new xr4((byte) 3));
        d14Var5.J0("compute", null, new xr4((byte) 4));
        d14Var5.J0("computeIfAbsent", null, new xr4((byte) 5));
        d14Var5.J0("computeIfPresent", null, new xr4((byte) 6));
        d14Var5.J0("merge", null, new xr4((byte) 7));
        d14 d14Var6 = new d14(ry3Var, "java/util/LinkedHashMap", (byte) 19);
        d14Var6.J0("putFirst", "2.2", new xr4((byte) 8));
        d14Var6.J0("putLast", "2.2", new xr4((byte) 10));
        d14 d14Var7 = new d14(ry3Var, "java/util/Optional", (byte) 19);
        d14Var7.J0("empty", null, new xr4((byte) 11));
        d14Var7.J0("of", null, new xr4((byte) 12));
        d14Var7.J0("ofNullable", null, new xr4((byte) 13));
        d14Var7.J0("get", null, new xr4((byte) 14));
        d14Var7.J0("ifPresent", null, new xr4((byte) 15));
        new d14(ry3Var, "java/lang/ref/Reference", (byte) 19).J0("get", null, new xr4((byte) 16));
        new d14(ry3Var, "java/util/function/Predicate", (byte) 19).J0("test", null, new xr4((byte) 17));
        new d14(ry3Var, "java/util/function/BiPredicate", (byte) 19).J0("test", null, new xr4((byte) 18));
        new d14(ry3Var, "java/util/function/Consumer", (byte) 19).J0("accept", null, new xr4((byte) 19));
        new d14(ry3Var, "java/util/function/BiConsumer", (byte) 19).J0("accept", null, new xr4((byte) 21));
        new d14(ry3Var, "java/util/function/Function", (byte) 19).J0("apply", null, new xr4((byte) 22));
        new d14(ry3Var, "java/util/function/BiFunction", (byte) 19).J0("apply", null, new xr4((byte) 23));
        new d14(ry3Var, "java/util/function/Supplier", (byte) 19).J0("get", null, new xr4((byte) 24));
        d = ry3Var.a;
    }
}
