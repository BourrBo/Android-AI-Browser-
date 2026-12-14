package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.qp2;
import com.aibrowser.runtime.zu2;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\rR%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/google/ai/edge/litertlm/ToolCall;", "", "", "name", "", "arguments", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "Lcom/aibrowser/runtime/zu2;", "toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android", "()Lcom/aibrowser/runtime/zu2;", "toJson", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/util/Map;)Lcom/google/ai/edge/litertlm/ToolCall;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "Ljava/util/Map;", "getArguments", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ToolCall {
    private final Map<String, Object> arguments;
    private final String name;

    public ToolCall(String str, Map<String, ? extends Object> map) {
        str.getClass();
        map.getClass();
        this.name = str;
        this.arguments = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ToolCall copy$default(ToolCall toolCall, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = toolCall.name;
        }
        if ((i & 2) != 0) {
            map = toolCall.arguments;
        }
        return toolCall.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final Map<String, Object> component2() {
        return this.arguments;
    }

    public final ToolCall copy(String name, Map<String, ? extends Object> arguments) {
        name.getClass();
        arguments.getClass();
        return new ToolCall(name, arguments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolCall)) {
            return false;
        }
        ToolCall toolCall = (ToolCall) other;
        return qp2.o(this.name, toolCall.name) && qp2.o(this.arguments, toolCall.arguments);
    }

    public final Map<String, Object> getArguments() {
        return this.arguments;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.arguments.hashCode() + (this.name.hashCode() * 31);
    }

    public final zu2 toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() {
        zu2 zu2Var = new zu2();
        zu2Var.e("type", "function");
        zu2 zu2Var2 = new zu2();
        zu2Var2.e("name", this.name);
        zu2Var2.c("arguments", JsonConvertersKt.toJsonObject(this.arguments));
        zu2Var.c("function", zu2Var2);
        return zu2Var;
    }

    public String toString() {
        return "ToolCall(name=" + this.name + ", arguments=" + this.arguments + ")";
    }
}
