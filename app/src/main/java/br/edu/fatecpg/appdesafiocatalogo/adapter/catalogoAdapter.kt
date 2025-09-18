package br.edu.fatecpg.appdesafiocatalogo.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.edu.fatecpg.appdesafiocatalogo.R
import br.edu.fatecpg.appdesafiocatalogo.model.Card

class catalogoAdapter (private val cards:List<Card>):
    RecyclerView.Adapter<catalogoAdapter.ViewHolder>(){

    class ViewHolder(itemView: View):RecyclerView.ViewHolder(itemView){
        var txvNome = itemView.findViewById<TextView>(R.id.txv_nome)
        var txvValor = itemView.findViewById<TextView>(R.id.txv_valor)
        var imgView = itemView.findViewById<ImageView>(R.id.img_view)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_catalogo, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return cards.size
    }

    @SuppressLint("DefaultLocale", "SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val card = cards[position]
        holder.txvNome.text = card.nome
        holder.txvValor.text = card.valor.toString()
    }
}