package com.skillclubacademy.navigation;

import android.net.Uri;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\b\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004J\u0016\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/skillclubacademy/navigation/Routes;", "", "()V", "BRANCHES", "", "BRANCH_DETAIL", "CONTACT", "COURSES", "COURSE_DETAIL", "GALLERY", "GALLERY_FULLSCREEN", "HOME", "MAIN", "SPLASH", "WEBVIEW", "branchDetail", "branchId", "", "courseDetail", "courseId", "galleryFullscreen", "imageUrl", "webView", "url", "title", "app_debug"})
public final class Routes {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String SPLASH = "splash";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String MAIN = "main";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String HOME = "home";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String COURSES = "courses";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String BRANCHES = "branches";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String GALLERY = "gallery";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CONTACT = "contact";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String WEBVIEW = "webview?url={url}&title={title}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String COURSE_DETAIL = "course/{courseId}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String BRANCH_DETAIL = "branch/{branchId}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String GALLERY_FULLSCREEN = "gallery_fullscreen?imageUrl={imageUrl}";
    @org.jetbrains.annotations.NotNull()
    public static final com.skillclubacademy.navigation.Routes INSTANCE = null;
    
    private Routes() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String webView(@org.jetbrains.annotations.NotNull()
    java.lang.String url, @org.jetbrains.annotations.NotNull()
    java.lang.String title) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String courseDetail(int courseId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String branchDetail(int branchId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String galleryFullscreen(@org.jetbrains.annotations.NotNull()
    java.lang.String imageUrl) {
        return null;
    }
}