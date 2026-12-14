package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.fu2;
import com.aibrowser.runtime.fv2;
import com.aibrowser.runtime.js0;
import com.aibrowser.runtime.nm6;
import com.aibrowser.runtime.qt2;
import com.aibrowser.runtime.vu2;
import com.aibrowser.runtime.xe3;
import com.aibrowser.runtime.ye3;
import com.aibrowser.runtime.ze3;
import com.aibrowser.runtime.zu2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a!\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0007\u001a\u00020\u0006*\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000*\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0002*\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "", "", "Lcom/aibrowser/runtime/zu2;", "toJsonObject", "(Ljava/util/Map;)Lcom/aibrowser/runtime/zu2;", "Lcom/aibrowser/runtime/fu2;", "toJsonElement", "(Ljava/lang/Object;)Lcom/aibrowser/runtime/fu2;", "toMap", "(Lcom/aibrowser/runtime/zu2;)Ljava/util/Map;", "toKotlinValue", "(Lcom/aibrowser/runtime/fu2;)Ljava/lang/Object;", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class JsonConvertersKt {
    public static final fu2 toJsonElement(Object obj) {
        if (obj == null) {
            return vu2.k;
        }
        if (obj instanceof fu2) {
            return (fu2) obj;
        }
        if (obj instanceof Map) {
            zu2 zu2Var = new zu2();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                zu2Var.c(String.valueOf(entry.getKey()), toJsonElement(entry.getValue()));
            }
            return zu2Var;
        }
        if (obj instanceof List) {
            qt2 qt2Var = new qt2();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                qt2Var.c(toJsonElement(it.next()));
            }
            return qt2Var;
        }
        if (obj instanceof String) {
            return new fv2((String) obj);
        }
        if (obj instanceof Number) {
            return new fv2((Number) obj);
        }
        if (obj instanceof Boolean) {
            return new fv2((Boolean) obj);
        }
        return obj instanceof nm6 ? new fv2("") : new fv2(obj.toString());
    }

    public static final zu2 toJsonObject(Map<String, ? extends Object> map) {
        map.getClass();
        zu2 zu2Var = new zu2();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            zu2Var.c(entry.getKey(), toJsonElement(entry.getValue()));
        }
        return zu2Var;
    }

    public static final Object toKotlinValue(fu2 fu2Var) {
        fu2Var.getClass();
        if (fu2Var instanceof vu2) {
            return null;
        }
        if (fu2Var instanceof zu2) {
            return toMap(fu2Var.a());
        }
        if (fu2Var instanceof qt2) {
            qt2 qt2Var = (qt2) fu2Var;
            ArrayList arrayList = new ArrayList(js0.p0(qt2Var, 10));
            for (fu2 fu2Var2 : qt2Var.k) {
                fu2Var2.getClass();
                arrayList.add(toKotlinValue(fu2Var2));
            }
            return arrayList;
        }
        if (!(fu2Var instanceof fv2)) {
            return fu2Var;
        }
        fv2 fv2Var = (fv2) fu2Var;
        Serializable serializable = fv2Var.k;
        if (serializable instanceof Boolean) {
            return Boolean.valueOf(fv2Var.e());
        }
        if (serializable instanceof Number) {
            return fv2Var.g();
        }
        return serializable instanceof String ? fv2Var.b() : fu2Var;
    }

    public static final Map<String, Object> toMap(zu2 zu2Var) {
        zu2Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = ((ye3) zu2Var.k.entrySet()).iterator();
        while (((xe3) it).hasNext()) {
            ze3 ze3VarA = ((xe3) it).a();
            Object key = ze3VarA.getKey();
            Object value = ze3VarA.getValue();
            value.getClass();
            linkedHashMap.put(key, toKotlinValue((fu2) value));
        }
        return linkedHashMap;
    }
}
