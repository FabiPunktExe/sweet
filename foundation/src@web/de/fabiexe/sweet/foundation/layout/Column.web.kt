package de.fabiexe.sweet.foundation.layout

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposeNode
import de.fabiexe.sweet.ui.Alignment
import de.fabiexe.sweet.ui.DomApplier
import de.fabiexe.sweet.ui.Modifier
import de.fabiexe.sweet.ui.applyAlignment
import web.dom.document
import web.html.HTMLDivElement
import web.html.HTMLElement

object ColumnScopeImpl : ColumnScope {
    override fun Modifier.weight(weight: Float): Modifier {
        require(weight > 0f) { "invalid weight; must be greater than zero" }
        return this then WeightElement(weight)
    }
}

@Composable
actual fun Column(
    modifier: Modifier,
    verticalArrangement: Arrangement,
    horizontalAlignment: Alignment,
    content: @Composable ColumnScope.() -> Unit
) {
    ComposeNode<HTMLDivElement, DomApplier>(
        factory = {
            val element = document.createElement("div") as HTMLDivElement
            element.style.display = "flex"
            element.style.flexDirection = "column"
            element.applyArrangement(verticalArrangement)
            element.applyAlignment(horizontalAlignment)
            element.applyModifier(modifier)
            element
        },
        update = {
            set(verticalArrangement, HTMLDivElement::applyArrangement)
            set(horizontalAlignment, HTMLDivElement::applyAlignment)
            set(modifier, HTMLElement::applyModifier)
        },
        content = { ColumnScopeImpl.content() }
    )
}