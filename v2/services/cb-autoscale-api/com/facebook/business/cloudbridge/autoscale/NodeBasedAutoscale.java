/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/NodeBasedAutoscale;", "", "applyScaleInProtection", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMinAndMaxInstanceLimits", "Lcom/facebook/business/cloudbridge/autoscale/NodeBasedAutoscale$AutoscaleLimits;", "setMaxInstanceLimits", "", "limits", "(Lcom/facebook/business/cloudbridge/autoscale/NodeBasedAutoscale$AutoscaleLimits;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AutoscaleLimits", "signals.cloudbridge.v2.services.cb-autoscale-api.jar-java17"})
public interface NodeBasedAutoscale {
    @Nullable
    public Object applyScaleInProtection(@NotNull Continuation<? super Unit> var1);

    @Nullable
    public Object getMinAndMaxInstanceLimits(@NotNull Continuation<? super AutoscaleLimits> var1);

    @Nullable
    public Object setMaxInstanceLimits(@NotNull AutoscaleLimits var1, @NotNull Continuation<? super Boolean> var2);

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000b\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/NodeBasedAutoscale$AutoscaleLimits;", "", "minimumInstances", "", "maximumInstances", "currentInstances", "", "(Ljava/lang/Integer;Ljava/lang/Integer;[I)V", "getCurrentInstances", "()[I", "getMaximumInstances", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMinimumInstances", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;[I)Lcom/facebook/business/cloudbridge/autoscale/NodeBasedAutoscale$AutoscaleLimits;", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.v2.services.cb-autoscale-api.jar-java17"})
    public static final class AutoscaleLimits {
        @Nullable
        private final Integer minimumInstances;
        @Nullable
        private final Integer maximumInstances;
        @Nullable
        private final int[] currentInstances;

        public AutoscaleLimits(@Nullable Integer minimumInstances, @Nullable Integer maximumInstances, @Nullable int[] currentInstances) {
            this.minimumInstances = minimumInstances;
            this.maximumInstances = maximumInstances;
            this.currentInstances = currentInstances;
        }

        public /* synthetic */ AutoscaleLimits(Integer n, Integer n2, int[] nArray, int n3, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n3 & 1) != 0) {
                n = null;
            }
            if ((n3 & 2) != 0) {
                n2 = null;
            }
            if ((n3 & 4) != 0) {
                nArray = null;
            }
            this(n, n2, nArray);
        }

        @Nullable
        public final Integer getMinimumInstances() {
            return this.minimumInstances;
        }

        @Nullable
        public final Integer getMaximumInstances() {
            return this.maximumInstances;
        }

        @Nullable
        public final int[] getCurrentInstances() {
            return this.currentInstances;
        }

        @Nullable
        public final Integer component1() {
            return this.minimumInstances;
        }

        @Nullable
        public final Integer component2() {
            return this.maximumInstances;
        }

        @Nullable
        public final int[] component3() {
            return this.currentInstances;
        }

        @NotNull
        public final AutoscaleLimits copy(@Nullable Integer minimumInstances, @Nullable Integer maximumInstances, @Nullable int[] currentInstances) {
            return new AutoscaleLimits(minimumInstances, maximumInstances, currentInstances);
        }

        public static /* synthetic */ AutoscaleLimits copy$default(AutoscaleLimits autoscaleLimits, Integer n, Integer n2, int[] nArray, int n3, Object object) {
            if ((n3 & 1) != 0) {
                n = autoscaleLimits.minimumInstances;
            }
            if ((n3 & 2) != 0) {
                n2 = autoscaleLimits.maximumInstances;
            }
            if ((n3 & 4) != 0) {
                nArray = autoscaleLimits.currentInstances;
            }
            return autoscaleLimits.copy(n, n2, nArray);
        }

        @NotNull
        public String toString() {
            return "AutoscaleLimits(minimumInstances=" + this.minimumInstances + ", maximumInstances=" + this.maximumInstances + ", currentInstances=" + Arrays.toString(this.currentInstances) + ")";
        }

        public int hashCode() {
            int result = this.minimumInstances == null ? 0 : ((Object)this.minimumInstances).hashCode();
            result = result * 31 + (this.maximumInstances == null ? 0 : ((Object)this.maximumInstances).hashCode());
            result = result * 31 + (this.currentInstances == null ? 0 : Arrays.hashCode(this.currentInstances));
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AutoscaleLimits)) {
                return false;
            }
            AutoscaleLimits autoscaleLimits = (AutoscaleLimits)other;
            if (!Intrinsics.areEqual((Object)this.minimumInstances, (Object)autoscaleLimits.minimumInstances)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.maximumInstances, (Object)autoscaleLimits.maximumInstances)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.currentInstances, (Object)autoscaleLimits.currentInstances);
        }

        public AutoscaleLimits() {
            this(null, null, null, 7, null);
        }
    }
}

