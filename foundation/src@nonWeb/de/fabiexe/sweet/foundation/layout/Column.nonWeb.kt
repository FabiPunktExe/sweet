package de.fabiexe.sweet.foundation.layout

import androidx.compose.runtime.Composable
import de.fabiexe.sweet.ui.Alignment
import de.fabiexe.sweet.ui.Modifier
import de.fabiexe.sweet.ui.toHorizontalAndroidxAlignment
import androidx.compose.foundation.layout.Column as AndroidxColumn
import androidx.compose.foundation.layout.ColumnScope as AndroidxColumnScope
import androidx.compose.ui.Modifier as AndroidxModifier

class ColumnScopeImpl(private val scope: AndroidxColumnScope) : ColumnScope {
    override fun Modifier.weight(weight: Float): Modifier {
        val androidxWeight = scope.run { AndroidxModifier.weight(weight) }
        return this then AndroidxModifierElement(weight, androidxWeight)
    }
}

@Composable
actual fun Column(
    modifier: Modifier,
    verticalArrangement: Arrangement,
    horizontalAlignment: Alignment,
    content: @Composable ColumnScope.() -> Unit
) {
    AndroidxColumn(
        modifier = modifier.toAndroidxModifier(),
        verticalArrangement = verticalArrangement.toVerticalAndroidxArrangement(),
        horizontalAlignment = horizontalAlignment.toHorizontalAndroidxAlignment()
    ) {
        ColumnScopeImpl(this).content()
    }
}