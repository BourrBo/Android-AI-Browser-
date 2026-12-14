package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.dd1;
import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.ix;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000  2\u00020\u0001:\u0001 BA\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/google/ai/edge/litertlm/Message;", "", "Lcom/google/ai/edge/litertlm/Role;", "role", "Lcom/google/ai/edge/litertlm/Contents;", "contents", "", "Lcom/google/ai/edge/litertlm/ToolCall;", "toolCalls", "", "", "channels", "<init>", "(Lcom/google/ai/edge/litertlm/Role;Lcom/google/ai/edge/litertlm/Contents;Ljava/util/List;Ljava/util/Map;)V", "Lcom/aibrowser/runtime/zu2;", "toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android", "()Lcom/aibrowser/runtime/zu2;", "toJson", "toString", "()Ljava/lang/String;", "Lcom/google/ai/edge/litertlm/Role;", "getRole", "()Lcom/google/ai/edge/litertlm/Role;", "Lcom/google/ai/edge/litertlm/Contents;", "getContents", "()Lcom/google/ai/edge/litertlm/Contents;", "Ljava/util/List;", "getToolCalls", "()Ljava/util/List;", "Ljava/util/Map;", "getChannels", "()Ljava/util/Map;", "Companion", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class Message {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Map<String, String> channels;
    private final Contents contents;
    private final Role role;
    private final List<ToolCall> toolCalls;

    public /* synthetic */ Message(Role role, Contents contents, List list, Map map, int i, ea1 ea1Var) {
        this(role, (i & 2) != 0 ? Contents.INSTANCE.empty$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() : contents, (i & 4) != 0 ? lq1.k : list, (i & 8) != 0 ? mq1.k : map);
    }

    public final Map<String, String> getChannels() {
        return this.channels;
    }

    public final Contents getContents() {
        return this.contents;
    }

    public final Role getRole() {
        return this.role;
    }

    public final List<ToolCall> getToolCalls() {
        return this.toolCalls;
    }

    public final zu2 toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() {
        zu2 zu2Var = new zu2();
        zu2Var.e("role", this.role.getValue());
        if (!this.contents.getContents().isEmpty()) {
            zu2Var.c("content", this.contents.toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android());
        }
        if (!this.toolCalls.isEmpty()) {
            qt2 qt2Var = new qt2();
            Iterator<ToolCall> it = this.toolCalls.iterator();
            while (it.hasNext()) {
                qt2Var.c(it.next().toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android());
            }
            zu2Var.c("tool_calls", qt2Var);
        }
        if (!this.channels.isEmpty()) {
            zu2 zu2Var2 = new zu2();
            for (Map.Entry<String, String> entry : this.channels.entrySet()) {
                zu2Var2.e(entry.getKey(), entry.getValue());
            }
            zu2Var.c("channels", zu2Var2);
        }
        return zu2Var;
    }

    public String toString() {
        return this.contents.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J6\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0010J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015J/\u0010\u0012\u001a\u00020\u00052\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u0016\"\u00020\u0017H\u0007b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0018J$\u0010\u0012\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00170\rH\u0007b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¨\u0006\u0019"}, d2 = {"Lcom/google/ai/edge/litertlm/Message$Companion;", "", "<init>", "()V", "system", "Lcom/google/ai/edge/litertlm/Message;", "text", "", "contents", "Lcom/google/ai/edge/litertlm/Contents;", "user", "model", "toolCalls", "", "Lcom/google/ai/edge/litertlm/ToolCall;", "channels", "", "tool", "of", "Lkotlin/Deprecated;", "message", "Use factory methods like user(), model() or Contents.of().", "", "Lcom/google/ai/edge/litertlm/Content;", "([Lcom/google/ai/edge/litertlm/Content;)Lcom/google/ai/edge/litertlm/Message;", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(ea1 ea1Var) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Message model$default(Companion companion, Contents contents, List list, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                contents = Contents.INSTANCE.empty$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android();
            }
            if ((i & 2) != 0) {
                list = lq1.k;
            }
            if ((i & 4) != 0) {
                map = mq1.k;
            }
            return companion.model(contents, list, map);
        }

        public final Message model(String text) {
            text.getClass();
            return model$default(this, Contents.INSTANCE.of(text), null, null, 6, null);
        }

        @dd1
        public final Message of(Content... contents) {
            contents.getClass();
            return user(Contents.INSTANCE.of(ix.d1(contents)));
        }

        public final Message system(Contents contents) {
            contents.getClass();
            return new Message(Role.SYSTEM, contents, null, null, 12, null);
        }

        public final Message tool(Contents contents) {
            contents.getClass();
            return new Message(Role.TOOL, contents, null, null, 12, null);
        }

        public final Message user(Contents contents) {
            contents.getClass();
            return new Message(Role.USER, contents, null, null, 12, null);
        }

        private Companion() {
        }

        public final Message system(String text) {
            text.getClass();
            return system(Contents.INSTANCE.of(text));
        }

        public final Message user(String text) {
            text.getClass();
            return user(Contents.INSTANCE.of(text));
        }

        @dd1
        public final Message of(String text) {
            text.getClass();
            return user(text);
        }

        public final Message model(Contents contents, List<ToolCall> toolCalls, Map<String, String> channels) {
            contents.getClass();
            toolCalls.getClass();
            channels.getClass();
            return new Message(Role.MODEL, contents, toolCalls, channels);
        }

        @dd1
        public final Message of(List<? extends Content> contents) {
            contents.getClass();
            return user(Contents.INSTANCE.of(contents));
        }
    }

    public Message(Role role, Contents contents, List<ToolCall> list, Map<String, String> map) {
        role.getClass();
        contents.getClass();
        list.getClass();
        map.getClass();
        this.role = role;
        this.contents = contents;
        this.toolCalls = list;
        this.channels = map;
    }
}
