package com.aibrowser.runtime;

import android.view.ViewTreeObserver;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class el1 implements k82 {
    public final /* synthetic */ byte k;
    public final Object l;
    public final Object m;
    public final Object n;

    public /* synthetic */ el1(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    public static /* synthetic */ void d(int i) {
        String str = (i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 3 || i == 4) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "map";
        } else if (i == 2) {
            objArr[0] = "compute";
        } else if (i == 3 || i == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 3) {
            objArr[1] = "recursionDetected";
        } else if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[1] = "raceCondition";
        }
        if (i != 3 && i != 4) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 3 && i != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006e A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:17:0x0048, B:20:0x0053, B:22:0x0059, B:24:0x005d, B:29:0x0068, B:30:0x006b, B:32:0x006e, B:34:0x0074, B:36:0x0078, B:37:0x007b, B:38:0x007e, B:40:0x0081, B:54:0x00a3, B:58:0x00af, B:59:0x00b3, B:60:0x00b4, B:61:0x00b6, B:66:0x00bf, B:68:0x00ca, B:69:0x00ce, B:70:0x00cf, B:71:0x00d2, B:73:0x00d6, B:74:0x00d9, B:76:0x00db, B:77:0x00df, B:63:0x00b8, B:64:0x00bc, B:43:0x0088, B:47:0x0095, B:51:0x009d, B:52:0x00a1, B:56:0x00a9, B:72:0x00d3), top: B:89:0x0048, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0074 A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:17:0x0048, B:20:0x0053, B:22:0x0059, B:24:0x005d, B:29:0x0068, B:30:0x006b, B:32:0x006e, B:34:0x0074, B:36:0x0078, B:37:0x007b, B:38:0x007e, B:40:0x0081, B:54:0x00a3, B:58:0x00af, B:59:0x00b3, B:60:0x00b4, B:61:0x00b6, B:66:0x00bf, B:68:0x00ca, B:69:0x00ce, B:70:0x00cf, B:71:0x00d2, B:73:0x00d6, B:74:0x00d9, B:76:0x00db, B:77:0x00df, B:63:0x00b8, B:64:0x00bc, B:43:0x0088, B:47:0x0095, B:51:0x009d, B:52:0x00a1, B:56:0x00a9, B:72:0x00d3), top: B:89:0x0048, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0078 A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:17:0x0048, B:20:0x0053, B:22:0x0059, B:24:0x005d, B:29:0x0068, B:30:0x006b, B:32:0x006e, B:34:0x0074, B:36:0x0078, B:37:0x007b, B:38:0x007e, B:40:0x0081, B:54:0x00a3, B:58:0x00af, B:59:0x00b3, B:60:0x00b4, B:61:0x00b6, B:66:0x00bf, B:68:0x00ca, B:69:0x00ce, B:70:0x00cf, B:71:0x00d2, B:73:0x00d6, B:74:0x00d9, B:76:0x00db, B:77:0x00df, B:63:0x00b8, B:64:0x00bc, B:43:0x0088, B:47:0x0095, B:51:0x009d, B:52:0x00a1, B:56:0x00a9, B:72:0x00d3), top: B:89:0x0048, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007b A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:17:0x0048, B:20:0x0053, B:22:0x0059, B:24:0x005d, B:29:0x0068, B:30:0x006b, B:32:0x006e, B:34:0x0074, B:36:0x0078, B:37:0x007b, B:38:0x007e, B:40:0x0081, B:54:0x00a3, B:58:0x00af, B:59:0x00b3, B:60:0x00b4, B:61:0x00b6, B:66:0x00bf, B:68:0x00ca, B:69:0x00ce, B:70:0x00cf, B:71:0x00d2, B:73:0x00d6, B:74:0x00d9, B:76:0x00db, B:77:0x00df, B:63:0x00b8, B:64:0x00bc, B:43:0x0088, B:47:0x0095, B:51:0x009d, B:52:0x00a1, B:56:0x00a9, B:72:0x00d3), top: B:89:0x0048, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0081 A[Catch: all -> 0x0063, TRY_LEAVE, TryCatch #1 {all -> 0x0063, blocks: (B:17:0x0048, B:20:0x0053, B:22:0x0059, B:24:0x005d, B:29:0x0068, B:30:0x006b, B:32:0x006e, B:34:0x0074, B:36:0x0078, B:37:0x007b, B:38:0x007e, B:40:0x0081, B:54:0x00a3, B:58:0x00af, B:59:0x00b3, B:60:0x00b4, B:61:0x00b6, B:66:0x00bf, B:68:0x00ca, B:69:0x00ce, B:70:0x00cf, B:71:0x00d2, B:73:0x00d6, B:74:0x00d9, B:76:0x00db, B:77:0x00df, B:63:0x00b8, B:64:0x00bc, B:43:0x0088, B:47:0x0095, B:51:0x009d, B:52:0x00a1, B:56:0x00a9, B:72:0x00d3), top: B:89:0x0048, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:46:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:43:0x0088, B:47:0x0095, B:51:0x009d, B:52:0x00a1), top: B:87:0x0088, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.aibrowser.runtime.k82
    public Object A(Object obj) throws Throwable {
        Object objPut;
        qh0 qh0VarD;
        byte b = this.k;
        Object obj2 = this.n;
        Object obj3 = this.m;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                dh6 dh6Var = (dh6) obj;
                fl1 fl1Var = (fl1) dh6Var;
                if (!((hf) ((sd) t60.R((fl1) obj3)).getDragAndDropManager()).b.contains(fl1Var) || !gg8.d(fl1Var, ig8.a((al1) obj2))) {
                    return ch6.k;
                }
                ((m15) obj4).k = dh6Var;
                return ch6.m;
            case 1:
                ci3 ci3Var = (ci3) obj4;
                pm8 pm8Var = ci3Var.b;
                xr5 xr5Var = ci3Var.a;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) obj3;
                Object obj5 = concurrentHashMap.get(obj);
                Object obj6 = vu7.a;
                AssertionError assertionErrorG = null;
                bi3 bi3Var = bi3.l;
                if (obj5 != null && obj5 != bi3Var) {
                    vu7.a(obj5);
                    if (obj5 == obj6) {
                        return null;
                    }
                    return obj5;
                }
                xr5Var.lock();
                try {
                    Object objA = concurrentHashMap.get(obj);
                    bi3 bi3Var2 = bi3.m;
                    if (objA == bi3Var) {
                        qh0 qh0VarD2 = ci3Var.d("", obj);
                        if (qh0VarD2 == null) {
                            d(3);
                            throw null;
                        }
                        if (qh0VarD2.b) {
                            objA = bi3Var2;
                            if (objA != bi3Var2) {
                                qh0VarD = ci3Var.d("", obj);
                                if (qh0VarD != null) {
                                    d(3);
                                    throw null;
                                }
                                if (!qh0VarD.b) {
                                    objA = qh0VarD.c;
                                } else {
                                    if (objA != null) {
                                        concurrentHashMap.put(obj, bi3Var);
                                        objA = ((k82) obj2).A(obj);
                                        if (objA == null) {
                                            obj6 = objA;
                                        }
                                        objPut = concurrentHashMap.put(obj, obj6);
                                        if (objPut == bi3Var) {
                                            assertionErrorG = g(obj, objPut);
                                            throw assertionErrorG;
                                        }
                                        xr5Var.unlock();
                                        throw th;
                                    }
                                    vu7.a(objA);
                                    if (objA == obj6) {
                                        objA = null;
                                    }
                                }
                            } else {
                                if (objA != null) {
                                    concurrentHashMap.put(obj, bi3Var);
                                    objA = ((k82) obj2).A(obj);
                                    if (objA == null) {
                                        obj6 = objA;
                                    }
                                    objPut = concurrentHashMap.put(obj, obj6);
                                    if (objPut == bi3Var) {
                                        assertionErrorG = g(obj, objPut);
                                        throw assertionErrorG;
                                    }
                                    xr5Var.unlock();
                                    throw th;
                                }
                                vu7.a(objA);
                                if (objA == obj6) {
                                    objA = null;
                                }
                            }
                        } else {
                            objA = qh0VarD2.c;
                        }
                    } else if (objA != bi3Var2) {
                        qh0VarD = ci3Var.d("", obj);
                        if (qh0VarD != null) {
                            d(3);
                            throw null;
                        }
                        if (!qh0VarD.b) {
                            objA = qh0VarD.c;
                        } else {
                            if (objA != null) {
                                concurrentHashMap.put(obj, bi3Var);
                                objA = ((k82) obj2).A(obj);
                                if (objA == null) {
                                    obj6 = objA;
                                }
                                objPut = concurrentHashMap.put(obj, obj6);
                                if (objPut == bi3Var) {
                                    assertionErrorG = g(obj, objPut);
                                    throw assertionErrorG;
                                }
                                xr5Var.unlock();
                                throw th;
                            }
                            vu7.a(objA);
                            if (objA == obj6) {
                                objA = null;
                            }
                        }
                    } else {
                        if (objA != null) {
                            try {
                                concurrentHashMap.put(obj, bi3Var);
                                objA = ((k82) obj2).A(obj);
                                if (objA == null) {
                                    obj6 = objA;
                                }
                                objPut = concurrentHashMap.put(obj, obj6);
                                if (objPut == bi3Var) {
                                    assertionErrorG = g(obj, objPut);
                                    throw assertionErrorG;
                                }
                            } catch (Throwable th) {
                                if (jh8.a(th)) {
                                    try {
                                        Object objRemove = concurrentHashMap.remove(obj);
                                        if (objRemove != bi3Var) {
                                            throw e(obj, objRemove);
                                        }
                                        throw th;
                                    } catch (Throwable th2) {
                                        throw h(obj, th2);
                                    }
                                }
                                if (th != assertionErrorG) {
                                    Object objPut2 = concurrentHashMap.put(obj, new gy6(th));
                                    if (objPut2 != bi3Var) {
                                        throw g(obj, objPut2);
                                    }
                                    pm8Var.getClass();
                                    throw th;
                                }
                                try {
                                    concurrentHashMap.remove(obj);
                                    pm8Var.getClass();
                                    throw th;
                                } catch (Throwable th3) {
                                    throw h(obj, th3);
                                }
                            }
                            xr5Var.unlock();
                            throw th;
                        }
                        vu7.a(objA);
                        if (objA == obj6) {
                            objA = null;
                        }
                    }
                    xr5Var.unlock();
                    return objA;
                } catch (Throwable th4) {
                    xr5Var.unlock();
                    throw th4;
                }
            default:
                k05 k05Var = (k05) obj4;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj3;
                vs6 vs6Var = (vs6) obj2;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(vs6Var);
                } else {
                    k05Var.k.getViewTreeObserver().removeOnPreDrawListener(vs6Var);
                }
                return nm6.a;
        }
    }

    public AssertionError e(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Inconsistent key detected. " + bi3.l + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + ((ci3) this.l));
        ci3.e(assertionError);
        return assertionError;
    }

    public AssertionError g(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + ((ci3) this.l));
        ci3.e(assertionError);
        return assertionError;
    }

    public AssertionError h(Object obj, Throwable th) {
        AssertionError assertionError = new AssertionError("Unable to remove " + obj + " under " + ((ci3) this.l), th);
        ci3.e(assertionError);
        return assertionError;
    }
}
