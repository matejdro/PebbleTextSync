package com.matejdro.pebbletextsync.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.ripple.RippleAlpha
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RippleConfiguration
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext

private val lightScheme = lightColorScheme(
   primary = primaryLight,
   onPrimary = onPrimaryLight,
   primaryContainer = primaryContainerLight,
   onPrimaryContainer = onPrimaryContainerLight,
   secondary = secondaryLight,
   onSecondary = onSecondaryLight,
   secondaryContainer = secondaryContainerLight,
   onSecondaryContainer = onSecondaryContainerLight,
   tertiary = tertiaryLight,
   onTertiary = onTertiaryLight,
   tertiaryContainer = tertiaryContainerLight,
   onTertiaryContainer = onTertiaryContainerLight,
   error = errorLight,
   onError = onErrorLight,
   errorContainer = errorContainerLight,
   onErrorContainer = onErrorContainerLight,
   background = backgroundLight,
   onBackground = onBackgroundLight,
   surface = surfaceLight,
   onSurface = onSurfaceLight,
   surfaceVariant = surfaceVariantLight,
   onSurfaceVariant = onSurfaceVariantLight,
   outline = outlineLight,
   outlineVariant = outlineVariantLight,
   scrim = scrimLight,
   inverseSurface = inverseSurfaceLight,
   inverseOnSurface = inverseOnSurfaceLight,
   inversePrimary = inversePrimaryLight,
   surfaceDim = surfaceDimLight,
   surfaceBright = surfaceBrightLight,
   surfaceContainerLowest = surfaceContainerLowestLight,
   surfaceContainerLow = surfaceContainerLowLight,
   surfaceContainer = surfaceContainerLight,
   surfaceContainerHigh = surfaceContainerHighLight,
   surfaceContainerHighest = surfaceContainerHighestLight,
)

private val darkScheme = darkColorScheme(
   primary = primaryDark,
   onPrimary = onPrimaryDark,
   primaryContainer = primaryContainerDark,
   onPrimaryContainer = onPrimaryContainerDark,
   secondary = secondaryDark,
   onSecondary = onSecondaryDark,
   secondaryContainer = secondaryContainerDark,
   onSecondaryContainer = onSecondaryContainerDark,
   tertiary = tertiaryDark,
   onTertiary = onTertiaryDark,
   tertiaryContainer = tertiaryContainerDark,
   onTertiaryContainer = onTertiaryContainerDark,
   error = errorDark,
   onError = onErrorDark,
   errorContainer = errorContainerDark,
   onErrorContainer = onErrorContainerDark,
   background = backgroundDark,
   onBackground = onBackgroundDark,
   surface = surfaceDark,
   onSurface = onSurfaceDark,
   surfaceVariant = surfaceVariantDark,
   onSurfaceVariant = onSurfaceVariantDark,
   outline = outlineDark,
   outlineVariant = outlineVariantDark,
   scrim = scrimDark,
   inverseSurface = inverseSurfaceDark,
   inverseOnSurface = inverseOnSurfaceDark,
   inversePrimary = inversePrimaryDark,
   surfaceDim = surfaceDimDark,
   surfaceBright = surfaceBrightDark,
   surfaceContainerLowest = surfaceContainerLowestDark,
   surfaceContainerLow = surfaceContainerLowDark,
   surfaceContainer = surfaceContainerDark,
   surfaceContainerHigh = surfaceContainerHighDark,
   surfaceContainerHighest = surfaceContainerHighestDark,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextSyncTheme(
   darkTheme: Boolean = isSystemInDarkTheme(),
   // Dynamic color is available on Android 12+
   dynamicColor: Boolean = true,
   content: @Composable () -> Unit,
) {
   val colorScheme = when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
         val context = LocalContext.current
         if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> darkScheme
      else -> lightScheme
   }

   MaterialTheme(
      colorScheme = colorScheme,
   ) {
      if (Build.VERSION.SDK_INT == Build.VERSION_CODES.TIRAMISU) {
         // Workaround for https://issuetracker.google.com/issues/274471576 - Ripple effects do not work on Android 13
         val defaultRippleConfig = LocalRippleConfiguration.current ?: RippleConfiguration()

         @Suppress("DEPRECATION", "Deprecation") // Google does not want us controlling alpha, but we must in order to fix A13
         val transparencyFixRippleConfiguration = RippleConfiguration(
            color = defaultRippleConfig.color,
            rippleAlpha = defaultRippleConfig.rippleAlpha?.run {
               RippleAlpha(
                  draggedAlpha,
                  focusedAlpha,
                  hoveredAlpha,
                  pressedAlpha = pressedAlpha.coerceAtLeast(MIN_RIPPLE_ALPHA_ON_TIRAMISU)
               )
            }

         )
         CompositionLocalProvider(LocalRippleConfiguration provides transparencyFixRippleConfiguration) {
            content()
         }
      } else {
         content()
      }
   }
}

private const val MIN_RIPPLE_ALPHA_ON_TIRAMISU = 0.5f
