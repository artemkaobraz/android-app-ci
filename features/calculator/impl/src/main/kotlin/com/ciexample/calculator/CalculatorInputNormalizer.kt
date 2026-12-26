package com.ciexample.calculator

private val DECIMAL_INPUT_PATTERN = Regex("([0-9]*)(?:([.,])([0-9]*))?")

internal fun normalizeDecimalInputOrNull(input: String): String? {
  if (input.isEmpty()) {
    return ""
  }

  val match = DECIMAL_INPUT_PATTERN.matchEntire(input) ?: return null
  val (whole, separator, fraction) = match.destructured
  val normalizedWhole = whole.trimStart('0').ifEmpty { "0" }

  return normalizedWhole + separator + fraction.take(2)
}
