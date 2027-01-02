package jp.ac.osaka_u.sdl.nil.entity

/**
 * TokenSequence is a list of each token's hash value.
 */
typealias TokenSequence = List<Int>

fun TokenSequence.toNgrams(gramSize: Int): NGrams =
    when {
        gramSize < 0 -> (0..(size - gramSize)).map { subList(it, it + gramSize).hashCode() }.distinct()
        gramSize == 0 -> listOf(emptyList<Int>().hashCode())
        gramSize > size -> emptyList()
        else -> {
            val windowCount = size - gramSize + 1
            var leadingFactor = 1
            repeat(gramSize - 1) { leadingFactor *= 31 }

            var hash = 1
            var seedHash = 1
            for (index in 0 until gramSize) {
                hash = hash * 31 + this[index]
                seedHash *= 31
            }
            var tokenHash = hash - seedHash

            val nGrams = ArrayList<Int>(windowCount)
            val seen = HashSet<Int>(windowCount)
            for (startIndex in 0 until windowCount) {
                hash = tokenHash + seedHash
                if (seen.add(hash)) nGrams.add(hash)
                if (startIndex < windowCount - 1) {
                    tokenHash = (tokenHash - this[startIndex] * leadingFactor) * 31 + this[startIndex + gramSize]
                }
            }
            nGrams
        }
    }
