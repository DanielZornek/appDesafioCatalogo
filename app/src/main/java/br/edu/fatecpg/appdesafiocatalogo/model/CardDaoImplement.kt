package br.edu.fatecpg.appdesafiocatalogo.model

class CardDaoImplement:CardDao{
    companion object{
        private val cards = mutableListOf<Card>();
    }

    override fun adicionarCard(card: Card) {
        cards.add(card)
    }

    override fun removerCard(card: Card) {
        cards.remove(card)
    }

    override fun obterCard(): List<Card> {
        return cards
    }
}