/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.util;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Uses 'sealed' constructs - enablewith --sealed true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u00020\u0004:\u0003\u0006\u0007\bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0005\u0082\u0001\u0003\t\n\u000b\u00a8\u0006\f"}, d2={"Lcom/facebook/business/audience/util/CombineResult;", "L", "R", "K", "", "()V", "Both", "LeftOnly", "RightOnly", "Lcom/facebook/business/audience/util/CombineResult$Both;", "Lcom/facebook/business/audience/util/CombineResult$LeftOnly;", "Lcom/facebook/business/audience/util/CombineResult$RightOnly;", "signals.cloudbridge.v2.audience.jar-java17"})
public abstract class CombineResult<L, R, K> {
    private CombineResult() {
    }

    public /* synthetic */ CombineResult(DefaultConstructorMarker $constructor_marker) {
        this();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0003\u0010\u0001*\u0004\b\u0004\u0010\u0002*\u0004\b\u0005\u0010\u00032\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0004B\u001d\u0012\u0006\u0010\u0005\u001a\u00028\u0005\u0012\u0006\u0010\u0006\u001a\u00028\u0003\u0012\u0006\u0010\u0007\u001a\u00028\u0004\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u000e\u001a\u00028\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000f\u001a\u00028\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u0010\u001a\u00028\u0004H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ>\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u00052\b\b\u0002\u0010\u0006\u001a\u00028\u00032\b\b\u0002\u0010\u0007\u001a\u00028\u0004H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0013\u0010\u0005\u001a\u00028\u0005\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u00028\u0003\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0007\u001a\u00028\u0004\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\n\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/audience/util/CombineResult$Both;", "L", "R", "K", "Lcom/facebook/business/audience/util/CombineResult;", "key", "left", "right", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "getKey", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getLeft", "getRight", "component1", "component2", "component3", "copy", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/facebook/business/audience/util/CombineResult$Both;", "equals", "", "other", "", "hashCode", "", "toString", "", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class Both<L, R, K>
    extends CombineResult<L, R, K> {
        private final K key;
        private final L left;
        private final R right;

        public Both(K key, L left, R right) {
            super(null);
            this.key = key;
            this.left = left;
            this.right = right;
        }

        public final K getKey() {
            return this.key;
        }

        public final L getLeft() {
            return this.left;
        }

        public final R getRight() {
            return this.right;
        }

        public final K component1() {
            return this.key;
        }

        public final L component2() {
            return this.left;
        }

        public final R component3() {
            return this.right;
        }

        @NotNull
        public final Both<L, R, K> copy(K key, L left, R right) {
            return new Both<L, R, K>(key, left, right);
        }

        public static /* synthetic */ Both copy$default(Both both, Object object, Object object2, Object object3, int n, Object object4) {
            if ((n & 1) != 0) {
                object = both.key;
            }
            if ((n & 2) != 0) {
                object2 = both.left;
            }
            if ((n & 4) != 0) {
                object3 = both.right;
            }
            return both.copy(object, object2, object3);
        }

        @NotNull
        public String toString() {
            return "Both(key=" + this.key + ", left=" + this.left + ", right=" + this.right + ")";
        }

        public int hashCode() {
            int result = this.key == null ? 0 : this.key.hashCode();
            result = result * 31 + (this.left == null ? 0 : this.left.hashCode());
            result = result * 31 + (this.right == null ? 0 : this.right.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Both)) {
                return false;
            }
            Both both = (Both)other;
            if (!Intrinsics.areEqual(this.key, both.key)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.left, both.left)) {
                return false;
            }
            return Intrinsics.areEqual(this.right, both.right);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0003\u0010\u0001*\u0004\b\u0004\u0010\u0002*\u0004\b\u0005\u0010\u00032\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00028\u0005\u0012\u0006\u0010\u0006\u001a\u00028\u0003\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\f\u001a\u00028\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\r\u001a\u00028\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ4\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u00052\b\b\u0002\u0010\u0006\u001a\u00028\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0013\u0010\u0005\u001a\u00028\u0005\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u00028\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\t\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/audience/util/CombineResult$LeftOnly;", "L", "R", "K", "Lcom/facebook/business/audience/util/CombineResult;", "key", "left", "(Ljava/lang/Object;Ljava/lang/Object;)V", "getKey", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getLeft", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/Object;)Lcom/facebook/business/audience/util/CombineResult$LeftOnly;", "equals", "", "other", "", "hashCode", "", "toString", "", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class LeftOnly<L, R, K>
    extends CombineResult<L, R, K> {
        private final K key;
        private final L left;

        public LeftOnly(K key, L left) {
            super(null);
            this.key = key;
            this.left = left;
        }

        public final K getKey() {
            return this.key;
        }

        public final L getLeft() {
            return this.left;
        }

        public final K component1() {
            return this.key;
        }

        public final L component2() {
            return this.left;
        }

        @NotNull
        public final LeftOnly<L, R, K> copy(K key, L left) {
            return new LeftOnly<L, R, K>(key, left);
        }

        public static /* synthetic */ LeftOnly copy$default(LeftOnly leftOnly, Object object, Object object2, int n, Object object3) {
            if ((n & 1) != 0) {
                object = leftOnly.key;
            }
            if ((n & 2) != 0) {
                object2 = leftOnly.left;
            }
            return leftOnly.copy(object, object2);
        }

        @NotNull
        public String toString() {
            return "LeftOnly(key=" + this.key + ", left=" + this.left + ")";
        }

        public int hashCode() {
            int result = this.key == null ? 0 : this.key.hashCode();
            result = result * 31 + (this.left == null ? 0 : this.left.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LeftOnly)) {
                return false;
            }
            LeftOnly leftOnly = (LeftOnly)other;
            if (!Intrinsics.areEqual(this.key, leftOnly.key)) {
                return false;
            }
            return Intrinsics.areEqual(this.left, leftOnly.left);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0003\u0010\u0001*\u0004\b\u0004\u0010\u0002*\u0004\b\u0005\u0010\u00032\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00028\u0005\u0012\u0006\u0010\u0006\u001a\u00028\u0004\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\f\u001a\u00028\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\r\u001a\u00028\u0004H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ4\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u00052\b\b\u0002\u0010\u0006\u001a\u00028\u0004H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0013\u0010\u0005\u001a\u00028\u0005\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u00028\u0004\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\t\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/audience/util/CombineResult$RightOnly;", "L", "R", "K", "Lcom/facebook/business/audience/util/CombineResult;", "key", "right", "(Ljava/lang/Object;Ljava/lang/Object;)V", "getKey", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getRight", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/Object;)Lcom/facebook/business/audience/util/CombineResult$RightOnly;", "equals", "", "other", "", "hashCode", "", "toString", "", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class RightOnly<L, R, K>
    extends CombineResult<L, R, K> {
        private final K key;
        private final R right;

        public RightOnly(K key, R right) {
            super(null);
            this.key = key;
            this.right = right;
        }

        public final K getKey() {
            return this.key;
        }

        public final R getRight() {
            return this.right;
        }

        public final K component1() {
            return this.key;
        }

        public final R component2() {
            return this.right;
        }

        @NotNull
        public final RightOnly<L, R, K> copy(K key, R right) {
            return new RightOnly<L, R, K>(key, right);
        }

        public static /* synthetic */ RightOnly copy$default(RightOnly rightOnly, Object object, Object object2, int n, Object object3) {
            if ((n & 1) != 0) {
                object = rightOnly.key;
            }
            if ((n & 2) != 0) {
                object2 = rightOnly.right;
            }
            return rightOnly.copy(object, object2);
        }

        @NotNull
        public String toString() {
            return "RightOnly(key=" + this.key + ", right=" + this.right + ")";
        }

        public int hashCode() {
            int result = this.key == null ? 0 : this.key.hashCode();
            result = result * 31 + (this.right == null ? 0 : this.right.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RightOnly)) {
                return false;
            }
            RightOnly rightOnly = (RightOnly)other;
            if (!Intrinsics.areEqual(this.key, rightOnly.key)) {
                return false;
            }
            return Intrinsics.areEqual(this.right, rightOnly.right);
        }
    }
}

