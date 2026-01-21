/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CertificateConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudfrontCertificateConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates;

import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateBootstrapTask;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CertificateConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudfrontCertificateConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\u000f\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0010J \u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateBootstrapTask;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "ingressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;)V", "getAlbUrl", "", "storeAlbUrl", "", "albUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeCertificateARN", "certificateArn", "storePrimaryDomainName", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCertificateARN", "latestCertArn", "latestCloudfrontCertArn", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCertificateBootstrapTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CertificateBootstrapTask.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateBootstrapTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1#2:89\n*E\n"})
public final class CertificateBootstrapTask {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final IngressDomainService ingressDomainService;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final String CERT_MANAGEMENT_CONFIG_MAP = "cert-management-config";
    @NotNull
    private static final String ALB_URL = "alb_url";

    @Inject
    public CertificateBootstrapTask(@NotNull ConfigDao configDao, @NotNull IngressDomainService ingressDomainService) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)ingressDomainService, (String)"ingressDomainService");
        this.configDao = configDao;
        this.ingressDomainService = ingressDomainService;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object storeCertificateARN(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof storeCertificateARN.1)) ** GOTO lbl-1000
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
                final /* synthetic */ CertificateBootstrapTask this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.storeCertificateARN(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = certificateArn;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                certificateArn = (String)$continuation.L$1;
                this = (CertificateBootstrapTask)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((var4_7 = (CharSequence)(previousCertificateARN = ((CertificateConfig)v0).getCertificateARN())) == null || StringsKt.isBlank((CharSequence)var4_7) != false)) ** GOTO lbl37
                $continuation.L$0 = certificateArn;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Function1)new Function1<CertificateConfig, CertificateConfig>(certificateArn){
                    final /* synthetic */ String $certificateArn;
                    {
                        this.$certificateArn = $certificateArn;
                        super(1);
                    }

                    public final CertificateConfig invoke(CertificateConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CertificateConfig.copy$default((CertificateConfig)it, (String)this.$certificateArn, null, null, (long)0L, (long)0L, null, (int)62, null);
                    }
                }, (Continuation)$continuation);
                if (v1 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl36
            }
            case 2: {
                certificateArn = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
                // 2 sources

                CertificateBootstrapTask.logger.info("Created record for certificate ARN as " + certificateArn);
lbl37:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateCertificateARN(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateCertificateARN.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CertificateBootstrapTask this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateCertificateARN(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = latestCertArn;
                $continuation.L$2 = latestCloudfrontCertArn;
                $continuation.label = 1;
                v0 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Function1)new Function1<CertificateConfig, CertificateConfig>(latestCertArn){
                    final /* synthetic */ String $latestCertArn;
                    {
                        this.$latestCertArn = $latestCertArn;
                        super(1);
                    }

                    public final CertificateConfig invoke(CertificateConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CertificateConfig.copy$default((CertificateConfig)it, (String)this.$latestCertArn, null, null, (long)0L, (long)0L, null, (int)62, null);
                    }
                }, (Continuation)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                latestCloudfrontCertArn = (String)$continuation.L$2;
                latestCertArn = (String)$continuation.L$1;
                this = (CertificateBootstrapTask)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                CertificateBootstrapTask.logger.info("Updated certificate ARN to " + latestCertArn);
                var4_7 = latestCloudfrontCertArn;
                if (var4_7 == null || StringsKt.isBlank((CharSequence)var4_7) != false) ** GOTO lbl42
                $continuation.L$0 = latestCertArn;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Function1)new Function1<CloudfrontCertificateConfig, CloudfrontCertificateConfig>(latestCloudfrontCertArn){
                    final /* synthetic */ String $latestCloudfrontCertArn;
                    {
                        this.$latestCloudfrontCertArn = $latestCloudfrontCertArn;
                        super(1);
                    }

                    public final CloudfrontCertificateConfig invoke(CloudfrontCertificateConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CloudfrontCertificateConfig.copy$default((CloudfrontCertificateConfig)it, (String)this.$latestCloudfrontCertArn, null, null, null, (long)0L, (long)0L, null, (boolean)false, (int)254, null);
                    }
                }, (Continuation)$continuation);
                if (v1 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl41
            }
            case 2: {
                latestCertArn = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl41:
                // 2 sources

                CertificateBootstrapTask.logger.info("Updated cloudfront certificate ARN to " + latestCertArn);
lbl42:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object updateCertificateARN$default(CertificateBootstrapTask certificateBootstrapTask, String string, String string2, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            string2 = "";
        }
        return certificateBootstrapTask.updateCertificateARN(string, string2, (Continuation<? super Unit>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object storeAlbUrl(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof storeAlbUrl.1)) ** GOTO lbl-1000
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
                final /* synthetic */ CertificateBootstrapTask this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.storeAlbUrl(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = albUrl;
                $continuation.label = 1;
                v0 = this.configDao.readConfigFast(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                albUrl = (String)$continuation.L$1;
                this = (CertificateBootstrapTask)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((var4_7 = (CharSequence)(existingAlbUrl = ((CertificateConfig)v0).getAlbUrl())) == null || StringsKt.isBlank((CharSequence)var4_7) != false)) {
                    CertificateBootstrapTask.logger.info("ALB url has already been stored");
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = albUrl;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Function1)new Function1<CertificateConfig, CertificateConfig>(albUrl){
                    final /* synthetic */ String $albUrl;
                    {
                        this.$albUrl = $albUrl;
                        super(1);
                    }

                    public final CertificateConfig invoke(CertificateConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CertificateConfig.copy$default((CertificateConfig)it, null, (String)this.$albUrl, null, (long)0L, (long)0L, null, (int)61, null);
                    }
                }, (Continuation)$continuation);
                if (v1 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl38
            }
            case 2: {
                albUrl = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl38:
                // 2 sources

                CertificateBootstrapTask.logger.info("Updated ALB URL to " + albUrl);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final String getAlbUrl() {
        Object object;
        Object object2 = this;
        try {
            CertificateBootstrapTask $this$getAlbUrl_u24lambda_u240 = object2;
            boolean bl = false;
            object = Result.constructor-impl((Object)$this$getAlbUrl_u24lambda_u240.ingressDomainService.getALBUrl());
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object2 = object;
        return (String)(Result.isFailure-impl((Object)object2) ? null : object2);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object storePrimaryDomainName(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof storePrimaryDomainName.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CertificateBootstrapTask this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.storePrimaryDomainName((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CertificateBootstrapTask)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (!((var3_6 = (CharSequence)(previousPrimaryDomainName = ((DomainConfig)v0).getPrimaryDomainName())) == null || StringsKt.isBlank((CharSequence)var3_6) != false)) ** GOTO lbl46
                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.ingressDomainService.getPartnerIngressDomain((Continuation)$continuation);
                if (v1 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl33
            }
            case 2: {
                this = (CertificateBootstrapTask)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                primaryDomainName = (String)v1;
                CertificateBootstrapTask.logger.info("Primary domain name is " + primaryDomainName);
                $continuation.L$0 = primaryDomainName;
                $continuation.label = 3;
                v2 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)new Function1<DomainConfig, DomainConfig>(primaryDomainName){
                    final /* synthetic */ String $primaryDomainName;
                    {
                        this.$primaryDomainName = $primaryDomainName;
                        super(1);
                    }

                    public final DomainConfig invoke(DomainConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return DomainConfig.copy$default((DomainConfig)it, (String)this.$primaryDomainName, null, null, null, null, null, null, (boolean)false, (boolean)false, (boolean)false, (int)1022, null);
                    }
                }, (Continuation)$continuation);
                if (v2 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl45
            }
            case 3: {
                primaryDomainName = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl45:
                // 2 sources

                CertificateBootstrapTask.logger.info("Created record for primary domain name as " + primaryDomainName);
lbl46:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateBootstrapTask$Companion;", "", "()V", "ALB_URL", "", "CERT_MANAGEMENT_CONFIG_MAP", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

