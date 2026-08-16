package self.sequence

import utils.Utility

/**
 * Difference Between Sequence and Collections:
 * https://share.gemini.google/NhpDxYsJC49o
 * */

class BasicSequence {
    fun createSequenceFromSequenceOf() {
        val heroes = sequenceOf("Spider Man", "Super Man", "Bat Man", "Hulk", "Punisher", "Jean Grey")
        Utility.printlog<BasicSequence>("Heroes count : ${heroes.count()}")
        Utility.printlog<BasicSequence>("Printing elements of Heroes using For Loop")
        Utility.generateSpacer()
        for (i in 0 until heroes.count()) {
            Utility.printlog<BasicSequence>(heroes.elementAt(i))
        }
        Utility.generateSpacer()
        Utility.printlog<BasicSequence>("Printing elements of Heroes using joinToString Function")
        Utility.generateSpacer()
        Utility.printlog<BasicSequence>(heroes.joinToString())
    }
    fun createSequenceFromGenerateWithSeed() {
        /**
         * If you try to create an infinite sequence, you will get a runtime error.
         * Ways to create an infinite sequence:
         * generateSequence(1) { it + 1 }
         * */
        Utility.printlog<BasicSequence>("Creating a finite sequence")
        val generatedSequence = generateSequence(1) { it + 1 }.take(10)
        Utility.printlog<BasicSequence>("generatedSequence count: ${generatedSequence.count()}")
        Utility.printlog<BasicSequence>("generatedSequence : ${generatedSequence.joinToString()}")
    }


    /**
     * The below method is discouraged, you should pass a seed value.
     * */
    fun createSequenceFromGenerateWithoutSeed() {
        Utility.printlog<BasicSequence>("Creating a finite sequence")
        var count = 0
        val generatedSequence = generateSequence {
            count++
            if (count <= 3) "Step $count" else null
        }
        Utility.printlog<BasicSequence>("generatedSequence : ${generatedSequence.joinToString()}")
        //
        // Utility.printlog<BasicSequence>("generatedSequence : ${generatedSequence.toList().joinToString()}")
    }

    fun iterateSequence() {
        val heroes = sequenceOf("Spider Man", "Super Man", "Bat Man", "Hulk", "Punisher", "Jean Grey")
        for (hero in heroes) {
            println("${javaClass.simpleName} :: iterateSequence :: hero : $hero")
        }
    }

    fun filterAndMapSequence() {
        val heroes = sequenceOf("Spider Man", "Super Man", "Bat Man", "Hulk", "Punisher", "Jean Grey")
        val dcHeroes = heroes.filter { it.dcCondition() }.map { "$it is in DC" }
        val marvelHeroes = heroes.filter { !it.dcCondition() }.map { "$it is in Marvel" }
        println("${javaClass.simpleName} :: filterAndMapSequence :: DCHeroes : ${dcHeroes.joinToString()}")
        println("${javaClass.simpleName} :: filterAndMapSequence :: MarvelHeroes : ${marvelHeroes.joinToString()}")
    }

    fun String.dcCondition() : Boolean = this.contains("Super") || this.contains("Man") && this != "Spider Man"
}