//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Введите строку:")
    val input = readLine() ?: return

    val result = countConsecutiveCharacters(input)
    println("Результат: $result")
}

fun countConsecutiveCharacters(input: String): String {
    if (input.isEmpty()) return ""

    val result = StringBuilder()
    var count = 1

    for (i in 1 until input.length) {
        if (input[i] == input[i - 1]) {
            count++
        } else {
            result.append(input[i - 1])
            if (count > 1) {
                result.append(count)
            }
            count = 1
        }
    }

    // Добавляем последний символ и его количество
    result.append(input[input.length - 1])
    if (count > 1) {
        result.append(count)
    }

    return result.toString()
}
