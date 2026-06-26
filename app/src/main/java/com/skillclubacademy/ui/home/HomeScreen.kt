package com.skillclubacademy.ui.home

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.SentimentSatisfied
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.skillclubacademy.data.Constants
import com.skillclubacademy.data.model.WhyChooseItem
import com.skillclubacademy.ui.components.AnimatedCounter
import com.skillclubacademy.ui.components.BranchCard
import com.skillclubacademy.ui.components.CourseCard
import com.skillclubacademy.ui.components.ErrorScreen
import com.skillclubacademy.ui.components.LoadingScreen
import com.skillclubacademy.ui.theme.AccentGold
import com.skillclubacademy.ui.theme.PrimaryBlue
import com.skillclubacademy.util.IntentUtils

@OptIn(ExperimentalMaterial3Api::class, ExperimentalSharedTransitionApi::class)
@Composable
fun HomeScreen(
    onEnquire: () -> Unit,
    onRegister: () -> Unit,
    onCourseClick: (Int) -> Unit,
    onBranchClick: (Int) -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    when {
        uiState.isLoading -> LoadingScreen()
        uiState.error != null -> ErrorScreen(
            message = uiState.error!!,
            onRetry = { viewModel.loadHomeData() }
        )
        else -> PullToRefreshBox(
            isRefreshing = uiState.isRefreshing,
            onRefresh = { viewModel.loadHomeData(refreshing = true) },
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 80.dp)
            ) {
                HeroBanner(onEnquire = onEnquire, onRegister = onRegister)

                SectionTitle("About Us")
                Text(
                    text = Constants.ABOUT_US,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(24.dp))
                StatsRow(
                    instructors = uiState.stats.instructors,
                    pools = uiState.stats.pools,
                    clients = uiState.stats.happyClients
                )

                Spacer(modifier = Modifier.height(24.dp))
                SectionTitle("Why Choose Us")
                WhyChooseUsRow()

                Spacer(modifier = Modifier.height(24.dp))
                SectionTitle("Our Branches")
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.branchesPreview, key = { it.id }) { branch ->
                        BranchCard(
                            branch = branch,
                            onViewMap = { IntentUtils.openMaps(context, branch.mapQuery) },
                            onDetails = { onBranchClick(branch.id) },
                            compact = true
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                SectionTitle("Latest Courses")
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.coursesPreview, key = { it.id }) { course ->
                        CourseCard(
                            course = course,
                            onReadMore = { onCourseClick(course.id) },
                            compact = true
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                SectionTitle("What Our Clients Say")
                TestimonialsCarousel(testimonials = uiState.testimonials)

                Spacer(modifier = Modifier.height(24.dp))
                NewsletterSection(
                    email = uiState.newsletterEmail,
                    message = uiState.newsletterMessage,
                    onEmailChange = viewModel::onNewsletterEmailChange,
                    onSubscribe = viewModel::subscribeNewsletter
                )
            }
        }
    }
}

@Composable
private fun HeroBanner(onEnquire: () -> Unit, onRegister: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(PrimaryBlue, PrimaryBlue.copy(alpha = 0.85f))
                )
            )
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.align(Alignment.CenterStart),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = Constants.TAGLINE,
                style = MaterialTheme.typography.headlineMedium,
                color = AccentGold,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = onEnquire,
                    colors = ButtonDefaults.buttonColors(containerColor = AccentGold)
                ) {
                    Text("Enquire Now", color = MaterialTheme.colorScheme.onSecondary)
                }
                OutlinedButton(onClick = onRegister) {
                    Text("Register Now", color = MaterialTheme.colorScheme.onPrimary)
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
private fun StatsRow(instructors: Int, pools: Int, clients: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        StatItem(label = "Instructors", value = instructors)
        StatItem(label = "Pools", value = pools)
        StatItem(label = "Happy Clients", value = clients)
    }
}

@Composable
private fun StatItem(label: String, value: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        AnimatedCounter(target = value)
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
private fun WhyChooseUsRow() {
    val items = listOf(
        WhyChooseItem("Expert Coaching", "Certified coaches dedicated to your success.", Icons.Default.School),
        WhyChooseItem("British Curriculum", "Structured British training system.", Icons.Default.ThumbUp),
        WhyChooseItem("Personalized Approach", "Programs tailored to your goals.", Icons.Default.SentimentSatisfied),
        WhyChooseItem("Safe Environment", "Nurturing space to learn with confidence.", Icons.Default.Security),
        WhyChooseItem("Proven Results", "Swimmers achieving milestones and wins.", Icons.Default.Star),
        WhyChooseItem("Community Spirit", "Vibrant community of passionate swimmers.", Icons.Default.Groups)
    )

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items) { item ->
            Card(
                modifier = Modifier.width(200.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    androidx.compose.material3.Icon(
                        imageVector = item.icon,
                        contentDescription = null,
                        tint = AccentGold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(item.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(item.description, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun TestimonialsCarousel(
    testimonials: List<com.skillclubacademy.data.model.Testimonial>
) {
    val pagerState = rememberPagerState { testimonials.size.coerceAtLeast(1) }

    HorizontalPager(
        state = pagerState,
        contentPadding = PaddingValues(horizontal = 32.dp),
        pageSpacing = 16.dp,
        modifier = Modifier.fillMaxWidth()
    ) { page ->
        if (testimonials.isEmpty()) return@HorizontalPager
        val testimonial = testimonials[page]
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row {
                    repeat(testimonial.rating) {
                        androidx.compose.material3.Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = AccentGold,
                            modifier = Modifier.width(20.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "\"${testimonial.review}\"",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "— ${testimonial.name}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun NewsletterSection(
    email: String,
    message: String?,
    onEmailChange: (String) -> Unit,
    onSubscribe: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.08f))
            .padding(16.dp)
    ) {
        Text(
            text = "Newsletter Subscription",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Be part of Skill Club Sport Academy. Subscribe to our newsletter.",
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            label = { Text("Email address") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = onSubscribe,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = AccentGold)
        ) {
            Text("Subscribe", color = MaterialTheme.colorScheme.onSecondary)
        }
        message?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
        }
    }
}
