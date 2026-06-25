package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.model.ClinicalTrial
import com.example.ui.theme.BrightGold
import com.example.ui.theme.DeepGold
import com.example.ui.theme.NearBlackText
import com.example.ui.theme.RichGold
import com.example.ui.theme.SecondaryText
import com.example.ui.theme.SoftGold
import com.example.ui.viewmodels.TrialsViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun TrialsFinderScreen(
    viewModel: TrialsViewModel
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val filteredTrials by viewModel.filteredTrials.collectAsState()
    val bookmarkedTrials by viewModel.bookmarkedTrials.collectAsState()
    val selectedPhase by viewModel.selectedPhase.collectAsState()
    val selectedLocation by viewModel.selectedLocation.collectAsState()
    val expressedInterestIds by viewModel.expressedInterestIds.collectAsState()

    var activeTab by remember { mutableStateOf(0) } // 0 = Browse All, 1 = Bookmarked
    var selectedTrialForDetail by remember { mutableStateOf<ClinicalTrial?>(null) }
    var showFiltersDialog by remember { mutableStateOf(false) }

    val trialsToDisplay = if (activeTab == 0) filteredTrials else bookmarkedTrials

    val goldGradient = Brush.linearGradient(
        colors = listOf(BrightGold, RichGold, DeepGold)
    )

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
            ) {
                // Main Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Clinical Trials",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = NearBlackText,
                        letterSpacing = (-0.02).sp
                    )
                    IconButton(
                        onClick = { showFiltersDialog = true },
                        modifier = Modifier
                            .testTag("filter_button")
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color(0x1AD4AF37))
                            .border(1.dp, RichGold.copy(alpha = 0.4f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.FilterList,
                            contentDescription = "Filter Trials",
                            tint = DeepGold
                        )
                    }
                }

                // Search Bar with Gold Highlights
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.updateSearchQuery(it) },
                    modifier = Modifier
                        .testTag("trial_search_input")
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 8.dp),
                    placeholder = { Text("Search conditions, keywords...") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = DeepGold
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BrightGold,
                        unfocusedBorderColor = RichGold.copy(alpha = 0.3f),
                        focusedLabelColor = DeepGold,
                        unfocusedLabelColor = Color.Gray,
                        focusedTextColor = NearBlackText,
                        unfocusedTextColor = NearBlackText
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Custom Gold Underline Tab Row
                TabRow(
                    selectedTabIndex = activeTab,
                    containerColor = Color.White,
                    contentColor = NearBlackText,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[activeTab]),
                            color = RichGold
                        )
                    },
                    modifier = Modifier.border(0.5.dp, Color(0x1AFFD700))
                ) {
                    Tab(
                        selected = activeTab == 0,
                        onClick = { activeTab = 0 },
                        modifier = Modifier.testTag("tab_all_trials")
                    ) {
                        Text(
                            text = "Browse All",
                            modifier = Modifier.padding(16.dp),
                            fontWeight = if (activeTab == 0) FontWeight.Bold else FontWeight.Medium,
                            color = if (activeTab == 0) DeepGold else SecondaryText,
                            fontSize = 14.sp
                        )
                    }
                    Tab(
                        selected = activeTab == 1,
                        onClick = { activeTab = 1 },
                        modifier = Modifier.testTag("tab_bookmarked")
                    ) {
                        Text(
                            text = "Bookmarks (${bookmarkedTrials.size})",
                            modifier = Modifier.padding(16.dp),
                            fontWeight = if (activeTab == 1) FontWeight.Bold else FontWeight.Medium,
                            color = if (activeTab == 1) DeepGold else SecondaryText,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(innerPadding)
        ) {
            // Ambient glowing backdrops
            Canvas(modifier = Modifier
                .fillMaxSize()
                .blur(80.dp)) {
                drawCircle(
                    color = RichGold.copy(alpha = 0.07f),
                    radius = size.width / 2f,
                    center = Offset(size.width * 0.2f, size.height * 0.3f)
                )
                drawCircle(
                    color = BrightGold.copy(alpha = 0.08f),
                    radius = size.width / 1.5f,
                    center = Offset(size.width * 0.8f, size.height * 0.8f)
                )
            }

            if (trialsToDisplay.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "No trials available",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = NearBlackText
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Adjust search query or filters to discover active protocols.",
                        fontSize = 14.sp,
                        color = SecondaryText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item { Spacer(modifier = Modifier.height(12.dp)) }
                    items(trialsToDisplay, key = { it.id }) { trial ->
                        TrialListItemCard(
                            trial = trial,
                            isBookmarked = trial.isBookmarked,
                            onBookmarkToggle = { viewModel.toggleBookmark(trial.id, trial.isBookmarked) },
                            onClick = { selectedTrialForDetail = trial }
                        )
                    }
                    item { Spacer(modifier = Modifier.height(24.dp)) }
                }
            }
        }
    }

    // Trial Details Dialog modal (Premium glassmorphic styled)
    selectedTrialForDetail?.let { trial ->
        val hasExpressedInterest = expressedInterestIds.contains(trial.id)
        TrialDetailDialog(
            trial = trial,
            hasExpressedInterest = hasExpressedInterest,
            onExpressInterest = { viewModel.expressInterest(trial.id) },
            onBookmarkToggle = { viewModel.toggleBookmark(trial.id, trial.isBookmarked) },
            onClose = { selectedTrialForDetail = null }
        )
    }

    // Filter Dialog modal
    if (showFiltersDialog) {
        FiltersDialog(
            currentPhase = selectedPhase,
            currentLocation = selectedLocation,
            onPhaseSelect = { viewModel.updatePhaseFilter(it) },
            onLocationSelect = { viewModel.updateLocationFilter(it) },
            onDismiss = { showFiltersDialog = false }
        )
    }
}

@Composable
fun TrialListItemCard(
    trial: ClinicalTrial,
    isBookmarked: Boolean,
    onBookmarkToggle: () -> Unit,
    onClick: () -> Unit
) {
    val goldGradient = Brush.linearGradient(
        colors = listOf(BrightGold, RichGold, DeepGold)
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .testTag("trial_card_${trial.id}")
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(20.dp),
                clip = false,
                ambientColor = Color(0x0DD4AF37),
                spotColor = Color(0x0DD4AF37)
            )
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0x59FFFFFF) // Glass Card 35% Opacity
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x3DFFD700))
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Title & Bookmark
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = trial.title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = NearBlackText,
                    modifier = Modifier.weight(1f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                IconButton(
                    onClick = onBookmarkToggle,
                    modifier = Modifier.testTag("bookmark_btn_${trial.id}")
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                        contentDescription = "Bookmark Study",
                        tint = DeepGold
                    )
                }
            }

            // Description Snippet
            Text(
                text = trial.description,
                fontSize = 13.sp,
                color = SecondaryText,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 18.sp
            )

            // Location, Phase & Recruiting Badges
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = DeepGold,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = trial.location,
                        fontSize = 13.sp,
                        color = SecondaryText
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // Phase badge
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color(0x1AD4AF37))
                            .border(0.5.dp, Color(0x3DFFD700), RoundedCornerShape(6.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = trial.phase,
                            fontSize = 11.sp,
                            color = DeepGold,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Status badge
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(
                                if (trial.status == "RECRUITING") Color(0x2610B981) else Color(0x1A808080)
                            )
                            .border(0.5.dp, if (trial.status == "RECRUITING") Color(0x4010B981) else Color(0x33808080), RoundedCornerShape(6.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = trial.status,
                            fontSize = 11.sp,
                            color = if (trial.status == "RECRUITING") Color(0xFF059669) else Color.Gray,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TrialDetailDialog(
    trial: ClinicalTrial,
    hasExpressedInterest: Boolean,
    onExpressInterest: () -> Unit,
    onBookmarkToggle: () -> Unit,
    onClose: () -> Unit
) {
    val goldGradient = Brush.linearGradient(
        colors = listOf(BrightGold, RichGold, DeepGold)
    )

    Dialog(onDismissRequest = onClose) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp)
                .testTag("trial_detail_dialog")
                .shadow(
                    elevation = 16.dp,
                    shape = RoundedCornerShape(24.dp),
                    clip = false,
                    ambientColor = Color(0x22D4AF37),
                    spotColor = Color(0x22D4AF37)
                ),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xF2FFFFFF) // frosted glass feel
            ),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x4DFFD700))
        ) {
            LazyColumn(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Header (Close & Bookmark)
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(Color(0x1AD4AF37))
                                    .border(0.5.dp, Color(0x3DFFD700), RoundedCornerShape(6.dp))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = trial.phase,
                                    color = DeepGold,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(
                                        if (trial.status == "RECRUITING") Color(0x2610B981) else Color(0x1A808080)
                                    )
                                    .border(0.5.dp, if (trial.status == "RECRUITING") Color(0x4010B981) else Color(0x33808080), RoundedCornerShape(6.dp))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = trial.status,
                                    color = if (trial.status == "RECRUITING") Color(0xFF059669) else Color.Gray,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Row {
                            IconButton(onClick = onBookmarkToggle) {
                                Icon(
                                    imageVector = if (trial.isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                    contentDescription = "Bookmark",
                                    tint = DeepGold
                                )
                            }
                            IconButton(onClick = onClose) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Close",
                                    tint = DeepGold
                                )
                            }
                        }
                    }
                }

                // Trial Title
                item {
                    Text(
                        text = trial.title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = NearBlackText,
                        letterSpacing = (-0.02).sp
                    )
                }

                // Description Block
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Study Overview",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = DeepGold
                        )
                        Text(
                            text = trial.description,
                            fontSize = 13.sp,
                            color = SecondaryText,
                            lineHeight = 19.sp
                        )
                    }
                }

                // Eligibility criteria
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Eligibility Criteria",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = DeepGold
                        )
                        Text(
                            text = trial.eligibility,
                            fontSize = 13.sp,
                            color = SecondaryText,
                            lineHeight = 19.sp
                        )
                    }
                }

                // Locations and sites
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Site & Locations Info",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = DeepGold
                        )
                        Text(
                            text = trial.siteInfo,
                            fontSize = 13.sp,
                            color = SecondaryText,
                            lineHeight = 19.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = DeepGold,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = trial.location,
                                fontSize = 13.sp,
                                color = SecondaryText
                            )
                        }
                    }
                }

                // Express Interest CTA (Shimmering Gold Gradient Button)
                item {
                    Button(
                        onClick = onExpressInterest,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                        contentPadding = PaddingValues(0.dp),
                        shape = RoundedCornerShape(50.dp),
                        modifier = Modifier
                            .testTag("express_interest_button")
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        val btnBg = if (hasExpressedInterest) Brush.linearGradient(
                            colors = listOf(Color(0xFF10B981), Color(0xFF059669))
                        ) else goldGradient

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(btnBg)
                                .clip(RoundedCornerShape(50.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (hasExpressedInterest) Icons.Default.Bookmark else Icons.Default.Send,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (hasExpressedInterest) "Interest Expressed! (Site Notified)" else "Express Interest",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FiltersDialog(
    currentPhase: String,
    currentLocation: String,
    onPhaseSelect: (String) -> Unit,
    onLocationSelect: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val goldGradient = Brush.linearGradient(
        colors = listOf(BrightGold, RichGold, DeepGold)
    )

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .shadow(
                    elevation = 16.dp,
                    shape = RoundedCornerShape(24.dp),
                    clip = false,
                    ambientColor = Color(0x22D4AF37),
                    spotColor = Color(0x22D4AF37)
                ),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xF2FFFFFF) // frosted glass feel
            ),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x4DFFD700))
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Filter Trials",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = NearBlackText
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = DeepGold
                        )
                    }
                }

                // Phase Selection
                Text(
                    text = "Clinical Phase",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepGold
                )
                val phases = listOf("All", "Phase 1/2", "Phase 2", "Phase 3")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    phases.forEach { phase ->
                        val isSelected = currentPhase == phase
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (isSelected) Color(0x1AD4AF37)
                                    else Color(0x05D4AF37)
                                )
                                .border(
                                    1.dp,
                                    if (isSelected) RichGold else RichGold.copy(alpha = 0.15f),
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable { onPhaseSelect(phase) }
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = phase,
                                fontSize = 12.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) DeepGold else SecondaryText
                            )
                        }
                    }
                }

                // Location Selection
                Text(
                    text = "Primary Location",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepGold
                )
                val locations = listOf("All", "New York", "Boston", "Houston", "San Francisco")
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    locations.chunked(2).forEach { rowLocs ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowLocs.forEach { loc ->
                                val isSelected = if (loc == "All") currentLocation == "All" else currentLocation.contains(loc)
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(
                                            if (isSelected) Color(0x1AD4AF37)
                                            else Color(0x05D4AF37)
                                        )
                                        .border(
                                            1.dp,
                                            if (isSelected) RichGold else RichGold.copy(alpha = 0.15f),
                                            RoundedCornerShape(12.dp)
                                        )
                                        .clickable { onLocationSelect(loc) }
                                        .padding(vertical = 10.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = loc,
                                        fontSize = 12.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) DeepGold else SecondaryText
                                    )
                                }
                            }
                            if (rowLocs.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }

                // Apply Filters Gold Gradient pill button
                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = PaddingValues(0.dp),
                    shape = RoundedCornerShape(50.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                        .height(48.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(goldGradient)
                            .clip(RoundedCornerShape(50.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Apply Filters",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}
