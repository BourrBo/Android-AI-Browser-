package com.aibrowser.runtime;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ke0 implements z72 {
    public static final ke0 l = new ke0((byte) 0);
    public static final ke0 m = new ke0((byte) 1);
    public static final ke0 n = new ke0((byte) 2);
    public static final ke0 o = new ke0((byte) 3);
    public static final ke0 p = new ke0((byte) 4);
    public static final ke0 q = new ke0((byte) 5);
    public static final ke0 r = new ke0((byte) 6);
    public static final ke0 s = new ke0((byte) 7);
    public static final ke0 t = new ke0((byte) 8);
    public static final ke0 u = new ke0((byte) 9);
    public static final ke0 v = new ke0((byte) 10);
    public static final ke0 w = new ke0((byte) 11);
    public final /* synthetic */ byte k;

    public ke0(jo2 jo2Var) {
        this.k = (byte) 12;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() throws IllegalAccessException, IOException {
        gf1 gf1Var;
        gf1 gf1Var2;
        byte b = this.k;
        int i = 0;
        Class cls = Void.TYPE;
        switch (b) {
            case 0:
                le0 le0Var = le0.a;
                ServiceLoader serviceLoaderLoad = ServiceLoader.load(me0.class, me0.class.getClassLoader());
                serviceLoaderLoad.getClass();
                me0 me0Var = (me0) is0.E0(serviceLoaderLoad);
                if (me0Var != null) {
                    return me0Var;
                }
                lw.r("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
                return null;
            case 1:
                z91 z91Var = new z91(new ci3("DefaultBuiltIns"));
                z91Var.c();
                return z91Var;
            case 2:
                yz2[] yz2VarArr = ne1.t;
                cls.getClass();
                return cls;
            case 3:
                zs8 zs8Var = hf1.c;
                Field[] fields = hf1.class.getFields();
                fields.getClass();
                ArrayList<Field> arrayList = new ArrayList();
                int length = fields.length;
                while (i < length) {
                    Field field = fields[i];
                    if (Modifier.isStatic(field.getModifiers())) {
                        arrayList.add(field);
                    }
                    i++;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Field field2 : arrayList) {
                    Object obj = field2.get(null);
                    hf1 hf1Var = obj instanceof hf1 ? (hf1) obj : null;
                    if (hf1Var != null) {
                        int i2 = hf1Var.b;
                        String name = field2.getName();
                        name.getClass();
                        gf1Var = new gf1(i2, name);
                    } else {
                        gf1Var = null;
                    }
                    if (gf1Var != null) {
                        arrayList2.add(gf1Var);
                    }
                }
                return arrayList2;
            case 4:
                zs8 zs8Var2 = hf1.c;
                Field[] fields2 = hf1.class.getFields();
                fields2.getClass();
                ArrayList arrayList3 = new ArrayList();
                int length2 = fields2.length;
                while (i < length2) {
                    Field field3 = fields2[i];
                    if (Modifier.isStatic(field3.getModifiers())) {
                        arrayList3.add(field3);
                    }
                    i++;
                }
                ArrayList<Field> arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (qp2.o(((Field) obj2).getType(), Integer.TYPE)) {
                        arrayList4.add(obj2);
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                for (Field field4 : arrayList4) {
                    Object obj3 = field4.get(null);
                    obj3.getClass();
                    int iIntValue = ((Integer) obj3).intValue();
                    if (iIntValue == ((-iIntValue) & iIntValue)) {
                        String name2 = field4.getName();
                        name2.getClass();
                        gf1Var2 = new gf1(iIntValue, name2);
                    } else {
                        gf1Var2 = null;
                    }
                    if (gf1Var2 != null) {
                        arrayList5.add(gf1Var2);
                    }
                }
                return arrayList5;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                Set set = lg1.b;
                return lq1.k;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                nu1 nu1Var = nu1.k;
                return (z91) z91.f.getValue();
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                yz2[] yz2VarArr2 = er2.g;
                Map mapSingletonMap = Collections.singletonMap(wq2.a, new i06("Deprecated in Java"));
                mapSingletonMap.getClass();
                return mapSingletonMap;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                po3 po3Var = po3.a;
                ServiceLoader serviceLoaderLoad2 = ServiceLoader.load(qo3.class, qo3.class.getClassLoader());
                serviceLoaderLoad2.getClass();
                List listJ1 = is0.j1(serviceLoaderLoad2);
                if (!listJ1.isEmpty()) {
                    return listJ1;
                }
                lw.r("No MetadataExtensions instances found in the classpath. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
                return null;
            case lo8.a /* 9 */:
                return null;
            case lo8.b /* 10 */:
                return "There is more input to consume";
            case 11:
                a03 a03Var = by5.a;
                cls.getClass();
                return cls;
            default:
                throw null;
        }
    }

    public /* synthetic */ ke0(byte b) {
        this.k = b;
    }
}
