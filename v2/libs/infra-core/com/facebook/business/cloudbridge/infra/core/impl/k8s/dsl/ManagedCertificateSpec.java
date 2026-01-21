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

@JsonDeserialize(using=JsonDeserializer.None.class)
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0016\u00a2\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u0005H\u0016R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/ManagedCertificateSpec;", "Lio/fabric8/kubernetes/api/model/KubernetesResource;", "()V", "domains", "", "", "getDomains", "()Ljava/util/List;", "setDomains", "(Ljava/util/List;)V", "toString", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class ManagedCertificateSpec
implements KubernetesResource {
    @NotNull
    private List<String> domains = CollectionsKt.emptyList();

    @NotNull
    public final List<String> getDomains() {
        return this.domains;
    }

    public final void setDomains(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.domains = list;
    }

    @NotNull
    public String toString() {
        String string = JsonObject.mapFrom((Object)this).encodePrettily();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"encodePrettily(...)");
        return string;
    }
}

