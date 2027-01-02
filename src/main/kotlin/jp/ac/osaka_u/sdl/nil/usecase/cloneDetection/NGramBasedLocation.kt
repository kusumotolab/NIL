package jp.ac.osaka_u.sdl.nil.usecase.cloneDetection

import io.reactivex.rxjava3.core.Flowable
import io.reactivex.rxjava3.kotlin.toFlowable
import jp.ac.osaka_u.sdl.nil.entity.InvertedIndex
import jp.ac.osaka_u.sdl.nil.entity.NGramInfo
import jp.ac.osaka_u.sdl.nil.entity.NGrams

class NGramBasedLocation(private val invertedIndex: InvertedIndex) : Location {
    override fun locate(nGrams: NGrams, index: Int): Flowable<Map.Entry<NGramInfo, Int>> {
        val candidateCounts = mutableMapOf<NGramInfo, Int>()
        nGrams.forEach { nGram ->
            invertedIndex[nGram].forEach { nGramInfo ->
                if (index > nGramInfo.id) {
                    candidateCounts[nGramInfo] = (candidateCounts[nGramInfo] ?: 0) + 1
                }
            }
        }
        return candidateCounts.entries.toFlowable()
    }
}
