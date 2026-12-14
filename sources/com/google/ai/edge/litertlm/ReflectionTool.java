package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.a03;
import com.aibrowser.runtime.f03;
import com.aibrowser.runtime.f35;
import com.aibrowser.runtime.fu2;
import com.aibrowser.runtime.fv2;
import com.aibrowser.runtime.g35;
import com.aibrowser.runtime.gh4;
import com.aibrowser.runtime.gy2;
import com.aibrowser.runtime.il3;
import com.aibrowser.runtime.is0;
import com.aibrowser.runtime.js0;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.ov3;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.qp2;
import com.aibrowser.runtime.qt2;
import com.aibrowser.runtime.rz2;
import com.aibrowser.runtime.vu2;
import com.aibrowser.runtime.vy2;
import com.aibrowser.runtime.zu2;
import com.aibrowser.runtime.zu3;
import com.aibrowser.runtime.zy2;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/google/ai/edge/litertlm/ReflectionTool;", "Lcom/google/ai/edge/litertlm/InternalJsonTool;", "", "instance", "Lcom/aibrowser/runtime/zy2;", "kFunction", "", "useSnakeCase", "<init>", "(Ljava/lang/Object;Lcom/aibrowser/runtime/zy2;Z)V", "Lcom/aibrowser/runtime/fu2;", "value", "Lcom/aibrowser/runtime/a03;", "type", "convertJsonValueToKotlinValue", "(Lcom/aibrowser/runtime/fu2;Lcom/aibrowser/runtime/a03;)Ljava/lang/Object;", "Lcom/aibrowser/runtime/zu2;", "getTypeJsonSchema", "(Lcom/aibrowser/runtime/a03;)Lcom/aibrowser/runtime/zu2;", "Lcom/aibrowser/runtime/rz2;", "", "toModelParamName", "(Lcom/aibrowser/runtime/rz2;)Ljava/lang/String;", "getToolDescription", "()Lcom/aibrowser/runtime/zu2;", "params", "execute", "(Lcom/aibrowser/runtime/zu2;)Ljava/lang/Object;", "Ljava/lang/Object;", "getInstance", "()Ljava/lang/Object;", "Lcom/aibrowser/runtime/zy2;", "getKFunction", "()Lcom/aibrowser/runtime/zy2;", "Z", "getUseSnakeCase", "()Z", "Companion", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ReflectionTool implements InternalJsonTool {
    private static final Map<gy2, String> javaTypeToJsonTypeString;
    private final Object instance;
    private final zy2 kFunction;
    private final boolean useSnakeCase;

    static {
        g35 g35Var = f35.a;
        javaTypeToJsonTypeString = il3.U(new gh4(g35Var.b(String.class), "string"), new gh4(g35Var.b(Integer.TYPE), "integer"), new gh4(g35Var.b(Boolean.TYPE), "boolean"), new gh4(g35Var.b(Float.TYPE), "number"), new gh4(g35Var.b(Double.TYPE), "number"), new gh4(g35Var.b(List.class), "array"));
    }

    public ReflectionTool(Object obj, zy2 zy2Var, boolean z) {
        obj.getClass();
        zy2Var.getClass();
        this.instance = obj;
        this.kFunction = zy2Var;
        this.useSnakeCase = z;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fa  */
    /* JADX WARN: Multi-variable type inference failed */
    private final Object convertJsonValueToKotlinValue(fu2 value, a03 type) {
        fv2 fv2Var;
        Object objValueOf;
        vy2 vy2VarJ = type.J();
        g35 g35Var = f35.a;
        if (qp2.o(vy2VarJ, g35Var.b(List.class)) && (value instanceof qt2)) {
            f03 f03Var = (f03) is0.F0(type.I());
            a03 a03Var = f03Var != null ? f03Var.b : null;
            Iterable<fu2> iterable = (Iterable) value;
            ArrayList arrayList = new ArrayList(js0.p0(iterable, 10));
            for (fu2 fu2Var : iterable) {
                fu2Var.getClass();
                a03Var.getClass();
                arrayList.add(convertJsonValueToKotlinValue(fu2Var, a03Var));
            }
            objValueOf = arrayList;
        } else if (qp2.o(vy2VarJ, g35Var.b(Integer.TYPE)) && (value instanceof fv2)) {
            fv2 fv2Var2 = (fv2) value;
            if (fv2Var2.k instanceof Number) {
                objValueOf = Integer.valueOf(fv2Var2.g().intValue());
            } else if (!qp2.o(vy2VarJ, g35Var.b(Float.TYPE))) {
                if (!qp2.o(vy2VarJ, g35Var.b(Double.TYPE))) {
                    if (qp2.o(vy2VarJ, g35Var.b(String.class))) {
                        objValueOf = value;
                        if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                            fv2Var = (fv2) value;
                            if (fv2Var.k instanceof Boolean) {
                                objValueOf = value;
                                objValueOf = value;
                                objValueOf = Boolean.valueOf(fv2Var.e());
                            }
                        }
                    } else {
                        objValueOf = value;
                        if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                            fv2Var = (fv2) value;
                            if (fv2Var.k instanceof Boolean) {
                                objValueOf = value;
                                objValueOf = value;
                                objValueOf = Boolean.valueOf(fv2Var.e());
                            }
                        }
                    }
                } else if (qp2.o(vy2VarJ, g35Var.b(String.class))) {
                    objValueOf = value;
                    if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                        fv2Var = (fv2) value;
                        if (fv2Var.k instanceof Boolean) {
                            objValueOf = value;
                            objValueOf = value;
                            objValueOf = Boolean.valueOf(fv2Var.e());
                        }
                    }
                } else {
                    objValueOf = value;
                    if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                        fv2Var = (fv2) value;
                        if (fv2Var.k instanceof Boolean) {
                            objValueOf = value;
                            objValueOf = value;
                            objValueOf = Boolean.valueOf(fv2Var.e());
                        }
                    }
                }
            } else if (!qp2.o(vy2VarJ, g35Var.b(Double.TYPE))) {
                if (qp2.o(vy2VarJ, g35Var.b(String.class))) {
                    objValueOf = value;
                    if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                        fv2Var = (fv2) value;
                        if (fv2Var.k instanceof Boolean) {
                            objValueOf = value;
                            objValueOf = value;
                            objValueOf = Boolean.valueOf(fv2Var.e());
                        }
                    }
                } else {
                    objValueOf = value;
                    if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                        fv2Var = (fv2) value;
                        if (fv2Var.k instanceof Boolean) {
                            objValueOf = value;
                            objValueOf = value;
                            objValueOf = Boolean.valueOf(fv2Var.e());
                        }
                    }
                }
            } else if (qp2.o(vy2VarJ, g35Var.b(String.class))) {
                objValueOf = value;
                if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                    fv2Var = (fv2) value;
                    if (fv2Var.k instanceof Boolean) {
                        objValueOf = value;
                        objValueOf = value;
                        objValueOf = Boolean.valueOf(fv2Var.e());
                    }
                }
            } else {
                objValueOf = value;
                if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                    fv2Var = (fv2) value;
                    if (fv2Var.k instanceof Boolean) {
                        objValueOf = value;
                        objValueOf = value;
                        objValueOf = Boolean.valueOf(fv2Var.e());
                    }
                }
            }
        } else if (!qp2.o(vy2VarJ, g35Var.b(Float.TYPE)) && (value instanceof fv2)) {
            fv2 fv2Var3 = (fv2) value;
            if (fv2Var3.k instanceof Number) {
                objValueOf = Float.valueOf(fv2Var3.g().floatValue());
            } else if (!qp2.o(vy2VarJ, g35Var.b(Double.TYPE))) {
                if (qp2.o(vy2VarJ, g35Var.b(String.class))) {
                    objValueOf = value;
                    if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                        fv2Var = (fv2) value;
                        if (fv2Var.k instanceof Boolean) {
                            objValueOf = value;
                            objValueOf = value;
                            objValueOf = Boolean.valueOf(fv2Var.e());
                        }
                    }
                } else {
                    objValueOf = value;
                    if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                        fv2Var = (fv2) value;
                        if (fv2Var.k instanceof Boolean) {
                            objValueOf = value;
                            objValueOf = value;
                            objValueOf = Boolean.valueOf(fv2Var.e());
                        }
                    }
                }
            } else if (qp2.o(vy2VarJ, g35Var.b(String.class))) {
                objValueOf = value;
                if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                    fv2Var = (fv2) value;
                    if (fv2Var.k instanceof Boolean) {
                        objValueOf = value;
                        objValueOf = value;
                        objValueOf = Boolean.valueOf(fv2Var.e());
                    }
                }
            } else {
                objValueOf = value;
                if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                    fv2Var = (fv2) value;
                    if (fv2Var.k instanceof Boolean) {
                        objValueOf = value;
                        objValueOf = value;
                        objValueOf = Boolean.valueOf(fv2Var.e());
                    }
                }
            }
        } else if (!qp2.o(vy2VarJ, g35Var.b(Double.TYPE)) && (value instanceof fv2)) {
            fv2 fv2Var4 = (fv2) value;
            if (fv2Var4.k instanceof Number) {
                objValueOf = Double.valueOf(fv2Var4.f());
            } else if (qp2.o(vy2VarJ, g35Var.b(String.class))) {
                objValueOf = value;
                if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                    fv2Var = (fv2) value;
                    if (fv2Var.k instanceof Boolean) {
                        objValueOf = value;
                        objValueOf = value;
                        objValueOf = Boolean.valueOf(fv2Var.e());
                    }
                }
            } else {
                objValueOf = value;
                if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                    fv2Var = (fv2) value;
                    if (fv2Var.k instanceof Boolean) {
                        objValueOf = value;
                        objValueOf = value;
                        objValueOf = Boolean.valueOf(fv2Var.e());
                    }
                }
            }
        } else if (qp2.o(vy2VarJ, g35Var.b(String.class)) || !(value instanceof fv2)) {
            objValueOf = value;
            if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE)) && (value instanceof fv2)) {
                fv2Var = (fv2) value;
                if (fv2Var.k instanceof Boolean) {
                    objValueOf = value;
                    objValueOf = value;
                    objValueOf = Boolean.valueOf(fv2Var.e());
                }
            }
        } else {
            fv2 fv2Var5 = (fv2) value;
            if (fv2Var5.k instanceof String) {
                objValueOf = fv2Var5.b();
            } else {
                objValueOf = value;
                if (qp2.o(vy2VarJ, g35Var.b(Boolean.TYPE))) {
                    fv2Var = (fv2) value;
                    if (fv2Var.k instanceof Boolean) {
                        objValueOf = value;
                        objValueOf = value;
                        objValueOf = Boolean.valueOf(fv2Var.e());
                    }
                }
            }
        }
        objValueOf = value;
        objValueOf = value;
        objValueOf = value;
        objValueOf.getClass();
        return objValueOf;
    }

    private final zu2 getTypeJsonSchema(a03 type) {
        vy2 vy2VarJ = type.J();
        Map<gy2, String> map = javaTypeToJsonTypeString;
        String str = map.get(vy2VarJ);
        if (str == null) {
            zu3.i("Unsupported type: ", vy2VarJ, ". Allowed types are: ", is0.L0(map.keySet(), null, null, null, new ov3((byte) 23), 31));
            return null;
        }
        zu2 zu2Var = new zu2();
        zu2Var.e("type", str);
        if (!qp2.o(vy2VarJ, f35.a.b(List.class))) {
            return zu2Var;
        }
        f03 f03Var = (f03) is0.F0(type.I());
        a03 a03Var = f03Var != null ? f03Var.b : null;
        if (a03Var != null) {
            zu2Var.c("items", getTypeJsonSchema(a03Var));
            return zu2Var;
        }
        lw.n("List type argument is missing.");
        return null;
    }

    public static final CharSequence getTypeJsonSchema$lambda$0(gy2 gy2Var) {
        gy2Var.getClass();
        String strC = gy2Var.C();
        return strC != null ? strC : "";
    }

    private final String toModelParamName(rz2 rz2Var) {
        if (this.useSnakeCase) {
            String name = rz2Var.getName();
            name.getClass();
            return ToolKt.camelToSnakeCase(name);
        }
        String name2 = rz2Var.getName();
        name2.getClass();
        return name2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069 A[SYNTHETIC] */
    @Override // com.google.ai.edge.litertlm.InternalJsonTool
    public Object execute(zu2 params) {
        Object objConvertJsonValueToKotlinValue;
        params.getClass();
        List listG = this.kFunction.g();
        int iT = il3.T(js0.p0(listG, 10));
        if (iT < 16) {
            iT = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iT);
        for (Object obj : listG) {
            rz2 rz2Var = (rz2) obj;
            if (rz2Var.getIndex() == 0) {
                objConvertJsonValueToKotlinValue = this.instance;
            } else if (rz2Var.getName() != null) {
                if (params.k.containsKey(toModelParamName(rz2Var))) {
                    fu2 fu2VarF = params.f(toModelParamName(rz2Var));
                    fu2VarF.getClass();
                    objConvertJsonValueToKotlinValue = convertJsonValueToKotlinValue(fu2VarF, rz2Var.getType());
                } else {
                    if (rz2Var.R()) {
                        lw.n(ps4.k("Missing parameter: ", toModelParamName(rz2Var)));
                        return null;
                    }
                    objConvertJsonValueToKotlinValue = null;
                }
            } else {
                if (rz2Var.R()) {
                    lw.n(ps4.k("Missing parameter: ", toModelParamName(rz2Var)));
                    return null;
                }
                objConvertJsonValueToKotlinValue = null;
            }
            linkedHashMap.put(obj, objConvertJsonValueToKotlinValue);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return this.kFunction.u(linkedHashMap2);
    }

    public final Object getInstance() {
        return this.instance;
    }

    public final zy2 getKFunction() {
        return this.kFunction;
    }

    @Override // com.google.ai.edge.litertlm.InternalJsonTool
    /* JADX INFO: renamed from: getToolDescription */
    public zu2 get$toolDescription() {
        Object next;
        ArrayList arrayList;
        Object next2;
        String strDescription;
        Iterator it = this.kFunction.getAnnotations().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((Annotation) next) instanceof Tool));
        Tool tool = next instanceof Tool ? (Tool) next : null;
        if (tool == null) {
            return new zu2();
        }
        String strDescription2 = tool.description();
        zu2 zu2Var = new zu2();
        boolean z = this.useSnakeCase;
        zy2 zy2Var = this.kFunction;
        zu2Var.e("name", z ? ToolKt.camelToSnakeCase(zy2Var.getName()) : zy2Var.getName());
        zu2Var.e("description", strDescription2);
        List<rz2> listA0 = is0.A0(1, this.kFunction.g());
        if (!listA0.isEmpty()) {
            zu2 zu2Var2 = new zu2();
            for (rz2 rz2Var : listA0) {
                Iterator it2 = rz2Var.getAnnotations().iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!(((Annotation) next2) instanceof ToolParam));
                ToolParam toolParam = next2 instanceof ToolParam ? (ToolParam) next2 : null;
                zu2 typeJsonSchema = getTypeJsonSchema(rz2Var.getType());
                if (toolParam != null && (strDescription = toolParam.description()) != null) {
                    typeJsonSchema.e("description", strDescription);
                }
                if (rz2Var.getType().z()) {
                    Boolean bool = Boolean.TRUE;
                    typeJsonSchema.getClass();
                    typeJsonSchema.c("nullable", new fv2(bool));
                }
                zu2Var2.c(toModelParamName(rz2Var), typeJsonSchema);
            }
            qt2 qt2Var = new qt2();
            Iterator it3 = listA0.iterator();
            while (true) {
                boolean zHasNext = it3.hasNext();
                arrayList = qt2Var.k;
                if (!zHasNext) {
                    break;
                }
                rz2 rz2Var2 = (rz2) it3.next();
                if (!rz2Var2.R()) {
                    String modelParamName = toModelParamName(rz2Var2);
                    arrayList.add(modelParamName == null ? vu2.k : new fv2(modelParamName));
                }
            }
            zu2 zu2Var3 = new zu2();
            zu2Var3.e("type", "object");
            zu2Var3.c("properties", zu2Var2);
            if (!arrayList.isEmpty()) {
                zu2Var3.c("required", qt2Var);
            }
            zu2Var.c("parameters", zu2Var3);
        }
        return zu2Var;
    }

    public final boolean getUseSnakeCase() {
        return this.useSnakeCase;
    }
}
