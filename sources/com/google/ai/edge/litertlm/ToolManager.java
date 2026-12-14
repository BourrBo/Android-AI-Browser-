package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.fu2;
import com.aibrowser.runtime.fv2;
import com.aibrowser.runtime.il3;
import com.aibrowser.runtime.lq1;
import com.aibrowser.runtime.mq1;
import com.aibrowser.runtime.qt2;
import com.aibrowser.runtime.zu2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/google/ai/edge/litertlm/ToolManager;", "", "", "Lcom/google/ai/edge/litertlm/ToolProvider;", "tools", "<init>", "(Ljava/util/List;)V", "", "functionName", "Lcom/aibrowser/runtime/zu2;", "params", "Lcom/aibrowser/runtime/fu2;", "execute", "(Ljava/lang/String;Lcom/aibrowser/runtime/zu2;)Lcom/aibrowser/runtime/fu2;", "Lcom/aibrowser/runtime/qt2;", "getToolsDescription", "()Lcom/aibrowser/runtime/qt2;", "Ljava/util/List;", "getTools", "()Ljava/util/List;", "", "Lcom/google/ai/edge/litertlm/InternalJsonTool;", "internalTools", "Ljava/util/Map;", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ToolManager {
    private final Map<String, InternalJsonTool> internalTools;
    private final List<ToolProvider> tools;

    /* JADX WARN: Multi-variable type inference failed */
    public ToolManager(List<? extends ToolProvider> list) {
        list.getClass();
        this.tools = list;
        Iterator it = list.iterator();
        Map<String, InternalJsonTool> mapV = mq1.k;
        while (it.hasNext()) {
            mapV = il3.V(mapV, ((ToolProvider) it.next()).provideTools$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android());
        }
        this.internalTools = mapV;
    }

    public final fu2 execute(String functionName, zu2 params) {
        functionName.getClass();
        params.getClass();
        try {
            InternalJsonTool internalJsonTool = this.internalTools.get(functionName);
            if (internalJsonTool != null) {
                return JsonConvertersKt.toJsonElement(internalJsonTool.execute(params));
            }
            throw new IllegalArgumentException("Tool not found: ".concat(functionName));
        } catch (Exception e) {
            return new fv2("Error occured. " + e);
        }
    }

    public final List<ToolProvider> getTools() {
        return this.tools;
    }

    public final qt2 getToolsDescription() {
        qt2 qt2Var = new qt2();
        for (InternalJsonTool internalJsonTool : this.internalTools.values()) {
            zu2 zu2Var = new zu2();
            zu2Var.e("type", "function");
            zu2Var.c("function", internalJsonTool.getToolDescription());
            qt2Var.c(zu2Var);
        }
        return qt2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ToolManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ ToolManager(List list, int i, ea1 ea1Var) {
        this((i & 1) != 0 ? lq1.k : list);
    }
}
