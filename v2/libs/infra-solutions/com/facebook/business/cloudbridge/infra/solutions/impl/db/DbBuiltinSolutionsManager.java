/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.SolutionsConfigKey
 *  com.facebook.business.cloudbridge.config.access.SolutionsData
 *  com.facebook.business.cloudbridge.config.access.SolutionsData$VersionHistory
 *  com.facebook.business.cloudbridge.config.access.SolutionsDataAccessPatterns
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.NoSuchSolutionException
 *  com.facebook.business.cloudbridge.infra.solutions.SemanticVersion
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

import com.facebook.business.cloudbridge.config.access.SolutionsConfigKey;
import com.facebook.business.cloudbridge.config.access.SolutionsData;
import com.facebook.business.cloudbridge.config.access.SolutionsDataAccessPatterns;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.NoSuchSolutionException;
import com.facebook.business.cloudbridge.infra.solutions.SemanticVersion;
import com.facebook.business.cloudbridge.infra.solutions.impl.db.DbBuiltinSolutionsManager;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0015J$\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/impl/db/DbBuiltinSolutionsManager;", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "solutionsDataAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/SolutionsDataAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/SolutionsDataAccessPatterns;)V", "getConfigKey", "Lcom/facebook/business/cloudbridge/config/access/SolutionsConfigKey;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "getSolutionCurrentVersion", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSolutionData", "Lcom/facebook/business/cloudbridge/config/access/SolutionsData;", "getSolutionVersionHistory", "", "isSolutionInstalled", "", "registerSolution", "", "currentVersion", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSolutionVersionHistory", "versionHistory", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDbBuiltinSolutionsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DbBuiltinSolutionsManager.kt\ncom/facebook/business/cloudbridge/infra/solutions/impl/db/DbBuiltinSolutionsManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n1#2:128\n2632#3,3:129\n1557#3:132\n1628#3,3:133\n1971#3,14:136\n1557#3:150\n1628#3,3:151\n*S KotlinDebug\n*F\n+ 1 DbBuiltinSolutionsManager.kt\ncom/facebook/business/cloudbridge/infra/solutions/impl/db/DbBuiltinSolutionsManager\n*L\n68#1:129,3\n90#1:132\n90#1:133,3\n113#1:136,14\n116#1:150\n116#1:151,3\n*E\n"})
public final class DbBuiltinSolutionsManager
implements BuiltinSolutionsManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final SolutionsDataAccessPatterns solutionsDataAccessPatterns;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public DbBuiltinSolutionsManager(@NotNull SolutionsDataAccessPatterns solutionsDataAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)solutionsDataAccessPatterns, (String)"solutionsDataAccessPatterns");
        this.solutionsDataAccessPatterns = solutionsDataAccessPatterns;
    }

    private final SolutionsConfigKey getConfigKey(BuiltinSolution solution) {
        return new SolutionsConfigKey(solution.name());
    }

    private final SolutionsData getSolutionData(BuiltinSolution solution) {
        SolutionsData solutionsData = this.solutionsDataAccessPatterns.getSolutionsData(this.getConfigKey(solution));
        if (solutionsData == null) {
            throw new NoSuchSolutionException("Solution " + solution.name() + " is not found", null, 2, null);
        }
        return solutionsData;
    }

    @Nullable
    public Object isSolutionInstalled(@NotNull BuiltinSolution solution, @NotNull Continuation<? super Boolean> $completion) {
        Object object;
        Object $this$isSolutionInstalled_u24lambda_u240;
        Object object2 = this;
        try {
            $this$isSolutionInstalled_u24lambda_u240 = object2;
            boolean bl = false;
            $this$isSolutionInstalled_u24lambda_u240 = Result.constructor-impl((Object)Boxing.boxBoolean((!super.getSolutionData(solution).isEmpty() ? 1 : 0) != 0));
        }
        catch (Throwable bl) {
            $this$isSolutionInstalled_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$isSolutionInstalled_u24lambda_u240;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable ex = throwable;
            boolean bl = false;
            logger.info((Function0)new Function0<Object>(ex){
                final /* synthetic */ Throwable $ex;
                {
                    this.$ex = $ex;
                    super(0);
                }

                public final Object invoke() {
                    return "isSolutionInstalled: " + this.$ex.getMessage();
                }
            });
            object = Boxing.boxBoolean((boolean)false);
        }
        return object;
    }

    @Nullable
    public Object getSolutionCurrentVersion(@NotNull BuiltinSolution solution, @NotNull Continuation<? super BuiltinSolutionVersion> $completion) {
        Object v0;
        BuiltinSolutionType builtinSolutionType;
        String string;
        String string2;
        String string3;
        block1: {
            SolutionsData solutionsData = this.getSolutionData(solution);
            Iterable iterable = solutionsData.getVersionHistory();
            string3 = null;
            string2 = null;
            string = solutionsData.getCurrentVersion();
            builtinSolutionType = solution.getSolutionType();
            Iterable iterable2 = iterable;
            for (Object t : iterable2) {
                SolutionsData.VersionHistory it = (SolutionsData.VersionHistory)t;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)it.getVersion(), (Object)solutionsData.getCurrentVersion())) continue;
                v0 = t;
                break block1;
            }
            v0 = null;
        }
        Object var15_14 = v0;
        SolutionsData.VersionHistory versionHistory = var15_14;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int n = 12;
        Instant instant = versionHistory != null ? versionHistory.getInstalledTime() : null;
        String string4 = string3;
        String string5 = string2;
        String string6 = string;
        BuiltinSolutionType builtinSolutionType2 = builtinSolutionType;
        return new BuiltinSolutionVersion(builtinSolutionType2, string6, string5, string4, instant, n, defaultConstructorMarker);
    }

    @Nullable
    public Object registerSolution(@NotNull BuiltinSolution solution, @NotNull BuiltinSolutionVersion currentVersion, @NotNull Continuation<? super Unit> $completion) {
        boolean bl;
        Object $this$none$iv;
        List versionHistory;
        block9: {
            SolutionsData solutionsDataExisting;
            Object $this$registerSolution_u24lambda_u243;
            Object object = this;
            try {
                $this$registerSolution_u24lambda_u243 = object;
                boolean bl2 = false;
                $this$registerSolution_u24lambda_u243 = Result.constructor-impl((Object)super.getSolutionData(solution));
            }
            catch (Throwable bl2) {
                $this$registerSolution_u24lambda_u243 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl2));
            }
            object = $this$registerSolution_u24lambda_u243;
            SolutionsData solutionsData = solutionsDataExisting = (SolutionsData)(Result.isFailure-impl((Object)object) ? null : object);
            if (Intrinsics.areEqual((Object)(solutionsData != null ? solutionsData.getCurrentVersion() : null), (Object)currentVersion.getVersionNumber())) {
                return Unit.INSTANCE;
            }
            versionHistory = new ArrayList();
            if (solutionsDataExisting != null) {
                versionHistory.addAll(solutionsDataExisting.getVersionHistory());
            }
            $this$none$iv = versionHistory;
            boolean $i$f$none = false;
            if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                bl = true;
            } else {
                Iterator iterator = $this$none$iv.iterator();
                while (iterator.hasNext()) {
                    Object element$iv = iterator.next();
                    SolutionsData.VersionHistory it = (SolutionsData.VersionHistory)element$iv;
                    boolean bl3 = false;
                    if (!Intrinsics.areEqual((Object)it.getVersion(), (Object)currentVersion.getVersionNumber())) continue;
                    bl = false;
                    break block9;
                }
                bl = true;
            }
        }
        if (bl) {
            String string = currentVersion.getVersionNumber();
            Instant instant = currentVersion.getInstalledTime();
            if (instant == null) {
                instant = Instant.now();
            }
            $this$none$iv = instant;
            Intrinsics.checkNotNull((Object)$this$none$iv);
            versionHistory.add(new SolutionsData.VersionHistory(string, (Instant)$this$none$iv));
        }
        SolutionsData solutionsDataNew = new SolutionsData(currentVersion.getVersionNumber(), versionHistory);
        this.solutionsDataAccessPatterns.saveSolutionsData(this.getConfigKey(solution), solutionsDataNew);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object getSolutionVersionHistory(@NotNull BuiltinSolution solution, @NotNull Continuation<? super List<BuiltinSolutionVersion>> $completion) {
        void $this$mapTo$iv$iv;
        SolutionsData solutionsData = this.getSolutionData(solution);
        Iterable $this$map$iv = solutionsData.getVersionHistory();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void versionHistory;
            SolutionsData.VersionHistory versionHistory2 = (SolutionsData.VersionHistory)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(new BuiltinSolutionVersion(solution.getSolutionType(), versionHistory.getVersion(), null, null, versionHistory.getInstalledTime(), 12, null));
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object setSolutionVersionHistory(@NotNull BuiltinSolution solution, @NotNull List<BuiltinSolutionVersion> versionHistory, @NotNull Continuation<? super Unit> $completion) {
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Object v$iv;
        Object $this$setSolutionVersionHistory_u24lambda_u246;
        if (versionHistory.isEmpty()) {
            return Unit.INSTANCE;
        }
        Object object = this;
        try {
            $this$setSolutionVersionHistory_u24lambda_u246 = object;
            boolean bl = false;
            $this$setSolutionVersionHistory_u24lambda_u246 = Result.constructor-impl((Object)super.getSolutionData(solution));
        }
        catch (Throwable bl) {
            $this$setSolutionVersionHistory_u24lambda_u246 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object = $this$setSolutionVersionHistory_u24lambda_u246;
        SolutionsData solutionsDataExisting = (SolutionsData)(Result.isFailure-impl((Object)object) ? null : object);
        Object object2 = solutionsDataExisting;
        if (object2 == null || (object2 = object2.getCurrentVersion()) == null) {
            Object v1;
            void $this$maxByOrNull$iv;
            Iterable bl = versionHistory;
            boolean $i$f$maxByOrNull = false;
            Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
            if (!iterator$iv.hasNext()) {
                v1 = null;
            } else {
                Object maxElem$iv = iterator$iv.next();
                if (!iterator$iv.hasNext()) {
                    v1 = maxElem$iv;
                } else {
                    BuiltinSolutionVersion it = (BuiltinSolutionVersion)maxElem$iv;
                    boolean bl2 = false;
                    Comparable maxValue$iv = (Comparable)SemanticVersion.Companion.parse(it.getVersionNumber());
                    do {
                        Object e$iv = iterator$iv.next();
                        BuiltinSolutionVersion it2 = (BuiltinSolutionVersion)e$iv;
                        $i$a$-maxByOrNull-DbBuiltinSolutionsManager$setSolutionVersionHistory$solutionsDataNew$1 = false;
                        v$iv = (Comparable)SemanticVersion.Companion.parse(it2.getVersionNumber());
                        if (maxValue$iv.compareTo(v$iv) >= 0) continue;
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    } while (iterator$iv.hasNext());
                    v1 = maxElem$iv;
                }
            }
            Intrinsics.checkNotNull(v1);
            object2 = ((BuiltinSolutionVersion)v1).getVersionNumber();
        }
        $this$setSolutionVersionHistory_u24lambda_u246 = versionHistory;
        Object object3 = object2;
        boolean $i$f$map = false;
        void $i$f$maxByOrNull = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void solutionVersion;
            v$iv = (BuiltinSolutionVersion)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            String string = solutionVersion.getVersionNumber();
            Instant instant = solutionVersion.getInstalledTime();
            if (instant == null) {
                instant = Instant.now();
            }
            Instant instant2 = instant;
            Intrinsics.checkNotNull((Object)instant2);
            collection.add(new SolutionsData.VersionHistory(string, instant2));
        }
        List list = (List)destination$iv$iv;
        Object object4 = object3;
        SolutionsData solutionsDataNew = new SolutionsData((String)object4, list);
        this.solutionsDataAccessPatterns.saveSolutionsData(this.getConfigKey(solution), solutionsDataNew);
        return Unit.INSTANCE;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/impl/db/DbBuiltinSolutionsManager$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

