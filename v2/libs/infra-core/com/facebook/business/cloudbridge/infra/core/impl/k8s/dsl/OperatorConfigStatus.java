/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.databind.JsonDeserializer$None
 *  com.fasterxml.jackson.databind.annotation.JsonDeserialize
 *  io.fabric8.kubernetes.api.model.KubernetesResource
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.fabric8.kubernetes.api.model.KubernetesResource;
import io.vertx.core.json.JsonObject;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonDeserialize(using=JsonDeserializer.None.class)
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0016R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigStatus;", "Lio/fabric8/kubernetes/api/model/KubernetesResource;", "()V", "components", "", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigStatus$ComponentStatus;", "getComponents", "()Ljava/util/List;", "setComponents", "(Ljava/util/List;)V", "message", "", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "phase", "getPhase", "setPhase", "toString", "ComponentStatus", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class OperatorConfigStatus
implements KubernetesResource {
    @Nullable
    private String phase;
    @Nullable
    private String message;
    @NotNull
    private List<ComponentStatus> components = CollectionsKt.emptyList();

    @Nullable
    public final String getPhase() {
        return this.phase;
    }

    public final void setPhase(@Nullable String string) {
        this.phase = string;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    public final void setMessage(@Nullable String string) {
        this.message = string;
    }

    @NotNull
    public final List<ComponentStatus> getComponents() {
        return this.components;
    }

    public final void setComponents(@NotNull List<ComponentStatus> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.components = list;
    }

    @NotNull
    public String toString() {
        String string = JsonObject.mapFrom((Object)this).encodePrettily();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"encodePrettily(...)");
        return string;
    }

    @JsonDeserialize(using=JsonDeserializer.None.class)
    @JsonIgnoreProperties(ignoreUnknown=true)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigStatus$ComponentStatus;", "", "()V", "message", "", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "name", "getName", "setName", "status", "getStatus", "setStatus", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
    public static final class ComponentStatus {
        @Nullable
        private String name;
        @Nullable
        private String status;
        @Nullable
        private String message;

        @Nullable
        public final String getName() {
            return this.name;
        }

        public final void setName(@Nullable String string) {
            this.name = string;
        }

        @Nullable
        public final String getStatus() {
            return this.status;
        }

        public final void setStatus(@Nullable String string) {
            this.status = string;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        public final void setMessage(@Nullable String string) {
            this.message = string;
        }
    }
}

