/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  io.fabric8.kubernetes.api.model.Namespaced
 *  io.fabric8.kubernetes.client.CustomResource
 *  io.fabric8.kubernetes.model.Scope
 *  io.fabric8.kubernetes.model.annotation.Group
 *  io.fabric8.kubernetes.model.annotation.Plural
 *  io.fabric8.kubernetes.model.annotation.Singular
 *  io.fabric8.kubernetes.model.annotation.Version
 *  kotlin.Metadata
 */
package com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl;

import com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.OperatorConfigSpec;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.OperatorConfigStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.fabric8.kubernetes.api.model.Namespaced;
import io.fabric8.kubernetes.client.CustomResource;
import io.fabric8.kubernetes.model.Scope;
import io.fabric8.kubernetes.model.annotation.Group;
import io.fabric8.kubernetes.model.annotation.Plural;
import io.fabric8.kubernetes.model.annotation.Singular;
import io.fabric8.kubernetes.model.annotation.Version;
import kotlin.Metadata;

@Version(value="v1")
@Group(value="monitoring.googleapis.com")
@Singular(value="operatorconfig")
@Plural(value="operatorconfigs")
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u00020\u0004B\u0007\b\u0016\u00a2\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007H\u0016\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfig;", "Lio/fabric8/kubernetes/client/CustomResource;", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigSpec;", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigStatus;", "Lio/fabric8/kubernetes/api/model/Namespaced;", "()V", "getScope", "", "kotlin.jvm.PlatformType", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class OperatorConfig
extends CustomResource<OperatorConfigSpec, OperatorConfigStatus>
implements Namespaced {
    public String getScope() {
        return Scope.NAMESPACED.value();
    }
}

