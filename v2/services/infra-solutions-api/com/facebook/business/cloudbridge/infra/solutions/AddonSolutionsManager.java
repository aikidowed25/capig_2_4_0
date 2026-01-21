/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Regex
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions;

import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionVersion;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0004H\u00a6@\u00a2\u0006\u0002\u0010\u0010\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsManager;", "", "getInstalledSolutions", "", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionVersion;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSolutionCurrentVersion", "solutionId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSolutionInstalled", "", "removeSolution", "", "setSolutionCurrentVersion", "currentVersion", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionVersion;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public interface AddonSolutionsManager {
    @NotNull
    public static final Companion Companion = com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager$Companion.$$INSTANCE;

    @Nullable
    public Object isSolutionInstalled(@NotNull String var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object getSolutionCurrentVersion(@NotNull String var1, @NotNull Continuation<? super AddonSolutionVersion> var2);

    @Nullable
    public Object setSolutionCurrentVersion(@NotNull String var1, @NotNull AddonSolutionVersion var2, @NotNull Continuation<? super Unit> var3);

    @Nullable
    public Object removeSolution(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object getInstalledSolutions(@NotNull Continuation<? super List<AddonSolutionVersion>> var1);

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsManager$Companion;", "", "()V", "regex", "Lkotlin/text/Regex;", "isValidSolutionId", "", "solutionId", "", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;
        @NotNull
        private static final Regex regex;

        private Companion() {
        }

        public final boolean isValidSolutionId(@NotNull String solutionId) {
            Intrinsics.checkNotNullParameter((Object)solutionId, (String)"solutionId");
            return regex.matches((CharSequence)solutionId);
        }

        static {
            $$INSTANCE = new Companion();
            regex = new Regex("^[A-Za-z][A-Za-z0-9]*$");
        }
    }
}

