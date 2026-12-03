package de.fabiexe.sweet.foundation.layout

import androidx.compose.runtime.Composable
import de.fabiexe.sweet.ui.Alignment
import de.fabiexe.sweet.ui.Modifier
import de.fabiexe.sweet.ui.toVerticalAndroidxAlignment
import androidx.compose.foundation.layout.Row as AndroidxRow
import androidx.compose.foundation.layout.RowScope as AndroidxRowScope
import androidx.compose.ui.Modifier as AndroidxModifier

class RowScopeImpl(private val scope: AndroidxRowScope) : RowScope {
    override fun Modifier.weight(weight: Float): Modifier {
        val androidxWeight = scope.run { AndroidxModifier.weight(weight) }
        return this then AndroidxModifierElement(weight, androidxWeight)
    }
}

@Composable
actual fun Row(
    modifier: Modifier,
    horizontalArrangement: Arrangement,
    verticalAlignment: Alignment,
    content: @Composable RowScope.() -> Unit
) {
    AndroidxRow(
        modifier = modifier.toAndroidxModifier(),
        horizontalArrangement = horizontalArrangement.toHorizontalAndroidxArrangement(),
        verticalAlignment = verticalAlignment.toVerticalAndroidxAlignment()
    ) {
        RowScopeImpl(this).content()
    }
}