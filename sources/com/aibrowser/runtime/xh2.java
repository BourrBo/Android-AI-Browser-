package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xh2 {
    public final c55 a;
    public final sj0 b;
    public final m11 c;

    public xh2(c55 c55Var, sj0 sj0Var, m11 m11Var) {
        this.a = c55Var;
        this.b = sj0Var;
        this.c = m11Var;
    }

    /* JADX WARN: Code duplicated, block: B:386:0x08eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:387:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:589:0x0904 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x08ef A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static xh2 b(h65 h65Var, Method method) {
        Type genericReturnType;
        boolean z;
        boolean z2;
        boolean z3;
        uk7 uk7Var;
        int i;
        int i2;
        uk7[] uk7VarArr;
        int i3;
        int i4;
        uk7 yh4Var;
        uk7 uh4Var;
        ph4 ph4Var;
        ph4 ph4Var2;
        b55 b55Var = new b55(h65Var, method);
        Annotation[] annotationArr = b55Var.c;
        int length = annotationArr.length;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            String str = "HEAD";
            boolean z4 = true;
            uk7 uk7Var2 = null;
            if (i6 >= length) {
                if (b55Var.n == null) {
                    throw mu7.j(method, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
                }
                if (!b55Var.o) {
                    if (b55Var.q) {
                        throw mu7.j(method, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (b55Var.p) {
                        throw mu7.j(method, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                Annotation[][] annotationArr2 = b55Var.d;
                int length2 = annotationArr2.length;
                b55Var.v = new uk7[length2];
                int i7 = length2 - 1;
                int i8 = 0;
                while (i8 < length2) {
                    uk7[] uk7VarArr2 = b55Var.v;
                    Type type = b55Var.e[i8];
                    Annotation[] annotationArr3 = annotationArr2[i8];
                    int i9 = i8 == i7 ? 1 : i5;
                    if (annotationArr3 != null) {
                        int length3 = annotationArr3.length;
                        uk7Var = uk7Var2;
                        int i10 = i5;
                        while (i10 < length3) {
                            Annotation annotation = annotationArr3[i10];
                            Annotation[][] annotationArr4 = annotationArr2;
                            int i11 = length2;
                            if (annotation instanceof wn6) {
                                b55Var.c(i8, type);
                                if (b55Var.m) {
                                    throw mu7.k(method, i8, "Multiple @Url method annotations found.", new Object[0]);
                                }
                                if (b55Var.i) {
                                    throw mu7.k(method, i8, "@Path parameters may not be used with @Url.", new Object[0]);
                                }
                                if (b55Var.j) {
                                    throw mu7.k(method, i8, "A @Url parameter must not come after a @Query.", new Object[0]);
                                }
                                if (b55Var.k) {
                                    throw mu7.k(method, i8, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                }
                                if (b55Var.l) {
                                    throw mu7.k(method, i8, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                }
                                if (b55Var.r != null) {
                                    throw mu7.k(method, i8, "@Url cannot be used with @%s URL", b55Var.n);
                                }
                                b55Var.m = true;
                                if (type != zh2.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                    throw mu7.k(method, i8, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                }
                                yh4Var = new th4(method, i8, (byte) 1);
                                i = i7;
                            } else {
                                i = i7;
                                boolean z5 = annotation instanceof qj4;
                                h65 h65Var2 = b55Var.a;
                                if (z5) {
                                    b55Var.c(i8, type);
                                    if (b55Var.j) {
                                        throw mu7.k(method, i8, "A @Path parameter must not come after a @Query.", new Object[0]);
                                    }
                                    if (b55Var.k) {
                                        throw mu7.k(method, i8, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                    }
                                    if (b55Var.l) {
                                        throw mu7.k(method, i8, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                    }
                                    if (b55Var.m) {
                                        throw mu7.k(method, i8, "@Path parameters may not be used with @Url.", new Object[0]);
                                    }
                                    if (b55Var.r == null) {
                                        throw mu7.k(method, i8, "@Path can only be used with relative url on @%s", b55Var.n);
                                    }
                                    b55Var.i = true;
                                    qj4 qj4Var = (qj4) annotation;
                                    String strValue = qj4Var.value();
                                    if (!b55.y.matcher(strValue).matches()) {
                                        throw mu7.k(method, i8, "@Path parameter name must match %s. Found: %s", b55.x.pattern(), strValue);
                                    }
                                    if (!b55Var.u.contains(strValue)) {
                                        throw mu7.k(method, i8, "URL \"%s\" does not contain \"{%s}\".", b55Var.r, strValue);
                                    }
                                    h65Var2.d(type, annotationArr3);
                                    yh4Var = new vh4(b55Var.b, i8, strValue, qj4Var.encoded());
                                } else {
                                    i2 = i10;
                                    uk7VarArr = uk7VarArr2;
                                    if (annotation instanceof dy4) {
                                        b55Var.c(i8, type);
                                        dy4 dy4Var = (dy4) annotation;
                                        String strValue2 = dy4Var.value();
                                        boolean zEncoded = dy4Var.encoded();
                                        i3 = i9;
                                        Class clsE = mu7.e(type);
                                        i4 = length3;
                                        b55Var.j = true;
                                        if (!Iterable.class.isAssignableFrom(clsE)) {
                                            if (clsE.isArray()) {
                                                h65Var2.d(b55.a(clsE.getComponentType()), annotationArr3);
                                                ph4Var2 = new ph4(new rh4(strValue2, zEncoded, (byte) 2), (byte) 1);
                                            } else {
                                                h65Var2.d(type, annotationArr3);
                                                yh4Var = new rh4(strValue2, zEncoded, (byte) 2);
                                            }
                                            str = str;
                                        } else {
                                            if (!(type instanceof ParameterizedType)) {
                                                throw mu7.k(method, i8, clsE.getSimpleName() + " must include generic type (e.g., " + clsE.getSimpleName() + "<String>)", new Object[0]);
                                            }
                                            h65Var2.d(mu7.d(0, (ParameterizedType) type), annotationArr3);
                                            ph4Var2 = new ph4(new rh4(strValue2, zEncoded, (byte) 2), (byte) 0);
                                        }
                                        yh4Var = ph4Var2;
                                        str = str;
                                    } else {
                                        i3 = i9;
                                        i4 = length3;
                                        if (annotation instanceof fy4) {
                                            b55Var.c(i8, type);
                                            boolean zEncoded2 = ((fy4) annotation).encoded();
                                            Class clsE2 = mu7.e(type);
                                            b55Var.k = true;
                                            if (Iterable.class.isAssignableFrom(clsE2)) {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw mu7.k(method, i8, clsE2.getSimpleName() + " must include generic type (e.g., " + clsE2.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                h65Var2.d(mu7.d(0, (ParameterizedType) type), annotationArr3);
                                                ph4Var2 = new ph4(new wh4(zEncoded2), (byte) 0);
                                            } else if (clsE2.isArray()) {
                                                h65Var2.d(b55.a(clsE2.getComponentType()), annotationArr3);
                                                ph4Var2 = new ph4(new wh4(zEncoded2), (byte) 1);
                                            } else {
                                                h65Var2.d(type, annotationArr3);
                                                yh4Var = new wh4(zEncoded2);
                                            }
                                            yh4Var = ph4Var2;
                                        } else if (annotation instanceof ey4) {
                                            b55Var.c(i8, type);
                                            Class clsE3 = mu7.e(type);
                                            b55Var.l = true;
                                            if (!Map.class.isAssignableFrom(clsE3)) {
                                                throw mu7.k(method, i8, "@QueryMap parameter type must be Map.", new Object[0]);
                                            }
                                            Type typeF = mu7.f(type, clsE3);
                                            if (!(typeF instanceof ParameterizedType)) {
                                                throw mu7.k(method, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                            }
                                            ParameterizedType parameterizedType = (ParameterizedType) typeF;
                                            Type typeD = mu7.d(0, parameterizedType);
                                            if (String.class != typeD) {
                                                throw mu7.k(method, i8, "@QueryMap keys must be of type String: " + typeD, new Object[0]);
                                            }
                                            h65Var2.d(mu7.d(1, parameterizedType), annotationArr3);
                                            yh4Var = new sh4((byte) 2, i8, method, ((ey4) annotation).encoded());
                                        } else {
                                            str = str;
                                            if (annotation instanceof be2) {
                                                b55Var.c(i8, type);
                                                be2 be2Var = (be2) annotation;
                                                String strValue3 = be2Var.value();
                                                Class clsE4 = mu7.e(type);
                                                if (Iterable.class.isAssignableFrom(clsE4)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw mu7.k(method, i8, clsE4.getSimpleName() + " must include generic type (e.g., " + clsE4.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    h65Var2.d(mu7.d(0, (ParameterizedType) type), annotationArr3);
                                                    uh4Var = new ph4(new rh4(strValue3, be2Var.allowUnsafeNonAsciiValues(), (byte) 1), (byte) 0);
                                                } else if (clsE4.isArray()) {
                                                    h65Var2.d(b55.a(clsE4.getComponentType()), annotationArr3);
                                                    uh4Var = new ph4(new rh4(strValue3, be2Var.allowUnsafeNonAsciiValues(), (byte) 1), (byte) 1);
                                                } else {
                                                    h65Var2.d(type, annotationArr3);
                                                    yh4Var = new rh4(strValue3, be2Var.allowUnsafeNonAsciiValues(), (byte) 1);
                                                }
                                                yh4Var = uh4Var;
                                            } else if (annotation instanceof de2) {
                                                if (type == he2.class) {
                                                    yh4Var = new th4(method, i8, (byte) 0);
                                                } else {
                                                    b55Var.c(i8, type);
                                                    Class clsE5 = mu7.e(type);
                                                    if (!Map.class.isAssignableFrom(clsE5)) {
                                                        throw mu7.k(method, i8, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                                                    }
                                                    Type typeF2 = mu7.f(type, clsE5);
                                                    if (!(typeF2 instanceof ParameterizedType)) {
                                                        throw mu7.k(method, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                    ParameterizedType parameterizedType2 = (ParameterizedType) typeF2;
                                                    Type typeD2 = mu7.d(0, parameterizedType2);
                                                    if (String.class != typeD2) {
                                                        throw mu7.k(method, i8, "@HeaderMap keys must be of type String: " + typeD2, new Object[0]);
                                                    }
                                                    h65Var2.d(mu7.d(1, parameterizedType2), annotationArr3);
                                                    yh4Var = new sh4((byte) 1, i8, method, ((de2) annotation).allowUnsafeNonAsciiValues());
                                                }
                                            } else if (annotation instanceof zx1) {
                                                b55Var.c(i8, type);
                                                if (!b55Var.p) {
                                                    throw mu7.k(method, i8, "@Field parameters can only be used with form encoding.", new Object[0]);
                                                }
                                                zx1 zx1Var = (zx1) annotation;
                                                String strValue4 = zx1Var.value();
                                                boolean zEncoded3 = zx1Var.encoded();
                                                b55Var.f = true;
                                                Class clsE6 = mu7.e(type);
                                                if (Iterable.class.isAssignableFrom(clsE6)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw mu7.k(method, i8, clsE6.getSimpleName() + " must include generic type (e.g., " + clsE6.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    h65Var2.d(mu7.d(0, (ParameterizedType) type), annotationArr3);
                                                    uh4Var = new ph4(new rh4(strValue4, zEncoded3, (byte) 0), (byte) 0);
                                                } else if (clsE6.isArray()) {
                                                    h65Var2.d(b55.a(clsE6.getComponentType()), annotationArr3);
                                                    uh4Var = new ph4(new rh4(strValue4, zEncoded3, (byte) 0), (byte) 1);
                                                } else {
                                                    h65Var2.d(type, annotationArr3);
                                                    yh4Var = new rh4(strValue4, zEncoded3, (byte) 0);
                                                }
                                                yh4Var = uh4Var;
                                            } else if (annotation instanceof dy1) {
                                                b55Var.c(i8, type);
                                                if (!b55Var.p) {
                                                    throw mu7.k(method, i8, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                                }
                                                Class clsE7 = mu7.e(type);
                                                if (!Map.class.isAssignableFrom(clsE7)) {
                                                    throw mu7.k(method, i8, "@FieldMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeF3 = mu7.f(type, clsE7);
                                                if (!(typeF3 instanceof ParameterizedType)) {
                                                    throw mu7.k(method, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType3 = (ParameterizedType) typeF3;
                                                Type typeD3 = mu7.d(0, parameterizedType3);
                                                if (String.class != typeD3) {
                                                    throw mu7.k(method, i8, "@FieldMap keys must be of type String: " + typeD3, new Object[0]);
                                                }
                                                h65Var2.d(mu7.d(1, parameterizedType3), annotationArr3);
                                                b55Var.f = true;
                                                yh4Var = new sh4((byte) 0, i8, method, ((dy1) annotation).encoded());
                                            } else if (annotation instanceof ri4) {
                                                b55Var.c(i8, type);
                                                if (!b55Var.q) {
                                                    throw mu7.k(method, i8, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                                }
                                                ri4 ri4Var = (ri4) annotation;
                                                b55Var.g = true;
                                                String strValue5 = ri4Var.value();
                                                Class clsE8 = mu7.e(type);
                                                if (strValue5.isEmpty()) {
                                                    boolean zIsAssignableFrom = Iterable.class.isAssignableFrom(clsE8);
                                                    xh4 xh4Var = xh4.e;
                                                    if (zIsAssignableFrom) {
                                                        if (!(type instanceof ParameterizedType)) {
                                                            throw mu7.k(method, i8, clsE8.getSimpleName() + " must include generic type (e.g., " + clsE8.getSimpleName() + "<String>)", new Object[0]);
                                                        }
                                                        if (!vs3.class.isAssignableFrom(mu7.e(mu7.d(0, (ParameterizedType) type)))) {
                                                            throw mu7.k(method, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                        }
                                                        yh4Var = new ph4(xh4Var, (byte) 0);
                                                    } else if (clsE8.isArray()) {
                                                        if (!vs3.class.isAssignableFrom(clsE8.getComponentType())) {
                                                            throw mu7.k(method, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                        }
                                                        yh4Var = new ph4(xh4Var, (byte) 1);
                                                    } else {
                                                        if (!vs3.class.isAssignableFrom(clsE8)) {
                                                            throw mu7.k(method, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                        }
                                                        yh4Var = xh4Var;
                                                    }
                                                } else {
                                                    String[] strArr = {"Content-Disposition", ps4.l("form-data; name=\"", strValue5, "\""), "Content-Transfer-Encoding", ri4Var.encoding()};
                                                    he2 he2Var = he2.l;
                                                    he2 he2VarA = pk8.a(strArr);
                                                    if (Iterable.class.isAssignableFrom(clsE8)) {
                                                        if (!(type instanceof ParameterizedType)) {
                                                            throw mu7.k(method, i8, clsE8.getSimpleName() + " must include generic type (e.g., " + clsE8.getSimpleName() + "<String>)", new Object[0]);
                                                        }
                                                        Type typeD4 = mu7.d(0, (ParameterizedType) type);
                                                        if (vs3.class.isAssignableFrom(mu7.e(typeD4))) {
                                                            throw mu7.k(method, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        ph4Var = new ph4(new uh4(method, i8, he2VarA, h65Var2.b(typeD4, annotationArr3, annotationArr)), (byte) 0);
                                                    } else if (clsE8.isArray()) {
                                                        Class clsA = b55.a(clsE8.getComponentType());
                                                        if (vs3.class.isAssignableFrom(clsA)) {
                                                            throw mu7.k(method, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        ph4Var = new ph4(new uh4(method, i8, he2VarA, h65Var2.b(clsA, annotationArr3, annotationArr)), (byte) 1);
                                                    } else {
                                                        if (vs3.class.isAssignableFrom(clsE8)) {
                                                            throw mu7.k(method, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        uh4Var = new uh4(method, i8, he2VarA, h65Var2.b(type, annotationArr3, annotationArr));
                                                        yh4Var = uh4Var;
                                                    }
                                                    yh4Var = ph4Var;
                                                }
                                            } else if (annotation instanceof si4) {
                                                b55Var.c(i8, type);
                                                if (!b55Var.q) {
                                                    throw mu7.k(method, i8, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                                }
                                                b55Var.g = true;
                                                Class clsE9 = mu7.e(type);
                                                if (!Map.class.isAssignableFrom(clsE9)) {
                                                    throw mu7.k(method, i8, "@PartMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeF4 = mu7.f(type, clsE9);
                                                if (!(typeF4 instanceof ParameterizedType)) {
                                                    throw mu7.k(method, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType4 = (ParameterizedType) typeF4;
                                                Type typeD5 = mu7.d(0, parameterizedType4);
                                                if (String.class != typeD5) {
                                                    throw mu7.k(method, i8, "@PartMap keys must be of type String: " + typeD5, new Object[0]);
                                                }
                                                Type typeD6 = mu7.d(1, parameterizedType4);
                                                if (vs3.class.isAssignableFrom(mu7.e(typeD6))) {
                                                    throw mu7.k(method, i8, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                }
                                                yh4Var = new uh4(method, i8, h65Var2.b(typeD6, annotationArr3, annotationArr), ((si4) annotation).encoding());
                                            } else if (annotation instanceof n50) {
                                                b55Var.c(i8, type);
                                                if (b55Var.p || b55Var.q) {
                                                    throw mu7.k(method, i8, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                                }
                                                if (b55Var.h) {
                                                    throw mu7.k(method, i8, "Multiple @Body method annotations found.", new Object[0]);
                                                }
                                                try {
                                                    m11 m11VarB = h65Var2.b(type, annotationArr3, annotationArr);
                                                    b55Var.h = true;
                                                    yh4Var = new qh4(method, i8, m11VarB);
                                                } catch (RuntimeException e) {
                                                    throw mu7.l(method, e, i8, "Unable to create @Body converter for %s", type);
                                                }
                                            } else if (annotation instanceof s46) {
                                                b55Var.c(i8, type);
                                                Class clsA2 = b55.a(mu7.e(type));
                                                for (int i12 = i8 - 1; i12 >= 0; i12--) {
                                                    uk7 uk7Var3 = b55Var.v[i12];
                                                    if ((uk7Var3 instanceof yh4) && ((yh4) uk7Var3).e.equals(clsA2)) {
                                                        throw mu7.k(method, i8, "@Tag type " + clsA2.getName() + " is duplicate of " + in4.b.o(method, i12) + " and would always overwrite its value.", new Object[0]);
                                                    }
                                                }
                                                yh4Var = new yh4(clsA2);
                                            } else {
                                                yh4Var = null;
                                            }
                                        }
                                        str = str;
                                    }
                                }
                                if (yh4Var != null) {
                                    if (uk7Var == null) {
                                        throw mu7.k(method, i8, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                    }
                                    uk7Var = yh4Var;
                                }
                                i10 = i2 + 1;
                                annotationArr2 = annotationArr4;
                                i7 = i;
                                length2 = i11;
                                i9 = i3;
                                str = str;
                                uk7VarArr2 = uk7VarArr;
                                length3 = i4;
                            }
                            i2 = i10;
                            uk7VarArr = uk7VarArr2;
                            i3 = i9;
                            i4 = length3;
                            if (yh4Var != null) {
                                if (uk7Var == null) {
                                    throw mu7.k(method, i8, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                }
                                uk7Var = yh4Var;
                            }
                            i10 = i2 + 1;
                            annotationArr2 = annotationArr4;
                            i7 = i;
                            length2 = i11;
                            i9 = i3;
                            str = str;
                            uk7VarArr2 = uk7VarArr;
                            length3 = i4;
                        }
                    } else {
                        uk7Var = null;
                    }
                    Annotation[][] annotationArr5 = annotationArr2;
                    int i13 = length2;
                    String str2 = str;
                    int i14 = i7;
                    uk7[] uk7VarArr3 = uk7VarArr2;
                    int i15 = i9;
                    if (uk7Var == null) {
                        if (i15 != 0) {
                            try {
                                if (mu7.e(type) == g11.class) {
                                    b55Var.w = true;
                                    uk7Var = null;
                                }
                            } catch (NoClassDefFoundError unused) {
                            }
                        }
                        throw mu7.k(method, i8, "No Retrofit annotation found.", new Object[0]);
                    }
                    uk7VarArr3[i8] = uk7Var;
                    i8++;
                    annotationArr2 = annotationArr5;
                    i7 = i14;
                    length2 = i13;
                    str = str2;
                    i5 = 0;
                    uk7Var2 = null;
                }
                String str3 = str;
                if (b55Var.r == null && !b55Var.m) {
                    throw mu7.j(method, null, "Missing either @%s URL or @Url parameter.", b55Var.n);
                }
                boolean z6 = b55Var.p;
                if (!z6 && !b55Var.q && !b55Var.o && b55Var.h) {
                    throw mu7.j(method, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z6 && !b55Var.f) {
                    throw mu7.j(method, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (b55Var.q && !b55Var.g) {
                    throw mu7.j(method, null, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                c55 c55Var = new c55(b55Var);
                Type genericReturnType2 = method.getGenericReturnType();
                if (mu7.g(genericReturnType2)) {
                    throw mu7.j(method, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                }
                if (genericReturnType2 == Void.TYPE) {
                    throw mu7.j(method, null, "Service methods cannot return void.", new Object[0]);
                }
                Annotation[] annotations = method.getAnnotations();
                boolean z7 = c55Var.k;
                if (z7) {
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    Type typeD7 = ((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                    if (typeD7 instanceof WildcardType) {
                        typeD7 = ((WildcardType) typeD7).getLowerBounds()[0];
                    }
                    if (mu7.e(typeD7) == s55.class && (typeD7 instanceof ParameterizedType)) {
                        typeD7 = mu7.d(0, (ParameterizedType) typeD7);
                        z2 = true;
                        z3 = false;
                    } else {
                        if (mu7.e(typeD7) == tj0.class) {
                            throw mu7.j(method, null, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", mu7.d(0, (ParameterizedType) typeD7));
                        }
                        z3 = mu7.b && typeD7 == nm6.class;
                        z2 = false;
                    }
                    genericReturnType = new wo6(null, tj0.class, typeD7);
                    if (!mu7.h(annotations, wt5.class)) {
                        Annotation[] annotationArr6 = new Annotation[annotations.length + 1];
                        annotationArr6[0] = xt5.a;
                        System.arraycopy(annotations, 0, annotationArr6, 1, annotations.length);
                        annotations = annotationArr6;
                    }
                    z = z3;
                } else {
                    genericReturnType = method.getGenericReturnType();
                    z = false;
                    z2 = false;
                }
                try {
                    vj0 vj0VarA = h65Var.a(genericReturnType, annotations);
                    Type typeA = vj0VarA.a();
                    if (typeA == t55.class) {
                        throw mu7.j(method, null, "'" + mu7.e(typeA).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                    }
                    if (typeA == s55.class) {
                        throw mu7.j(method, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                    }
                    if (c55Var.c.equals(str3) && !Void.class.equals(typeA) && (!mu7.b || typeA != nm6.class)) {
                        throw mu7.j(method, null, "HEAD method must use Void or Unit as response type.", new Object[0]);
                    }
                    try {
                        m11 m11VarC = h65Var.c(typeA, method.getAnnotations());
                        sj0 sj0Var = h65Var.b;
                        if (z7) {
                            return z2 ? new vh2(c55Var, sj0Var, m11VarC, vj0VarA, (byte) 1) : new wh2(c55Var, sj0Var, m11VarC, vj0VarA, z);
                        }
                        return new vh2(c55Var, sj0Var, m11VarC, vj0VarA, (byte) 0);
                    } catch (RuntimeException e2) {
                        throw mu7.j(method, e2, "Unable to create converter for %s", typeA);
                    }
                } catch (RuntimeException e3) {
                    throw mu7.j(method, e3, "Unable to create call adapter for %s", genericReturnType);
                }
            }
            Annotation annotation2 = annotationArr[i6];
            if (annotation2 instanceof r41) {
                b55Var.b("DELETE", ((r41) annotation2).value(), false);
            } else if (annotation2 instanceof s92) {
                b55Var.b("GET", ((s92) annotation2).value(), false);
            } else if (annotation2 instanceof id2) {
                b55Var.b("HEAD", ((id2) annotation2).value(), false);
            } else if (annotation2 instanceof t84) {
                b55Var.b("PATCH", ((t84) annotation2).value(), true);
            } else if (annotation2 instanceof ge4) {
                b55Var.b("POST", ((ge4) annotation2).value(), true);
            } else if (annotation2 instanceof he4) {
                b55Var.b("PUT", ((he4) annotation2).value(), true);
            } else if (annotation2 instanceof o14) {
                b55Var.b("OPTIONS", ((o14) annotation2).value(), false);
            } else if (annotation2 instanceof jd2) {
                jd2 jd2Var = (jd2) annotation2;
                b55Var.b(jd2Var.method(), jd2Var.path(), jd2Var.hasBody());
            } else if (annotation2 instanceof ge2) {
                ge2 ge2Var = (ge2) annotation2;
                String[] strArrValue = ge2Var.value();
                if (strArrValue.length == 0) {
                    throw mu7.j(method, null, "@Headers annotation is empty.", new Object[0]);
                }
                boolean zAllowUnsafeNonAsciiValues = ge2Var.allowUnsafeNonAsciiValues();
                fe2 fe2Var = new fe2();
                int length4 = strArrValue.length;
                int i16 = 0;
                while (i16 < length4) {
                    String str4 = strArrValue[i16];
                    int iIndexOf = str4.indexOf(58);
                    boolean z8 = z4;
                    if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str4.length() - 1) {
                        throw mu7.j(method, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str4);
                    }
                    String strSubstring = str4.substring(0, iIndexOf);
                    String strTrim = str4.substring(iIndexOf + 1).trim();
                    if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                        try {
                            m35 m35Var = im3.d;
                            b55Var.t = oq8.a(strTrim);
                        } catch (IllegalArgumentException e4) {
                            throw mu7.j(method, e4, "Malformed content type: %s", strTrim);
                        }
                    } else if (zAllowUnsafeNonAsciiValues) {
                        strTrim.getClass();
                        ki6.g(strSubstring);
                        ki6.a(fe2Var, strSubstring, strTrim);
                    } else {
                        fe2Var.b(strSubstring, strTrim);
                    }
                    i16++;
                    z4 = z8;
                }
                b55Var.s = ki6.b(fe2Var);
            } else if (annotation2 instanceof ts3) {
                if (b55Var.p) {
                    throw mu7.j(method, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                b55Var.q = true;
            } else if (!(annotation2 instanceof t52)) {
                continue;
            } else {
                if (b55Var.q) {
                    throw mu7.j(method, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                b55Var.p = true;
            }
            i6++;
        }
    }

    public abstract Object a(p34 p34Var, Object[] objArr);
}
