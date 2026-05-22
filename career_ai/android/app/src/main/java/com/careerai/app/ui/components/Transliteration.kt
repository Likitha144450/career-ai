package com.careerai.app.ui.components

/**
 * Simple English to Kannada transliteration utility
 * Converts Latin script to Kannada script
 */
object Transliteration {

    private val consonantMap = mapOf(
        "kh" to "ಖ", "gh" to "ಘ", "ch" to "ಚ", "chh" to "ಛ", "jh" to "ಝ",
        "th" to "ತ", "dh" to "ಧ", "ph" to "ಫ", "bh" to "ಭ",
        "sh" to "ಶ", "shh" to "ಷ",
        "ng" to "ಂ", "ny" to "ಞ",
        "aa" to "ಆ", "ee" to "ಈ", "ii" to "ಈ", "oo" to "ಊ", "uu" to "ಊ",
        "ai" to "ಐ", "au" to "ಔ",
        "ka" to "ಕ", "kha" to "ಖ", "ga" to "ಗ", "gha" to "ಘ", "nga" to "ಙ",
        "cha" to "ಚ", "chha" to "ಛ", "ja" to "ಜ", "jha" to "ಝ", "nya" to "ಞ",
        "ta" to "ತ", "tha" to "ಥ", "da" to "ದ", "dha" to "ಧ", "na" to "ನ",
        "pa" to "ಪ", "pha" to "ಫ", "ba" to "ಬ", "bha" to "ಭ", "ma" to "ಮ",
        "ya" to "ಯ", "ra" to "ರ", "la" to "ಲ", "va" to "ವ", "wa" to "ವ",
        "sha" to "ಶ", "shha" to "ಷ", "sa" to "ಸ", "ha" to "ಹ",
        "ksha" to "ಕ್ಷ", "tra" to "ತ್ರ"
    )

    private val vowelMap = mapOf(
        "a" to "ಅ", "aa" to "ಆ", "i" to "ಇ", "ii" to "ಈ", "u" to "ಉ", "uu" to "ಊ",
        "e" to "ಎ", "ee" to "ಈ", "ai" to "ಐ",
        "o" to "ಒ", "oo" to "ಊ", "au" to "ಔ"
    )

    private val standaloneVowels = mapOf(
        "ಅ" to "ಆ", "ಇ" to "ಈ", "ಉ" to "ಊ", "ಎ" to "ಐ", "ಒ" to "ಔ"
    )

    fun toKannada(input: String): String {
        if (input.isBlank()) return input

        val lower = input.lowercase().trim()
        val result = StringBuilder()
        var i = 0

        while (i < lower.length) {
            var matched = false

            // Try 4-character match
            if (i + 4 <= lower.length) {
                val four = lower.substring(i, i + 4)
                if (consonantMap.containsKey(four)) {
                    result.append(consonantMap[four])
                    i += 4
                    matched = true
                }
            }

            // Try 3-character match
            if (!matched && i + 3 <= lower.length) {
                val three = lower.substring(i, i + 3)
                if (consonantMap.containsKey(three)) {
                    result.append(consonantMap[three])
                    i += 3
                    matched = true
                }
            }

            // Try 2-character match
            if (!matched && i + 2 <= lower.length) {
                val two = lower.substring(i, i + 2)
                if (consonantMap.containsKey(two)) {
                    result.append(consonantMap[two])
                    i += 2
                    matched = true
                } else if (vowelMap.containsKey(two)) {
                    result.append(vowelMap[two])
                    i += 2
                    matched = true
                }
            }

            // Single character
            if (!matched) {
                val char = lower[i].toString()
                if (consonantMap.containsKey(char)) {
                    result.append(consonantMap[char])
                } else if (vowelMap.containsKey(char)) {
                    result.append(vowelMap[char])
                } else {
                    result.append(lower[i])
                }
                i++
            }
        }

        return result.toString()
    }

    // Common name mappings for better accuracy
    private val commonNames = mapOf(
        "manish" to "ಮಾನಿಷ್",
        "manisha" to "ಮಾನಿಷಾ",
        "raj" to "ರಾಜ್",
        "raja" to "ರಾಜಾ",
        "john" to "ಜಾನ್",
        "smith" to "ಸ್ಮಿತ್",
        "ram" to "ರಾಮ್",
        "rama" to "ರಾಮಾ",
        "krishna" to "ಕೃಷ್ಣ",
        "shiva" to "ಶಿವ",
        "ganesh" to "ಗಣೇಶ",
        "devi" to "ದೇವಿ",
        "devika" to "ದೇವಿಕಾ",
        "priya" to "ಪ್ರಿಯಾ",
        "priyanka" to "ಪ್ರಿಯಾಂಕಾ",
        "suresh" to "ಸುರೇಶ್",
        "ramesh" to "ರಮೇಶ್",
        "mahesh" to "ಮಹೇಶ್",
        "naresh" to "ನರೇಶ್",
        "harish" to "ಹರಿಶ್",
        "anil" to "ಅನಿಲ್",
        "sunil" to "ಸುನಿಲ್",
        "vikram" to "ವಿಕ್ರಮ್",
        "amit" to "ಅಮಿತ್",
        "sumit" to "ಸುಮಿತ್",
        "deepak" to "ದೀಪಕ್",
        "rajesh" to "ರಾಜೇಶ್",
        "ajesh" to "ಅಜೇಶ್",
        "vijay" to "ವಿಜಯ್",
        "ravi" to "ರವಿ",
        "kiran" to "ಕಿರಣ್",
        "girish" to "ಗಿರೀಶ್",
        "srinivas" to "ಶ್ರೀನಿವಾಸ್",
        "narayana" to "ನಾರಾಯಣ",
        "basavaraj" to "ಬಸವರಾಜ್",
        "shankar" to "ಶಂಕರ್",
        "mahantesh" to "ಮಹಾಂತೇಶ್",
        "siddappa" to "ಸಿದ್ದಪ್ಪ",
        "appanna" to "ಅಪ್ಪಣ್ಣ",
        "gangadhar" to "ಗಂಗಾಧರ್",
        "mallikarjun" to "ಮಲ್ಲಿಕಾರ್ಜುನ್",
        "veerappa" to "ವೀರಪ್ಪ",
        "shivanand" to "ಶಿವಾನಂದ",
        "bharathi" to "ಭಾರತಿ",
        "lakshmi" to "ಲಕ್ಷ್ಮಿ",
        "saraswati" to "ಸರಸ್ವತಿ",
        "parvati" to "ಪಾರ್ವತಿ",
        "savitri" to "ಸಾವಿತ್ರಿ",
        "kamala" to "ಕಮಲಾ",
        "padma" to "ಪದ್ಮಾ",
        "uma" to "ಉಮಾ",
        "gouri" to "ಗೌರಿ",
        "radha" to "ರಾಧಾ",
        "krishna" to "ಕೃಷ್ಣ",
        "brunda" to "ಬೃಂದಾ",
        "vijaya" to "ವಿಜಯಾ",
        "jaya" to "ಜಯಾ",
        "sridevi" to "ಶ್ರೀದೇವಿ",
        "divya" to "ದಿವ್ಯಾ",
        "pooja" to "ಪೂಜಾ",
        "archana" to "ಅರ್ಚನಾ",
        "smitha" to "ಸ್ಮಿತಾ",
        "rashmi" to "ರಶ್ಮಿ",
        "rekha" to "ರೇಖಾ",
        "sunanda" to "ಸುನಂದಾ",
        "vijetha" to "ವಿಜೇತಾ",
        "lakshmidevi" to "ಲಕ್ಷ್ಮಿದೇವಿ"
    )

    fun toKannadaName(name: String): String {
        if (name.isBlank()) return name

        val lower = name.lowercase().trim()

        // Check common names first
        if (commonNames.containsKey(lower)) {
            return commonNames[lower]!!
        }

        // Try general transliteration
        return toKannada(name)
    }
}