/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper$OptimalAndFallbackDomain
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.graphql.data.IngressDomainDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.IngressDomainQuery;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011J\u0019\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J&\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0019R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/IngressDomainQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/IngressDomainDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "dnsValidator", "Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;)V", "fetcher", "fetchIngressDomains", "tenantId", "", "(Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "isCnameValid", "", "ingressDomain", "targetDomain", "(Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class IngressDomainQuery
implements DataFetcher<CompletionStage<IngressDomainDTO>> {
    @NotNull
    private final DNSValidator dnsValidator;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final DataFetcher<CompletionStage<IngressDomainDTO>> fetcher;

    @Inject
    public IngressDomainQuery(@NotNull CloudBridgeScopes scopes, @NotNull DNSValidator dnsValidator, @NotNull TenantDbDao tenantDbDao, @NotNull DomainHelper domainHelper) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)dnsValidator, (String)"dnsValidator");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        this.dnsValidator = dnsValidator;
        this.tenantDbDao = tenantDbDao;
        this.domainHelper = domainHelper;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super IngressDomainDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ IngressDomainQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object3 = env.getArgument("tenantId");
                        Intrinsics.checkNotNull((Object)object3);
                        String tenantId = (String)object3;
                        this.label = 1;
                        Object object4 = this.this$0.fetchIngressDomains(IngressDomainQuery.access$getDnsValidator$p(this.this$0), tenantId, (Continuation<? super IngressDomainDTO>)((Continuation)this));
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super IngressDomainDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object fetchIngressDomains(@NotNull DNSValidator var1_1, @Nullable String var2_2, @NotNull Continuation<? super IngressDomainDTO> $completion) {
        if (!($completion instanceof fetchIngressDomains.1)) ** GOTO lbl-1000
        var14_4 = $completion;
        if ((var14_4.label & -2147483648) != 0) {
            var14_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ IngressDomainQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchIngressDomains(null, null, (Continuation<? super IngressDomainDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = dnsValidator;
                $continuation.L$2 = tenantId;
                $continuation.label = 1;
                v0 = TenantHelper.INSTANCE.getActiveTenantFromDB(tenantId, this.tenantDbDao, (Continuation)$continuation);
                if (v0 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                tenantId = (String)$continuation.L$2;
                dnsValidator = (DNSValidator)$continuation.L$1;
                this = (IngressDomainQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                tenant = (Tenant)v0;
                v1 = tenant.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getIngressDomains(...)");
                v2 = (TenantIngressDomain)CollectionsKt.firstOrNull((List)v1);
                var6_8 = v2 != null ? v2.getIngressDomain() : null;
                if (!(var6_8 == null || StringsKt.isBlank((CharSequence)var6_8) != false)) break;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = tenant;
                $continuation.label = 2;
                v3 = this.domainHelper.getOptimalAndFallbackDomain(tenant, (Continuation)$continuation);
                if (v3 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl46
            }
            case 2: {
                tenant = (Tenant)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (IngressDomainQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl46:
                // 2 sources

                optimalDomain = ((DomainHelper.OptimalAndFallbackDomain)v3).getOptimalDomain();
                v4 = new Pair((Object)optimalDomain, (Object)Boxing.boxBoolean((boolean)false));
                ** GOTO lbl92
            }
        }
        $continuation.L$0 = this;
        $continuation.L$1 = dnsValidator;
        $continuation.L$2 = tenantId;
        $continuation.L$3 = tenant;
        $continuation.label = 3;
        v5 = this.domainHelper.getOptimalHostDomain((Continuation)$continuation);
        if (v5 == var17_6) {
            return var17_6;
        }
        ** GOTO lbl65
        {
            case 3: {
                tenant = (Tenant)$continuation.L$3;
                tenantId = (String)$continuation.L$2;
                dnsValidator = (DNSValidator)$continuation.L$1;
                this = (IngressDomainQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl65:
                // 2 sources

                optimalHostDomain = (String)v5;
                v6 = tenant.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"getIngressDomains(...)");
                v7 = (TenantIngressDomain)CollectionsKt.firstOrNull((List)v6);
                v8 = v7 != null ? v7.getIngressDomain() : null;
                if (v8 == null) {
                    v8 = "";
                }
                var12_11 = tenantDomain = v8;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = tenant;
                $continuation.L$3 = var12_11;
                $continuation.label = 4;
                v9 = this.isCnameValid(dnsValidator, tenantDomain, optimalHostDomain, (Continuation<? super Boolean>)$continuation);
                if (v9 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl89
            }
            case 4: {
                var12_11 = (String)$continuation.L$3;
                tenant = (Tenant)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (IngressDomainQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl89:
                // 2 sources

                var15_12 = v9;
                var16_13 = var12_11;
                v4 = new Pair((Object)var16_13, var15_12);
lbl92:
                // 2 sources

                var5_14 = v4;
                ingressDomain = (String)var5_14.component1();
                cnameResolveSuccess = (Boolean)var5_14.component2();
                $continuation.L$0 = tenantId;
                $continuation.L$1 = tenant;
                $continuation.L$2 = ingressDomain;
                $continuation.L$3 = null;
                $continuation.Z$0 = cnameResolveSuccess;
                $continuation.label = 5;
                v10 = this.domainHelper.getStaticDomainForTenant(ingressDomain, (Continuation)$continuation);
                if (v10 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl112
            }
            case 5: {
                cnameResolveSuccess = $continuation.Z$0;
                ingressDomain = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                tenantId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl112:
                // 2 sources

                staticDomain = (String)v10;
                v11 = tenant.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)v11, (String)"getIngressDomains(...)");
                v12 = (TenantIngressDomain)CollectionsKt.firstOrNull((List)v11);
                v13 = v12 != null ? v12.getIngressDomain() : null;
                if (v13 == null) {
                    v13 = "";
                }
                tenant1pDomain = v13;
                v14 = tenant.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)v14, (String)"getIngressDomains(...)");
                v15 = (TenantIngressDomain)CollectionsKt.firstOrNull((List)v14);
                var11_17 = v15 != null ? v15.getDomainManageStatus() : null;
                tenant1pDomainStatus = var11_17 == null ? "DOMAIN_NOT_SELECTED" : var11_17;
                v16 = tenantId + ":ingress";
                var11_17 = tenant.getName();
                Intrinsics.checkNotNullExpressionValue((Object)var11_17, (String)"getName(...)");
                return new IngressDomainDTO(v16, var11_17, ingressDomain, Boxing.boxBoolean((boolean)(cnameResolveSuccess != false)), staticDomain, tenant1pDomain, tenant1pDomainStatus);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object isCnameValid(DNSValidator dnsValidator, String ingressDomain, String targetDomain, Continuation<? super Boolean> $completion) {
        if (!StringsKt.isBlank((CharSequence)targetDomain)) {
            return dnsValidator.isCnameValid(ingressDomain, targetDomain, $completion);
        }
        return Boxing.boxBoolean((boolean)false);
    }

    @NotNull
    public CompletionStage<IngressDomainDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$isCnameValid(IngressDomainQuery $this, DNSValidator dnsValidator, String ingressDomain, String targetDomain, Continuation $completion) {
        return $this.isCnameValid(dnsValidator, ingressDomain, targetDomain, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ DNSValidator access$getDnsValidator$p(IngressDomainQuery $this) {
        return $this.dnsValidator;
    }
}

