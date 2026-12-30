class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        if(s.length != t.length) return false
        val sCount: Map<Char, Int> = s.groupingBy { it }.eachCount()
        val tCount: Map<Char, Int> = t.groupingBy { it }.eachCount()

        return sCount == tCount
    }
}
