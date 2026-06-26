package com.skillclubacademy.ui.home;

import androidx.compose.animation.ExperimentalSharedTransitionApi;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import com.skillclubacademy.data.Constants;
import com.skillclubacademy.data.model.WhyChooseItem;
import com.skillclubacademy.util.IntentUtils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003\u001aV\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007\u001a<\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003\u001a\u0010\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u000eH\u0003\u001a\u0018\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\bH\u0003\u001a \u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0003\u001a\u0016\u0010\u001b\u001a\u00020\u00012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0003\u001a\b\u0010\u001f\u001a\u00020\u0001H\u0003\u00a8\u0006 "}, d2 = {"HeroBanner", "", "onEnquire", "Lkotlin/Function0;", "onRegister", "HomeScreen", "onCourseClick", "Lkotlin/Function1;", "", "onBranchClick", "viewModel", "Lcom/skillclubacademy/ui/home/HomeViewModel;", "NewsletterSection", "email", "", "message", "onEmailChange", "onSubscribe", "SectionTitle", "title", "StatItem", "label", "value", "StatsRow", "instructors", "pools", "clients", "TestimonialsCarousel", "testimonials", "", "Lcom/skillclubacademy/data/model/Testimonial;", "WhyChooseUsRow", "app_debug"})
public final class HomeScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class, androidx.compose.animation.ExperimentalSharedTransitionApi.class})
    @androidx.compose.runtime.Composable()
    public static final void HomeScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onEnquire, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onRegister, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onCourseClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onBranchClick, @org.jetbrains.annotations.NotNull()
    com.skillclubacademy.ui.home.HomeViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void HeroBanner(kotlin.jvm.functions.Function0<kotlin.Unit> onEnquire, kotlin.jvm.functions.Function0<kotlin.Unit> onRegister) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SectionTitle(java.lang.String title) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void StatsRow(int instructors, int pools, int clients) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void StatItem(java.lang.String label, int value) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void WhyChooseUsRow() {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void TestimonialsCarousel(java.util.List<com.skillclubacademy.data.model.Testimonial> testimonials) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void NewsletterSection(java.lang.String email, java.lang.String message, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onEmailChange, kotlin.jvm.functions.Function0<kotlin.Unit> onSubscribe) {
    }
}