/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.BuildType
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AutomaticUpdatesConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl;

import com.facebook.business.cloudbridge.infra.core.BuildType;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdateUrlProvider;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AutomaticUpdatesConfig;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0002J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\nH\u0002J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0002J\"\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0086@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010\u0018J\u0016\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bH\u0082@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdateUrlProvider;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "baseUrl", "", "buildTypeOverride", "Lcom/facebook/business/cloudbridge/infra/core/BuildType;", "(Lcom/facebook/business/cloudbridge/infra/core/BuildType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAWSBuildTypeLabel", "buildType", "getBuildTypeLabel", "clusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "getGKEBuildTypeLabel", "getSolutionInstallUrl", "solutionId", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/core/BuildType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSolutionUpdateUrl", "solutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "overrideUpdateUrl", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nUpdateUrlProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateUrlProvider.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdateUrlProvider\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,137:1\n142#2:138\n131#2,5:139\n*S KotlinDebug\n*F\n+ 1 UpdateUrlProvider.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdateUrlProvider\n*L\n41#1:138\n41#1:139,5\n*E\n"})
public final class UpdateUrlProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private static final String BUILD_TYPE_LABEL = "BUILD-TYPE-LABEL";
    @NotNull
    private static final String GKE_DEFAULT_BASE_UPDATE_URL = "https://storage.googleapis.com/capig-BUILD-TYPE-LABEL-public-release";
    @NotNull
    private static final String EKS_DEFAULT_BASE_UPDATE_URL = "https://conversions-api-gateway-release-BUILD-TYPE-LABEL.s3.us-west-2.amazonaws.com/software-update";
    @NotNull
    private static final String LCS_DEFAULT_BASE_UPDATE_URL = "https://conversions-api-gateway-release-BUILD-TYPE-LABEL.s3.us-west-2.amazonaws.com/lcs-update";
    @NotNull
    public static final String UPDATE_PLAN_JSON = "update-plan.json";
    @NotNull
    public static final String SOLUTION_INSTALLER_RUN = "install.run";
    @NotNull
    public static final String SOLUTION_ID_HUB = "hub";
    @NotNull
    public static final String SOLUTION_ID_CAPIG = "capig";

    @Inject
    public UpdateUrlProvider(@NotNull ConfigDao configDao, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.configDao = configDao;
        this.clusterMetadata = clusterMetadata;
    }

    /*
     * Unable to fully structure code
     */
    private final Object overrideUpdateUrl(Continuation<? super String> $completion) {
        if (!($completion instanceof overrideUpdateUrl.1)) ** GOTO lbl-1000
        var12_2 = $completion;
        if ((var12_2.label & -2147483648) != 0) {
            var12_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ UpdateUrlProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UpdateUrlProvider.access$overrideUpdateUrl(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(AutomaticUpdatesConfig.class), (Continuation)$continuation);
                if (v0 == var13_4) {
                    return var13_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                if (!(((CharSequence)(overrideBaseUrl = ((AutomaticUpdatesConfig)v0).getBaseUpdateUrl())).length() > 0)) ** GOTO lbl37
                $this$trimEnd$iv = overrideBaseUrl;
                $i$f$trimEnd = false;
                $this$trimEnd$iv$iv = $this$trimEnd$iv;
                $i$f$trimEnd = false;
                var7_10 = $this$trimEnd$iv$iv.length() + -1;
                if (0 > var7_10) ** GOTO lbl35
                do {
                    index$iv$iv = var7_10--;
                    it = $this$trimEnd$iv$iv.charAt(index$iv$iv);
                    $i$a$-trimEnd-UpdateUrlProvider$overrideUpdateUrl$2 = false;
                    if (it == '/') continue;
                    v1 = $this$trimEnd$iv$iv.subSequence(0, index$iv$iv + 1);
                    ** GOTO lbl36
                } while (0 <= var7_10);
lbl35:
                // 2 sources

                v1 = "";
lbl36:
                // 2 sources

                return v1.toString();
lbl37:
                // 1 sources

                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String getGKEBuildTypeLabel(BuildType buildType) {
        String string;
        switch (WhenMappings.$EnumSwitchMapping$0[buildType.ordinal()]) {
            case 1: 
            case 2: {
                String string2 = BuildType.PROD.getValue().toLowerCase(Locale.ROOT);
                string = string2;
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
                break;
            }
            default: {
                String string3 = buildType.getValue().toLowerCase(Locale.ROOT);
                string = string3;
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
            }
        }
        String buildTypeLabel = string;
        return buildTypeLabel;
    }

    private final String getAWSBuildTypeLabel(BuildType buildType) {
        String buildTypeLabel = switch (WhenMappings.$EnumSwitchMapping$0[buildType.ordinal()]) {
            case 1, 2 -> "production";
            case 3 -> "beta";
            default -> "test";
        };
        return buildTypeLabel;
    }

    private final String getBuildTypeLabel(ClusterType clusterType, BuildType buildType) {
        return switch (WhenMappings.$EnumSwitchMapping$1[clusterType.ordinal()]) {
            case 1 -> this.getGKEBuildTypeLabel(buildType);
            case 2, 3 -> this.getAWSBuildTypeLabel(buildType);
            default -> "";
        };
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object baseUrl(@Nullable BuildType var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof baseUrl.1)) ** GOTO lbl-1000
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
                final /* synthetic */ UpdateUrlProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.baseUrl(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = new Pair[]{TuplesKt.to((Object)ClusterType.GCP_GKE, (Object)"https://storage.googleapis.com/capig-BUILD-TYPE-LABEL-public-release"), TuplesKt.to((Object)ClusterType.AWS_EKS, (Object)"https://conversions-api-gateway-release-BUILD-TYPE-LABEL.s3.us-west-2.amazonaws.com/software-update"), TuplesKt.to((Object)ClusterType.AWS_APPRUNNER, (Object)"https://conversions-api-gateway-release-BUILD-TYPE-LABEL.s3.us-west-2.amazonaws.com/lcs-update")};
                defaultUrls = MapsKt.mapOf((Pair[])var4_6);
                $continuation.L$0 = this;
                $continuation.L$1 = buildTypeOverride;
                $continuation.L$2 = defaultUrls;
                $continuation.label = 1;
                v0 = this.overrideUpdateUrl((Continuation<? super String>)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl28
            }
            case 1: {
                defaultUrls = (Map)$continuation.L$2;
                buildTypeOverride = (BuildType)$continuation.L$1;
                this = (UpdateUrlProvider)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if ((v1 = (String)v0) == null) {
                    var5_8 = var3_7.getOrDefault(this.clusterMetadata.getClusterType(), null);
                    if (var5_8 != null) {
                        v2 = this.clusterMetadata.getClusterType();
                        v3 = buildTypeOverride;
                        if (v3 == null) {
                            v3 = this.clusterMetadata.getBuildType();
                        }
                        v4 = StringsKt.replace$default((String)var5_8, (String)"BUILD-TYPE-LABEL", (String)this.getBuildTypeLabel(v2, v3), (boolean)false, (int)4, null);
                    } else {
                        v4 = v1 = null;
                    }
                    if (v4 == null) {
                        throw new IllegalArgumentException("ClusterType " + this.clusterMetadata.getClusterType() + " is not expected here");
                    }
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object baseUrl$default(UpdateUrlProvider updateUrlProvider, BuildType buildType, Continuation continuation, int n, Object object) {
        if ((n & 1) != 0) {
            buildType = null;
        }
        return updateUrlProvider.baseUrl(buildType, (Continuation<? super String>)continuation);
    }

    @Nullable
    public final Object getSolutionUpdateUrl(@NotNull BuiltinSolutionType solutionType, @NotNull Continuation<? super String> $completion) {
        String solutionId = switch (WhenMappings.$EnumSwitchMapping$2[solutionType.ordinal()]) {
            case 1 -> SOLUTION_ID_HUB;
            case 2 -> SOLUTION_ID_CAPIG;
            default -> throw new NoWhenBranchMatchedException();
        };
        return this.getSolutionUpdateUrl(solutionId, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getSolutionUpdateUrl(@NotNull String var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getSolutionUpdateUrl.2)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ UpdateUrlProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getSolutionUpdateUrl((String)null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!AddonSolutionsManager.Companion.isValidSolutionId(solutionId)) {
                    var3_6 = "Failed requirement.";
                    throw new IllegalArgumentException(var3_6.toString());
                }
                $continuation.L$0 = solutionId;
                $continuation.label = 1;
                v0 = UpdateUrlProvider.baseUrl$default(this, null, (Continuation)$continuation, 1, null);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                solutionId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                v1 = solutionId.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"toLowerCase(...)");
                return v0 + "/" + v1 + "/update-plan.json";
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getSolutionInstallUrl(@NotNull String var1_1, @Nullable BuildType var2_2, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getSolutionInstallUrl.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ UpdateUrlProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getSolutionInstallUrl(null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!AddonSolutionsManager.Companion.isValidSolutionId(solutionId)) {
                    var4_7 = "Failed requirement.";
                    throw new IllegalArgumentException(var4_7.toString());
                }
                $continuation.L$0 = solutionId;
                $continuation.label = 1;
                v0 = this.baseUrl((BuildType)buildTypeOverride, (Continuation<? super String>)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl25
            }
            case 1: {
                solutionId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                v1 = solutionId.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"toLowerCase(...)");
                return v0 + "/" + v1 + "/install.run";
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getSolutionInstallUrl$default(UpdateUrlProvider updateUrlProvider, String string, BuildType buildType, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            buildType = null;
        }
        return updateUrlProvider.getSolutionInstallUrl(string, buildType, (Continuation<? super String>)continuation);
    }

    public static final /* synthetic */ Object access$overrideUpdateUrl(UpdateUrlProvider $this, Continuation $completion) {
        return $this.overrideUpdateUrl((Continuation<? super String>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdateUrlProvider$Companion;", "", "()V", "BUILD_TYPE_LABEL", "", "EKS_DEFAULT_BASE_UPDATE_URL", "GKE_DEFAULT_BASE_UPDATE_URL", "LCS_DEFAULT_BASE_UPDATE_URL", "SOLUTION_ID_CAPIG", "SOLUTION_ID_HUB", "SOLUTION_INSTALLER_RUN", "UPDATE_PLAN_JSON", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] nArray = new int[BuildType.values().length];
            try {
                nArray[BuildType.PROD.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[BuildType.UNKNOWN.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[BuildType.BETA.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
            nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.GCP_GKE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_EKS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_APPRUNNER.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$1 = nArray;
            nArray = new int[BuiltinSolutionType.values().length];
            try {
                nArray[BuiltinSolutionType.FSH.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[BuiltinSolutionType.CAPIG.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$2 = nArray;
        }
    }
}

