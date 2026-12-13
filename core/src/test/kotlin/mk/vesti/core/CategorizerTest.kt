package mk.vesti.core

import kotlin.test.Test
import kotlin.test.assertEquals

class CategorizerTest {
    private fun cat(title: String, vararg labels: String) = Categorizer.categorize(labels.toList(), title, "")

    @Test
    fun foreignNewsUnderAGenericLabelGoesToSvet() {
        assertEquals(Category.SVET, cat("Трамп се сретна со Путин во Алјаска", "Вести"))
        assertEquals(Category.SVET, cat("Нови напади во Газа, Израел ја прошири операцијата"))
        assertEquals(Category.SVET, cat("Вучиќ: Србија нема да воведе санкции", "Политика"))
    }

    @Test
    fun foreignNamesBesideMacedoniaStayMakedonija() {
        assertEquals(Category.MAKEDONIJA, cat("Мицкоски во Берлин разговараше за евроинтеграциите"))
        assertEquals(Category.MAKEDONIJA, cat("Бугарија пак ги блокира преговорите на Македонија", "Вести"))
        assertEquals(Category.MAKEDONIJA, cat("Собранието ја донесе одлуката за буџетот"))
    }

    @Test
    fun specificLabelWinsWhateverItsPosition() {
        assertEquals(Category.SVET, cat("Избори во регионот", "Вести", "Свет"))
        assertEquals(Category.SPORT, cat("Вардар победи", "Најнови", "Фудбал"))
        // "сад" as a word start must not catch "сада" etc.; "Садовска" is not the USA.
        assertEquals(Category.MAKEDONIJA, cat("Садовска ја отвори изложбата"))
    }

    @Test
    fun techStoriesWithoutLabelsGoToTehnologija() {
        assertEquals(Category.TEHNOLOGIJA, cat("OpenAI претстави нов GPT модел за вештачка интелигенција"))
        assertEquals(Category.TEHNOLOGIJA, cat("Samsung го претстави новиот смартфон со Android 17", "Вести"))
        // One passing mention is not enough.
        assertEquals(Category.HRONIKA, cat("Украден телефон во Скопје", "Хроника"))
        assertEquals(Category.MAKEDONIJA, cat("Нов телефонски број за граѓаните во Скопје"))
    }

    @Test
    fun latinPolitikaIsNotIt() {
        assertEquals(Category.MAKEDONIJA, cat("Седница на Собранието", "Politika"))
        assertEquals(Category.TEHNOLOGIJA, cat("Нешто ново", "IT"))
    }
}
