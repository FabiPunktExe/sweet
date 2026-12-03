package de.fabiexe.sweet.foundation.layout

import androidx.compose.runtime.Immutable
import de.fabiexe.sweet.ui.Modifier
import de.fabiexe.sweet.ui.fold
import de.fabiexe.sweet.ui.input.pointer.PointerHoverIconElement
import de.fabiexe.sweet.ui.input.pointer.PointerIcon
import web.html.HTMLDivElement
import web.html.HTMLElement

@Immutable
data class WeightElement(val weight: Float) : Modifier.Element

fun HTMLDivElement.applyArrangement(arrangement: Arrangement) {
    when (arrangement.orientation) {
        Arrangement.Orientation.Start -> style.justifyContent = "start"
        Arrangement.Orientation.Center -> style.justifyContent = "center"
        Arrangement.Orientation.End -> style.justifyContent = "end"
    }
    if ((style.display == "flex" || style.display == "grid") && arrangement.space != null) {
        style.gap = "${arrangement.space}px"
    } else {
        style.gap = ""
    }
}

fun HTMLElement.applyModifier(modifier: Modifier) {
    applyPadding(modifier)
    applySize(modifier)
    applyWeight(modifier)
}

fun HTMLElement.applyWeight(modifier: Modifier) {
    val weight = modifier.fold<Float?, WeightElement>(null) { _, element -> element.weight }
    if (weight != null) {
        style.flexGrow = weight.toString()
        style.flexBasis = "0%"
    } else {
        style.flexGrow = ""
        style.flexBasis = ""
    }
}

fun HTMLElement.applyPadding(modifier: Modifier) {
    val padding = modifier.fold<PaddingValues, PaddingElement>(PaddingValues(0f)) { acc, element ->
        acc + element.paddingValues
    }
    style.marginLeft = "${padding.left}px"
    style.marginRight = "${padding.right}px"
    style.marginTop = "${padding.top}px"
    style.marginBottom = "${padding.bottom}px"
}

fun HTMLElement.applySize(modifier: Modifier) {
    val padding = modifier.fold<PaddingValues, PaddingElement>(PaddingValues(0f)) { acc, element ->
        acc + element.paddingValues
    }

    val minWidth = modifier.fold<Float?, SizeElement>(null) { acc, element -> element.minWidth ?: acc }
    style.minWidth = if (minWidth != null) "${minWidth}px" else ""

    val maxWidth = modifier.fold<Float?, SizeElement>(null) { acc, element -> element.maxWidth ?: acc }
    style.maxWidth = if (maxWidth != null) "${maxWidth}px" else ""

    val minHeight = modifier.fold<Float?, SizeElement>(null) { acc, element -> element.minHeight ?: acc }
    style.minHeight = if (minHeight != null) "${minHeight}px" else ""

    val maxHeight = modifier.fold<Float?, SizeElement>(null) { acc, element -> element.maxHeight ?: acc }
    style.maxHeight = if (maxHeight != null) "${maxHeight}px" else ""

    val widthFraction = modifier.fold<Float?, FillElement>(null) { acc, element ->
        if (element.direction == FillElement.Direction.Horizontal || element.direction == FillElement.Direction.Both) {
            element.fraction
        } else {
            acc
        }
    }
    val horizontalMargin = padding.left + padding.right
    style.width = when {
        widthFraction == null -> "fit-content"
        horizontalMargin > 0f -> "calc(${widthFraction * 100}% - ${horizontalMargin}px)"
        else -> "${widthFraction * 100}%"
    }

    val heightFraction = modifier.fold<Float?, FillElement>(null) { acc, element ->
        if (element.direction == FillElement.Direction.Vertical || element.direction == FillElement.Direction.Both) {
            element.fraction
        } else {
            acc
        }
    }
    val verticalMargin = padding.top + padding.bottom
    style.height = when {
        heightFraction == null -> "fit-content"
        verticalMargin > 0f -> "calc(${heightFraction * 100}% - ${verticalMargin}px)"
        else -> "${heightFraction * 100}%"
    }
}

fun HTMLElement.applyPointerHoverIcon(modifier: Modifier, defaultIcon: PointerIcon?) {
    val icon = modifier.fold<PointerIcon?, PointerHoverIconElement>(null) { _, element -> element.pointerIcon }
    style.cursor = when (icon ?: defaultIcon) {
        PointerIcon.Default -> "default"
        PointerIcon.Crosshair -> "crosshair"
        PointerIcon.Text -> "text"
        PointerIcon.Hand -> "pointer"
        null -> ""
    }
}