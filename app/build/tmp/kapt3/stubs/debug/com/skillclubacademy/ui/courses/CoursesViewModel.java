package com.skillclubacademy.ui.courses;

import androidx.lifecycle.ViewModel;
import com.skillclubacademy.data.model.Course;
import com.skillclubacademy.data.repository.CourseRepository;
import com.skillclubacademy.util.NetworkMonitor;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u000fH\u0002R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0013"}, d2 = {"Lcom/skillclubacademy/ui/courses/CoursesViewModel;", "Landroidx/lifecycle/ViewModel;", "courseRepository", "Lcom/skillclubacademy/data/repository/CourseRepository;", "networkMonitor", "Lcom/skillclubacademy/util/NetworkMonitor;", "(Lcom/skillclubacademy/data/repository/CourseRepository;Lcom/skillclubacademy/util/NetworkMonitor;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/skillclubacademy/ui/courses/CoursesUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadCourses", "", "refreshing", "", "observeNetwork", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CoursesViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.skillclubacademy.data.repository.CourseRepository courseRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.skillclubacademy.util.NetworkMonitor networkMonitor = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.skillclubacademy.ui.courses.CoursesUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.skillclubacademy.ui.courses.CoursesUiState> uiState = null;
    
    @javax.inject.Inject()
    public CoursesViewModel(@org.jetbrains.annotations.NotNull()
    com.skillclubacademy.data.repository.CourseRepository courseRepository, @org.jetbrains.annotations.NotNull()
    com.skillclubacademy.util.NetworkMonitor networkMonitor) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.skillclubacademy.ui.courses.CoursesUiState> getUiState() {
        return null;
    }
    
    private final void observeNetwork() {
    }
    
    public final void loadCourses(boolean refreshing) {
    }
}