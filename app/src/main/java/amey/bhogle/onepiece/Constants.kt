package amey.bhogle.onepiece

object Constants {

    const val USER_NAME : String = "user_name"
    const val TOTAL_QUESTIONS : String = "total_questions"
    const val CORRECT_ANSWERS : String = "correct_answers"

    fun getQuestions():ArrayList<Questions>{
        val questionsList = ArrayList<Questions>()

        val ques1 = Questions(
            1, "On which Island did we meet Captian Smoker?", R.drawable.smoker,
            "Baratie", "Arlong Park", "Loguetown", "Albasta",
            3
        )
        questionsList.add(ques1)

        val ques2 = Questions(
            2, "From which sea is SANJI?", R.drawable.sanji,
            "East Blue", "West Blue", "South Blue", "North Blue",
            4
        )
        questionsList.add(ques2)

        val ques3 = Questions(
            3, "Garp teamed up with?", R.drawable.garp,
            "WhiteBeard Pirates", "Roger Pirates", "Joy Boy", "Sengoku",
            2
        )
        questionsList.add(ques3)

        val ques4 = Questions(
            4, "Luffy revealed gear 4 fighting against?", R.drawable.luffygearfour,
            "Doflamingo", "Katakuri", "Kaido", "Ceasar",
            1
        )
        questionsList.add(ques4)

        val ques5 = Questions(
            5, "Roger ended his journey after which Island?", R.drawable.roger,
            "Fishman Island", "Laugh Tale", "Zou", "Sky Island",
            2
        )
        questionsList.add(ques5)
        return questionsList
    }
}