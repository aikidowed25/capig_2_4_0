/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.aws.CloudfrontManager
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudfrontCertificateConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$BooleanRef
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.cloudfront.model.DistributionSummary
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.aws.CloudfrontManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.CloudfrontHandler;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudfrontCertificateConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.cloudfront.model.DistributionSummary;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000fJ&\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/CloudfrontHandler;", "", "cloudfrontManager", "Lcom/facebook/business/cloudbridge/aws/CloudfrontManager;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/aws/CloudfrontManager;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "associateDomainToCloudfront", "", "alias", "", "cloudfrontDomain", "certArn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bindCloudfrontID", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAlias", "getMissingCloudfrontPermission", "isCDNEnabled", "isCloudfront1pDomainInUse", "domain", "updateCloudFrontHostnameForUrl", "", "originUrl", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudfrontHandler {
    @NotNull
    private final CloudfrontManager cloudfrontManager;
    @NotNull
    private final ConfigDao configDao;

    @Inject
    public CloudfrontHandler(@NotNull CloudfrontManager cloudfrontManager, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)cloudfrontManager, (String)"cloudfrontManager");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.cloudfrontManager = cloudfrontManager;
        this.configDao = configDao;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateCloudFrontHostnameForUrl(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateCloudFrontHostnameForUrl.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CloudfrontHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateCloudFrontHostnameForUrl(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = originUrl;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                originUrl = (String)$continuation.L$1;
                this = (CloudfrontHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (StringsKt.isBlank((CharSequence)(currentTemporaryDomain = ((DomainConfig)v0).getFallbackDomainName())) == false) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.cloudfrontManager.getCloudFrontInstanceForUrl(originUrl, (Continuation)$continuation);
                if (v1 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl37
            }
            case 2: {
                this = (CloudfrontHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                v2 = (DistributionSummary)v1;
                if (v2 == null) break;
                $this$updateCloudFrontHostnameForUrl_u24lambda_u240 = var4_7 = v2;
                $i$a$-apply-CloudfrontHandler$updateCloudFrontHostnameForUrl$2 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = var4_7;
                $continuation.L$2 = $this$updateCloudFrontHostnameForUrl_u24lambda_u240;
                $continuation.label = 3;
                v3 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)new Function1<DomainConfig, DomainConfig>($this$updateCloudFrontHostnameForUrl_u24lambda_u240){
                    final /* synthetic */ DistributionSummary $this_apply;
                    {
                        this.$this_apply = $receiver;
                        super(1);
                    }

                    public final DomainConfig invoke(DomainConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        String string = this.$this_apply.domainName();
                        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"domainName(...)");
                        return DomainConfig.copy$default((DomainConfig)it, null, (String)string, null, null, null, null, null, (boolean)false, (boolean)false, (boolean)false, (int)1021, null);
                    }
                }, (Continuation)$continuation);
                if (v3 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl56
            }
            case 3: {
                $i$a$-apply-CloudfrontHandler$updateCloudFrontHostnameForUrl$2 = false;
                $this$updateCloudFrontHostnameForUrl_u24lambda_u240 = (DistributionSummary)$continuation.L$2;
                var4_7 = (DistributionSummary)$continuation.L$1;
                this = (CloudfrontHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl56:
                // 2 sources

                $continuation.L$0 = var4_7;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v4 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Function1)new Function1<CloudfrontCertificateConfig, CloudfrontCertificateConfig>($this$updateCloudFrontHostnameForUrl_u24lambda_u240){
                    final /* synthetic */ DistributionSummary $this_apply;
                    {
                        this.$this_apply = $receiver;
                        super(1);
                    }

                    public final CloudfrontCertificateConfig invoke(CloudfrontCertificateConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        String string = this.$this_apply.id();
                        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"id(...)");
                        return CloudfrontCertificateConfig.copy$default((CloudfrontCertificateConfig)it, null, (String)string, null, null, (long)0L, (long)0L, null, (boolean)false, (int)253, null);
                    }
                }, (Continuation)$continuation);
                if (v4 == var9_5) {
                    return var9_5;
                }
                break;
            }
            case 4: {
                $i$a$-apply-CloudfrontHandler$updateCloudFrontHostnameForUrl$2 = false;
                var4_8 = (DistributionSummary)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
                break;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object bindCloudfrontID(@NotNull String var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof bindCloudfrontID.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CloudfrontHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.bindCloudfrontID(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = cloudfrontDomain;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                cloudfrontDomain = (String)$continuation.L$1;
                this = (CloudfrontHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (((CharSequence)(cloudfrontID = ((CloudfrontCertificateConfig)v0).getCloudfrontID())).length() > 0) {
                    return cloudfrontID;
                }
                v1 = distributionSummary = this.cloudfrontManager.getCloudFrontDistribution(cloudfrontDomain);
                v2 = v1 != null ? v1.id() : null;
                if (v2 == null) {
                    v2 = "";
                }
                id = v2;
                $continuation.L$0 = id;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v3 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Function1)new Function1<CloudfrontCertificateConfig, CloudfrontCertificateConfig>(id){
                    final /* synthetic */ String $id;
                    {
                        this.$id = $id;
                        super(1);
                    }

                    public final CloudfrontCertificateConfig invoke(CloudfrontCertificateConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CloudfrontCertificateConfig.copy$default((CloudfrontCertificateConfig)it, null, (String)this.$id, null, null, (long)0L, (long)0L, null, (boolean)false, (int)253, null);
                    }
                }, (Continuation)$continuation);
                if (v3 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl42
            }
            case 2: {
                id = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl42:
                // 2 sources

                return id;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object associateDomainToCloudfront(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof associateDomainToCloudfront.1)) ** GOTO lbl-1000
        var14_5 = $completion;
        if ((var14_5.label & -2147483648) != 0) {
            var14_5.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ CloudfrontHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.associateDomainToCloudfront(null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = alias;
                $continuation.L$2 = cloudfrontDomain;
                $continuation.L$3 = certArn;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var15_7) {
                    return var15_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                certArn = (String)$continuation.L$3;
                cloudfrontDomain = (String)$continuation.L$2;
                alias = (String)$continuation.L$1;
                this = (CloudfrontHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                cloudfrontDomainStatus = ((DomainConfig)v0).getCloudfrontDomainManageStatus();
                var6_9 = new DomainManageStatusTypeDTO[]{DomainManageStatusTypeDTO.CERTIFICATE_ISSUED, DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB, DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW};
                if (CollectionsKt.contains((Iterable)CollectionsKt.listOf((Object[])var6_9), (Object)DomainManageStatusTypeDTO.Companion.from(cloudfrontDomainStatus))) {
                    return Boxing.boxBoolean((boolean)true);
                }
                var12_10 = cloudfrontID = new Ref.ObjectRef();
                $continuation.L$0 = this;
                $continuation.L$1 = alias;
                $continuation.L$2 = cloudfrontDomain;
                $continuation.L$3 = certArn;
                $continuation.L$4 = cloudfrontID;
                $continuation.L$5 = var12_10;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Continuation)$continuation);
                if (v1 == var15_7) {
                    return var15_7;
                }
                ** GOTO lbl53
            }
            case 2: {
                var12_10 = (Ref.ObjectRef)$continuation.L$5;
                cloudfrontID = (Ref.ObjectRef)$continuation.L$4;
                certArn = (String)$continuation.L$3;
                cloudfrontDomain = (String)$continuation.L$2;
                alias = (String)$continuation.L$1;
                this = (CloudfrontHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl53:
                // 2 sources

                var12_10.element = ((CloudfrontCertificateConfig)v1).getCloudfrontID();
                if (!StringsKt.isBlank((CharSequence)((CharSequence)cloudfrontID.element))) ** GOTO lbl76
                var12_10 = cloudfrontID;
                $continuation.L$0 = this;
                $continuation.L$1 = alias;
                $continuation.L$2 = certArn;
                $continuation.L$3 = cloudfrontID;
                $continuation.L$4 = var12_10;
                $continuation.L$5 = null;
                $continuation.label = 3;
                v2 = this.bindCloudfrontID(cloudfrontDomain, (Continuation<? super String>)$continuation);
                if (v2 == var15_7) {
                    return var15_7;
                }
                ** GOTO lbl75
            }
            case 3: {
                var12_10 = (Ref.ObjectRef)$continuation.L$4;
                cloudfrontID = (Ref.ObjectRef)$continuation.L$3;
                certArn = (String)$continuation.L$2;
                alias = (String)$continuation.L$1;
                this = (CloudfrontHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl75:
                // 2 sources

                var12_10.element = v2;
lbl76:
                // 2 sources

                associateCloudfrontResult = new Ref.BooleanRef();
                var8_12 = this;
                $this$associateDomainToCloudfront_u24lambda_u241 = (CloudfrontHandler)var8_12;
                $i$a$-runCatching-CloudfrontHandler$associateDomainToCloudfront$2 = false;
                var11_17 = associateCloudfrontResult;
                $continuation.L$0 = this;
                $continuation.L$1 = associateCloudfrontResult;
                $continuation.L$2 = var11_17;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 4;
                v3 = $this$associateDomainToCloudfront_u24lambda_u241.cloudfrontManager.associateDomainToCloudfrontInternal((String)cloudfrontID.element, alias, certArn, (Continuation)$continuation);
                ** if (v3 != var15_7) goto lbl94
lbl93:
                // 1 sources

                return var15_7;
lbl94:
                // 1 sources

                ** GOTO lbl104
            }
            case 4: {
                $i$a$-runCatching-CloudfrontHandler$associateDomainToCloudfront$2 = false;
                var11_17 = (Ref.BooleanRef)$continuation.L$2;
                associateCloudfrontResult = (Ref.BooleanRef)$continuation.L$1;
                this = (CloudfrontHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl104:
                    // 2 sources

                    var11_17.element = (Boolean)v3;
                    var9_13 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var10_16) {
                    var9_13 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var10_16));
                }
                var8_12 = var9_13;
                v4 = Result.exceptionOrNull-impl((Object)var8_12);
                if (v4 != null) {
                    var9_13 = v4;
                    $i$a$-onFailure-CloudfrontHandler$associateDomainToCloudfront$3 = false;
                    return Boxing.boxBoolean((boolean)false);
                }
                if (associateCloudfrontResult.element) {
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.L$5 = null;
                    $continuation.label = 5;
                    v5 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)associateDomainToCloudfront.4.INSTANCE, (Continuation)$continuation);
                    if (v5 == var15_7) {
                        return var15_7;
                    }
                }
                ** GOTO lbl132
            }
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl132:
                // 2 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object deleteAlias(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof deleteAlias.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CloudfrontHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteAlias(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = cloudfrontDomain;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                cloudfrontDomain = (String)$continuation.L$1;
                this = (CloudfrontHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!StringsKt.isBlank((CharSequence)(cloudfrontID = ((CloudfrontCertificateConfig)v0).getCloudfrontID()))) ** GOTO lbl37
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.bindCloudfrontID(cloudfrontDomain, (Continuation<? super String>)$continuation);
                if (v1 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl36
            }
            case 2: {
                this = (CloudfrontHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
                // 2 sources

                cloudfrontID = (String)v1;
lbl37:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v2 = this.cloudfrontManager.deleteAliasInternal(cloudfrontID, (Continuation)$continuation);
                if (v2 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl48
            }
            case 3: {
                this = (CloudfrontHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl48:
                // 2 sources

                if (!(deleteAliasResult = ((Boolean)v2).booleanValue())) break;
                $continuation.L$0 = null;
                $continuation.label = 4;
                v3 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)deleteAlias.2.INSTANCE, (Continuation)$continuation);
                if (v3 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl58
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl58:
                // 2 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        return Boxing.boxBoolean((boolean)false);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object isCloudfront1pDomainInUse(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isCloudfront1pDomainInUse.1)) ** GOTO lbl-1000
        var7_5 = $completion;
        if ((var7_5.label & -2147483648) != 0) {
            var7_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ CloudfrontHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isCloudfront1pDomainInUse(null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.L$2 = cloudfrontDomain;
                $continuation.L$3 = certArn;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Continuation)$continuation);
                if (v0 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                certArn = (String)$continuation.L$3;
                cloudfrontDomain = (String)$continuation.L$2;
                domain = (String)$continuation.L$1;
                this = (CloudfrontHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if (!StringsKt.isBlank((CharSequence)(cloudfrontID = ((CloudfrontCertificateConfig)v0).getCloudfrontID()))) ** GOTO lbl45
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.L$2 = certArn;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.bindCloudfrontID(cloudfrontDomain, (Continuation<? super String>)$continuation);
                if (v1 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl44
            }
            case 2: {
                certArn = (String)$continuation.L$2;
                domain = (String)$continuation.L$1;
                this = (CloudfrontHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                cloudfrontID = (String)v1;
lbl45:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v2 = this.cloudfrontManager.isCloudfront1pDomainInUseInternal(domain, cloudfrontID, certArn, (Continuation)$continuation);
                if (v2 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl57
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl57:
                // 2 sources

                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getMissingCloudfrontPermission(@NotNull String var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getMissingCloudfrontPermission.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CloudfrontHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMissingCloudfrontPermission(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                missingPermissions = "cloudfront:GetDistribution,\ncloudfront:GetDistributionConfig,\ncloudfront:ListDistributions,\ncloudfront:UpdateDistribution,\ncloudfront:ListCloudFrontOriginAccessIdentities\n";
                $continuation.L$0 = this;
                $continuation.L$1 = cloudfrontDomain;
                $continuation.L$2 = missingPermissions;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                missingPermissions = (String)$continuation.L$2;
                cloudfrontDomain = (String)$continuation.L$1;
                this = (CloudfrontHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                if (!StringsKt.isBlank((CharSequence)(cloudfrontID = ((CloudfrontCertificateConfig)v0).getCloudfrontID()))) ** GOTO lbl42
                $continuation.L$0 = this;
                $continuation.L$1 = missingPermissions;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.bindCloudfrontID(cloudfrontDomain, (Continuation<? super String>)$continuation);
                if (v1 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl41
            }
            case 2: {
                missingPermissions = (String)$continuation.L$1;
                this = (CloudfrontHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl41:
                // 2 sources

                cloudfrontID = (String)v1;
lbl42:
                // 2 sources

                $continuation.L$0 = missingPermissions;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v2 = this.cloudfrontManager.missCloudfrontPermission(cloudfrontID, (Continuation)$continuation);
                if (v2 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl54
            }
            case 3: {
                missingPermissions = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl54:
                // 2 sources

                return (hasMissingPermissions = ((Boolean)v2).booleanValue()) != false ? missingPermissions : "";
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object isCDNEnabled(@NotNull String cloudfrontDomain, @NotNull Continuation<? super Boolean> $completion) {
        return this.cloudfrontManager.isCDNEnabledInternal(cloudfrontDomain, $completion);
    }
}

