package com.example.tipcalculator

import java.util.Scanner
import java.text.NumberFormat
import kotlin.math.ceil

/**
 * A console-based tip calculator.
 */
fun main() {
    val scanner = Scanner(System.`in`)

    println("--- Tip Calculator ---")

    print("Enter the bill amount: ")
    val amount = scanner.nextDouble()

    print("Enter the tip percentage (e.g., 18): ")
    val tipPercent = scanner.nextDouble()

    print("Round up the tip? (y/n): ")
    val roundUpInput = scanner.next()
    val roundUp = roundUpInput.equals("y", ignoreCase = true)

    val tip = calculateTip(amount, tipPercent, roundUp)
    val formattedTip = NumberFormat.getCurrencyInstance().format(tip)

    println("Calculated Tip: $formattedTip")
}

/**
 * Calculates the tip based on the [amount] and [tipPercent].
 * If [roundUp] is true, the tip is rounded up to the nearest whole number.
 */
fun calculateTip(amount: Double, tipPercent: Double = 15.0, roundUp: Boolean = false): Double {
    var tip = tipPercent / 100 * amount
    if (roundUp) {
        tip = ceil(tip)
    }
    return tip
}
