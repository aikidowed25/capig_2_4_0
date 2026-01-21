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
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.fabric8.kubernetes.api.model.KubernetesResource;
import io.vertx.core.json.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@JsonDeserialize(using=JsonDeserializer.None.class)
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007\b\u0016\u00a2\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigSpec;", "Lio/fabric8/kubernetes/api/model/KubernetesResource;", "()V", "scaling", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigSpec$ScalingConfig;", "getScaling", "()Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigSpec$ScalingConfig;", "setScaling", "(Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigSpec$ScalingConfig;)V", "toString", "", "ScalingConfig", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class OperatorConfigSpec
implements KubernetesResource {
    @NotNull
    private ScalingConfig scaling = new ScalingConfig();

    @NotNull
    public final ScalingConfig getScaling() {
        return this.scaling;
    }

    public final void setScaling(@NotNull ScalingConfig scalingConfig) {
        Intrinsics.checkNotNullParameter((Object)scalingConfig, (String)"<set-?>");
        this.scaling = scalingConfig;
    }

    @NotNull
    public String toString() {
        String string = JsonObject.mapFrom((Object)this).encodePrettily();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"encodePrettily(...)");
        return string;
    }

    @JsonDeserialize(using=JsonDeserializer.None.class)
    @JsonIgnoreProperties(ignoreUnknown=true)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\tB\u0005\u00a2\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigSpec$ScalingConfig;", "", "()V", "vpa", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigSpec$ScalingConfig$VpaConfig;", "getVpa", "()Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigSpec$ScalingConfig$VpaConfig;", "setVpa", "(Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigSpec$ScalingConfig$VpaConfig;)V", "VpaConfig", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
    public static final class ScalingConfig {
        @NotNull
        private VpaConfig vpa = new VpaConfig();

        @NotNull
        public final VpaConfig getVpa() {
            return this.vpa;
        }

        public final void setVpa(@NotNull VpaConfig vpaConfig) {
            Intrinsics.checkNotNullParameter((Object)vpaConfig, (String)"<set-?>");
            this.vpa = vpaConfig;
        }

        @JsonDeserialize(using=JsonDeserializer.None.class)
        @JsonIgnoreProperties(ignoreUnknown=true)
        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigSpec$ScalingConfig$VpaConfig;", "", "()V", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
        public static final class VpaConfig {
            private boolean enabled;

            public final boolean getEnabled() {
                return this.enabled;
            }

            public final void setEnabled(boolean bl) {
                this.enabled = bl;
            }
        }
    }
}

