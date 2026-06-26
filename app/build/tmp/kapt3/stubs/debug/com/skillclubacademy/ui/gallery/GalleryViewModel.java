package com.skillclubacademy.ui.gallery;

import androidx.lifecycle.ViewModel;
import com.skillclubacademy.data.repository.GalleryRepository;
import com.skillclubacademy.data.repository.NoInternetException;
import com.skillclubacademy.util.NetworkMonitor;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u000fH\u0002R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0011"}, d2 = {"Lcom/skillclubacademy/ui/gallery/GalleryViewModel;", "Landroidx/lifecycle/ViewModel;", "galleryRepository", "Lcom/skillclubacademy/data/repository/GalleryRepository;", "networkMonitor", "Lcom/skillclubacademy/util/NetworkMonitor;", "(Lcom/skillclubacademy/data/repository/GalleryRepository;Lcom/skillclubacademy/util/NetworkMonitor;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/skillclubacademy/ui/gallery/GalleryUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadGallery", "", "observeNetwork", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class GalleryViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.skillclubacademy.data.repository.GalleryRepository galleryRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.skillclubacademy.util.NetworkMonitor networkMonitor = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.skillclubacademy.ui.gallery.GalleryUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.skillclubacademy.ui.gallery.GalleryUiState> uiState = null;
    
    @javax.inject.Inject()
    public GalleryViewModel(@org.jetbrains.annotations.NotNull()
    com.skillclubacademy.data.repository.GalleryRepository galleryRepository, @org.jetbrains.annotations.NotNull()
    com.skillclubacademy.util.NetworkMonitor networkMonitor) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.skillclubacademy.ui.gallery.GalleryUiState> getUiState() {
        return null;
    }
    
    private final void observeNetwork() {
    }
    
    public final void loadGallery() {
    }
}