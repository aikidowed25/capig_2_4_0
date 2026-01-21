/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.exceptions.GraphAPIException
 *  com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckRuleDetail
 *  com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckRuleResult
 *  com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckRuleResultEnum
 *  com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao
 *  com.facebook.business.cloudbridge.datamodels.healthcheck.DataSetHealthCheck
 *  com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckRuleName
 *  com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckStatus
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient$DefaultImpls
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.rules;

import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.rules.AccessTokenCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.rules.DataSourceBasedCheck;
import com.facebook.business.cloudbridge.commons.exceptions.GraphAPIException;
import com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckRuleDetail;
import com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckRuleResult;
import com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckRuleResultEnum;
import com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao;
import com.facebook.business.cloudbridge.datamodels.healthcheck.DataSetHealthCheck;
import com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckRuleName;
import com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckStatus;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0011\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u0012J(\u0010\u0013\u001a\u00020\u00142\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00170\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/rules/AccessTokenCheck;", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/rules/DataSourceBasedCheck;", "openBridgeConfigurationClient", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;", "dataSetHealthCheckDbDao", "Lcom/facebook/business/cloudbridge/dao/dataset/DataSetHealthCheckDbDao;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;Lcom/facebook/business/cloudbridge/dao/dataset/DataSetHealthCheckDbDao;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "getConfigHealthCheck", "Lcom/facebook/business/cloudbridge/datamodels/healthcheck/DataSetHealthCheck;", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;", "tenantId", "", "healthCheckStatus", "Lcom/facebook/business/cloudbridge/datamodels/healthcheck/HealthCheckStatus;", "getDescription", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runCheckConfig", "Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckRuleDetail;", "tenantMapper", "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAccessTokenCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessTokenCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/rules/AccessTokenCheck\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,107:1\n216#2:108\n217#2:111\n1863#3,2:109\n*S KotlinDebug\n*F\n+ 1 AccessTokenCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/rules/AccessTokenCheck\n*L\n43#1:108\n43#1:111\n45#1:109,2\n*E\n"})
public final class AccessTokenCheck
implements DataSourceBasedCheck {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final OpenBridgeClient openBridgeConfigurationClient;
    @NotNull
    private final DataSetHealthCheckDbDao dataSetHealthCheckDbDao;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AccessTokenCheck(@NotNull OpenBridgeClient openBridgeConfigurationClient, @NotNull DataSetHealthCheckDbDao dataSetHealthCheckDbDao, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)openBridgeConfigurationClient, (String)"openBridgeConfigurationClient");
        Intrinsics.checkNotNullParameter((Object)dataSetHealthCheckDbDao, (String)"dataSetHealthCheckDbDao");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        this.openBridgeConfigurationClient = openBridgeConfigurationClient;
        this.dataSetHealthCheckDbDao = dataSetHealthCheckDbDao;
        this.flags = flags;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object runCheckConfig(@NotNull Map<String, ? extends List<MetaCAPIConfig>> var1_1, @NotNull Continuation<? super HealthCheckRuleDetail> $completion) {
        if (!($completion instanceof runCheckConfig.1)) ** GOTO lbl-1000
        var24_3 = $completion;
        if ((var24_3.label & -2147483648) != 0) {
            var24_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ AccessTokenCheck this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.runCheckConfig(null, (Continuation<? super HealthCheckRuleDetail>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var25_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        block2 : switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                failedObjectId = new ArrayList<E>();
                $continuation.L$0 = this;
                $continuation.L$1 = tenantMapper;
                $continuation.L$2 = failedObjectId;
                $continuation.label = 1;
                v0 = this.flags.get("cloudbridge_healthcheck_job", (Continuation)$continuation);
                if (v0 == var25_5) {
                    return var25_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                failedObjectId = (List)$continuation.L$2;
                tenantMapper = (Map)$continuation.L$1;
                this = (AccessTokenCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                flagSet = (CloudbridgeFlagSet)v0;
                v1 = flagSet.getBool("skip_health_check");
                skipHealthCheck = (int)(v1 != null ? v1 : false);
                $this$forEach$iv = tenantMapper;
                $i$f$forEach = false;
                var8_11 = $this$forEach$iv.entrySet().iterator();
lbl33:
                // 3 sources

                while (var8_11.hasNext()) {
                    var10_13 = element$iv = (Map.Entry)var8_11.next();
                    $i$a$-forEach-AccessTokenCheck$runCheckConfig$2 = false;
                    tenantId = (String)var10_13.getKey();
                    configs = (List)var10_13.getValue();
                    healthCheckList = new ArrayList<E>();
                    $this$forEach$iv = configs;
                    $i$f$forEach = false;
                    var17_20 = $this$forEach$iv.iterator();
lbl42:
                    // 2 sources

                    while (var17_20.hasNext()) {
                        element$iv = var17_20.next();
                        config = (MetaCAPIConfig)element$iv;
                        $i$a$-forEach-AccessTokenCheck$runCheckConfig$2$1 = false;
                        status = HealthCheckStatus.PASS;
                        v2 = config.getDestinationId();
                        if (v2 == null) {
                            v2 = "";
                        }
                        $continuation.L$0 = this;
                        $continuation.L$1 = failedObjectId;
                        $continuation.L$2 = var8_11;
                        $continuation.L$3 = tenantId;
                        $continuation.L$4 = healthCheckList;
                        $continuation.L$5 = var17_20;
                        $continuation.L$6 = config;
                        $continuation.L$7 = status;
                        $continuation.I$0 = skipHealthCheck;
                        $continuation.label = 2;
                        v3 = OpenBridgeClient.DefaultImpls.getOpenBridgeForPixel$default((OpenBridgeClient)this.openBridgeConfigurationClient, (String)tenantId, (String)v2, null, null, (Continuation)$continuation, (int)12, null);
                        ** if (v3 != var25_5) goto lbl-1000
lbl64:
                        // 1 sources

                        return var25_5;
lbl-1000:
                        // 1 sources

                        {
                        }
                    }
                    break block2;
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-AccessTokenCheck$runCheckConfig$2 = false;
                $i$f$forEach = false;
                $i$a$-forEach-AccessTokenCheck$runCheckConfig$2$1 = false;
                skipHealthCheck = $continuation.I$0;
                status = (HealthCheckStatus)$continuation.L$7;
                config = (MetaCAPIConfig)$continuation.L$6;
                var17_20 = (Iterator<T>)$continuation.L$5;
                healthCheckList = (List)$continuation.L$4;
                tenantId = (String)$continuation.L$3;
                var8_11 = (Iterator)$continuation.L$2;
                failedObjectId = (List)$continuation.L$1;
                this = (AccessTokenCheck)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
                }
                catch (GraphAPIException e) {
                    AccessTokenCheck.logger.info((Function0)new Function0<Object>(e){
                        final /* synthetic */ GraphAPIException $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$e.getMessage();
                        }
                    });
                    if (skipHealthCheck != 0) ** GOTO lbl100
                    v4 = e.getMessage();
                    if (v4 == null) ** GOTO lbl-1000
                    v5 = v4.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"toLowerCase(...)");
                    v4 = v5;
                    if (v5 != null) {
                        v6 = StringsKt.contains$default((CharSequence)v4, (CharSequence)"application request limit reached", (boolean)false, (int)2, null);
                    } else lbl-1000:
                    // 2 sources

                    {
                        v6 = false;
                    }
                    if (!v6) ** GOTO lbl102
lbl100:
                    // 2 sources

                    status = HealthCheckStatus.SKIP;
                    ** GOTO lbl108
lbl102:
                    // 1 sources

                    v7 = config.getDestinationId();
                    if (v7 == null) {
                        v7 = "";
                    }
                    failedObjectId.add(v7);
                    status = HealthCheckStatus.FAIL;
                }
lbl108:
                // 4 sources

                healthCheck = this.getConfigHealthCheck(config, tenantId, status);
                healthCheckList.add(healthCheck);
                ** GOTO lbl42
            }
        }
        $continuation.L$0 = this;
        $continuation.L$1 = failedObjectId;
        $continuation.L$2 = var8_11;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.L$7 = null;
        $continuation.I$0 = skipHealthCheck;
        $continuation.label = 3;
        v8 = this.dataSetHealthCheckDbDao.saveOrUpdateAll(healthCheckList, (Continuation)$continuation);
        if (v8 != var25_5) ** GOTO lbl33
        return var25_5;
        {
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-AccessTokenCheck$runCheckConfig$2 = false;
                skipHealthCheck = $continuation.I$0;
                var8_11 = (Iterator)$continuation.L$2;
                failedObjectId = (List)$continuation.L$1;
                this = (AccessTokenCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
                ** GOTO lbl33
            }
        }
        ruleResult = failedObjectId.isEmpty() != false ? HealthCheckRuleResultEnum.PASS : HealthCheckRuleResultEnum.FAIL;
        return new HealthCheckRuleDetail("AccessTokenRule", "DataSourceBasedCheck", new HealthCheckRuleResult(ruleResult, failedObjectId));
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final DataSetHealthCheck getConfigHealthCheck(MetaCAPIConfig config, String tenantId, HealthCheckStatus healthCheckStatus) {
        DataSetHealthCheck dataSetHealthCheck = new DataSetHealthCheck();
        dataSetHealthCheck.setStatus(healthCheckStatus);
        dataSetHealthCheck.setDataSetId(config.getDestinationId());
        dataSetHealthCheck.setTenantId(tenantId);
        dataSetHealthCheck.setRuleName(HealthCheckRuleName.ACCESS_TOKEN_RULE);
        dataSetHealthCheck.setLastUpdatedAt(Date.from(Instant.now()));
        return dataSetHealthCheck;
    }

    @Override
    @Nullable
    public Object getDescription(@NotNull Continuation<? super String> $completion) {
        return "Access Token Rule to check whether access token is working fine";
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/rules/AccessTokenCheck$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

