package com.example.supermarketapp.data.database;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011J\u001a\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00140\u0013J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0019\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u001a\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u001a\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00140\u00132\u0006\u0010\u0019\u001a\u00020\u0016J\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u00142\u0006\u0010\u0019\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u000e\u0010 \u001a\u00020!H\u0086@\u00a2\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010$\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010%\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010&\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\'\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2 = {"Lcom/example/supermarketapp/data/database/AppRepository;", "", "database", "Lcom/example/supermarketapp/data/database/AppDatabase;", "(Lcom/example/supermarketapp/data/database/AppDatabase;)V", "deleteCart", "", "cart", "Lcom/example/supermarketapp/data/entities/Cart;", "(Lcom/example/supermarketapp/data/entities/Cart;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteProduct", "product", "Lcom/example/supermarketapp/data/entities/Product;", "(Lcom/example/supermarketapp/data/entities/Product;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteProfile", "profile", "Lcom/example/supermarketapp/data/entities/Profile;", "(Lcom/example/supermarketapp/data/entities/Profile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveCartsByProfile", "Landroidx/lifecycle/LiveData;", "", "profileId", "", "getAllProfiles", "getCartById", "cartId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFinishedCartsByProfile", "getProductsByCart", "getProductsByCartSync", "getProfileById", "id", "getProfileCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertCart", "insertProduct", "insertProfile", "updateCart", "updateProduct", "app_debug"})
public final class AppRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.supermarketapp.data.database.AppDatabase database = null;
    
    public AppRepository(@org.jetbrains.annotations.NotNull()
    com.example.supermarketapp.data.database.AppDatabase database) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.example.supermarketapp.data.entities.Profile>> getAllProfiles() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getProfileById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.supermarketapp.data.entities.Profile> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertProfile(@org.jetbrains.annotations.NotNull()
    com.example.supermarketapp.data.entities.Profile profile, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteProfile(@org.jetbrains.annotations.NotNull()
    com.example.supermarketapp.data.entities.Profile profile, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getProfileCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.example.supermarketapp.data.entities.Cart>> getActiveCartsByProfile(long profileId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.example.supermarketapp.data.entities.Cart>> getFinishedCartsByProfile(long profileId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCartById(long cartId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.supermarketapp.data.entities.Cart> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertCart(@org.jetbrains.annotations.NotNull()
    com.example.supermarketapp.data.entities.Cart cart, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateCart(@org.jetbrains.annotations.NotNull()
    com.example.supermarketapp.data.entities.Cart cart, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteCart(@org.jetbrains.annotations.NotNull()
    com.example.supermarketapp.data.entities.Cart cart, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.example.supermarketapp.data.entities.Product>> getProductsByCart(long cartId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getProductsByCartSync(long cartId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.supermarketapp.data.entities.Product>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertProduct(@org.jetbrains.annotations.NotNull()
    com.example.supermarketapp.data.entities.Product product, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateProduct(@org.jetbrains.annotations.NotNull()
    com.example.supermarketapp.data.entities.Product product, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteProduct(@org.jetbrains.annotations.NotNull()
    com.example.supermarketapp.data.entities.Product product, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}