package br.edu.fatecpg.appdesafiocatalogo.model

interface CardDao {

    fun adicionarCard(card:Card);
    fun obterCard():List<Card>;
    fun removerCard(card:Card);
}