/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  io.fabric8.kubernetes.api.model.DefaultKubernetesResourceList
 *  kotlin.Metadata
 */
package com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl;

import com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.OperatorConfig;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.fabric8.kubernetes.api.model.DefaultKubernetesResourceList;
import kotlin.Metadata;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigList;", "Lio/fabric8/kubernetes/api/model/DefaultKubernetesResourceList;", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfig;", "()V", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class OperatorConfigList
extends DefaultKubernetesResourceList<OperatorConfig> {
}

