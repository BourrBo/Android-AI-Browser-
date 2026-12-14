package com.aibrowser.runtime;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hn implements jk0 {
    public final Class a;
    public final ArrayList b;
    public final fn c;
    public final List d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;

    public hn(Class cls, ArrayList arrayList, fn fnVar, gn gnVar, List list) {
        cls.getClass();
        list.getClass();
        this.a = cls;
        this.b = arrayList;
        this.c = fnVar;
        this.d = list;
        ArrayList arrayList2 = new ArrayList(js0.p0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Method) it.next()).getGenericReturnType());
        }
        this.e = arrayList2;
        List list2 = this.d;
        ArrayList arrayList3 = new ArrayList(js0.p0(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            returnType.getClass();
            Class<?> cls2 = (Class) p15.c.get(returnType);
            if (cls2 != null) {
                returnType = cls2;
            }
            arrayList3.add(returnType);
        }
        this.f = arrayList3;
        List list3 = this.d;
        ArrayList arrayList4 = new ArrayList(js0.p0(list3, 10));
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((Method) it3.next()).getDefaultValue());
        }
        this.g = arrayList4;
        if (this.c == fn.l && gnVar == gn.k && !is0.Q0(this.b, "value").isEmpty()) {
            lw.w("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.jk0
    public final List a() {
        return this.e;
    }

    @Override // com.aibrowser.runtime.jk0
    public final Member b() {
        return null;
    }

    @Override // com.aibrowser.runtime.jk0
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:49:0x0115  */
    /* JADX WARN: Code duplicated, block: B:52:0x013d A[LOOP:0: B:5:0x001a->B:52:0x013d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x008f A[SYNTHETIC] */
    @Override // com.aibrowser.runtime.jk0
    public final Object d(Object[] objArr) {
        Object obj;
        Class cls;
        gy2 gy2VarB;
        g35 g35Var;
        String strQ;
        objArr.getClass();
        int length = objArr.length;
        ArrayList arrayList = this.e;
        if (arrayList.size() != length) {
            bv1.c(arrayList.size(), length);
            return null;
        }
        ArrayList arrayList2 = new ArrayList(objArr.length);
        int length2 = objArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList3 = this.b;
            if (i >= length2) {
                return u78.a(this.a, il3.X(is0.p1(arrayList3, arrayList2)), this.d);
            }
            Object array = objArr[i];
            int i3 = i2 + 1;
            ArrayList arrayList4 = this.f;
            if (array == null && this.c == fn.k) {
                array = this.g.get(i2);
            } else {
                Class cls2 = (Class) arrayList4.get(i2);
                if (!(array instanceof Class)) {
                    if (array instanceof gy2) {
                        array = hw2.m((gy2) array);
                    } else {
                        if (array instanceof Object[]) {
                            Object[] objArr2 = (Object[]) array;
                            if (!(objArr2 instanceof Class[])) {
                                if (objArr2 instanceof gy2[]) {
                                    gy2[] gy2VarArr = (gy2[]) array;
                                    ArrayList arrayList5 = new ArrayList(gy2VarArr.length);
                                    for (gy2 gy2Var : gy2VarArr) {
                                        arrayList5.add(hw2.m(gy2Var));
                                    }
                                    obj = null;
                                    array = arrayList5.toArray(new Class[0]);
                                } else {
                                    obj = null;
                                    array = objArr2;
                                }
                            }
                        }
                        if (!cls2.isInstance(array)) {
                            array = obj;
                        }
                        if (array == null) {
                            String str = (String) arrayList3.get(i2);
                            cls = (Class) arrayList4.get(i2);
                            if (qp2.o(cls, Class.class)) {
                                g35Var = f35.a;
                                gy2VarB = g35Var.b(gy2.class);
                            } else if (cls.isArray() || !qp2.o(cls.getComponentType(), Class.class)) {
                                g35 g35Var2 = f35.a;
                                gy2VarB = g35Var2.b(cls);
                                g35Var = g35Var2;
                            } else {
                                g35Var = f35.a;
                                gy2VarB = g35Var.b(gy2[].class);
                            }
                            if (qp2.o(gy2VarB.q(), g35Var.b(Object[].class).q())) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(gy2VarB.q());
                                sb.append('<');
                                Class<?> componentType = hw2.m(gy2VarB).getComponentType();
                                componentType.getClass();
                                sb.append(g35Var.b(componentType).q());
                                sb.append('>');
                                strQ = sb.toString();
                            } else {
                                strQ = gy2VarB.q();
                            }
                            throw new IllegalArgumentException("Argument #" + i2 + ' ' + str + " is not of the required type " + strQ);
                        }
                        arrayList2.add(array);
                        i++;
                        i2 = i3;
                    }
                    obj = null;
                    if (!cls2.isInstance(array)) {
                        array = obj;
                    }
                    if (array == null) {
                        String str2 = (String) arrayList3.get(i2);
                        cls = (Class) arrayList4.get(i2);
                        if (qp2.o(cls, Class.class)) {
                            g35Var = f35.a;
                            gy2VarB = g35Var.b(gy2.class);
                        } else if (cls.isArray()) {
                            g35 g35Var3 = f35.a;
                            gy2VarB = g35Var3.b(cls);
                            g35Var = g35Var3;
                        } else {
                            g35 g35Var4 = f35.a;
                            gy2VarB = g35Var4.b(cls);
                            g35Var = g35Var4;
                        }
                        if (qp2.o(gy2VarB.q(), g35Var.b(Object[].class).q())) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(gy2VarB.q());
                            sb2.append('<');
                            Class<?> componentType2 = hw2.m(gy2VarB).getComponentType();
                            componentType2.getClass();
                            sb2.append(g35Var.b(componentType2).q());
                            sb2.append('>');
                            strQ = sb2.toString();
                        } else {
                            strQ = gy2VarB.q();
                        }
                        throw new IllegalArgumentException("Argument #" + i2 + ' ' + str2 + " is not of the required type " + strQ);
                    }
                    arrayList2.add(array);
                    i++;
                    i2 = i3;
                }
                array = null;
            }
            if (array == null) {
                String str3 = (String) arrayList3.get(i2);
                cls = (Class) arrayList4.get(i2);
                if (qp2.o(cls, Class.class)) {
                    g35Var = f35.a;
                    gy2VarB = g35Var.b(gy2.class);
                } else if (cls.isArray()) {
                    g35 g35Var5 = f35.a;
                    gy2VarB = g35Var5.b(cls);
                    g35Var = g35Var5;
                } else {
                    g35 g35Var6 = f35.a;
                    gy2VarB = g35Var6.b(cls);
                    g35Var = g35Var6;
                }
                if (qp2.o(gy2VarB.q(), g35Var.b(Object[].class).q())) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(gy2VarB.q());
                    sb3.append('<');
                    Class<?> componentType3 = hw2.m(gy2VarB).getComponentType();
                    componentType3.getClass();
                    sb3.append(g35Var.b(componentType3).q());
                    sb3.append('>');
                    strQ = sb3.toString();
                } else {
                    strQ = gy2VarB.q();
                }
                throw new IllegalArgumentException("Argument #" + i2 + ' ' + str3 + " is not of the required type " + strQ);
            }
            arrayList2.add(array);
            i++;
            i2 = i3;
        }
    }

    @Override // com.aibrowser.runtime.jk0
    public final Type k() {
        return this.a;
    }

    public /* synthetic */ hn(Class cls, ArrayList arrayList, fn fnVar) {
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(cls.getDeclaredMethod((String) it.next(), null));
        }
        this(cls, arrayList, fnVar, gn.l, arrayList2);
    }
}
