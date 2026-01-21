/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckRuleDetail
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.rules;

import com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckRuleDetail;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J(\u0010\u0005\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u00a6@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/rules/DataSourceBasedCheck;", "", "getDescription", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runCheckConfig", "Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckRuleDetail;", "tenantMapper", "", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public interface DataSourceBasedCheck {
    @Nullable
    public Object runCheckConfig(@NotNull Map<String, ? extends List<MetaCAPIConfig>> var1, @NotNull Continuation<? super HealthCheckRuleDetail> var2);

    @Nullable
    public Object getDescription(@NotNull Continuation<? super String> var1);
}

