package com.tech.tkh.bettersleepmini.presentation.ui

import android.widget.Toast
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tech.tkh.bettersleepmini.domain.model.Sound
import com.tech.tkh.bettersleepmini.R
import com.tech.tkh.bettersleepmini.presentation.state.SoundIntent
import com.tech.tkh.bettersleepmini.presentation.state.SoundUiState
import com.tech.tkh.bettersleepmini.presentation.viewmodel.SoundViewModel


@Composable
fun SoundGridScreen(
    viewModel: SoundViewModel = hiltViewModel()
) {
    LaunchedEffect(true) {
        viewModel.loadSounds()
    }

    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.eventFlow.collect { message ->
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    SoundGridContent(
        state = state,
        onClick = { viewModel.onIntent(SoundIntent.ToggleSound(it)) },
        onClickPlayPause = { viewModel.onIntent(SoundIntent.PlayPauseAll) },
        onClickClear = { viewModel.onIntent(SoundIntent.Clear) },
        backgroundImage = painterResource(id = R.drawable.bg_lake),
    )
}

@Composable
fun SoundGridContent(
    state: SoundUiState,
    onClick: (Sound) -> Unit,
    onClickPlayPause: () -> Unit,
    onClickClear: () -> Unit,
    backgroundImage: Painter = painterResource(id = R.drawable.bg_lake)
) {
    val columnCount = 3
    val itemsPerColumn = (state.sounds.size + columnCount - 1) / columnCount
    val columnHeights = List<Dp>(columnCount) { index ->
        val baseHeight = 120.dp
        val tallHeight = 180.dp
        val totalHeight = (0 until itemsPerColumn).sumOf { i ->
            val itemIndex = i * columnCount + index
            if (itemIndex < state.sounds.size) {
                (if (itemIndex % 3 == 0 || itemIndex % 3 == 2) tallHeight else baseHeight).value.toInt()  // Convert to Int
            } else {
                0
            }
        }.toFloat()
        totalHeight.dp
    }


    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = backgroundImage,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        RopeOverlay(columnHeights)

        LazyVerticalStaggeredGrid(
            columns = StaggeredGridCells.Fixed(3),
            contentPadding = PaddingValues(8.dp),
            verticalItemSpacing = 2.dp,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 64.dp)
        ) {
            itemsIndexed(state.sounds) { index, sound ->
                val height = if (index % 3 == 0 || index % 3 == 2) {
                    180.dp
                } else {
                    120.dp
                }

                SoundItemCard(
                    sound = sound,
                    isPlaying = state.isPlaying,
                    height = height,
                    onClick = { onClick(sound) }
                )
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
                .clip(RoundedCornerShape(32.dp))
                .background(Color(0x33000000))
                .padding(horizontal = 24.dp, vertical = 16.dp)
                .fillMaxWidth()
        ) {
            val playingSounds = state.sounds
                .filter { it.isSelected && state.isPlaying }
                .map { it.name }

            PlayerBar(
                isPlaying = state.isPlaying,
                playingSounds = playingSounds,
                onPlayPause = onClickPlayPause,
                onClear = onClickClear
            )
        }

    }
}

@Composable
fun SoundItemCard(
    sound: Sound,
    isPlaying: Boolean,
    height: Dp,
    onClick: (Sound) -> Unit
) {
    val transition = rememberInfiniteTransition(label = "swingTransition")

    val rotation by transition.animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "rotationAnim"
    )

    val animatedScale by transition.animateFloat(
        initialValue = 1f,
        targetValue = if (sound.isSelected && isPlaying) 1.05f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scaleAnim"
    )

    val shouldAnimate = sound.isSelected && isPlaying

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(2.dp)
            .graphicsLayer {
                rotationZ = if (shouldAnimate) rotation else 0f
                scaleX = animatedScale
                scaleY = animatedScale
                transformOrigin = TransformOrigin(0.5f, 0f) // rotate from top-center
            }
            .clip(RoundedCornerShape(16.dp))
            .height(height)
            .clickable { onClick(sound) }
            .wrapContentSize(Alignment.Center)
    ) {
        Image(
            painter = if (sound.isSelected) painterResource(id = sound.selectedImageResId)
            else painterResource(id = sound.imageResId),
            contentDescription = sound.name
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = sound.name,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White
        )
    }
}


@Composable
fun RopeOverlay(columnHeights: List<Dp>) {
    val ropePainter = painterResource(id = R.drawable.rope_normal)

    val maxHeight = columnHeights.maxOrNull() ?: 0.dp

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 64.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        columnHeights.forEach { height ->
            Box(
                modifier = Modifier
                    .height(maxHeight)
                    .width(8.dp)
                    .padding(top = 64.dp)
            ) {
                Image(
                    painter = ropePainter,
                    contentDescription = "rope",
                    modifier = Modifier.fillMaxHeight(),
                    contentScale = ContentScale.Inside
                )
            }
        }
    }
}



@Composable
fun PlayerBar(
    isPlaying: Boolean,
    playingSounds: List<String>,
    onPlayPause: () -> Unit,
    onClear: () -> Unit
) {
    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { onPlayPause() }
            ) {
                Crossfade(targetState = isPlaying, label = "playPauseAnim") { playing ->
                    Image(
                        painter = if (playing) painterResource(id = R.drawable.button_pause) else painterResource(
                            id = R.drawable.button_play
                        ),
                        contentDescription = null,
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isPlaying) "Pause" else "Play",
                    color = Color.White
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { onClear() }
            ) {
                Image(
                    painter = painterResource(id = R.drawable.button_clear),
                    contentDescription = null,
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Clear", color = Color.White)
            }
        }

        if (playingSounds.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Playing: ${playingSounds.joinToString(", ")}",
                color = Color.LightGray,
                fontSize = 12.sp
            )
        }
    }
}



