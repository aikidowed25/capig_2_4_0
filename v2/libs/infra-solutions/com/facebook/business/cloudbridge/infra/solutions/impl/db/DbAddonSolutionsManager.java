/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AddonSolutionData
 *  com.facebook.business.cloudbridge.config.access.AddonSolutionDataAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AddonSolutionDataAccessPatterns$Entry
 *  com.facebook.business.cloudbridge.config.access.AddonSolutionDataKey
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionVersion
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.NoSuchSolutionException
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.impl.db;

import com.facebook.business.cloudbridge.config.access.AddonSolutionData;
import com.facebook.business.cloudbridge.config.access.AddonSolutionDataAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AddonSolutionDataKey;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.NoSuchSolutionException;
import com.facebook.business.cloudbridge.infra.solutions.impl.db.DbAddonSolutionsManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u001e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/impl/db/DbAddonSolutionsManager;", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsManager;", "solutionsDataAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AddonSolutionDataAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/AddonSolutionDataAccessPatterns;)V", "getConfigKey", "Lcom/facebook/business/cloudbridge/config/access/AddonSolutionDataKey;", "solutionId", "", "getInstalledSolutions", "", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionVersion;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSolutionCurrentVersion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSolutionData", "Lcom/facebook/business/cloudbridge/config/access/AddonSolutionData;", "isSolutionInstalled", "", "removeSolution", "", "setSolutionCurrentVersion", "currentVersion", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionVersion;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDbAddonSolutionsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DbAddonSolutionsManager.kt\ncom/facebook/business/cloudbridge/infra/solutions/impl/db/DbAddonSolutionsManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1#2:95\n1557#3:96\n1628#3,3:97\n*S KotlinDebug\n*F\n+ 1 DbAddonSolutionsManager.kt\ncom/facebook/business/cloudbridge/infra/solutions/impl/db/DbAddonSolutionsManager\n*L\n79#1:96\n79#1:97,3\n*E\n"})
public final class DbAddonSolutionsManager
implements AddonSolutionsManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AddonSolutionDataAccessPatterns solutionsDataAccessPatterns;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public DbAddonSolutionsManager(@NotNull AddonSolutionDataAccessPatterns solutionsDataAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)solutionsDataAccessPatterns, (String)"solutionsDataAccessPatterns");
        this.solutionsDataAccessPatterns = solutionsDataAccessPatterns;
    }

    private final AddonSolutionDataKey getConfigKey(String solutionId) {
        return new AddonSolutionDataKey(solutionId);
    }

    private final AddonSolutionData getSolutionData(String solutionId) {
        if (!AddonSolutionsManager.Companion.isValidSolutionId(solutionId)) {
            String string = "Failed requirement.";
            throw new IllegalArgumentException(string.toString());
        }
        AddonSolutionDataAccessPatterns.Entry entry = this.solutionsDataAccessPatterns.get(this.getConfigKey(solutionId));
        AddonSolutionDataAccessPatterns.Entry entry2 = entry;
        if (entry2 == null || (entry2 = entry2.getData()) == null) {
            throw new NoSuchSolutionException("Addon Solution " + solutionId + " is not found", null, 2, null);
        }
        return entry2;
    }

    @Nullable
    public Object isSolutionInstalled(@NotNull String solutionId, @NotNull Continuation<? super Boolean> $completion) {
        Object object;
        block2: {
            Object object2;
            object = this;
            try {
                DbAddonSolutionsManager $this$isSolutionInstalled_u24lambda_u240 = object;
                boolean bl = false;
                object2 = Result.constructor-impl((Object)$this$isSolutionInstalled_u24lambda_u240.getSolutionData(solutionId));
            }
            catch (Throwable bl) {
                object2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
            }
            object = object2;
            Throwable throwable = Result.exceptionOrNull-impl((Object)object);
            if (throwable == null) break block2;
            Object ex = object2 = throwable;
            boolean bl = false;
            logger.info((Function0)new Function0<Object>((Throwable)ex){
                final /* synthetic */ Throwable $ex;
                {
                    this.$ex = $ex;
                    super(0);
                }

                public final Object invoke() {
                    return "isSolutionInstalled: " + this.$ex.getMessage();
                }
            });
        }
        return Boxing.boxBoolean((boolean)Result.isSuccess-impl((Object)object));
    }

    @Nullable
    public Object getSolutionCurrentVersion(@NotNull String solutionId, @NotNull Continuation<? super AddonSolutionVersion> $completion) {
        AddonSolutionData solutionsData = this.getSolutionData(solutionId);
        return new AddonSolutionVersion(solutionId, solutionsData.getSolutionName(), solutionsData.getCurrentVersion(), solutionsData.getInstalledTime());
    }

    @Nullable
    public Object setSolutionCurrentVersion(@NotNull String solutionId, @NotNull AddonSolutionVersion currentVersion, @NotNull Continuation<? super Unit> $completion) {
        AddonSolutionData solutionsDataExisting;
        Object object;
        if (!AddonSolutionsManager.Companion.isValidSolutionId(solutionId)) {
            String string = "Failed requirement.";
            throw new IllegalArgumentException(string.toString());
        }
        Object object2 = this;
        try {
            DbAddonSolutionsManager $this$setSolutionCurrentVersion_u24lambda_u242 = object2;
            boolean bl = false;
            object = Result.constructor-impl((Object)$this$setSolutionCurrentVersion_u24lambda_u242.getSolutionData(solutionId));
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object2 = object;
        AddonSolutionData addonSolutionData = solutionsDataExisting = (AddonSolutionData)(Result.isFailure-impl((Object)object2) ? null : object2);
        if (Intrinsics.areEqual((Object)(addonSolutionData != null ? addonSolutionData.getCurrentVersion() : null), (Object)currentVersion.getVersionNumber())) {
            return Unit.INSTANCE;
        }
        this.solutionsDataAccessPatterns.save(this.getConfigKey(solutionId), new AddonSolutionData(currentVersion.getSolutionName(), currentVersion.getVersionNumber(), null, 4, null));
        return Unit.INSTANCE;
    }

    @Nullable
    public Object removeSolution(@NotNull String solutionId, @NotNull Continuation<? super Unit> $completion) {
        this.getSolutionData(solutionId);
        this.solutionsDataAccessPatterns.delete(this.getConfigKey(solutionId));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object getInstalledSolutions(@NotNull Continuation<? super List<AddonSolutionVersion>> $completion) {
        void $this$mapTo$iv$iv;
        List entries = this.solutionsDataAccessPatterns.all();
        Iterable $this$map$iv = entries;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void entry;
            AddonSolutionDataAccessPatterns.Entry entry2 = (AddonSolutionDataAccessPatterns.Entry)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            logger.info((Function0)new Function0<Object>((AddonSolutionDataAccessPatterns.Entry)entry){
                final /* synthetic */ AddonSolutionDataAccessPatterns.Entry $entry;
                {
                    this.$entry = $entry;
                    super(0);
                }

                public final Object invoke() {
                    return "getInstalledSolutions: addon solution: " + this.$entry.getKey().getId() + ", version: " + this.$entry.getData().getCurrentVersion();
                }
            });
            collection.add(new AddonSolutionVersion(entry.getKey().getId(), entry.getData().getSolutionName(), entry.getData().getCurrentVersion(), entry.getData().getInstalledTime()));
        }
        List versions2 = (List)destination$iv$iv;
        return versions2;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/impl/db/DbAddonSolutionsManager$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

