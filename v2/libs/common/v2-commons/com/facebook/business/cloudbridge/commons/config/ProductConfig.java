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
package com.facebook.business.cloudbridge.commons.config;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/commons/config/ProductConfig;", "", "productName", "", "defaultBackupEnabled", "", "(Ljava/lang/String;Z)V", "getDefaultBackupEnabled", "()Z", "getProductName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class ProductConfig {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String productName;
    private final boolean defaultBackupEnabled;
    @NotNull
    public static final String CAPIG = "Conversions API Gateway";
    @NotNull
    public static final String SGW = "Signals Gateway";
    @NotNull
    public static final String SKAFFOLD = "Signals Gateway Over Skaffold";

    public ProductConfig(@NotNull String productName, boolean defaultBackupEnabled) {
        Intrinsics.checkNotNullParameter((Object)productName, (String)"productName");
        this.productName = productName;
        this.defaultBackupEnabled = defaultBackupEnabled;
    }

    @NotNull
    public final String getProductName() {
        return this.productName;
    }

    public final boolean getDefaultBackupEnabled() {
        return this.defaultBackupEnabled;
    }

    @NotNull
    public final String component1() {
        return this.productName;
    }

    public final boolean component2() {
        return this.defaultBackupEnabled;
    }

    @NotNull
    public final ProductConfig copy(@NotNull String productName, boolean defaultBackupEnabled) {
        Intrinsics.checkNotNullParameter((Object)productName, (String)"productName");
        return new ProductConfig(productName, defaultBackupEnabled);
    }

    public static /* synthetic */ ProductConfig copy$default(ProductConfig productConfig, String string, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = productConfig.productName;
        }
        if ((n & 2) != 0) {
            bl = productConfig.defaultBackupEnabled;
        }
        return productConfig.copy(string, bl);
    }

    @NotNull
    public String toString() {
        return "ProductConfig(productName=" + this.productName + ", defaultBackupEnabled=" + this.defaultBackupEnabled + ")";
    }

    public int hashCode() {
        int result = this.productName.hashCode();
        result = result * 31 + Boolean.hashCode(this.defaultBackupEnabled);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductConfig)) {
            return false;
        }
        ProductConfig productConfig = (ProductConfig)other;
        if (!Intrinsics.areEqual((Object)this.productName, (Object)productConfig.productName)) {
            return false;
        }
        return this.defaultBackupEnabled == productConfig.defaultBackupEnabled;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/commons/config/ProductConfig$Companion;", "", "()V", "CAPIG", "", "SGW", "SKAFFOLD", "forProductName", "Lcom/facebook/business/cloudbridge/commons/config/ProductConfig;", "name", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final ProductConfig forProductName(@NotNull String name) {
            Intrinsics.checkNotNullParameter((Object)name, (String)"name");
            return switch (name) {
                case ProductConfig.CAPIG -> new ProductConfig(name, true);
                case ProductConfig.SGW -> new ProductConfig(name, true);
                case ProductConfig.SKAFFOLD -> new ProductConfig(name, true);
                default -> throw new IllegalArgumentException("unknown product " + name);
            };
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

